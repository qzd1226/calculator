package org.example.controller;


import org.example.calculator.dto.CalcRequest;
import org.example.calculator.dto.CalcResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CalculatorController {

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    // 简单的 query 参数方式：/api/add?a=1&b=2 test
    @GetMapping("/add")
    public CalcResponse add(@RequestParam double a, @RequestParam double b) {
        return new CalcResponse(true, "ok", a + b);
    }

    @GetMapping("/sub")
    public CalcResponse sub(@RequestParam double a, @RequestParam double b) {
        return new CalcResponse(true, "ok", a - b);
    }

    @GetMapping("/mul")
    public CalcResponse mul(@RequestParam double a, @RequestParam double b) {
        return new CalcResponse(true, "ok", a * b);
    }

    @GetMapping("/div")
    public CalcResponse div(@RequestParam double a, @RequestParam double b) {
        if (b == 0.0) {
            return new CalcResponse(false, "division by zero", null);
        }
        return new CalcResponse(true, "ok", a / b);
    }

    // 通用 POST 接口：{"op":"add", "operands":[1,2,3]}
    @PostMapping(value = "/calc", consumes = MediaType.APPLICATION_JSON_VALUE)
    public CalcResponse calc(@RequestBody CalcRequest request) {
        String op = request.getOp();
        List<Double> operands = request.getOperands();
        if (op == null || operands == null || operands.isEmpty()) {
            return new CalcResponse(false, "op or operands missing", null);
        }

        try {
            double result;
            switch (op.toLowerCase()) {
                case "add":
                    result = operands.stream().mapToDouble(Double::doubleValue).sum();
                    break;
                case "sub":
                    result = operands.get(0);
                    for (int i = 1; i < operands.size(); i++) result -= operands.get(i);
                    break;
                case "mul":
                    result = operands.stream().reduce(1.0, (a, b) -> a * b);
                    break;
                case "div":
                    result = operands.get(0);
                    for (int i = 1; i < operands.size(); i++) {
                        double d = operands.get(i);
                        if (d == 0.0) {
                            return new CalcResponse(false, "division by zero in operands", null);
                        }
                        result /= d;
                    }
                    break;
                default:
                    return new CalcResponse(false, "unsupported operation: " + op, null);
            }
            return new CalcResponse(true, "ok", result);
        } catch (Exception e) {
            return new CalcResponse(false, "error: " + e.getMessage(), null);
        }
    }
}
