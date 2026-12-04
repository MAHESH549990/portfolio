
class Opps {

    public static void main(String[] args) {
        Pen p1 = new Pen();
        p1.update_color("Red");
        p1.update_price(10);
        System.out.print("P1 color: " + p1.color + " Price: " + p1.price);

        Bank b1 = new Bank();
        b1.change_username("Thala");
        b1.change_password("hello123");
        System.out.print("\n" + b1.username);
    }
}

class Pen {

    int price;
    String color;

    void update_price(int newPrice) {
        price = newPrice;
    }

    void update_color(String newColor) {
        color = newColor;
    }

}

class Bank {

    public String username;
    private String userPassword;

    void change_username(String newUserName) {
        username = newUserName;
    }

    void change_password(String newPassword) {
        userPassword = newPassword;
    }
}
