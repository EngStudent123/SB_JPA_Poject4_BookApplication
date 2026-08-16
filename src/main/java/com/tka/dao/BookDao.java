package com.tka.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.entity.Book;

@Repository
public interface BookDao extends JpaRepository<Book , Integer> {

	
}
