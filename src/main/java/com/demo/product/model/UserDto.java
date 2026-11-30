package com.demo.product.model;

import java.util.List;

// MODEL - CONSUMER copy of user-service's contract (intentionally NOT shared).
public record UserDto(Long id, String name, String email, AddressDto address, List<String> roles, List<DeviceDto> devices) {}
