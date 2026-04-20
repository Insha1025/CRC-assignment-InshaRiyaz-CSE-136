class NumC {

    static void checkPrime(int n) {
        boolean prime = true;
        for(int i=2;i<=n/2;i++) {
            if(n%i==0) { prime=false; break; }
        }
        System.out.println("Prime: " + prime);
    }

    static void checkArmstrong(int n) {
        int temp=n, sum=0;
        while(n>0){
            int d=n%10;
            sum+=d*d*d;
            n/=10;
        }
        System.out.println("Armstrong: " + (temp==sum));
    }

    static void checkPerfect(int n) {
        int sum=0;
        for(int i=1;i<n;i++)
            if(n%i==0) sum+=i;

        System.out.println("Perfect: " + (sum==n));
    }

    public static void main(String[] args) {
        int n = 28;
        checkPrime(n);
        checkArmstrong(n);
        checkPerfect(n);
    }
}