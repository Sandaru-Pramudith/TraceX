package com.tracex.services;

import com.tracex.models.PostOffice;
import com.tracex.repositories.PostOfficeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PostOfficeServices {

    @Autowired
    private PostOfficeRepo postOfficeRepo;

    public List<PostOffice> getAllPostOffices() {
        return postOfficeRepo.findAll();
    }

    public Optional<PostOffice> getPostOfficeById(Long id) {
        return postOfficeRepo.findById(id);
    }

    public PostOffice savTraceXOffice(PostOffice postOffice) {
        return postOfficeRepo.save(postOffice);
    }

    public PostOffice updatTraceXOffice(PostOffice postOffice) {
        return postOfficeRepo.save(postOffice);
    }

    public void deletTraceXOffice(Long id) {
        postOfficeRepo.deleteById(id);
    }
}
