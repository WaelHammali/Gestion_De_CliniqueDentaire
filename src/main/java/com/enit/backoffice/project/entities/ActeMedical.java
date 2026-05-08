package com.enit.backoffice.project.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ActeMedical")
public class ActeMedical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAM")
    private Integer idAM; 

    @ManyToOne(optional = false)
    @JoinColumn(name = "idRv", referencedColumnName = "idRv")
    private Rendezvous rendezvous; 

    @ManyToOne(optional = false)
    @JoinColumn(name = "numSM", referencedColumnName = "numSM")
    private ServiceMedical serviceMedical;

    @Column(name = "descriptionAM", columnDefinition = "TEXT")
    private String descriptionAM;

    @Column(name = "tarifAM", precision = 6, scale = 2)
    private BigDecimal tarifAM;

    public ActeMedical() {}

    // Getters & setters
    public Integer getIdAM() { return idAM; }
    public void setIdAM(Integer idAM) { this.idAM = idAM; }

    public Rendezvous getRendezvous() { return rendezvous; }
    public void setRendezvous(Rendezvous rendezvous) { this.rendezvous = rendezvous; }

    public ServiceMedical getServiceMedical() { return serviceMedical; }
    public void setServiceMedical(ServiceMedical serviceMedical) { this.serviceMedical = serviceMedical; }

    public String getDescriptionAM() { return descriptionAM; }
    public void setDescriptionAM(String descriptionAM) { this.descriptionAM = descriptionAM; }

    public BigDecimal getTarifAM() { return tarifAM; }
    public void setTarifAM(BigDecimal tarifAM) { this.tarifAM = tarifAM; }

    @Override
    public String toString() {
        return "ActeMedical{" + "idAM=" + idAM + '}';
    }
}
