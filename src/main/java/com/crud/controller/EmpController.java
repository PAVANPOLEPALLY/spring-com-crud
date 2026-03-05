package com.crud.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.crud.entity.Emp;
import com.crud.services.EmpService;

@RestController
@RequestMapping("/api/emp")
@CrossOrigin(origins = "http://localhost:5173")
public class EmpController {

    @Autowired
    private EmpService service;

    @PostMapping("/add")
    public Emp add(@RequestBody Emp e) {
        return service.addEmp(e);
    }

    @GetMapping("/all")
    public List<Emp> getAll() {
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted";
    }
}