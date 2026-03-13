package com.tracex.repositories;

import com.tracex.models.Parcel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ParcelsRepo extends JpaRepository<Parcel, Long> {
    List<Parcel> findByStatus(String status);
    List<Parcel> findBySenderContainingIgnoreCaseOrReceiverContainingIgnoreCase(String sender, String receiver);
}
