package com.enit.backoffice.project.entities;



import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ServiceMedical")
public class ServiceMedical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "numSM")
    private Integer numSM; 

    @Column(name = "nomSM", length = 100, nullable = false)
    private String nomSM;

    @Column(name = "typeSM", length = 100, nullable = false)
    private String typeSM;

    @Column(name = "descriptionSM", columnDefinition = "TEXT")
    private String descriptionSM;

    @Column(name = "tarifSM", precision = 6, scale = 2)
    private BigDecimal tarifSM;
    
    @OneToMany(mappedBy = "serviceMedical", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ActeMedical> actes = new ArrayList<>();

    public ServiceMedical() {}
    public void ajouterActeMedical(ActeMedical rv) {
        this.actes.add(rv);
        rv.setServiceMedical(this);
    }


    // Getters & setters
    public Integer getNumSM() { return numSM; }
    public void setNumSM(Integer numSM) { this.numSM = numSM; }

    public String getNomSM() { return nomSM; }
    public void setNomSM(String nomSM) { this.nomSM = nomSM; }

    public String getTypeSM() { return typeSM; }
    public void setTypeSM(String typeSM) { this.typeSM = typeSM; }

    public String getDescriptionSM() { return descriptionSM; }
    public void setDescriptionSM(String descriptionSM) { this.descriptionSM = descriptionSM; }

    public BigDecimal getTarifSM() { return tarifSM; }
    public void setTarifSM(BigDecimal tarifSM) { this.tarifSM = tarifSM; }

    @Override
    public String toString() {
        return "ServiceMedical{" + "numSM=" + numSM + ", nomSM='" + nomSM + '\'' + '}';
    }
}
