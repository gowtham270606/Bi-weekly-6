public static String dayOfProgrammer(int year) {
    // Write your code here
    int[] arr={31,28,31,30,31,30,31,31,30,31,30,31};
    int days=0;
    if(year==1918){
        return "26.09.1918";
    }
    if(((year%4==0 && year%100!=0) || year%400==0)){
        days+=1;
    }
    else if(year<1918 && year>=1700 && year%4==0){
        days+=1;
    }
    int i=0;
    while(days<256){
        days+=arr[i];
        i++;
    }
    days-=arr[i-1];
    days=256-days;
    String s="";
    if(10>i){
        s=s+days+"."+"0"+i+"."+year;
    }
    else{
        s=s+days+"."+i+"."+year;   
    }
    return s;
    }