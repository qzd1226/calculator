package org.example.calculator.dto;

public class CalcResponse {
    private boolean success;
    private String message;
    private Double result;

    public CalcResponse() {}

    public CalcResponse(boolean success, String message, Double result) {
        this.success = success;
        this.message = message;
        this.result = result;
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Double getResult() { return result; }
    public void setResult(Double result) { this.result = result; }
}
