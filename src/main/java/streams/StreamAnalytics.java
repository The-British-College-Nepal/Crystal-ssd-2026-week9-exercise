
package streams;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Functional Stream pipelines for Student analytics and numeric streams.
 */
public class StreamAnalytics {

    /**
     * Question 1.2: Returns students with grade strictly greater
     * than StreamConfig.GRADE_THRESHOLD.
     */
    public List<Student> getHighScoringStudents(List<Student> students) {

        return students.stream()
                .filter(s -> s.getGrade() > StreamConfig.GRADE_THRESHOLD)
                .collect(Collectors.toList());
    }

    /**
     * Question 1.3: Returns student names converted to UPPERCASE
     * and sorted alphabetically.
     */
    public List<String> getUpperCaseSortedNames(List<Student> students) {

        return students.stream()
                .map(s -> s.getName().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Question 1.4: Computes the average grade across all students.
     * Returns 0.0 if the list is empty.
     */
    public double getAverageGrade(List<Student> students) {

        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    /**
     * Question 2.1: Computes cubes for integers in a range.
     * Leave for Task 2.
     */
    public List<Integer> getCubesInRange(int startInclusive, int endInclusive) {

        return Collections.emptyList();
    }

    /**
     * Question 2.3: Generates random unique integers.
     * Leave for Task 2.
     */
    public List<Integer> generateUniqueRandoms(int count) {

        return Collections.emptyList();
    }
}
