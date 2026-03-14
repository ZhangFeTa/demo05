package com.example.common.exception;

import com.example.common.api.IResultCode;
import lombok.Getter;

@Getter
public class SysException extends RuntimeException {

    private final IResultCode resultCode;

    public SysException(String message) {
        super(message);
        this.resultCode = null;
    }

    public SysException(IResultCode resultCode) {
        super(resultCode.getMsg());
        this.resultCode = resultCode;
    }
}
