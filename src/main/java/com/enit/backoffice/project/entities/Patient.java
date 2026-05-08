package com.enit.backoffice.project.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Patient")
public class Patient {

    @Id
    @Column(name = "idP")
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Integer idP;

    @Column(name = "nomP", length = 100, nullable = false)
    private String nomP;

    @Column(name = "prenomP", length = 100, nullable = false)
    private String prenomP;

    @Column(name = "emailP", length = 100, nullable = false, unique = true)
    private String emailP;

    @Column(name = "groupeSanguinP", length = 2)
    private String groupeSanguinP; 

    @Column(name = "photoP", length = 100)
    private String photoP;

    @Column(name = "sexeP", length = 1)
    private String sexeP; // 'M' ou 'F'

    @Column(name = "dateNP")
    private LocalDate dateNP;

    @Column(name = "recouvrementP", length = 100)
    private String recouvrementP;

    @Column(name = "mdpP", length = 50)
    private String mdpP;
    
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Rendezvous> rendezvousList = new ArrayList<>();

    // Constructors
    public Patient() {}

    public Patient(Integer idP, String nomP, String prenomP, String emailP) {
        this.idP = idP;
        this.nomP = nomP;
        this.prenomP = prenomP;
        this.emailP = emailP;
    }
    
    public void ajouterRendezvous(Rendezvous rv) {
        // Ajouter le rendez-vous a la liste
        this.rendezvousList.add(rv);

        // Associer le patient au rendez-vous
        rv.setPatient(this);
    }

    // Getters & setters
    public Integer getIdP() { return idP; }
    public void setIdP(Integer idP) { this.idP = idP; }

    public String getNomP() { return nomP; }
    public void setNomP(String nomP) { this.nomP = nomP; }

    public String getPrenomP() { return prenomP; }
    public void setPrenomP(String prenomP) { this.prenomP = prenomP; }

    public String getEmailP() { return emailP; }
    public void setEmailP(String emailP) { this.emailP = emailP; }

    public String getGroupeSanguinP() { return groupeSanguinP; }
    public void setGroupeSanguinP(String groupeSanguinP) { this.groupeSanguinP = groupeSanguinP; }

    public String getPhotoP() { return photoP; }
    public void setPhotoP(String photoP) { this.photoP = photoP; }

    public String getSexeP() { return sexeP; }
    public void setSexeP(String sexeP) { this.sexeP = sexeP; }

    public LocalDate getDateNP() { return dateNP; }
    public void setDateNP(LocalDate dateNP) { this.dateNP = dateNP; }

    public String getRecouvrementP() { return recouvrementP; }
    public void setRecouvrementP(String recouvrementP) { this.recouvrementP = recouvrementP; }

    public String getMdpP() { return mdpP; }
    public void setMdpP(String mdpP) { this.mdpP = mdpP; }

    @Override
    public String toString() {
        return "Patient{" + "idP=" + idP + ", nomP='" + nomP + '\'' + ", prenomP='" + prenomP + '\'' + '}';
    }
}
