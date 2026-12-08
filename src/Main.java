import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Main {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Java");
        list.add("JavaCore");
        list.add("List");
        list.add("ArrayList");
        list.add("tran.the.dung@vsi-international.com");
        list.add("dungtt@gmail.com");
        list.add("d@ung@vsi-international.com");
        list.add("VietSoftw@re@vsi-international.com");
        list.add("@@@gmail.com");

        System.out.println("=== DANH SÁCH GỐC (" + list.size() + " phần tử) ===");
        list.forEach(System.out::println);

        // Gọi phương thức xử lý email
        List<String> emailList = Process(list);
        System.out.println("\n=== DANH SÁCH SAU XỬ LÝ ===");
        emailList.forEach(System.out::println);
    }


    public static List<String> Process(List<String> inputList) {
        Objects.requireNonNull(inputList, "inputList không được null");

        List<String> result = new ArrayList<>();
        for (String s : inputList) {
            if (s != null && s.contains("@")) {
                String processed = processSingleEmail(s);
                result.add(processed);
            }
        }
        return result;
    }

    /**
     * Xử lý một email đơn lẻ theo quy tắc:
     * 1. Tìm vị trí '@' cuối cùng
     * 2. Giữ phần từ đầu đến '@' cuối cùng (bao gồm '@')
     * 3. Thêm "..." vào cuối
     * 4. Xóa tất cả '@' ở phần trước '@' cuối cùng
     */
    private static String processSingleEmail(String email) {
        // Tìm vị trí '@' cuối cùng trong chuỗi gốc
        int lastAtIndex = email.lastIndexOf("@");

        // Substring từ đầu đến '@' cuối cùng (bao gồm '@'), rồi gắn "..."
        String masked = email.substring(0, lastAtIndex + 1) + "...";

        // Xóa tất cả '@' TRỪ '@' cuối cùng trong chuỗi masked
        int lastAtInMasked = masked.lastIndexOf("@");
        String beforeLastAt = masked.substring(0, lastAtInMasked).replace("@", "");
        String fromLastAt = masked.substring(lastAtInMasked);

        return beforeLastAt + fromLastAt;
    }
}