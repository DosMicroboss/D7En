import java.util.*;

public class D7E3 {
    interface IMediator {
        void sendMessage(String message, User sender);
        void sendPrivateMessage(String message, User sender, String receiverName);
        void addUser(User user);
        void removeUser(User user);
    }
    
    static class ChatRoom implements IMediator {

        private List<User> users = new ArrayList<>();

        public void addUser(User user) {
            users.add(user);
            System.out.println(user.getName() + " присоединился к чату");
        }

        public void removeUser(User user) {
            users.remove(user);
            System.out.println(user.getName() + " покинул чат");
        }

        public void sendMessage(String message, User sender) {

            if (!users.contains(sender)) {
                System.out.println("Ошибка: пользователь не находится в чате");
                return;
            }

            for (User user : users) {
                if (user != sender) {
                    user.receive(message, sender.getName());
                }
            }
        }

        public void sendPrivateMessage(String message, User sender, String receiverName) {

            if (!users.contains(sender)) {
                System.out.println("Ошибка: пользователь не находится в чате");
                return;
            }

            for (User user : users) {
                if (user.getName().equals(receiverName)) {
                    user.receive("(Личное) " + message, sender.getName());
                    return;
                }
            }

            System.out.println("Пользователь не найден");
        }
    }

    static class User {

        private String name;
        private IMediator mediator;

        public User(String name, IMediator mediator) {
            this.name = name;
            this.mediator = mediator;
        }

        public String getName() {
            return name;
        }

        public void send(String message) {
            mediator.sendMessage(message, this);
        }

        public void sendPrivate(String message, String receiver) {
            mediator.sendPrivateMessage(message, this, receiver);
        }

        public void receive(String message, String sender) {
            System.out.println(name + " получил сообщение от " + sender + ": " + message);
        }
    }

    public static void main(String[] args) {

        ChatRoom chat = new ChatRoom();

        User user1 = new User("Досымжан", chat);
        User user2 = new User("Аманат", chat);
        User user3 = new User("Елнур", chat);

        chat.addUser(user1);
        chat.addUser(user2);
        chat.addUser(user3);

        System.out.println("\nОбщие сообщения");

        user1.send("Привет всем!");
        user2.send("Здравствуйте!");

        System.out.println("\nЛичное сообщение");

        user3.sendPrivate("Привет Досымжан!", "Досымжан");

        System.out.println("\nПользователь выходит");

        chat.removeUser(user2);

        System.out.println("\nПопытка отправить сообщение после выхода");

        user2.send("ПАНКИ ХОЙ!");
    }
}