package br.ufscar.opportunityradar.service;

import br.ufscar.opportunityradar.repository.OpportunityReportRepository;
import java.time.Instant;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OpportunityReportService {
    public static final int HIDE_THRESHOLD = 2;
    private final OpportunityReportRepository reports;
    private final CatalogService catalog;

    public OpportunityReportService(OpportunityReportRepository reports, CatalogService catalog) {
        this.reports = reports;
        this.catalog = catalog;
    }

    @Transactional
    public boolean report(String ownerId, String opportunityId) {
        catalog.require(opportunityId);
        return reports.insertOnce(UUID.randomUUID().toString(), ownerId, opportunityId,
            Instant.now().toString()) == 1;
    }

    public long count(String opportunityId) {
        return reports.countByOpportunityId(opportunityId);
    }

    public boolean alreadyReported(String ownerId, String opportunityId) {
        return reports.existsByOwnerIdAndOpportunityId(ownerId, opportunityId);
    }
}
