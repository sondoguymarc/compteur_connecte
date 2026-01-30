/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.compteur.connecte.entite;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

/**
 *
 * @author guyma
 */
@Data
@Entity
@Table(name = "compteur")
public class Compteur {
    private Long id;
    private String numeroCompteur;
    private TypeCompteur typeCompteur;
    private BigDecimal soldeEnergie;
    private UniteEnergie uniteEnergie;
    private StatutCompteur statutCompteur;
    private Date dateActivation;
    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateurId;
    @OneToMany(fetch = FetchType.LAZY)
    private List<Rechargement> rechargements;

}
