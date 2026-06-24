package ge.bo.virtual.threads.virtualthreads.controller;

import ge.bo.virtual.threads.virtualthreads.service.WorkService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class WorkController {

    private final WorkService workService;

}
