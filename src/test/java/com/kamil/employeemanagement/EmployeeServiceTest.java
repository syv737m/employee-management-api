package com.kamil.employeemanagement;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;
    @Test
    void deleteEmployee_whenEmployeeDoesNotExist_returnsFalse() {
        // Arrange - przygotowanie: każemy mockowi, jak ma się zachować
        when(employeeRepository.existsById(999)).thenReturn(false);

        // Act - wykonanie: wywołujemy metodę, którą testujemy
        boolean result = employeeService.deleteEmployee(999);

        // Assert - sprawdzenie: czy wynik jest taki, jak oczekiwaliśmy
        assertFalse(result);
        verify(employeeRepository, never()).deleteById(anyInt());
    }

    @Test
    void deleteEmployee_whenEmployeeExists_retrunsTrueAndDeletes() {
        when(employeeRepository.existsById(1)).thenReturn(true);

        boolean result = employeeService.deleteEmployee(1);

        assertTrue(result);
        verify(employeeRepository).deleteById(anyInt());
    }

    @Test
    void findById_whenEmployeeExists_returnsEmployee() {
        Employee employee = new Employee();
        when(employeeRepository.findById(1)).thenReturn(Optional.of(employee));


    }

    @Test
    void findById_whenEmployeeExists_returnsEmployee() {
        Employee employee = new Employee("Anna", "Nowak", "Java Developer", 6000);
        when(employeeRepository.findById(1)).thenReturn(Optional.of(employee));

        Employee result = employeeService.findById(1);
        assertEquals("Anna", result.getFirstName());
        assertEquals("Nowak", result.getLastName());
    }

    @Test
    void findById_whenEmployeeDoesNotExist_throwsException() {
        when(employeeRepository.findById(999)).thenReturn(Optional.empty());
        assertThrows(EmployeeNotFoundException.class, () -> employeeService.findById(999));
    }

}
