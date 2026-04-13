package com.agent.modules.function.impl;
import com.agent.modules.function.annotation.Function;
import org.springframework.stereotype.Service;
@Service
public class CalcFunction {
    @Function(name = "calc", desc = "计算")
    public String calc(String exp) {
        try {
            return String.valueOf(new javax.script.ScriptEngineManager().getEngineByName("js").eval(exp));
        } catch (Exception e) {
            return "error";
        }
    }
}
