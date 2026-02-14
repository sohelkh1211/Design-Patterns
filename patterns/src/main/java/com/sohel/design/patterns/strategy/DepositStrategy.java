package com.sohel.design.patterns.strategy;

import org.springframework.stereotype.Component;

public interface DepositStrategy {
    void processDepositRequest(Request request);
}

@Component("FD")
class FDCreation implements DepositStrategy {
    @Override
    public void processDepositRequest(Request request) {
        System.out.println("Invoking FD Creation API with LeadID: "+request.getLeadId());
    }
}

@Component("RD")
class RDCreation implements DepositStrategy {
    @Override
    public void processDepositRequest(Request request) {
        System.out.println("Invoking RD Creation API with LeadID: "+request.getLeadId());
    }
}

@Component("AD")
class ADCreation implements DepositStrategy {
    @Override
    public void processDepositRequest(Request request) {
        System.out.println("Invoking AD Creation API with LeadID: "+request.getLeadId());
    }
}

@Component("Annuity")
class AnnuityCreation implements DepositStrategy {
    @Override
    public void processDepositRequest(Request request) {
        System.out.println("Invoking Annuity Creation API with LeadID: "+request.getLeadId());
    }
}

@Component("Modify")
class DepositModification implements DepositStrategy {
    @Override
    public void processDepositRequest(Request request) {
        System.out.println("Invoking Deposit Amendment API with LeadID: "+request.getLeadId());
    }
}

@Component("Close")
class CloseDeposit implements DepositStrategy {
    @Override
    public void processDepositRequest(Request request) {
        System.out.println("Invoking Close Deposit API with LeadID: "+request.getLeadId());
    }
}
