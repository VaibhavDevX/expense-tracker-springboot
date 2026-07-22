package in.coderarmy.ExpenseTracker.controller;

import in.coderarmy.ExpenseTracker.dto.ExpenseRequestDto;
import in.coderarmy.ExpenseTracker.dto.ExpenseResponseDto;
import in.coderarmy.ExpenseTracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expense")
public class ExpenseController {

    private ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService){this.expenseService=expenseService;}

    //create
    @PostMapping("/create")
    public ResponseEntity<ExpenseResponseDto> createExpense(@RequestBody ExpenseRequestDto expenseRequestDto){
        ExpenseResponseDto expenseResp= expenseService.createExpense(expenseRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(expenseResp);
    }

    //Get
    @GetMapping("/get/{id}")
    public ResponseEntity<ExpenseResponseDto> getExpense(@PathVariable Long id){
        ExpenseResponseDto getExpense= expenseService.fetchExpense(id);
        if(getExpense==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(getExpense);
    }

    //GetAll
    @GetMapping("/getAll")
    public ResponseEntity<List<ExpenseResponseDto>> getAllExpense(){
        List<ExpenseResponseDto> listExpenses = expenseService.getAllExpensse();
        if(listExpenses.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(listExpenses);
    }

    //Update
    @PutMapping("/update/{id}")
    public ResponseEntity<ExpenseResponseDto>
    updateExpense(@Valid @RequestBody ExpenseRequestDto newExpense, @PathVariable Long id){
        ExpenseResponseDto updatedResponse = expenseService.updateExpense(newExpense,id);
        if(updatedResponse==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(updatedResponse);
    }

    //Hard-Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteRecord(@PathVariable Long id){
        Boolean isDeleted = expenseService.deleteExpense(id);
        if(!isDeleted){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body("Record deleted successfully");
    }

    //Soft-Delete
    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> softDelete(@PathVariable Long id){
        Boolean isDeleted= expenseService.deleteRecordSoftly(id);
        if(!isDeleted){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body("Record soft deleted successfully");
    }
}
