package com.example.lab3_20221576.controller;

import com.example.lab3_20221576.entity.Employee;
import com.example.lab3_20221576.repository.DepartmentRepository;
import com.example.lab3_20221576.repository.EmployeeRepository;
import com.example.lab3_20221576.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeRepository employeeRepository;
    @Autowired
    JobRepository jobRepository;
    @Autowired
    DepartmentRepository departmentRepository;

    @GetMapping({"/list", ""})
    public String listarEmpleados(Model model, @RequestParam(name = "search", required = false) String search) {
        List<Employee> lista;
        if (search != null && !search.isEmpty()) {
            lista = employeeRepository.findByOptimizedSearch(search);
        } else {
            lista = employeeRepository.findAll();
        }
        model.addAttribute("lista", lista);
        model.addAttribute("search", search);
        return "employee/lista";
    }

    @GetMapping("/new")
    public String nuevoEmpleadoForm(Model model, @ModelAttribute("employee") Employee employee) {
        cargarListasDropdowns(model);
        return "employee/new";
    }

    @GetMapping("/edit")
    public String editarEmpleadoForm(Model model, @RequestParam("id") int id) {
        Optional<Employee> opt = employeeRepository.findById(id);
        if (opt.isPresent()) {
            model.addAttribute("employee", opt.get());
            cargarListasDropdowns(model);
            return "employee/edit";
        }
        return "redirect:/employee/list";
    }

    @PostMapping("/save")
    public String guardarEmpleado(Employee employee, RedirectAttributes attr) {
        if (employee.getEmployee_id() == null) {
            // Asignación automática de fecha para nuevos empleados
            employee.setHire_date(new Date());
            attr.addFlashAttribute("msg", "Empleado creado exitosamente");
        } else {
            attr.addFlashAttribute("msg", "Empleado actualizado exitosamente");
        }
        employeeRepository.save(employee);
        return "redirect:/employee/list";
    }

    @GetMapping("/delete")
    public String borrarEmpleado(@RequestParam("id") int id, RedirectAttributes attr) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            attr.addFlashAttribute("msg", "Empleado borrado exitosamente");
        }
        return "redirect:/employee/list";
    }

    private void cargarListasDropdowns(Model model) {
        model.addAttribute("listaJobs", jobRepository.findAll());
        model.addAttribute("listaDepas", departmentRepository.findAll());
        // Filtrar jefes que solo sean Presidentes
        List<Employee> presidentes = employeeRepository.findAll().stream()
                .filter(e -> e.getJob() != null && e.getJob().getJob_title().equalsIgnoreCase("President"))
                .collect(Collectors.toList());
        model.addAttribute("listaJefes", presidentes);
    }
}