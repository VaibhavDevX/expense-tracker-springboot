package in.coderarmy.ExpenseTracker.repository;

import in.coderarmy.ExpenseTracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense,Long> {

    List<Expense> findAllByDeletedFalse();
    Optional<Expense> findByIdAndDeletedFalse(Long id);
}
