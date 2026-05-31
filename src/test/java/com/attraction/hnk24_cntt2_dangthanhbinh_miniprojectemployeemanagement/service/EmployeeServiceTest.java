package com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.service;

import com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.exception.EmployeeNotFoundException;
import com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.model.Employee;
import com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void getAllEmployees_ReturnList() {
        when(employeeRepository.findAll()).thenReturn(List.of(
                new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0)
        ));

        List<Employee> result = employeeService.getAllEmployees();

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }

    @Test
    void getById_Found() {
        Employee employee = new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals("Nguyen Van A", result.getFullName());
    }

    @Test
    void getById_NotFound_ThrowException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> employeeService.getEmployeeById(99L));
    }

    @Test
    void addEmployee_Success() {
        Employee toSave = new Employee(null, "Nguyen Van A", "Engineering", 15000000.0);
        Employee saved = new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0);
        when(employeeRepository.save(toSave)).thenReturn(saved);

        Employee result = employeeService.addEmployee(toSave);

        assertNotNull(result.getId());
        assertEquals(1L, result.getId());
    }

    @Test
    void deleteEmployee_RemovesCorrectElement() {
        when(employeeRepository.existsById(1L)).thenReturn(true);

        employeeService.deleteEmployee(1L);

        verify(employeeRepository, times(1)).deleteById(1L);
    }
}

