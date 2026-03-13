package com.tracex.services;

import com.tracex.models.ParcelHistory;
import com.tracex.repositories.ParcelHistoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ParcelHistoryServices {

    @Autowired
    private ParcelHistoryRepo parcelHistoryRepo;

    public List<ParcelHistory> getHistoryByParcelId(Long parcelId) {
        return parcelHistoryRepo.findByParcelIdOrderByTimestampDesc(parcelId);
    }

    public List<ParcelHistory> getAllHistory() {
        return parcelHistoryRepo.findAll();
    }
}
