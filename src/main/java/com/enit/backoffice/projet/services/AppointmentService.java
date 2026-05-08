package com.enit.backoffice.projet.services;

import java.time.LocalDateTime;
import java.util.List;

import com.enit.backoffice.project.entities.Rendezvous;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class AppointmentService {

    @PersistenceContext
    private EntityManager em;

    public void ajouterAppointment(Rendezvous appointment) {
        em.persist(appointment);
    }

    public Rendezvous trouverAppointment(Long id) {
        return em.find(Rendezvous.class, id);
    }

    public void mettreAJourAppointment(Rendezvous appointment) {
        em.merge(appointment);
    }

    public void supprimerAppointment(Long id) {
        Rendezvous appointment = em.find(Rendezvous.class, id);
        if (appointment != null) {
            em.remove(appointment);
        }
    }

    public List<Rendezvous> listerAppointments() {
        return em.createQuery("SELECT a FROM Rendezvous a", Rendezvous.class).getResultList();
    }

    public List<Rendezvous> trouverParPatient(Long patientId) {
        return em.createQuery("SELECT a FROM Rendezvous a WHERE a.patient.id = :patientId", Rendezvous.class)
                .setParameter("patientId", patientId)
                .getResultList();
    }

    public List<Rendezvous> trouverParDoctor(Long doctorId) {
        return em.createQuery("SELECT a FROM Rendezvous a WHERE a.doctor.id = :doctorId", Rendezvous.class)
                .setParameter("doctorId", doctorId)
                .getResultList();
    }

    public List<Rendezvous> trouverParDate(LocalDateTime date) {
        return em.createQuery("SELECT a FROM Rendezvous a WHERE a.appointmentDate = :date", Rendezvous.class)
                .setParameter("date", date)
                .getResultList();
    }

    public List<Rendezvous> trouverParStatut(String statut) {
        return em.createQuery("SELECT a FROM Rendezvous a WHERE a.status = :status", Rendezvous.class)
                .setParameter("status", statut)
                .getResultList();
    }
}
