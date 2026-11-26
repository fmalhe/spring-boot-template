package io.fmalhe.app.sample;

import com.fasterxml.jackson.annotation.JsonValue;
import org.jspecify.annotations.NullMarked;

@NullMarked
public record SampleId(@JsonValue long value) {

    public SampleId {
        if (value <= 0) {
            throw new IllegalArgumentException("SampleId must be positive, got: " + value);
        }
    }

    public static SampleId of(long value) {
        return new SampleId(value);
    }

    public static SampleId valueOf(String raw) {
        return new SampleId(Long.parseLong(raw.trim()));
    }
}
