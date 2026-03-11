package ru.kuz.springboot4webflux.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.kuz.springboot4webflux.service.dto.CreateUserDto;
import ru.kuz.springboot4webflux.service.dto.UserDto;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

    @PostMapping
    public Mono<ResponseEntity<UserDto>> createUser(@RequestBody @Valid Mono<CreateUserDto> createUserDto) {
        return createUserDto.map(req -> {
            return new UserDto(UUID.randomUUID(), req.getFirstName(), req.getLastName(), req.getEmail());
        })
                .map(userDto -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .location(URI.create("/users/" + userDto.getId()))
                        .allow(HttpMethod.POST)
                        .body(userDto)
                );
    }

    @GetMapping("/{userId}")
    public Mono<ResponseEntity<UserDto>> getUser(@PathVariable UUID userId) {
        return Mono.just(new UserDto(userId, "Tom", "Brosckiy", "tom@mail.com"))
                .map(ResponseEntity::ok)
                .switchIfEmpty(Mono.just(ResponseEntity.notFound().build()));
    }

    @GetMapping
    public Flux<UserDto> getAllUsers(@RequestParam(value = "offset", defaultValue = "0") int offset,
                                     @RequestParam(value = "limit", defaultValue = "50") int limit) {

        UserDto userDto = new UserDto(UUID.randomUUID(), "Tom", "Brosckiy", "tom@mail.com");
        UserDto userDto1 = new UserDto(UUID.randomUUID(), "Tom2", "Broscki2y", "tom2@mail.com");
        UserDto userDto2 = new UserDto(UUID.randomUUID(), "Tom2", "Brosckiy3", "tom3@mail.com");

        return Flux.just(userDto,userDto1, userDto2);
    }

}
