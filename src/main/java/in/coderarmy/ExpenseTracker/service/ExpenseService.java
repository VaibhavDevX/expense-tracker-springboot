package in.coderarmy.ExpenseTracker.service;

import in.coderarmy.ExpenseTracker.dto.ExpenseRequestDto;
import in.coderarmy.ExpenseTracker.dto.ExpenseResponseDto;
import in.coderarmy.ExpenseTracker.entity.Expense;
import in.coderarmy.ExpenseTracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    private ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository){this.expenseRepository=expenseRepository;}

    public ExpenseResponseDto createExpense(ExpenseRequestDto expenseRequestDto){
        Expense newExpense=mapToEntity(expenseRequestDto);
        Expense createdExpense= expenseRepository.save(newExpense);
        return mapToDto(createdExpense);
    }

    public ExpenseResponseDto fetchExpense(Long id){
        Optional<Expense> getExpense = expenseRepository.findByIdAndDeletedFalse(id);
        if(getExpense.isEmpty()){
            return null;
        }
        Expense existingExpense= getExpense.get();
        return mapToDto(existingExpense);
    }

    public List<ExpenseResponseDto> getAllExpensse(){
        List<Expense> expenses = expenseRepository.findAllByDeletedFalse();
        return expenses.stream()
                .map(this::mapToDto)
                .toList();
    }

    public ExpenseResponseDto updateExpense(ExpenseRequestDto newExpense,Long id){
        Optional <Expense> expenses = expenseRepository.findByIdAndDeletedFalse(id);
        if(expenses.isEmpty()){
            return null;
        }
        Expense currentExpense=expenses.get();

        currentExpense.setTitle(newExpense.getTitle());
        currentExpense.setAmount(newExpense.getAmount());
        currentExpense.setCategory(newExpense.getCategory());
        currentExpense.setDescription(newExpense.getDescription());
        currentExpense.setPaymentMethod(newExpense.getPaymentMethod());

        Expense finalUpdatedExpense=expenseRepository.save(currentExpense);
        return mapToDto(finalUpdatedExpense);
    }

    public Boolean deleteExpense(Long id){
        Boolean recordPresent = expenseRepository.existsById(id);
        if(!recordPresent) return false;
        expenseRepository.deleteById(id);
        return true;
    }

    public Boolean deleteRecordSoftly(Long id){
        Optional<Expense> requiredExpense = expenseRepository.findByIdAndDeletedFalse(id);
        if(requiredExpense.isEmpty()){
            return false;
        }
        Expense expenseToSave=requiredExpense.get();
        expenseToSave.setDeleted(true);
        expenseRepository.save(expenseToSave);
        return true;
    }

    private Expense mapToEntity(ExpenseRequestDto requestDto){
        Expense expense=new Expense();

        expense.setTitle(requestDto.getTitle());
        expense.setAmount(requestDto.getAmount());
        expense.setCategory(requestDto.getCategory());
        expense.setExpenseDate(LocalDate.now());
        expense.setPaymentMethod(requestDto.getPaymentMethod());
        expense.setDescription(requestDto.getDescription());
        expense.setDeleted(false);

        return expense;
    }

    private ExpenseResponseDto mapToDto(Expense expense){
        ExpenseResponseDto responseDto=new ExpenseResponseDto();

        responseDto.setId(expense.getId());
        responseDto.setTitle(expense.getTitle());
        responseDto.setAmount(expense.getAmount());
        responseDto.setCategory(expense.getCategory());
        responseDto.setPaymentMethod(expense.getPaymentMethod());
        responseDto.setExpenseDate(expense.getExpenseDate());
        responseDto.setDescription(expense.getDescription());

        return responseDto;
    }
}
