package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.*;
import org.yearup.service.*;

import java.security.Principal;

@RestController
@RequestMapping("orders")
@CrossOrigin
@PreAuthorize("hasRole('ROLE_USER') || hasRole('ROLE_ADMIN')")
public class OrderController {
    private final OrderService orderService;
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;
    private final ProfileService profileService;

    public OrderController(OrderService orderService, ShoppingCartService shoppingCartService, UserService userService, ProfileService profileService) {
        this.orderService = orderService;
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
        this.profileService = profileService;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<Order> createOrder(Principal principal) {
        //Retrieve user profile and shopping cart from username
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        Profile profile = profileService.getById(user.getId());
        ShoppingCart cart = shoppingCartService.getByUserId(user.getId());

        //Throw 400 BAD REQUEST if we have an empty cart
        if (cart.getItems().isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST);

        //Create order
        Order order = orderService.create(profile, cart);

        //Clear shopping cart
        shoppingCartService.delete(user.getId());

        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }
}
