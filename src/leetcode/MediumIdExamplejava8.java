package leetcode;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MediumIdExamplejava8 {

    public static void main(String[] args) {

        // Sample list received from request
        List<String> mediumIds = Arrays.asList(
                "101",
                " 102 ",
                "101",
                "",
                null,
                "103",
                " 104 "
        );

        // Process the list
        String correctedMediumIds = mediumIds == null
                ? ""
                : mediumIds.stream()
                .filter(id -> id != null && !id.trim().isEmpty())
                .map(String::trim)
                .distinct()
                .collect(Collectors.joining(","));

        // Print result
        System.out.println("Original List: " + mediumIds);
        System.out.println("Corrected Medium IDs: " + correctedMediumIds);
    }

}




