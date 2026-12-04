package DSA.LeetCode_Daily;

public class _679_24Game {
    public static void main(String[] args) {
        double[] nos = {4,1,8,7};
        System.out.println(judgePoint24(nos));
    }

    private static boolean judgePoint24(double[] nos) {

        double[] cards = new double[4];
        for (int i = 0; i < nos.length; i++) {
            cards[i] = nos[i];
        }

        return solve(cards);

        }

    static boolean solve(double[] cards){
        if (cards.length==1)
            return cards[0]==24;

        int n = cards.length;
        for (int i = 0; i < n ; i++) {
            for (int j = i+1; j < n ; j++) {

                double[] rem = new double[n-1];
                int idx = 0;
                for (int k = 0; k <n ; k++) {
                    if ((k!=i)&&(k!=j))
                        rem[idx++] = cards[k];
                }

                double a = cards[i];
                double b = cards[j];
                double[] computaions = {a+b,a-b,b-a,a/b,b/a,a*b};

                for (double res: computaions){
                    rem[rem.length-1] = res;
                    if (solve(rem)==true)
                        return true;
                }

            }

        }
        return false;
    }
}
