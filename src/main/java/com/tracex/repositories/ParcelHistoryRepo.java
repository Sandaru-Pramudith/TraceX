package com.tracex.repositories;

import com.tracex.models.ParcelHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ParcelHistoryRepo extends JpaRepository<ParcelHistory, Long> {
    List<ParcelHistory> findByParcelIdOrderByTimestampDesc(Long parcelId);
}
