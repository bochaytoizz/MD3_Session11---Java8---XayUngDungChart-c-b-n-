package session11.XayDungUngDungChartCoBan;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class ChatApp {
    private final List<Message> chatHistory = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        ChatApp app = new ChatApp();
        app.run();
    }

    private void run() {
        while (true) {
            System.out.println("\n=== Chat Console ===");
            System.out.println("1. Gửi tin nhắn");
            System.out.println("2. Xem toàn bộ lịch sử chat");
            System.out.println("3. Lọc tin nhắn theo người gửi");
            System.out.println("4. Lọc tin nhắn theo ngày");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số.");
                continue;
            }

            switch (choice) {
                case 1:
                    senMessage();
                    break;
                case 2:
                    viewAllMess();
                    break;
                case 3:
                    fillterBySendr();
                    break;
                case 4:
                    fillterByDate();
                    break;
                case 5:
                    System.out.println("Tạm biệt !!!");
                    return;
                default:
                    System.out.println("Chọn không hợp lệ.");
            }
        }
    }

    private void senMessage() {
        System.out.print("Nhập tên người gửi: ");
        String sender = scanner.nextLine();
        System.out.print("Nhập nội dung: ");
        String content = scanner.nextLine();
        chatHistory.add(new Message(sender, content, LocalDateTime.now()));
        System.out.println("✔ Đã gửi tin nhắn.");
    }

    private void viewAllMess() {
        if (chatHistory.isEmpty()) {
            System.out.println("Chưa có tin nhắn nào.");
            return;
        }
        System.out.println("====== LỊCH SỬ TIN NHẮN ======");
        chatHistory.stream()
                .sorted(Comparator.comparing(Message::getTimestamp))    // Sắp xếp từ cũ -> mới
                .forEach(System.out::println);
    }

    private void fillterBySendr() {
        System.out.print("Nhập tên người gửi cần tìm kiếm : ");
        String senderfilter = scanner.nextLine();
        List<Message> filtered = chatHistory.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(senderfilter))
                .sorted(Comparator.comparing(Message::getTimestamp))
                .collect(Collectors.toList());
        if (filtered.isEmpty()) {
            System.out.println("Không tìm thấy tin nhắn từ " + senderfilter);
        } else {
            filtered.forEach(System.out::println);
        }
    }

    private void fillterByDate() {
        System.out.print("Nhập ngày (dd/MM/yyyy): ");
        String dateStr = scanner.nextLine();
        LocalDate date;
        try {
            date = LocalDate.parse(dateStr, dateFormatter);
        } catch (DateTimeException e) {
            System.out.println("Lỗi: Định dạng ngày không đúng. Vui lòng nhập theo dd/MM/yyyy.");
            return;
        }
        List<Message> filtered = chatHistory.stream()
                .filter(m -> m.getTimestamp().toLocalDate().equals(date))
                .sorted(Comparator.comparing(Message::getTimestamp))
                .collect(Collectors.toList());
        if (filtered.isEmpty()) {
            System.out.println("Không có tin nhắn nào trong ngày " + dateStr);
        } else {
            filtered.forEach(System.out::println);
        }
    }
}
