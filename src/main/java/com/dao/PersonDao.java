package com.dao;

import java.util.HashMap;
import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.log4j.Logger;

import com.vo.Person;

public class PersonDao implements PersonDaoImpl {
	SqlSessionFactory sqlSessionFactory = null;
	final static Logger log = Logger.getLogger(PersonDao.class);
	
//	int noOfRecords;

	public PersonDao(SqlSessionFactory sqlSessionFactory) {
		this.sqlSessionFactory = sqlSessionFactory;
	}

	@Override
	public List<Person> selectAll()
	{
		List<Person> list = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();
		
		params.put("column", "id");
		params.put("sort", "ASC");
		
		try {
			list = session.selectList("Person.selectAll", params);
		} finally {
			session.close();
		}
		
		//System.out.println("debug> selectAll() : " + list);
		
		return list;
	}
	
	@Override
	public List<Person> selectAllLimit(int offset, int recordsPerPage)
	{
		List<Person> list = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();
		
		params.put("column", "id");
		params.put("sort", "ASC");
		params.put("offset", offset);
		params.put("recordsPerPage", recordsPerPage);		
		
		try {
			list = session.selectList("Person.selectAll", params);
		} finally {
			session.close();
		}
		
		//System.out.println("debug> selectAll() : " + list);
		
		return list;
	}
	
	@Override
	public Person selectById(int id) {
		Person person = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			person = session.selectOne("Person.selectById", id);
		} finally {
			session.close();
		}
		
		return person;		
	}
	

	@Override
	public int selectCount() {
		SqlSession session = sqlSessionFactory.openSession();
		int			n;
		
		try {
			n = session.selectOne("Person.selectCount");
			
//			setNoOfRecords(n);
		} finally {
			session.close();
		}
		
		//System.out.println("debug> PersonDao.java : noOfRecords = " + n);
		
		return n;
	}

	@Override
	public int insert(Person person) {
		int id = -1;
		
		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
            id = session.insert("Person.insert", person);
        } finally {
            session.commit();
            session.close();
        }
        
        //System.out.println("debug> insert(" + person + ") :  " + person.getId());
        
        return id;
	}
	
//	@Override
//	public int insert(Person person) {
//		int id = -1;
//		HashMap<String, Object> params = new HashMap<String, Object>();
//		
//		params.put("person", person);
//		
//		SqlSession session = sqlSessionFactory.openSession();
//		 
//        try {
//            id = session.insert("Person.insert", params);
//        } finally {
//            session.commit();
//            session.close();
//        }
//        
//        System.out.println("debug> insert(" + person + ") :  " + person.getId());
//        
//        return id;
//	}	

	@Override
	public void update(Person person) {
		int id;
		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
        	id = session.update("Person.update", person);
        } finally {
            session.commit();
            session.close();
        }
        
        //System.out.println("debug> PersoDao.java : update(" + person.getName() + ") --> updated...");
	}
	
	@Override
	public int delete(int id) {
		SqlSession session = sqlSessionFactory.openSession();

		try {
			session.delete("Person.delete", id);
		} finally {
			session.commit();
			session.close();
		}

		//System.out.println("debug> delete(id=" + id + ") --> deleted...");

		return 1;
	}

//	public int getNoOfRecords() {
//		return noOfRecords;
//	}
//
//	public void setNoOfRecords(int noOfRecords) {
//		this.noOfRecords = noOfRecords;
//	}
}