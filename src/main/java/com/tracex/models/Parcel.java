package com.tracex.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "parcels")
public class Parcel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Sender name is required")
    private String sender;

    @NotBlank(message = "Receiver name is required")
    private String receiver;

    @NotBlank(message = "Sender address is required")
    private String senderAddress;

    @NotBlank(message = "Receiver address is required")
    private String receiverAddress;

    @NotNull(message = "Weight is required")
    private Double weight;

    private String status = "REGISTERED";

    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "post_office_id")
    private PostOffice postOffice;

    @OneToMany(mappedBy = "parcel", cascade = CascadeType.ALL)
    private List<ParcelHistory> history;

    public Parcel() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    public String getSenderAddress() { return senderAddress; }
    public void setSenderAddress(String senderAddress) { this.senderAddress = senderAddress; }
    public String getReceiverAddress() { return receiverAddress; }
    public void setReceiverAddress(String receiverAddress) { this.receiverAddress = receiverAddress; }
    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public PostOffice getPostOffice() { return postOffice; }
    public void setPostOffice(PostOffice postOffice) { this.postOffice = postOffice; }
    public List<ParcelHistory> getHistory() { return history; }
    public void setHistory(List<ParcelHistory> history) { this.history = history; }
}
