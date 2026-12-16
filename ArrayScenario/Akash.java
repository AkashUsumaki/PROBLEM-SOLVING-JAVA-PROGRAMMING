class Akash {
    static int minEatingSpeed(int[] piles, int h) {
        int count=0;
        int i=1;
        while(true){
         for(int j=0;j<piles.length;j++){
            int v = ((piles[j]%i)>0 )?piles[j]/i + 1:piles[j]/i;
         count+= v;
        }
        if(count==h){
            return i;
        }
            i++;
            count=0;
    }
}

public static void main(String[] args){
    int[] piles = {3,6,7,11};
    int h=8;
    System.out.println(minEatingSpeed(piles,h));
}
}