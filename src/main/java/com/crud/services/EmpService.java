package com.crud.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.crud.entity.Emp;
import com.crud.repository.EmpRepository;

@Service
public class EmpService {

    @Autowired
    private EmpRepository repo;

    public Emp addEmp(Emp e) {
        return repo.save(e);
    }

    public List<Emp> getAll() {
        return repo.findAll();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}