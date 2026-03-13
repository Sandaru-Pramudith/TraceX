package com.tracex;

import com.tracex.models.Parcel;
import com.tracex.models.ParcelHistory;
import com.tracex.models.ParcelStatusForm;
import com.tracex.models.PostOffice;
import com.tracex.repositories.ParcelHistoryRepo;
import com.tracex.repositories.ParcelsRepo;
import com.tracex.repositories.PostOfficeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private PostOfficeRepo postOfficeRepo;
    @Autowired private ParcelsRepo parcelsRepo;
    @Autowired private ParcelHistoryRepo parcelHistoryRepo;

    @Override
    public void run(String... args) {
        // Post Offices
        PostOffice office1 = new PostOffice();
        office1.setName("Colombo Main Office");
        office1.setAddress("No. 1, D.R. Wijewardena Mawatha, Colombo 10");
        office1.setContactDetails("+94 11 232 3456");
        postOfficeRepo.save(office1);

        PostOffice office2 = new PostOffice();
        office2.setName("Kandy Central Office");
        office2.setAddress("No. 5, Dalada Veediya, Kandy");
        office2.setContactDetails("+94 81 222 1234");
        postOfficeRepo.save(office2);

        PostOffice office3 = new PostOffice();
        office3.setName("Galle Branch Office");
        office3.setAddress("No. 12, Church Street, Galle Fort");
        office3.setContactDetails("+94 91 222 5678");
        postOfficeRepo.save(office3);

        // Parcel 1 - Delivered
        Parcel p1 = new Parcel();
        p1.setSender("Nimal Perera");
        p1.setReceiver("Kamal Silva");
        p1.setSenderAddress("123 Galle Road, Colombo");
        p1.setReceiverAddress("45 Kandy Road, Kandy");
        p1.setWeight(2.5);
        p1.setStatus("DELIVERED");
        p1.setPostOffice(office1);
        parcelsRepo.save(p1);
        parcelHistoryRepo.save(new ParcelHistory(p1, "REGISTERED", "Colombo Main Office", "Parcel registered"));
        parcelHistoryRepo.save(new ParcelHistory(p1, "DISPATCHED", "Colombo Sorting Center", "Dispatched from Colombo"));
        parcelHistoryRepo.save(new ParcelHistory(p1, "IN_TRANSIT", "Kadawatha Junction", "On the way to Kandy"));
        parcelHistoryRepo.save(new ParcelHistory(p1, "DELIVERED", "Kandy", "Successfully delivered"));

        // Parcel 2 - In Transit
        Parcel p2 = new Parcel();
        p2.setSender("Sunil Fernando");
        p2.setReceiver("Dilani Jayawardena");
        p2.setSenderAddress("78 Main Street, Galle");
        p2.setReceiverAddress("22 High Level Road, Colombo");
        p2.setWeight(0.8);
        p2.setStatus("IN_TRANSIT");
        p2.setPostOffice(office3);
        parcelsRepo.save(p2);
        parcelHistoryRepo.save(new ParcelHistory(p2, "REGISTERED", "Galle Branch Office", "Parcel registered"));
        parcelHistoryRepo.save(new ParcelHistory(p2, "DISPATCHED", "Galle", "Dispatched from Galle"));
        parcelHistoryRepo.save(new ParcelHistory(p2, "IN_TRANSIT", "Hikkaduwa", "In transit to Colombo"));

        // Parcel 3 - Registered
        Parcel p3 = new Parcel();
        p3.setSender("Amara Wickramasinghe");
        p3.setReceiver("Priya Bandara");
        p3.setSenderAddress("55 Temple Road, Kandy");
        p3.setReceiverAddress("19 Beach Road, Negombo");
        p3.setWeight(5.0);
        p3.setStatus("REGISTERED");
        p3.setPostOffice(office2);
        parcelsRepo.save(p3);
        parcelHistoryRepo.save(new ParcelHistory(p3, "REGISTERED", "Kandy Central Office", "Parcel registered"));

        // Parcel 4 - Dispatched
        Parcel p4 = new Parcel();
        p4.setSender("Roshan Mendis");
        p4.setReceiver("Tharanga Kumara");
        p4.setSenderAddress("10 Station Road, Colombo 3");
        p4.setReceiverAddress("67 Tangalle Road, Matara");
        p4.setWeight(1.2);
        p4.setStatus("DISPATCHED");
        p4.setPostOffice(office1);
        parcelsRepo.save(p4);
        parcelHistoryRepo.save(new ParcelHistory(p4, "REGISTERED", "Colombo Main Office", "Parcel registered"));
        parcelHistoryRepo.save(new ParcelHistory(p4, "DISPATCHED", "Colombo", "Dispatched to Matara"));

        System.out.println("✅ Sample data loaded successfully!");
    }
}
