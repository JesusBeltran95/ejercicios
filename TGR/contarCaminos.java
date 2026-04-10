package TGR;

public class contarCaminos {

    public static int contarCaminos(int x, int y, int n, int m){
        
        if (x == n && y == m) {  
            return 1;
        }
        
        if (x > n || y > m) {
            return 0;
        }
        return contarCaminos(x + 1, y, n, m) + contarCaminos(x, y + 1, n, m);
    }
    
}
