package com.netwizsoft.ding_api_connection_java_app.common;

import com.netwizsoft.ding_api_connection_java_app.utils.FilterUtils;
import org.springframework.http.converter.json.MappingJacksonValue;

import java.util.HashSet;
import java.util.Set;

public abstract class HttpResponseHandler {

   public <T> MappingJacksonValue defaultResponseHandler(T response, int statusCode, String message,
                                                         Set<String> excludeFields, String path) {

       ApiResponse<Object> registerResponse =  new ApiResponse<>(statusCode, message, response,
               path.replace(CommonConstants.URI_PATH_IGNORE_PATTERN, ""));

       return FilterUtils.filterAndMapJacksonValues(registerResponse,
               excludeFields != null ? excludeFields : new HashSet<>(),
               CommonConstants.API_RESPONSE_FILTER);
   }
}
