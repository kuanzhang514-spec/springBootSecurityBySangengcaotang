package com.example.springbootsecuritytest.utils;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class WebUtils {

    /**
     * 向 HttpServletResponse 中写入 JSON 格式的响应内容
     *
     * @param response 响应对象
     * @param content  要写入的内容（如 JSON 字符串）
     * @throws IOException IO 异常
     */
    public static void renderString(HttpServletResponse response, String content) throws IOException {
        response.setStatus(200);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(content);
        response.flushBuffer();
    }
}