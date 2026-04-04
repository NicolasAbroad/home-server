package com.nicolas_abroad.HomeServer.command;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommandHistoryDAO extends JpaRepository<CommandHistory, Integer> {
}
