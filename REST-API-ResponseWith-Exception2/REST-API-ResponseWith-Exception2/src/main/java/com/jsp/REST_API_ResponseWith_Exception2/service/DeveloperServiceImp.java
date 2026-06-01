package com.jsp.REST_API_ResponseWith_Exception2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.REST_API_ResponseWith_Exception2.DeveloperRepo.DeveloperRepo;
import com.jsp.REST_API_ResponseWith_Exception2.Exception.ResourseAleadyExistException;
import com.jsp.REST_API_ResponseWith_Exception2.Exception.ResponseNotFoundException;
import com.jsp.REST_API_ResponseWith_Exception2.config.Developer;

@Service
public class DeveloperServiceImp implements DeveloperService {

    @Autowired
    private DeveloperRepo repo;

	@Override
	public Developer save(Developer developer) {
		 if (repo.existsById(developer.getId())) {
           throw new ResourseAleadyExistException(
                   "RESOURCE ALREADY EXIST : " + developer.getId());
       }

       return repo.save(developer);
	}

	@Override
	public Developer getById(int id) {

      if (repo.existsById(id)) {
          return repo.findById(id).get();
      }

      throw new ResponseNotFoundException(
              "DEVELOPER NOT FOUND WITH ID : " + id);
	}

 
    @Override
    public Developer deleteById(int id) {

        if (repo.existsById(id)) {
            Developer developer = repo.findById(id).get();
            repo.delete(developer);
            return developer;
        }

        throw new ResponseNotFoundException(
                "DEVELOPER NOT FOUND WITH ID : " + id);
    }

    @Override
    public Developer partialUpdate(int id, String loc) {

        if (repo.existsById(id)) {

            Developer developer = repo.findById(id).get();
            developer.setLoc(loc);

            return repo.save(developer);
        }

        throw new ResponseNotFoundException(
                "RESOURCE NOT FOUND WITH ID : " + id);
    }

    @Override
    public Developer update(Developer developer) {

        if (repo.existsById(developer.getId())) {

            Developer dev = repo.findById(developer.getId()).get();

            dev.setName(developer.getName());
            dev.setLoc(developer.getLoc());

            return repo.save(dev);
        }

        throw new ResponseNotFoundException(
                "DEVELOPER NOT FOUND WITH ID : " + developer.getId());
    }

    @Override
    public List<Developer> getAll() {

        if (repo.count() == 0) {
            throw new ResponseNotFoundException("NO DATA FOUND");
        }

        return repo.findAll();
    }
}