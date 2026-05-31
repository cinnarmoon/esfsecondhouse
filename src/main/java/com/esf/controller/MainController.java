package com.esf.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    /**
     * 系统首页
     */
    @GetMapping("/")
    public String index(HttpSession session) {
        // 默认角色为租客
        if (session.getAttribute("role") == null) {
            session.setAttribute("role", "user");
            session.setAttribute("showName", "租客");
        }
        return "index";
    }

    /**
     * 切换角色
     */
    @PostMapping("/switchRole")
    public String switchRole(@RequestParam("role") String role, HttpSession session) {
        session.setAttribute("role", role);
        switch (role) {
            case "admin":
                session.setAttribute("showName", "管理员");
                break;
            case "owner":
                session.setAttribute("showName", "房东");
                break;
            case "user":
                session.setAttribute("showName", "租客");
                break;
        }
        return "redirect:/";
    }
}