package com.nicolas_abroad.HomeServer.stock;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockDAO extends JpaRepository<Stock, Integer> {

    long countByName(String name);

    Stock findByName(String name);

}
