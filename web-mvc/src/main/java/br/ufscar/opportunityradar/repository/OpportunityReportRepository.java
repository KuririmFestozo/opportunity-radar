package br.ufscar.opportunityradar.repository;

import br.ufscar.opportunityradar.domain.OpportunityReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OpportunityReportRepository extends JpaRepository<OpportunityReport, String> {
    long countByOpportunityId(String opportunityId);
    boolean existsByOwnerIdAndOpportunityId(String ownerId, String opportunityId);

    @Modifying
    @Query(value = """
        INSERT INTO web_opportunity_reports(id, owner_id, opportunity_id, created_at)
        VALUES (:id, :owner, :opportunity, :created)
        ON CONFLICT (owner_id, opportunity_id) DO NOTHING
        """, nativeQuery = true)
    int insertOnce(@Param("id") String id, @Param("owner") String owner,
                   @Param("opportunity") String opportunity, @Param("created") String created);
}
