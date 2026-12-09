
package com.subhom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.subhom.bean.Item;

@SpringBootApplication
public class BootScopeApplication implements CommandLineRunner {

    @Autowired
    private Item i1;

    @Autowired
    private Item i2;

    public static void main(String[] args) {
        SpringApplication.run(BootScopeApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        i1.setIcode("I1");
        i1.setInm("Mobile");
        i1.setIqty(5);
        i1.setIprice(20000.00);

        i2.setIcode("I2");
        i2.setInm("Tab");
        i2.setIqty(7);
        i2.setIprice(15000.00);

        System.out.println(i1);
        System.out.println(i2);

        System.out.println(i1 == i2);
    }
}
