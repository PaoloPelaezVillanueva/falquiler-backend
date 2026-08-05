package com.flor.alquiler.config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestControllerAdvice
public class ApiExceptionHandler {
 private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);

 @ExceptionHandler(IllegalArgumentException.class)
 ResponseEntity<Map<String,String>> validacion(IllegalArgumentException e){return ResponseEntity.badRequest().body(Map.of("mensaje",e.getMessage()));}
 @ExceptionHandler(Exception.class)
 ResponseEntity<Map<String,String>> general(Exception e){
  log.error("Error no controlado al procesar la solicitud", e);
  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("mensaje","No se pudo completar la operación. Inténtalo nuevamente."));
 }
}
