/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.compteur.connecte.entite;

import java.util.Date;
import java.util.List;

import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

/**
 *
 * @author guyma
 */
public class Utilisateur {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private Long number;
    private Date dateCreation;
    private Date dateModification;
    private boolean statut;
    @OneToMany(fetch = FetchType.LAZY)
    private List<Compteur> compteurs;
}
