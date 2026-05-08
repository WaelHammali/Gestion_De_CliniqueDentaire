package com.enit.backoffice.projet.services;

import java.util.List;

import com.enit.backoffice.project.entities.Patient;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class UserService {

    @PersistenceContext
    private EntityManager em;

    public void ajouterUser(Patient user) {
        em.persist(user);
    }

    public Patient trouverUser(Long id) {
        return em.find(Patient.class, id);
    }

    public void mettreAJourUser(Patient user) {
        em.merge(user);
    }

    public void supprimerUser(Long id) {
        Patient user = em.find(Patient.class, id);
        if (user != null) {
            em.remove(user);
        }
    }

    public List<Patient> listerUsers() {
        return em.createQuery("SELECT u FROM Patient u", Patient.class).getResultList();
    }

    public Patient trouverParUsername(String username) {
        List<Patient> users = em.createQuery("SELECT u FROM Patient u WHERE u.nomP = :username", Patient.class)
                .setParameter("username", username)
                .getResultList();
        return users.isEmpty() ? null : users.get(0);
    }

    public Patient trouverParEmail(String email) {
        List<Patient> users = em.createQuery("SELECT u FROM Patient u WHERE u.emailP = :email", Patient.class)
                .setParameter("email", email)
                .getResultList();
        return users.isEmpty() ? null : users.get(0);
    }

    public List<Patient> trouverParRole(String role) {
        return em.createQuery("SELECT u FROM Patient u WHERE u.recouvrementP = :role", Patient.class)
                .setParameter("role", role)
                .getResultList();
    }
}
