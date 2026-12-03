package com.boxtal.pricing.web;

import com.boxtal.pricing.service.QuoteService;
import com.boxtal.socle.contract.QuoteRequest;
import com.boxtal.socle.contract.QuoteResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@PreAuthorize("hasRole('PRICING.READ')")
@RequestMapping("/api/v1/quotes")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @PostMapping
    public QuoteResponse quote(@RequestBody QuoteRequest request) {
        return quoteService.quote(request);
    }
}
