package com.iesvdm.demo;

import com.iesvdm.demo.dao.ClienteDAO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {
    @Autowired
    private ClienteDAO clienteDAO;


    @Test
    void contextLoads() {
    }

}
