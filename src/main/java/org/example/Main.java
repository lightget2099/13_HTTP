package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        UserService service = new UserService();
        User user = new User("Bohdan", "Test", "test@gmail.com");

//        System.out.println("Створення нового об`єкта:");
//        service.createUser(user);
//
//        System.out.println("Оновлення об`єкта:");
//        service.updateUser(1, user);
//
//        System.out.println("Видалення користувача:");
//        service.deleteUserById(1);
//
//        System.out.println("Отримати по ID:");
//        service.getUserById(2);
//
//        System.out.println("Отримати по username:");
//        service.getUserByUsername("Bret");
//
//        System.out.println("Отримати всіх користувачів:");
//        service.getAllUsers();

        System.out.println("2 ЗАВДАННЯ: \n");
        service.writeLastPostComment(1);

        System.out.println("3 ЗАВДАННЯ ʼ\n");
        service.getOpenTodos(1);




    }
}