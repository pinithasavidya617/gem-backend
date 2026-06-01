package com.srilankagem.gembackend.dealer.controller;

import com.srilankagem.gembackend.dealer.dto.CreateDealerRequest;
import com.srilankagem.gembackend.dealer.dto.DealerResponse;
import com.srilankagem.gembackend.dealer.models.DealerTier;
import com.srilankagem.gembackend.dealer.service.DealerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/dealers")
public class DealerController {

    private final DealerService dealerService;

    @Autowired
    public DealerController(DealerService dealerService) {
        this.dealerService = dealerService;
    }

    @PostMapping
    public ResponseEntity<DealerResponse> createDealer(
            @Valid @RequestBody CreateDealerRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(dealerService.createDealer(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DealerResponse> getDealerById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                dealerService.getDealerById(id)
        );
    }

    @GetMapping
    public ResponseEntity<Page<DealerResponse>> getAllDealers(
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                dealerService.getAllDealers(pageable)
        );
    }

    @GetMapping("/tier/{dealerTier}")
    public ResponseEntity<Page<DealerResponse>> getDealersByTier(
            @PathVariable DealerTier dealerTier,
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                dealerService.getDealersByTier(
                        dealerTier,
                        pageable
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<DealerResponse> updateDealer(
            @PathVariable Long id,
            @Valid @RequestBody CreateDealerRequest request
    ) {

        return ResponseEntity.ok(
                dealerService.updateDealer(id, request)
        );
    }
}