package io.fmalhe.app.sample;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface SampleFacade {

    SampleResponse getSample(SampleId id);
}
