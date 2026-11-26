package io.fmalhe.app.sample;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

@NullMarked
@Getter
@RequiredArgsConstructor
public final class SampleResponse {

    private final SampleId id;
    private final String name;
    private final @Nullable String note;

    public Optional<String> getNote() {
        return Optional.ofNullable(note);
    }
}
