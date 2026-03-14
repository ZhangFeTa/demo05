package com.example.common.exception;

import com.example.common.api.IResultCode;
import lombok.Getter;

@Getter
public class BizException extends RuntimeException {

    private final IResultCode resultCode;

    public BizException(String message) {
        super(message);
        this.resultCode = null;
    }

    public BizException(IResultCode resultCode) {
        super(resultCode.getMsg());
        this.resultCode = resultCode;
    }

    public BizException(IResultCode resultCode, String message) {
        super(message);
        this.resultCode = resultCode;
    }
}
