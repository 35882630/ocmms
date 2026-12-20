package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.service.MaterialStockService;
import com.ocmms.cmms.service.MaterialStockService.Balance;
import com.ocmms.cmms.service.MaterialStockService.Document;
import com.ocmms.cmms.service.MaterialStockService.Location;
import com.ocmms.cmms.service.MaterialStockService.Reconciliation;
import com.ocmms.cmms.service.MaterialStockService.ReconciliationRequest;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/material-stock")
public class MaterialStockResource {

    private final MaterialStockService service;

    public MaterialStockResource(MaterialStockService service) {
        this.service = service;
    }

    @GetMapping("/locations")
    public List<Location> locations() {
        return service.locations();
    }

    @PostMapping("/locations")
    @ResponseStatus(HttpStatus.CREATED)
    public Location createLocation(@RequestBody Location location) {
        return service.saveLocation(null, location);
    }

    @PutMapping("/locations/{id}")
    public Location updateLocation(@PathVariable Long id, @RequestBody Location location) {
        return service.saveLocation(id, location);
    }

    @DeleteMapping("/locations/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteLocation(@PathVariable Long id) {
        service.deleteLocation(id);
    }

    @GetMapping("/balances")
    public List<Balance> balances() {
        return service.balances();
    }

    @GetMapping("/documents")
    public List<Document> documents() {
        return service.documents();
    }

    @PostMapping("/documents")
    @ResponseStatus(HttpStatus.CREATED)
    public Document createDocument(@RequestBody Document document) {
        return service.saveDocument(null, document);
    }

    @PutMapping("/documents/{id}")
    public Document updateDocument(@PathVariable Long id, @RequestBody Document document) {
        return service.saveDocument(id, document);
    }

    @DeleteMapping("/documents/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDocument(@PathVariable Long id) {
        service.deleteDocument(id);
    }

    @PostMapping("/documents/{id}/post")
    public Document post(@PathVariable Long id) {
        return service.transition(id, false);
    }

    @PostMapping("/documents/{id}/reverse")
    public Document reverse(@PathVariable Long id) {
        return service.transition(id, true);
    }

    @PostMapping("/reconcile/materials/{id}")
    public Reconciliation reconcileMaterial(@PathVariable Long id, @RequestBody ReconciliationRequest request) {
        return service.reconcileMaterial(id, request);
    }

    @PostMapping("/reconcile/procurements/{id}")
    public Reconciliation reconcileProcurement(@PathVariable Long id, @RequestBody ReconciliationRequest request) {
        return service.reconcileProcurement(id, request);
    }
}
