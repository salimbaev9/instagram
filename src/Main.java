import enumse.Gender;
import models.User;
import service.UserService;
import service.impl.UserServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner scanner = new Scanner(System.in);
    UserService userService = new UserServiceImpl();

    while (true) {
        System.out.println("1. Add new user");
        System.out.println("2. Update user");
        System.out.println("3. Search by nickname");
        System.out.println("4. Sort by age");
        System.out.println("5. Filter by age");
        System.out.print("Choose option: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // clear buffer

        switch (choice) {

            case 1 -> {
                System.out.print("Enter id: ");
                Long id = Long.parseLong(scanner.nextLine());


                System.out.print("Enter nickname: ");
                String nick = scanner.nextLine();

                System.out.print("Enter password: ");
                String pass = scanner.nextLine();

                System.out.print("Enter age: ");
                int age = Integer.parseInt(scanner.nextLine());


                System.out.print("Enter photo: ");
                String photo = scanner.nextLine();

                System.out.print("Enter gender (MALE/FEMALE): ");
                Gender gender = Gender.valueOf(scanner.nextLine().toUpperCase());

                User user = new User(id, nick, pass, age, photo, gender);
                System.out.println(userService.addNewUser(user));
            }

            case 2 -> {
                System.out.print("Enter user id to update: ");
                Long updateId = scanner.nextLong();
                scanner.nextLine();

                System.out.print("Enter new nickname: ");
                String newNick = scanner.nextLine();

                System.out.print("Enter new password: ");
                String newPass = scanner.nextLine();

                System.out.print("Enter new photo: ");
                String newPhoto = scanner.nextLine();

                System.out.println(
                        userService.userUpdateById(updateId, newNick, newPass, newPhoto)
                );
            }

            case 3 -> {
                System.out.print("Enter nickname to search: ");
                String searchNick = scanner.nextLine();
                System.out.println(userService.searchByName(searchNick));
            }

            case 4 -> {
                System.out.print("Enter order (asc/desc): ");
                String order = scanner.nextLine();
                List<User> sorted = userService.sortByAge(order);
                sorted.forEach(System.out::println);
            }

            case 5 -> {
                System.out.print("Enter condition (asc/desc): ");
                String condition = scanner.nextLine();

                System.out.print("Enter age: ");
                int filterAge = scanner.nextInt();
                scanner.nextLine();

                List<User> filtered = userService.filter(condition, filterAge);
                filtered.forEach(System.out::println);
            }
        }
    }
}

