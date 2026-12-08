class Solution {
    public boolean lemonadeChange(int[] bills) {
        
        int n = bills.length;
        int i=0;
        int count5=0;
        int count10=0;
        int count20=0;
        while(i<bills.length){
           if(bills[i]==5){
                count5++;
           }else if(bills[i]==10){
                if(count5!=0){
                    count5--;
                }else{
                    return false;
                }
                count10++;
           }else if(bills[i]==20){
                if(count5!=0 && count10!=0){
                    count10--;
                    count5--;
                }else if(count5>=3){
                    count5-=3;
                }else{
                    return false;
                }
                count20++;
           }
           i++;
        }
        return true;
    }
}