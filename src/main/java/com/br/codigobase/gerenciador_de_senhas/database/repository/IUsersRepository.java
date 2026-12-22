package com.br.codigobase.gerenciador_de_senhas.database.repository;

import com.br.codigobase.gerenciador_de_senhas.database.model.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUsersRepository extends JpaRepository<UsersEntity, Integer> {
}
