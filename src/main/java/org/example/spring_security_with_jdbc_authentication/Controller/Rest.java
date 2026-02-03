package org.example.spring_security_with_jdbc_authentication.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Rest {

    @GetMapping(value ="/admin")
    public String admin() {
        return "<h3>Admin Page</h3>";
    }

    @GetMapping(value="/user")
    public String user() {
        return "<h3>user Page(:)</h3>";
    }

    @GetMapping(value="/")
    public String welcome() {
        return"<h3>welcome</h3>";
    }


}
