/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.compteur.connecte.entite;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

/**
 *
 * @author guyma
 */
@Data
@Entity
@Table(name = "rechargement")
public class Rechargement {
    private Long id;
    private String referenceRechargement;
    private BigDecimal montant;
    private UniteEnergie uniteEnergie;
    private StatutRechargement statutRechargement;
    private Date dateRechargement;
    @ManyToOne
    @JoinColumn(name = "compteur_id")
    private Compteur compteur;
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "paiement_id")
    private Paiement paiement;

}
