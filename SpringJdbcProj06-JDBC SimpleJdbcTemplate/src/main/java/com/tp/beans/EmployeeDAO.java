package com.tp.beans;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCallback;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

public class EmployeeDAO {
	NamedParameterJdbcTemplate template;

	public EmployeeDAO(NamedParameterJdbcTemplate template) {
		super();
		this.template = template;
	}
	
	public void save(Employee e) {
		String query="insert into employee values(:id,:name,:salary)";
		
		Map<String,Object> map=new HashMap<>(); 
			map.put("id",e.getId());
			map.put("name",e.getName());
			map.put("salary",e.getSalary());
			
			
		template.execute(query,map,new PreparedStatementCallback(){
			
			public Object doInPreparedStatement(PreparedStatement ps)
			throws SQLException,DataAccessException{
				return ps.executeUpdate();
			}
		});
		
	}
}
