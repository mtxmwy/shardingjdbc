package mt.arthas.demo.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description TODO
 */
@RequestMapping("/v1")
@RestController
@Slf4j
public class UserController {


    @RequestMapping(value = "get/{id}", method = RequestMethod.GET)
    public void getInfoById(@PathVariable("id") Integer id) {
        Thread t = new ThreadTestWhile();
        t.start();
    }

    public class ThreadTestWhile extends Thread {
        @Override
        public void run() {
            log.info("==" + Thread.currentThread().getName());
            while (true) ;
        }
    }

}
