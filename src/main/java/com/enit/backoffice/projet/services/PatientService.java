package com.enit.backoffice.projet.services;

import java.util.List;

import com.enit.backoffice.project.entities.Patient;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class PatientService {

    @PersistenceContext
    private EntityManager em;

    public void ajouterPatient(Patient patient) {
        em.persist(patient);
    }

    public Patient trouverPatient(Long id) {
        return em.find(Patient.class, id);
    }

    public void mettreAJourPatient(Patient patient) {
        em.merge(patient);
    }
    public void supprimerPatient(Long id) {
        Patient patient = em.find(Patient.class, id);
        if (patient != null) {
            em.remove(patient);
        }
    }

    public List<Patient> listerPatients() {
        return em.createQuery("SELECT p FROM Patient p", Patient.class).getResultList();
    }
}
