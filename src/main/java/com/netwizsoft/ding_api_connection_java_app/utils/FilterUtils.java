package com.netwizsoft.ding_api_connection_java_app.utils;

import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import com.netwizsoft.ding_api_connection_java_app.common.ApiResponse;
import org.springframework.http.converter.json.MappingJacksonValue;

import java.util.Set;

public class FilterUtils {

    public static MappingJacksonValue filterAndMapJacksonValues(ApiResponse<Object> response,
                                                                Set<String> excludeFields, String filterName) {

        // for error responses, remove data field by setting it to null
        SimpleFilterProvider filterProvider = new SimpleFilterProvider()
                .addFilter(filterName, SimpleBeanPropertyFilter
                        .serializeAllExcept(excludeFields));

        // wrap ApiResponse in MappingJacksonValue to apply filters
        MappingJacksonValue mappingJacksonValue = new MappingJacksonValue(response);
        mappingJacksonValue.setFilters(filterProvider);

        return mappingJacksonValue;
    }
}
