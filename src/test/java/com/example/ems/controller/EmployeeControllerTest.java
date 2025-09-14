package com.example.ems.controller;

import com.example.ems.exception.EmployeeNotFoundException;
import com.example.ems.exception.GlobalExceptionHandler;
import com.example.ems.model.Employee;
import com.example.ems.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(controllers = EmployeeController.class)
@Import(GlobalExceptionHandler.class) // ensure exception handler is available in test slice
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService service;

    @Test
    void getEmployeeById_returnsJson() throws Exception {
        Employee emp = new Employee(1L, "John", "HR");
        when(service.getEmployeeById(1L)).thenReturn(emp);

        mockMvc.perform(get("/employees/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("John"))
                .andExpect(jsonPath("$.department").value("HR"));
    }

    @Test
    void getEmployeeById_notFound_returns404() throws Exception {
        when(service.getEmployeeById(99L)).thenThrow(new EmployeeNotFoundException("Employee not found with id: 99"));

        mockMvc.perform(get("/employees/99")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Employee not found with id: 99"));
    }

    @Test
    void getEmployeesByDepartment_returnsListJson() throws Exception {
        List<Employee> list = Arrays.asList(
                new Employee(1L, "Alice", "IT"),
                new Employee(2L, "Bob", "IT")
        );

        when(service.getEmployeesByDepartment("IT")).thenReturn(list);

        mockMvc.perform(get("/employees/department/IT")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Alice"))
                .andExpect(jsonPath("$[1].name").value("Bob"));
    }
}
