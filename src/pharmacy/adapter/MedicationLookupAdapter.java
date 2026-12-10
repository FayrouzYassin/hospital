package pharmacy.adapter;

import common.contract.MedicationLookup;
import pharmacy.model.Medication;
import pharmacy.service.PharmacyService;

public class MedicationLookupAdapter implements MedicationLookup {
    private final PharmacyService pharmacyService;

    public MedicationLookupAdapter(PharmacyService pharmacyService) {
        this.pharmacyService = pharmacyService;
    }

    @Override
    public double getMedicationPrice(int id) {
        Medication med = pharmacyService.findMedicationById(id);
        return med != null ? 0.0 : 0.0; // TODO (Member 2): Return med.getUnitPrice()
    }
}
