package com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.controller;

import com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.exception.EmployeeNotFoundException;
import com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.model.Employee;
import com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void getAllEmployees_ReturnsList() throws Exception {
        when(employeeService.getAllEmployees()).thenReturn(List.of(
                new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0)
        ));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].fullName").value("Nguyen Van A"));
    }

    @Test
    void getEmployeeById_Found() throws Exception {
        when(employeeService.getEmployeeById(1L)).thenReturn(
                new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0)
        );

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getEmployeeById_NotFound() throws Exception {
        when(employeeService.getEmployeeById(99L)).thenThrow(new EmployeeNotFoundException(99L));

        mockMvc.perform(get("/api/employees/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void addEmployee_Created() throws Exception {
        Employee request = new Employee(null, "Nguyen Van A", "Engineering", 15000000.0);
        Employee created = new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0);
        when(employeeService.addEmployee(request)).thenReturn(created);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }
}

