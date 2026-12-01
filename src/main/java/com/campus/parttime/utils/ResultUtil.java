package com.campus.parttime.utils;

import com.campus.parttime.vo.ResultVO;

public class ResultUtil {
    public static <T> ResultVO<T> ok() {
        ResultVO<T> vo = new ResultVO<>();
        vo.setCode(200);
        vo.setMsg("成功");
        return vo;
    }

    public static <T> ResultVO<T> ok(T data) {
        ResultVO<T> vo = new ResultVO<>();
        vo.setCode(200);
        vo.setMsg("成功");
        vo.setData(data);
        return vo;
    }
}

