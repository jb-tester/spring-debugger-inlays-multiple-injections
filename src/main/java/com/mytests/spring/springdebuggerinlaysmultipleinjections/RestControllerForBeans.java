package com.mytests.spring.springdebuggerinlaysmultipleinjections;


import com.mytests.spring.springdebuggerinlaysmultipleinjections.beans.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


// 34 autowired beans, both @Bean and @Component, qualified and not qualified
@RestController
@RequestMapping("/mybeans")
public class RestControllerForBeans {

  // @Bean, multiple same-type beans with different qualifiers:
    @Autowired
    @Qualifier("bean0_0Qualifier0")
    private Bean0_0 bean0_0Qualifier0;

    @Autowired
    @Qualifier("bean0_0Qualifier1")
    private Bean0_0 bean0_0Qualifier1;

    @Autowired
    @Qualifier("bean0_0Qualifier2")
    private Bean0_0 bean0_0Qualifier2;

    @Autowired
    @Qualifier("bean0_0Qualifier3")
    private Bean0_0 bean0_0Qualifier3;

    @Autowired
    @Qualifier("bean0_1Qualifier0")
    private Bean0_1 bean0_1Qualifier0;

    @Autowired
    @Qualifier("bean0_1Qualifier1")
    private Bean0_1 bean0_1Qualifier1;

    @Autowired
    @Qualifier("bean0_1Qualifier2")
    private Bean0_1 bean0_1Qualifier2;

    @Autowired
    @Qualifier("bean0_1Qualifier3")
    private Bean0_1 bean0_1Qualifier3;

    @Autowired
    @Qualifier("bean0_2Qualifier0")
    private Bean0_2 bean0_2Qualifier0;

    @Autowired
    @Qualifier("bean0_2Qualifier1")
    private Bean0_2 bean0_2Qualifier1;

    @Autowired
    @Qualifier("bean0_2Qualifier2")
    private Bean0_2 bean0_2Qualifier2;

    @Autowired
    @Qualifier("bean0_2Qualifier3")
    private Bean0_2 bean0_2Qualifier3;

    @Autowired
    @Qualifier("bean0_3Qualifier0")
    private Bean0_3 bean0_3Qualifier0;

    @Autowired
    @Qualifier("bean0_3Qualifier1")
    private Bean0_3 bean0_3Qualifier1;

    @Autowired
    @Qualifier("bean0_3Qualifier2")
    private Bean0_3 bean0_3Qualifier2;

    @Autowired
    @Qualifier("bean0_3Qualifier3")
    private Bean0_3 bean0_3Qualifier3;

    // @Bean, single candidate:
    @Autowired
    private Bean0_4 bean0_4Qualifier0;

    @Autowired
    private Bean0_5 bean0_5Qualifier0;

    @Autowired
    private Bean0_6 bean0_6Qualifier0;

    @Autowired
    private Bean0_7 bean0_7Qualifier0;

    @Autowired
    private Bean0_8 bean0_8Qualifier0;

    @Autowired
    private Bean0_9 bean0_9Qualifier0;

    // @Component, multiple same-type beans with different qualifiers:
    @Autowired
    @Qualifier("service0_0Component0")
    private Service0_0 service0_0Component0;

    @Autowired
    @Qualifier("service0_0Component1")
    private Service0_0 service0_0Component1;

    @Autowired
    @Qualifier("service0_0Component2")
    private Service0_0 service0_0Component2;

    // @Service, single candidate, by supertype:
    @Autowired
    private Service0_1 service0_1Component0;

    @Autowired
    private Service0_2 service0_2Component0;

    @Autowired
    private Service0_3 service0_3Component0;

    @Autowired
    private Service0_4 service0_4Component0;

    @Autowired
    private Service0_5 service0_5Component0;

    // @Service, single candidate, by impl type:
    @Autowired
    private Service0_6Component0 service0_6Component0;

    @Autowired
    private Service0_7Component0 service0_7Component0;

    @Autowired
    private Service0_8Component0 service0_8Component0;

    @Autowired
    private Service0_9Component0 service0_9Component0;



    @GetMapping("/getBean0_0Qualifier0")
    public String getBean0_0Qualifier0() {
       return bean0_0Qualifier0.getId();
    }
    @GetMapping("/getBean0_0Qualifier1")
    public String getBean0_0Qualifier1() {
       return bean0_0Qualifier1.getId();
    }
    @GetMapping("/getBean0_0Qualifier2")
    public String getBean0_0Qualifier2() {
       return bean0_0Qualifier2.getId();
    }
    @GetMapping("/getBean0_0Qualifier3")
    public String getBean0_0Qualifier3() {
       return bean0_0Qualifier3.getId();
    }
    @GetMapping("/getBean0_1Qualifier0")
    public String getBean0_1Qualifier0() {
       return bean0_1Qualifier0.getId();
    }
    @GetMapping("/getBean0_1Qualifier1")
    public String getBean0_1Qualifier1() {
       return bean0_1Qualifier1.getId();
    }
    @GetMapping("/getBean0_1Qualifier2")
    public String getBean0_1Qualifier2() {
       return bean0_1Qualifier2.getId();
    }
    @GetMapping("/getBean0_1Qualifier3")
    public String getBean0_1Qualifier3() {
       return bean0_1Qualifier3.getId();
    }
    @GetMapping("/getBean0_2Qualifier0")
    public String getBean0_2Qualifier0() {
       return bean0_2Qualifier0.getId();
    }
    @GetMapping("/getBean0_2Qualifier1")
    public String getBean0_2Qualifier1() {
       return bean0_2Qualifier1.getId();
    }
    @GetMapping("/getBean0_2Qualifier2")
    public String getBean0_2Qualifier2() {
       return bean0_2Qualifier2.getId();
    }
    @GetMapping("/getBean0_2Qualifier3")
    public String getBean0_2Qualifier3() {
       return bean0_2Qualifier3.getId();
    }
    @GetMapping("/getBean0_3Qualifier0")
    public String getBean0_3Qualifier0() {
       return bean0_3Qualifier0.getId();
    }
    @GetMapping("/getBean0_3Qualifier1")
    public String getBean0_3Qualifier1() {
       return bean0_3Qualifier1.getId();
    }
    @GetMapping("/getBean0_3Qualifier2")
    public String getBean0_3Qualifier2() {
       return bean0_3Qualifier2.getId();
    }
    @GetMapping("/getBean0_3Qualifier3")
    public String getBean0_3Qualifier3() {
       return bean0_3Qualifier3.getId();
    }
    @GetMapping("/getBean0_4Qualifier0")
    public String getBean0_4Qualifier0() {
       return bean0_4Qualifier0.getId();
    }
    @GetMapping("/getBean0_5Qualifier0")
    public String getBean0_5Qualifier0() {
       return bean0_5Qualifier0.getId();
    }
    @GetMapping("/getBean0_6Qualifier0")
    public String getBean0_6Qualifier0() {
       return bean0_6Qualifier0.getId();
    }
    @GetMapping("/getBean0_7Qualifier0")
    public String getBean0_7Qualifier0() {
       return bean0_7Qualifier0.getId();
    }
    @GetMapping("/getBean0_8Qualifier0")
    public String getBean0_8Qualifier0() {
       return bean0_8Qualifier0.getId();
    }
    @GetMapping("/getBean0_9Qualifier0")
    public String getBean0_9Qualifier0() {
       return bean0_9Qualifier0.getId();
    }
    @GetMapping("/getService0_0Component0")
    public String getService0_0Component0() {
       return service0_0Component0.getId();
    }
    @GetMapping("/getService0_0Component1")
    public String getService0_0Component1() {
       return service0_0Component1.getId();
    }
    @GetMapping("/getService0_0Component2")
    public String getService0_0Component2() {
       return service0_0Component2.getId();
    }
    @GetMapping("/getService0_1Component0")
    public String getService0_1Component0() {
       return service0_1Component0.getId();
    }
    @GetMapping("/getService0_2Component0")
    public String getService0_2Component0() {
       return service0_2Component0.getId();
    }
    @GetMapping("/getService0_3Component0")
    public String getService0_3Component0() {
       return service0_3Component0.getId();
    }
    @GetMapping("/getService0_4Component0")
    public String getService0_4Component0() {
       return service0_4Component0.getId();
    }
    @GetMapping("/getService0_5Component0")
    public String getService0_5Component0() {
       return service0_5Component0.getId();
    }
    @GetMapping("/getService0_6Component0")
    public String getService0_6Component0() {
       return service0_6Component0.getId();
    }
    @GetMapping("/getService0_7Component0")
    public String getService0_7Component0() {
       return service0_7Component0.getId();
    }
    @GetMapping("/getService0_8Component0")
    public String getService0_8Component0() {
       return service0_8Component0.getId();
    }
    @GetMapping("/getService0_9Component0")
    public String getService0_9Component0() {
       return service0_9Component0.getId();
    }

 }
