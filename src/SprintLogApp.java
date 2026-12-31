import java.util.Scanner;

public class SprintLogApp {
    public static void main(String[] args) {
        int dailyGoalMinutes = 120; // 하루 목표 학습 시간(분)

        Scanner sc = new Scanner(System.in);

        // 입력
        System.out.println("=== SprintLog ===");
        System.out.print("오늘 공부한 내용: ");
        String title = sc.nextLine();

        System.out.print("종류 코드(1.강의, 2.실습, 3.독서): ");
        int typeCode = sc.nextInt();

        System.out.print("학습 시간(시): ");
        int hours = sc.nextInt();

        System.out.print("추가 학습 시간(분): ");
        int restMinutes = sc.nextInt();

        System.out.print("집중도 등급(예: A, B, C): ");
        char focusGrade = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("공개 여부(true/false): ");
        boolean isPublic = sc.nextBoolean();

        // 계산
        int totalMinutes = hours * 60 + restMinutes;
        double achievementRate = (totalMinutes / (double) dailyGoalMinutes) * 100.0;
        boolean goalAchieved = totalMinutes >= dailyGoalMinutes;
        int remainingMinutes = Math.max(0, dailyGoalMinutes - totalMinutes);
        boolean deepFocusDay = goalAchieved && (focusGrade == 'A' || focusGrade == 'S');
        boolean needsReview = !goalAchieved || focusGrade == 'C' || focusGrade == 'D' || focusGrade == 'F';

        String typeName = switch (typeCode) {
            case 1 -> "강의";
            case 2 -> "실습";
            case 3 -> "독서";
            default -> "기타";
        };

        // 출력
        System.out.println();
        System.out.println("[오늘의 기록]");
        System.out.println("내용: " + title);
        System.out.println("종류: " + typeName + " (" + typeCode + ")");
        System.out.println("학습 시간: " + hours + "시간 " + restMinutes + "분");
        System.out.println("집중도: " + focusGrade);
        System.out.println("공개: " + isPublic);
        System.out.printf("목표 달성률: %.1f%%%n", achievementRate);

        if (goalAchieved) {
            System.out.println("목표 달성! 오늘 목표를 채웠어요.");
        } else {
            System.out.println("목표까지 남은 시간: " + remainingMinutes + "분");
        }

        System.out.println("몰입한 날: " + deepFocusDay);
        System.out.println("복습 필요: " + needsReview);

        sc.close();
    }
}