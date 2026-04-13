package com.agent.common;
import lombok.Data;
@Data
public class R<T> {
    private int code;
    private String msg;
    private T data;
    public static <T> R<T> success(T data) {
        R<T> r = new R<>();
        r.setCode(0);
        r.setMsg("success");
        r.setData(data);
        return r;
    }
}
