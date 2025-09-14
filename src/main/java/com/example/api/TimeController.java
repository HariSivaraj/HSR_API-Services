package com.example.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/time")
public class TimeController {

  private static final ZoneId IST = ZoneId.of("Asia/Kolkata");

  @GetMapping("/india")
  public ResponseEntity<Map<String, Object>> getIndiaTime() {
    ZonedDateTime nowIst = ZonedDateTime.now(IST);
    return ResponseEntity.ok(Map.of(
        "zone", IST.toString(),                      // "Asia/Kolkata"
        "iso", nowIst.toString(),                   // ISO-8601 string
        "epochMillis", nowIst.toInstant().toEpochMilli(),
        "offset", nowIst.getOffset().toString()     // "+05:30"
    ));
  }
}
