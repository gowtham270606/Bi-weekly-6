public static List<Integer> serviceLane(int n, List<List<Integer>> cases,List<Integer> width) {
    // Write your code here
        List<Integer> ls=new ArrayList<>();
        for(int i=0;i<cases.size();i++){
            int min=Integer.MAX_VALUE;
            for(int j=cases.get(i).get(0);j<=cases.get(i).get(1);j++){
                if(min>width.get(j)){
                    min=width.get(j);
                }
            }
             ls.add(min);
        }
        return ls;

    }