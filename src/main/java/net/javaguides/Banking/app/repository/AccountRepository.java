package net.javaguides.Banking.app.repository;

import net.javaguides.Banking.app.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
}
//AccountRepository is used
// to interact with the database without writing SQL queries manually.
//Account → entity/table name
//Long → datatype of primary key (id)
//
//Since it extends JpaRepository, Spring Boot automatically gives you many
// database operations for free.
//You can directly use:
//save()
//findById()
//findAll()
//deleteById()
//without writing SQL.
//Without JPA Repository, you would need to write:
//JDBC code
//Connection handling
//PreparedStatements
//SQL queries manually
//Spring Data JPA does all this automatically.