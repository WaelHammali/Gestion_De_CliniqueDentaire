package com.enit.backoffice.project.entities;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Rendezvous")
public class Rendezvous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRv")
    private Integer idRv; // AUTO_INCREMENT

    @ManyToOne(optional = false)
    @JoinColumn(name = "idP", referencedColumnName = "idP")
    private Patient patient; 

    @ManyToOne(optional = false)
    @JoinColumn(name = "idD", referencedColumnName = "idD")
    private Dentiste dentiste;

    @Column(name = "dateRv", nullable = false)
    private LocalDate dateRv;

    @Column(name = "heureRv", nullable = false)
    private LocalTime heureRv;

    @Column(name = "statutRv", length = 100, nullable = false)
    private String statutRv;

    @Column(name = "detailsRv", columnDefinition = "TEXT")
    private String detailsRv;
    
    @OneToMany(mappedBy = "rendezvous", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ActeMedical> actes = new ArrayList<>();


    public Rendezvous() {}
    public void ajouterActeMedical(ActeMedical rv) {
        this.actes.add(rv);

        rv.setRendezvous(this);
    }


    // Getters & setters
    public Integer getIdRv() { return idRv; }
    public void setIdRv(Integer idRv) { this.idRv = idRv; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public Dentiste getDentiste() { return dentiste; }
    public void setDentiste(Dentiste dentiste) { this.dentiste = dentiste; }

    public LocalDate getDateRv() { return dateRv; }
    public void setDateRv(LocalDate dateRv) { this.dateRv = dateRv; }

    public LocalTime getHeureRv() { return heureRv; }
    public void setHeureRv(LocalTime heureRv) { this.heureRv = heureRv; }

    public String getStatutRv() { return statutRv; }
    public void setStatutRv(String statutRv) { this.statutRv = statutRv; }

    public String getDetailsRv() { return detailsRv; }
    public void setDetailsRv(String detailsRv) { this.detailsRv = detailsRv; }

    @Override
    public String toString() {
        return "Rendezvous{" + "idRv=" + idRv + ", dateRv=" + dateRv + ", heureRv=" + heureRv + '}';
    }
}
