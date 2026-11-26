package io.fmalhe.app.sample.web;

import io.fmalhe.app.sample.SampleFacade;
import io.fmalhe.app.sample.SampleId;
import io.fmalhe.app.sample.SampleResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SampleController.class)
class SampleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SampleFacade sampleFacade;

    @Test
    void returnsSampleWithNoteWhenPresent() throws Exception {
        var id = SampleId.of(42L);
        given(sampleFacade.getSample(id))
                .willReturn(new SampleResponse(id, "sample-42", "Even sample"));

        mockMvc.perform(get("/api/samples/42"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(42))
                .andExpect(jsonPath("$.name").value("sample-42"))
                .andExpect(jsonPath("$.note").value("Even sample"));
    }

    @Test
    void returnsNullNoteWhenAbsent() throws Exception {
        var id = SampleId.of(7L);
        given(sampleFacade.getSample(id))
                .willReturn(new SampleResponse(id, "sample-7", null));

        mockMvc.perform(get("/api/samples/7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.name").value("sample-7"))
                .andExpect(jsonPath("$.note").isEmpty());
    }

    @Test
    void returnsBadRequestWhenSampleIdIsInvalid() throws Exception {
        mockMvc.perform(get("/api/samples/0"))
                .andExpect(status().isBadRequest());
    }
}
