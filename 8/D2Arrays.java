
class D2Arrays {
    public static void main(String[] args) {
        char[][] phone = {{'1', '2', '3'},
                        {'4', '5', '6'},
                        {'7', '8', '9'},
                        {'*', '0', '#'}};
        for (char[] row : phone) {
            for (char num : row) {
                System.out.printf(num + "   ");
            }
            System.out.println();
        }
        System.out.println(phone[2][2]);
    }
}