package com.tracex.services;

import com.tracex.models.Parcel;
import com.tracex.models.ParcelHistory;
import com.tracex.models.ParcelStatusForm;
import com.tracex.models.PostOffice;
import com.tracex.repositories.ParcelHistoryRepo;
import com.tracex.repositories.ParcelsRepo;
import com.tracex.repositories.PostOfficeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ParcelsServices {

    @Autowired
    private ParcelsRepo parcelsRepo;

    @Autowired
    private ParcelHistoryRepo parcelHistoryRepo;

    @Autowired
    private PostOfficeRepo postOfficeRepo;

    public List<Parcel> getAllParcels() {
        return parcelsRepo.findAll();
    }

    public Optional<Parcel> getParcelById(Long id) {
        return parcelsRepo.findById(id);
    }

    public Parcel saveParcel(Parcel parcel) {
        Parcel saved = parcelsRepo.save(parcel);
        // Log initial history entry
        ParcelHistory history = new ParcelHistory(saved, saved.getStatus(),
                saved.getPostOffice() != null ? saved.getPostOffice().getName() : "Origin",
                "Parcel registered");
        parcelHistoryRepo.save(history);
        return saved;
    }

    public Parcel updateParcel(Parcel parcel) {
        return parcelsRepo.save(parcel);
    }

    public void deleteParcel(Long id) {
        parcelsRepo.deleteById(id);
    }

    public Parcel updateStatus(Long id, ParcelStatusForm form) {
        Parcel parcel = parcelsRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));
        parcel.setStatus(form.getStatus());
        Parcel updated = parcelsRepo.save(parcel);
        ParcelHistory history = new ParcelHistory(updated, form.getStatus(), form.getLocation(), form.getNotes());
        parcelHistoryRepo.save(history);
        return updated;
    }

    public List<Parcel> searchParcels(String query) {
        return parcelsRepo.findBySenderContainingIgnoreCaseOrReceiverContainingIgnoreCase(query, query);
    }

    public List<String> getAllStatuses() {
        return List.of("REGISTERED", "DISPATCHED", "IN_TRANSIT", "OUT_FOR_DELIVERY", "DELIVERED", "RETURNED");
    }
}
