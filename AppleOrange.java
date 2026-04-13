public static void countApplesAndOranges(int s, int t, int a, int b, List<Integer> apples, List<Integer> oranges) {
    // Write your code here
        int c1=0;
        int countapple=0;
        int countorange=0;
        for(int i=0;i<apples.size();i++){
            c1=apples.get(i)+a;
            if(s<=c1 && c1<=t){
                countapple++;
            }
        }
        int c2=0;
        for(int i=0;i<oranges.size();i++){
            c2=oranges.get(i)+b;
            if(s<=c2 && c2<=t){
                countorange++;
            }
        }
        System.out.println(countapple);
        System.out.println(countorange);
    }
