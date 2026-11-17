package com.cm.welfarecmcity.logic.loan.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanHisRes {
  private Long id_his;
  private int loanBalance_his;
  private int installment_his;
  private int loan_time;
}
