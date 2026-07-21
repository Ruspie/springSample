package org.example.springsample.service;

import org.example.springsample.dto.TestResonseDto;

public class TestService {

    public TestResonseDto getTestResonseDto() {

        //TestResonseDto testResonseDto = modelMapper.map(testEntity, TestResonseDto.class);

        return new TestResonseDto("1", "2");

    }



}
