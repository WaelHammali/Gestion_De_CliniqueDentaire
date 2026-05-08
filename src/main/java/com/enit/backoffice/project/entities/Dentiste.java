package com.enit.backoffice.project.entities;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "Dentiste")
public class Dentiste {

    @Id
    @Column(name = "idD")
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Integer idD;

    @Column(name = "nomD", length = 100, nullable = false)
    private String nomD;

    @Column(name = "prenomD", length = 100, nullable = false)
    private String prenomD;

    @Column(name = "emailD", length = 100, nullable = false, unique = true)
    private String emailD;

    @Column(name = "specialiteD", length = 100)
    private String specialiteD;

    @Column(name = "mdpD", length = 50)
    private String mdpD;

    @Column(name = "photoD", length = 100)
    private String photoD;

    @Column(name = "sexeD", length = 1)
    private String sexeD;

    @Column(name = "telD")
    private Integer telD;
    
    @OneToMany(mappedBy = "dentiste", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Rendezvous> rendezvousList = new ArrayList<>();

    public Dentiste() {}

    public Dentiste(Integer idD, String nomD, String prenomD, String emailD) {
        this.idD = idD;
        this.nomD = nomD;
        this.prenomD = prenomD;
        this.emailD = emailD;
    }
    
    public void ajouterRendezvous(Rendezvous rv) {
        // Ajouter le rendez-vous a la liste
        this.rendezvousList.add(rv);

        // Associer le patient au rendez-vous
        rv.setDentiste(this);
    }


    // Getters & setters
    public Integer getIdD() { return idD; }
    public void setIdD(Integer idD) { this.idD = idD; }

    public String getNomD() { return nomD; }
    public void setNomD(String nomD) { this.nomD = nomD; }

    public String getPrenomD() { return prenomD; }
    public void setPrenomD(String prenomD) { this.prenomD = prenomD; }

    public String getEmailD() { return emailD; }
    public void setEmailD(String emailD) { this.emailD = emailD; }

    public String getSpecialiteD() { return specialiteD; }
    public void setSpecialiteD(String specialiteD) { this.specialiteD = specialiteD; }

    public String getMdpD() { return mdpD; }
    public void setMdpD(String mdpD) { this.mdpD = mdpD; }

    public String getPhotoD() { return photoD; }
    public void setPhotoD(String photoD) { this.photoD = photoD; }

    public String getSexeD() { return sexeD; }
    public void setSexeD(String sexeD) { this.sexeD = sexeD; }

    public Integer getTelD() { return telD; }
    public void setTelD(Integer telD) { this.telD = telD; }

    @Override
    public String toString() {
        return "Dentiste{" + "idD=" + idD + ", nomD='" + nomD + '\'' + '}';
    }
}
