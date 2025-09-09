package org.example.calculator.dto;

import java.util.List;

public class CalcRequest {
    private String op; // add, sub, mul, div
    private List<Double> operands;

    public CalcRequest() {}

    public CalcRequest(String op, List<Double> operands) {
        this.op = op;
        this.operands = operands;
    }

    public String getOp() { return op; }
    public void setOp(String op) { this.op = op; }

    public List<Double> getOperands() { return operands; }
    public void setOperands(List<Double> operands) { this.operands = operands; }
}
