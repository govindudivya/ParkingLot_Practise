import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Integer[][][] parkingLot = {
                {   // Floor 0
                        {0, 2, 0, 4},  // Row 0
                        {4, 0, 2, 0},  // Row 1
                        {0, 0, 4, 2},  // Row 2
                        {2, 2, 0, 0}   // Row 3
                },
                {   // Floor 1
                        {0, 4, 2, 0},  // Row 0
                        {2, 0, 0, 4},  // Row 1
                        {4, 2, 0, 0},  // Row 2
                        {0, 0, 4, 2}   // Row 3
                }
        };

        List<List<Integer>> l = new ArrayList<>();
        l.add(Arrays.asList(4,2,4,2,4,2,4));
        l.add(Arrays.asList(0,2,2,2,4));

        Solution s= new Solution();
        s.init(new Helper07(),l);
        System.out.println(s.removeVehicle("0-2"));
        System.out.println(s.park(2,"0999","tkt123",0));
        System.out.println(s.park(2,"09991","tkt124",0));
        System.out.println(s.park(4,"abc","tkt125",1));

        System.out.println(s.park(2,"0999","tkt123",0));
        System.out.println(s.removeVehicle("0-2"));
    }
}