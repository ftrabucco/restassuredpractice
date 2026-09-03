package com.franciscotrabucco.practice.api.support.filter;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApiLoggingFilter implements Filter {
    private static final Logger logger = LoggerFactory.getLogger(ApiLoggingFilter.class);

    @Override
    public Response filter(
            FilterableRequestSpecification requestSpec,
            FilterableResponseSpecification responseSpec,
            FilterContext ctx
    ) {
        long startTime = System.currentTimeMillis();

        Response response = ctx.next(requestSpec, responseSpec);

        long durationInMs = System.currentTimeMillis() - startTime;
        logger.info(
                "{} {} -> {} in {} ms",
                requestSpec.getMethod(),
                requestSpec.getURI(),
                response.statusCode(),
                durationInMs
        );

        return response;
    }
}
