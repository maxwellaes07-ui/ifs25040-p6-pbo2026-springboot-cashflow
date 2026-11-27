package org.delcom.ifs25040p6pbo2026springbootcashflow.domain.repository;

import org.delcom.ifs25040p6pbo2026springbootcashflow.domain.entity.AiGeneratedTransaction;

import java.util.List;

public interface IFinanceAiService {
    List<AiGeneratedTransaction> generateTransactions(String prompt);
}
