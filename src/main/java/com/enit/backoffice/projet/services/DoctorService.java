package com.enit.backoffice.projet.services;

import java.util.List;

import com.enit.backoffice.project.entities.Dentiste;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class DoctorService {

    @PersistenceContext
    private EntityManager em;

    public void ajouterDoctor(Dentiste doctor) {
        em.persist(doctor);
    }

    public Dentiste trouverDoctor(Long id) {
        return em.find(Dentiste.class, id);
    }

    public void mettreAJourDoctor(Dentiste doctor) {
        em.merge(doctor);
    }

    public void supprimerDoctor(Long id) {
        Dentiste doctor = em.find(Dentiste.class, id);
        if (doctor != null) {
            em.remove(doctor);
        }
    }

    public List<Dentiste> listerDoctors() {
        return em.createQuery("SELECT d FROM Dentiste d", Dentiste.class).getResultList();
    }

    public List<Dentiste> trouverParSpecialisation(String specialisation) {
        return em.createQuery("SELECT d FROM Dentiste d WHERE d.specialiteD = :spec", Dentiste.class)
                .setParameter("spec", specialisation)
                .getResultList();
    }
}
