package com.edw.service;

import com.edw.model.Loan;
import com.edw.queries.LoanUnitData;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import org.kie.kogito.rules.RuleUnit;
import org.kie.kogito.rules.RuleUnitInstance;

@ApplicationScoped
public class LoanApprovalService implements LoanApprovalServiceInterface{
    public Loan approveLoan(Loan loan) {

        System.out.println("Prestito approvato: ");
        return loan;
    }
}