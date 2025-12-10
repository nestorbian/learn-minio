package org.nestor.learnminio.common;

import lombok.Data;
import org.springframework.core.io.ClassPathResource;
import org.yaml.snakeyaml.Yaml;

import java.io.IOException;

/**
 * @author : Nestor.Bian
 * @version : V 1.0
 * @date : 2025/11/30
 */
@Data
public class Res<T> {

    private int code;

    private String msg;

    private T data;

    public static <T> Res<T> ok(T data) {
        Res<T> res = new Res<>();
        res.setCode(200);
        res.setMsg("success");
        res.setData(data);
        return res;
    }

    public static <T> Res<T> ok(String msg, T data) {
        Res<T> res = new Res<>();
        res.setCode(200);
        res.setMsg(msg);
        res.setData(data);
        return res;
    }

    public static <T> Res<T> error(String msg) {
        Res<T> res = new Res<>();
        res.setCode(500);
        res.setMsg(msg);
        return res;
    }

}
