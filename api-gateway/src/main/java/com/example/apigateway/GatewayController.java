package com.example.apigateway;

import java.util.Collections;
import java.util.Enumeration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class GatewayController {

    private final RestTemplate restTemplate;

    @Value("${item.service.url}")
    private String itemServiceUrl;

    @Value("${order.service.url}")
    private String orderServiceUrl;

    @Value("${payment.service.url}")
    private String paymentServiceUrl;

    public GatewayController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Item Service Routes
    @RequestMapping(value = "/items/**", method = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
    public ResponseEntity<?> forwardToItemService(HttpServletRequest request, @RequestBody(required = false) Object body) {
        return forwardRequest(itemServiceUrl, request, body);
    }

    // Order Service Routes
    @RequestMapping(value = "/orders/**", method = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
    public ResponseEntity<?> forwardToOrderService(HttpServletRequest request, @RequestBody(required = false) Object body) {
        return forwardRequest(orderServiceUrl, request, body);
    }

    // Payment Service Routes
    @RequestMapping(value = "/payments/**", method = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
    public ResponseEntity<?> forwardToPaymentService(HttpServletRequest request, @RequestBody(required = false) Object body) {
        return forwardRequest(paymentServiceUrl, request, body);
    }

    private ResponseEntity<?> forwardRequest(String serviceUrl, HttpServletRequest request, Object body) {
        String path = request.getRequestURI();
        String targetUrl = serviceUrl + path;

        HttpMethod method = HttpMethod.valueOf(request.getMethod());
        
        // Copy headers from original request, but skip certain headers
        HttpHeaders headers = new HttpHeaders();
        Enumeration<String> headerNames = request.getHeaderNames();
        if (headerNames != null) {
            while (headerNames.hasMoreElements()) {
                String headerName = headerNames.nextElement();
                // Skip headers that should not be forwarded
                if (!headerName.equalsIgnoreCase("Host") && 
                    !headerName.equalsIgnoreCase("Content-Length") &&
                    !headerName.equalsIgnoreCase("Transfer-Encoding")) {
                    headers.put(headerName, Collections.list(request.getHeaders(headerName)));
                }
            }
        }
        
        // Ensure Content-Type is set for POST/PUT requests
        if ((method == HttpMethod.POST || method == HttpMethod.PUT) && body != null) {
            headers.setContentType(MediaType.APPLICATION_JSON);
        }
        
        HttpEntity<?> httpEntity = new HttpEntity<>(body, headers);

        try {
            return restTemplate.exchange(targetUrl, method, httpEntity, Object.class);
        } catch (Exception e) {
            return ResponseEntity.status(503).body("Service Unavailable: " + e.getMessage());
        }
    }
}
