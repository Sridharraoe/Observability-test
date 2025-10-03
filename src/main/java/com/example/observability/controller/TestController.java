package com.example.observability.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.observability.model.TestData;

@RestController
public class TestController {
  Logger logger = LoggerFactory.getLogger(TestController.class);

  @GetMapping("/data")
  public Object getData() throws InterruptedException {
    logger.error("getData() --start");
    Thread.sleep(1000);
    return new TestData("test", 10, false);
  }

  @GetMapping("/clienterror")
  public ResponseEntity<Object> getClientError() throws InterruptedException {
    logger.warn("getClientError() --start");

    return new ResponseEntity<>("Client Error", HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/servererror")
  public ResponseEntity<Object> getServerError() throws InterruptedException {
    logger.debug("getServerError() --start");

    return new ResponseEntity<>("Internal server Error", HttpStatus.INTERNAL_SERVER_ERROR);
  }


}
