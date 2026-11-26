package io.fmalhe.app.sample.web;

import io.fmalhe.app.sample.SampleFacade;
import io.fmalhe.app.sample.SampleId;
import io.fmalhe.app.sample.SampleResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@NullMarked
@RestController
@RequestMapping("/api/samples")
@RequiredArgsConstructor
class SampleController {

    private final SampleFacade sampleFacade;

    @GetMapping("/{id}")
    SampleResponse getSample(@PathVariable SampleId id) {
        return sampleFacade.getSample(id);
    }
}
