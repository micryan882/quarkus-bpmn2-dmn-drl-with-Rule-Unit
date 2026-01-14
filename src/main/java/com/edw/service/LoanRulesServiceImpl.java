package com.edw.service;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import com.edw.model.Loan;
import com.edw.queries.LoanUnitData;
import org.kie.kogito.rules.DataSource;
import org.kie.kogito.rules.RuleUnit;
import org.kie.kogito.rules.RuleUnitInstance;

@ApplicationScoped
public class LoanRulesServiceImpl implements LoanRulesService {

    @Inject
    RuleUnit<LoanUnitData> loanUnit;

    @Override
    public Loan applyRules(Loan loan) {
        System.out.println("TEST");
        // 1) creo la “scatola”
        LoanUnitData data = new LoanUnitData(DataSource.createStore());

        // 2) inserisco il fact
        data.getLoan().add(loan);

        // 3) eseguo le regole
RuleUnitInstance<LoanUnitData> instance = loanUnit.createInstance(data);
instance.fire();
// fine, nessuna close()



        // loan è stato modificato dalle regole (modify)
        return loan;
    }
}
