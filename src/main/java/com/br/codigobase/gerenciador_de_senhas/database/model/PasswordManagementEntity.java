package com.br.codigobase.gerenciador_de_senhas.database.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "management")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PasswordManagementEntity {

    //    Criação do Id
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;
    //  Referenciamento a Tabela Management
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UsersEntity user;
    //  Criação das colunas (nullable para n ficarem vazias)
    @Column(nullable = false)
    private String service;
    @Column(nullable = false)
    private String username;
    @Column(name = "password_service", nullable = false)
    private String PasswordService;
}
