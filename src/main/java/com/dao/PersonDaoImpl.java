package com.dao;

import java.util.List;

import com.vo.Person;

public interface PersonDaoImpl {
	List<Person>		selectAll();
	List<Person>		selectAllLimit(int offset, int recordsPerPage);
	Person				selectById(int id);
	int					selectCount();
	
	int insert(Person person);
	void update(Person person);
	int delete(int id);
}