package br.ufscar.opportunityradar.controller;

import br.ufscar.opportunityradar.service.AccountService;
import br.ufscar.opportunityradar.service.OpportunityReportService;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class OpportunityReportController {
    private final AccountService accounts;
    private final OpportunityReportService reports;

    public OpportunityReportController(AccountService accounts, OpportunityReportService reports) {
        this.accounts = accounts;
        this.reports = reports;
    }

    @PostMapping("/reports/{id}")
    public String report(@PathVariable String id, Principal principal, RedirectAttributes flash) {
        boolean created = reports.report(accounts.ownerId(principal), id);
        flash.addFlashAttribute("messageKey", created ? "report.success" : "report.duplicate");
        return "redirect:/opportunities/" + id;
    }
}
