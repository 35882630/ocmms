package com.ocmms.cmms.web.rest.customer;

import com.alibaba.fastjson2.JSONObject;
import com.ocmms.cmms.service.customer.VisitorRegistrationCustomerService;
import com.ocmms.cmms.service.customer.VisitorRegistrationCustomerService.RegistrationOptions;
import com.ocmms.cmms.service.customer.VisitorRegistrationCustomerService.RegistrationRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/visitor-registration")
public class VisitorRegistrationController {

    private final VisitorRegistrationCustomerService visitorRegistrationCustomerService;

    public VisitorRegistrationController(VisitorRegistrationCustomerService visitorRegistrationCustomerService) {
        this.visitorRegistrationCustomerService = visitorRegistrationCustomerService;
    }

    @GetMapping("/options")
    public ResponseEntity<RegistrationOptions> getOptions() {
        return ResponseEntity.ok(visitorRegistrationCustomerService.getOptions());
    }

    @PostMapping
    public ResponseEntity<JSONObject> register(@Valid @RequestBody RegistrationRequest request) throws Exception {
        return ResponseEntity.ok(visitorRegistrationCustomerService.register(request));
    }
}
