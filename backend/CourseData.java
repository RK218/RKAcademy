public class CourseData {

    public static void main(String[] args) {

        String[][] courses = {

            {
                "Java Programming",
                "Complete Java development course",
                "8 Weeks",
                "10 Classes"
            },

            {
                "Machine Learning",
                "Learn ML algorithms and projects",
                "10 Weeks",
                "10 Classes"
            },

            {
                "Python Programming",
                "Python fundamentals to advanced concepts",
                "7 Weeks",
                "10 Classes"
            },

            {
                "Cloud Computing",
                "AWS, Docker and deployment concepts",
                "9 Weeks",
                "10 Classes"
            },

            {
                "Web Development",
                "Frontend and responsive web design",
                "8 Weeks",
                "10 Classes"
            }
        };

        System.out.println(
            "========================================"
        );

        System.out.println(
            "        RK LEARNING PLATFORM"
        );

        System.out.println(
            "========================================"
        );

        System.out.println();

        System.out.println(
            "AVAILABLE COURSES"
        );

        System.out.println(
            "----------------------------------------"
        );

        for(String[] course : courses) {

            System.out.println(
                "Course Name : " + course[0]
            );

            System.out.println(
                "Description : " + course[1]
            );

            System.out.println(
                "Duration    : " + course[2]
            );

            System.out.println(
                "Classes     : " + course[3]
            );

            System.out.println(
                "----------------------------------------"
            );
        }

        System.out.println();

        System.out.println(
            "FEATURES ENABLED"
        );

        System.out.println(
            "----------------------------------------"
        );

        System.out.println(
            "✔ Course Enrollment"
        );

        System.out.println(
            "✔ Continue Learning Dashboard"
        );

        System.out.println(
            "✔ YouTube Video Integration"
        );

        System.out.println(
            "✔ Local Storage Support"
        );

        System.out.println(
            "✔ Smooth Navigation"
        );

        System.out.println(
            "✔ Responsive UI Design"
        );

        System.out.println(
            "----------------------------------------"
        );

        System.out.println();

        System.out.println(
            "RK Academy Running Successfully 🚀"
        );
    }
}