package com.example.ems.service;

import com.example.ems.exception.EmployeeNotFoundException;
import com.example.ems.model.Employee;
import com.example.ems.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeServiceImpl service;

    @Test
    void getEmployeeById_found() {
        Employee emp = new Employee(1L, "John", "HR");
        when(repository.findById(1L)).thenReturn(Optional.of(emp));

        Employee result = service.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("John", result.getName());
        assertEquals("HR", result.getDepartment());
    }

    @Test
    void getEmployeeById_notFound() {
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> service.getEmployeeById(2L));
    }

    @Test
    void getEmployeesByDepartment_returnsList() {
        List<Employee> list = Arrays.asList(
                new Employee(1L, "Alice", "IT"),
                new Employee(2L, "Bob", "IT")
        );

        when(repository.findByDepartment("IT")).thenReturn(list);

        List<Employee> result = service.getEmployeesByDepartment("IT");

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Alice", result.get(0).getName());
    }
}
