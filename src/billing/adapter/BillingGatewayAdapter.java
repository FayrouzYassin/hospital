package billing.adapter;

import billing.service.BillingService;
import common.contract.BillingGateway;

public class BillingGatewayAdapter implements BillingGateway {
    private final BillingService billingService;

    public BillingGatewayAdapter(BillingService billingService) {
        this.billingService = billingService;
    }

    @Override
    public void addMedicationCharge(int patientId, int consultationId, String description, int quantity, double unitPrice) {
        billingService.addMedicationCharge(patientId, consultationId, description, quantity, unitPrice);
    }
}
