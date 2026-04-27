class P6 {
    public static void main(String[] k) {
        int n = 6; 
        
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                // Print 1 if (i + j) 
                if (j % 2 == 1) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }
}
