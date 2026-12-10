package app;

import appointment.gui.AppointmentPanel;
import appointment.repository.FileAppointmentRepository;
import appointment.service.AppointmentService;
import consultation.gui.ConsultationPanel;
import consultation.repository.FileConsultationRepository;
import consultation.service.ConsultationService;
import dashboard.gui.DashboardPanel;
import dashboard.observer.DashboardObserver;
import dashboard.service.DashboardService;
import patient.adapter.PatientLookupAdapter;
import patient.factory.PatientRepositoryCreator;
import patient.gui.PatientPanel;
import patient.service.PatientService;
import admin.adapter.DoctorLookupAdapter;
import admin.repository.FileDoctorRepository;
import admin.service.DoctorService;
import pharmacy.gui.PharmacyPanel;
import pharmacy.repository.FileMedicationRepository;
import pharmacy.service.PharmacyService;
import billing.adapter.BillingGatewayAdapter;
import billing.repository.FileInvoiceRepository;
import billing.repository.FilePaymentRepository;
import billing.service.BillingService;
import billing.service.PaymentService;
import pharmacy.adapter.MedicationLookupAdapter;
import queue.gui.QueuePanel;
import queue.repository.FileQueueRepository;
import queue.service.QueueService;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Repositories
            PatientService patientService = new PatientService(new PatientRepositoryCreator().createRepository());
            AppointmentService appointmentService = new AppointmentService(new FileAppointmentRepository("data/appointments.txt"));
            QueueService queueService = new QueueService(new FileQueueRepository("data/queue.txt"));
            DoctorService doctorService = new DoctorService(new FileDoctorRepository("data/doctors.txt"));

            // Adapters
            PatientLookupAdapter patientLookup = new PatientLookupAdapter(patientService);
            DoctorLookupAdapter doctorLookup = new DoctorLookupAdapter(doctorService);

            // Billing & Pharmacy
            PaymentService paymentService = new PaymentService(new FilePaymentRepository("data/payments.txt"));
            PharmacyService pharmacyService = new PharmacyService(new FileMedicationRepository("data/medications.txt"), null);
            MedicationLookupAdapter medicationLookup = new MedicationLookupAdapter(pharmacyService);
            BillingService billingService = new BillingService(new FileInvoiceRepository("data/invoices.txt"), medicationLookup, paymentService);
            PharmacyService wiredPharmacyService = new PharmacyService(
                    new FileMedicationRepository("data/medications.txt"),
                    new BillingGatewayAdapter(billingService)
            );

            // Consultations
            ConsultationService consultationService = new ConsultationService(
                    new FileConsultationRepository("data/consultations.txt"),
                    patientLookup,
                    doctorLookup
            );

            // Dashboard & Observer wiring
            DashboardService dashboardService = new DashboardService();
            DashboardPanel dashboardPanel = new DashboardPanel(dashboardService);
            DashboardObserver dashboardObserver = new DashboardObserver(dashboardService, dashboardPanel);
            patientService.addObserver(dashboardObserver);
            appointmentService.addObserver(dashboardObserver);
            queueService.addObserver(dashboardObserver);
            consultationService.addObserver(dashboardObserver);
            wiredPharmacyService.addObserver(dashboardObserver);
            billingService.addObserver(dashboardObserver);

            // Main Frame & Screen Registration
            HospitalAppFrame frame = new HospitalAppFrame();
            frame.registerScreen("DASHBOARD", dashboardPanel);
            frame.registerScreen("PATIENTS", new PatientPanel(patientService));
            frame.registerScreen("APPOINTMENTS", new AppointmentPanel(appointmentService));
            frame.registerScreen("QUEUE", new QueuePanel(queueService));
            frame.registerScreen("CONSULTATIONS", new ConsultationPanel(consultationService));
            frame.registerScreen("PHARMACY", new PharmacyPanel(wiredPharmacyService));

            frame.showScreen("DASHBOARD");
            frame.setVisible(true);
        });
    }
}
