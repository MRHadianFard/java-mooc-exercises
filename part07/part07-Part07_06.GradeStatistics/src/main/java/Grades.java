
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author 11
 */
public class Grades {

    private ArrayList<Integer> points;

    public Grades() {
        this.points = new ArrayList<>();
    }

    public void add(int point) {
        this.points.add(point);
    }

    public double avrage() {
        int sum = 0;
        for (Integer point : points) {
            sum += point;
        }
        return 1.0 * sum / this.points.size();
    }

    public double passingAvrage() {
        int sum = 0;
        int counter = 0;
        for (Integer point : points) {
            if (point >= 50) {
                sum += point;
                counter++;
            }
        }
        if (sum == 0) {
            return 0;
        }
        return 1.0 * sum / counter;
    }

    public double passPercentage() {
        int counter = 0;
        for (Integer point : points) {
            if (point >= 50) {
                counter++;
            }
        }
        if (counter == 0) {
            return 0;
        }
        return 100.0 * counter / this.points.size();
    }

    public int[] star() {
        int[] stars = new int[6];

        for (Integer point : points) {
            if (point < 50) {
                stars[0]++;
            } else if (point < 60 && point >= 50) {
                stars[1]++;
            } else if (point < 70 && point >= 60) {
                stars[2]++;
            } else if (point < 80 && point >= 70) {
                stars[3]++;
            } else if (point < 90 && point >= 80) {
                stars[4]++;
            } else if (point <= 100 && point >= 90) {
                stars[5]++;
            }

        }
        
        return stars;

    }

//    public int star0() {
//        int counter = 0;
//        for (Integer point : points) {
//            if (point < 50) {
//                counter++;
//            }
//        }
//        return counter;
//    }
//
//    public int star1() {
//        int counter = 0;
//        for (Integer point : points) {
//            if (point < 60 && point >= 50) {
//                counter++;
//            }
//        }
//        return counter;
//    }
//
//    public int star2() {
//        int counter = 0;
//        for (Integer point : points) {
//            if (point < 70 && point >= 60) {
//                counter++;
//            }
//        }
//        return counter;
//    }
//
//    public int star3() {
//        int counter = 0;
//        for (Integer point : points) {
//            if (point < 80 && point >= 70) {
//                counter++;
//            }
//        }
//        return counter;
//    }
//
//    public int star4() {
//        int counter = 0;
//        for (Integer point : points) {
//            if (point < 90 && point >= 80) {
//                counter++;
//            }
//        }
//        return counter;
//    }
//
//    public int star5() {
//        int counter = 0;
//        for (Integer point : points) {
//            if (point <= 100 && point >= 90) {
//                counter++;
//            }
//        }
//        return counter;
//    }

    public String printStart(int num) {
        String stars = "";
        for (int i = 0; i < num; i++) {
            stars += "*";
        }
        return stars;
    }
}
