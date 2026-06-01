package com.jsp.REST_API_ResponseWith_Exception1.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.REST_API_ResponseWith_Exception1.Excption.NoModifactionException;
import com.jsp.REST_API_ResponseWith_Exception1.Excption.OnEntityFoundException;
import com.jsp.REST_API_ResponseWith_Exception1.Excption.ResourseAleadyExistException;
import com.jsp.REST_API_ResponseWith_Exception1.Excption.ResourseAlreadyExistException;
import com.jsp.REST_API_ResponseWith_Exception1.Excption.ResponseNotFoundException;
import com.jsp.REST_API_ResponseWith_Exception1.Repo.UniRepo;
import com.jsp.REST_API_ResponseWith_Exception1.config.University;
@Service
public class UniServiceImp implements UniService{
@Autowired
	private UniRepo repo;
	@Override
	public University save(University university) {
		
		if(repo.existsById(university.getId())) {
			throw new ResourseAleadyExistException("RESOURSE ALREADY EXIST : "+university.getId());
		}
		return repo.save(university);
	}

	@Override
	public University getById(int id) {

		if (repo.existsById(id)) {
			return repo.findById(id).get();
//			throw new ResourseAlreadyExistException("RESPONSE ALREADY EXIST WITH ID"+college.getId());
		} else
			throw new ResourseAlreadyExistException("RESPONSE ID NOT  EXIST WITH ID" + id);

	}

	@Override
	public University deleteById(int id) {
		if (repo.existsById(id)) {
			University un = repo.findById(id).get();
			repo.delete(un);
			return un;
		}
		throw new ResponseNotFoundException("DELETE BY ID ....!");
	}

	@Override
	public University partialUpdate(int id, String loc) {
		if (repo.existsById(id)) {
			University college = repo.findById(id).get();
			college.setLoc(loc);
			return repo.save(college);

		} else {
			throw new NoModifactionException("WE CANNOT MODIFICATION BECAUSE RESOURCE NOT EXSIT WITH : ID" + id);
		}
	}

	@Override
	public University update(University un) {
		if (repo.existsById(un.getId())) {
			University college2 = repo.findById(un.getId()).get();
			college2.setLoc(un.getLoc());
			college2.setName(un.getName());
			return repo.save(college2);
		} else
			throw new ResourseAlreadyExistException("College not found with id :" + un.getId());
	}

	@Override
	public List<University> getAll() {
		if (repo.count() == 0)
			throw new OnEntityFoundException("DATA NOT FOUND ...!");
		return repo.findAll();
	}

}
