package com.nicolas_abroad.HomeServer.buttonPress;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ButtonPressDAO extends JpaRepository<ButtonPress, Integer> {

   @Query("SELECT DISTINCT b.type FROM ButtonPress b")
   List<String> findDistinctType();

   long countByType(String type);

}
