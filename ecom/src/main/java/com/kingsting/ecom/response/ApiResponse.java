package com.kingsting.ecom.response;

import com.kingsting.ecom.dto.ImageDto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
public class ApiResponse {
    private String message;
    private Object data;

}
