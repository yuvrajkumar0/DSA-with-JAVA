
import java.util.*;

public class  elementt{

    public List<Integer> majorittyElement(int[] nums) {

        int n = nums.length;
        List<Integer> ls = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (!ls.contains(nums[i])) {

                int cnt = 0;

                for (int j = 0; j < n; j++) {

                    if (nums[j] == nums[i]) {
                        cnt++;
                    }
                }

                if (cnt > n / 3) {
                    ls.add(nums[i]);
                }
            }

            if (ls.size() == 2) {
                break;
            }
        }

        return ls;
    }

    public static void main(String[] args) {

        int nums[] = {1, 1, 1, 2, 2, 3, 3, 3};

        majorittyElement obj = new majorittyElement();

        System.out.println(obj.majorittyElement(nums));
    }
}
