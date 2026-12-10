package common.contract;

public interface BillingGateway {
    void addMedicationCharge(int patientId, int consultationId, String description, int quantity, double unitPrice);
}
