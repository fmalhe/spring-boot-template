package io.fmalhe.app.sample.internal;

import io.fmalhe.app.sample.SampleFacade;
import io.fmalhe.app.sample.SampleId;
import io.fmalhe.app.sample.SampleResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.stereotype.Service;

@NullMarked
@Service
@RequiredArgsConstructor
class SampleService implements SampleFacade {

    @Override
    public SampleResponse getSample(SampleId id) {
        var name = "sample-" + id.value();
        var note = id.value() % 2 == 0 ? "Even sample" : null;
        return new SampleResponse(id, name, note);
    }
}
