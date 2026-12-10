package br.ufscar.opportunityradar.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "web_opportunity_reports")
public class OpportunityReport {
    @Id
    private String id;
    @Column(name = "owner_id", nullable = false)
    private String ownerId;
    @Column(name = "opportunity_id", nullable = false)
    private String opportunityId;
    @Column(name = "created_at", nullable = false)
    private String createdAt;

    protected OpportunityReport() {}
}
