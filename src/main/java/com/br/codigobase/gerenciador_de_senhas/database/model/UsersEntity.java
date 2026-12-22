package com.br.codigobase.gerenciador_de_senhas.database.model;

import java.util.List;
import java.util.ArrayList;
import jakarta.persistence.*;
import lombok.*;
//Importações
@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
//Codigo
public class UsersEntity {

    //    Criação do Id
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;
    //  Criação das colunas (nullable para n ficarem vazias)
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;
    //  Referenciamento a Tabela Management
    @OneToMany(mappedBy = "user")
    private List<PasswordManagementEntity> passwords = new ArrayList<>();
}
