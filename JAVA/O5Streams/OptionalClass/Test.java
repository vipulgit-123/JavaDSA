package JAVA.O5Streams.OptionalClass;

import java.util.Optional;

public class Test {

    static void main(String[] args) {

        Optional<User> user = getUser();

        user.map(x->x.address)
                .map(y->y.city)
                .ifPresent(System.out::println);

    }

    private static Optional<User> getUser(){

        Address address = new Address();
        address.city="Delhi";

        User user = new User();
        user.address= address;

        return Optional.of(user);

    }
}

class User{
    public Address address;
}

class Address{
    public String city;
}
