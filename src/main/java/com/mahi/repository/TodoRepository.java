package com.mahi.repository;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.mahi.domain.Todo;
@Repository
public interface TodoRepository extends PagingAndSortingRepository<Todo,Long>{

}