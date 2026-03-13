package com.tracex.repositories;

import com.tracex.models.PostOffice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostOfficeRepo extends JpaRepository<PostOffice, Long> {
}
