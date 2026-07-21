package com.example.calculator;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

    private final CalculatorService calculatorService;
    private final HistoryRepository historyRepository;

    public CalculatorController(CalculatorService calculatorService, HistoryRepository historyRepository) {
        this.calculatorService = calculatorService;
        this.historyRepository = historyRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Welcome to your calculator");
        model.addAttribute("history", historyRepository.findAll());
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam double num1,
                            @RequestParam String operator,
                            @RequestParam double num2,
                            Model model) {
        try {
            double result = calculatorService.calculate(num1, operator, num2);

            HistoryEntry entry = new HistoryEntry();
            entry.setNum1(num1);
            entry.setOperator(operator);
            entry.setNum2(num2);
            entry.setResult(result);
            historyRepository.save(entry);

            model.addAttribute("result", result);
            model.addAttribute("num1", num1);
            model.addAttribute("operator", operator);
            model.addAttribute("num2", num2);
            model.addAttribute("history", historyRepository.findAll());
            return "index";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("history", historyRepository.findAll());
            return "index";
        }
    }
}
