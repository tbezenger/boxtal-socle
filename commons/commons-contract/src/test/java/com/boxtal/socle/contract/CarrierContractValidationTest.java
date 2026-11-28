package com.boxtal.socle.contract;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

public class CarrierContractValidationTest {

    private static final ObjectMapper boxtalObjectMapper = BoxtalObjectMapper.create();

    @Test
    void shouldKeepBackwardCompatibilityWithCarrierV1() throws Exception {
        String carrierV1Json = "{\n" +
                               "  \"code\": \"CHRN\",\n" +
                               "  \"label\": \"Chronopost\",\n" +
                               "  \"maxWeightGrams\": 30,\n" +
                               "  \"delayDays\": 1\n" +
                               "}\n";

        Carrier carrierV2 = new Carrier("CHRN", "Chronopost", 30, 1, "FR-IDF");

        String actualJson = boxtalObjectMapper.writeValueAsString(carrierV2);

        JSONAssert.assertEquals(carrierV1Json, actualJson, JSONCompareMode.LENIENT);
    }
}
