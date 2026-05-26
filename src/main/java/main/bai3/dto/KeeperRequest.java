package main.bai3.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class KeeperRequest {
    @NotBlank(message = "Tên nhân viên không được để trống")
    private String fullName;

    @NotBlank(message = "Mã nhân viên không được để trống")
    private String staffCode;
}