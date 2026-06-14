package coursework.actuator;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/actuator")
public class ActuatorController {

    // /actuator/health
    @GetMapping("/health")
    public String health() {
        return "SERVICE IS RUNNING";
    }

    // /actuator/metrics
    @GetMapping("/metrics")
    public String metrics() {
        return "METRICS LIST (stub)";
    }

    // /actuator/prometheus
    @GetMapping("/prometheus")
    public String prometheus() {
        return "PROMETHEUS METRICS (stub)";
    }
}
