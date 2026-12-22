package com.br.codigobase.gerenciador_de_senhas.database.repository;

import com.br.codigobase.gerenciador_de_senhas.database.model.PasswordManagementEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPasswordManagementRepository extends JpaRepository<PasswordManagementEntity, Integer> {
}
