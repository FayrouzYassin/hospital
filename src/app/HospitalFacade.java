package app;

import billing.service.BillingService;
import consultation.service.ConsultationService;
import prescription.service.PrescriptionService;

public class HospitalFacade {
    private final ConsultationService consultationService;
    private final PrescriptionService prescriptionService;
    private final BillingService billingService;

    public HospitalFacade(ConsultationService consultationService,
                          PrescriptionService prescriptionService,
                          BillingService billingService) {
        this.consultationService = consultationService;
        this.prescriptionService = prescriptionService;
        this.billingService = billingService;
    }

    public void completePatientVisit(int patientId, int consultationId) {
        consultationService.completeConsultation(consultationId);
        billingService.generateInvoice(patientId, consultationId);
    }
}
