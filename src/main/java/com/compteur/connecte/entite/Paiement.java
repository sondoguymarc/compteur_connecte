/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.compteur.connecte.entite;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

/**
 *
 * @author guyma
 */
@Data
@Entity
@Table(name = "paiement")
public class Paiement {
    private Long id;
    private String referencePaiement;
    private BigDecimal montant;
    private MoyenPaiement moyenPaiement;
    private StatutPaiement statutPaiement;
    private Date datePaiement;

}
