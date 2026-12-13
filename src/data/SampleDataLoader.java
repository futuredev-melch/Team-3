
package data;

import classes.Household;
import classes.Shelter;
import classes.EvacuationRequest;

import enums.DisasterType;
import enums.UrgencyLevel;
import enums.RequestStatus;

import services.HouseholdService;
import services.ShelterService;
import services.EvacuationRequestService;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SampleDataLoader {

    private SampleDataLoader() {
        // Prevent object creation
    }

    public static void load(
            String householdFile,
            String shelterFile,
            String requestFile,
            HouseholdService householdService,
            ShelterService shelterService,
            EvacuationRequestService requestService
    ) throws IOException {

        int householdsLoaded = loadHouseholds(
                householdFile, householdService
        );

        int sheltersLoaded = loadShelters(
                shelterFile, shelterService
        );

        int requestsLoaded = loadRequests(
                requestFile, requestService, householdService
        );

        System.out.println("\n======================================");
        System.out.println("       SAMPLE DATA LOADED");
        System.out.println("======================================");
        System.out.println("Households loaded: " + householdsLoaded);
        System.out.println("Shelters loaded:   " + sheltersLoaded);
        System.out.println("Requests loaded:   " + requestsLoaded);
        System.out.println("Total records:     "
                + (householdsLoaded + sheltersLoaded + requestsLoaded));
        System.out.println("======================================\n");
    }

    private static int loadHouseholds(
            String filePath,
            HouseholdService service
    ) throws IOException {

        int count = 0;

        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(filePath), StandardCharsets.UTF_8)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (lineNumber == 1 || line.trim().isEmpty()) {
                    continue;
                }

                List<String> fields = parseCsvLine(line);

                if (fields.size() != 6) {
                    throw new IOException(
                            "Invalid household CSV at line " + lineNumber
                    );
                }

                Household household = new Household(
                        fields.get(0).trim(),
                        fields.get(1).trim(),
                        Integer.parseInt(fields.get(2).trim()),
                        Integer.parseInt(fields.get(3).trim()),
                        fields.get(4).trim(),
                        fields.get(5).trim()
                );

                if (!service.addHousehold(household)) {
                    throw new IOException(
                            "Could not add household at line " + lineNumber
                    );
                }

                count++;
            }
        }

        return count;
    }

    private static int loadShelters(
            String filePath,
            ShelterService service
    ) throws IOException {

        int count = 0;

        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(filePath), StandardCharsets.UTF_8)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (lineNumber == 1 || line.trim().isEmpty()) {
                    continue;
                }

                List<String> fields = parseCsvLine(line);

                if (fields.size() != 7) {
                    throw new IOException(
                            "Invalid shelter CSV at line " + lineNumber
                    );
                }

                Integer capacity = parseOptionalInteger(fields.get(3));
                Integer occupancy = parseOptionalInteger(fields.get(4));

                Shelter shelter = new Shelter(
                        fields.get(0).trim(),
                        fields.get(1).trim(),
                        fields.get(2).trim(),
                        capacity,
                        occupancy,
                        fields.get(5).trim(),
                        fields.get(6).trim()
                );

                if (!service.addShelter(shelter)) {
                    throw new IOException(
                            "Could not add shelter at line " + lineNumber
                    );
                }

                count++;
            }
        }

        return count;
    }

    private static int loadRequests(
            String filePath,
            EvacuationRequestService service,
            HouseholdService householdService
    ) throws IOException {

        int count = 0;

        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(filePath), StandardCharsets.UTF_8)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (lineNumber == 1 || line.trim().isEmpty()) {
                    continue;
                }

                List<String> fields = parseCsvLine(line);

                if (fields.size() != 7) {
                    throw new IOException(
                            "Invalid evacuation request CSV at line "
                                    + lineNumber
                    );
                }

                String requestId = fields.get(0).trim();
                String householdId = fields.get(1).trim();

                if (householdService.findById(householdId) == null) {
                    throw new IOException(
                            "Household " + householdId
                                    + " does not exist. Request: " + requestId
                    );
                }

                DisasterType disasterType =
                        parseDisasterType(fields.get(3));

                UrgencyLevel urgency = UrgencyLevel.valueOf(
                        fields.get(4).trim().toUpperCase(Locale.ROOT)
                );

                RequestStatus status = RequestStatus.valueOf(
                        fields.get(5).trim().toUpperCase(Locale.ROOT)
                );

                EvacuationRequest request = new EvacuationRequest(
                        requestId,
                        householdId,
                        fields.get(2).trim(),
                        disasterType,
                        urgency,
                        status,
                        fields.get(6).trim()
                );

                if (!service.addRequest(request)) {
                    throw new IOException(
                            "Could not add request at line " + lineNumber
                    );
                }

                count++;
            }
        }

        return count;
    }

    private static DisasterType parseDisasterType(String value) {

        String normalized = value.trim().toUpperCase(Locale.ROOT);

        if (normalized.equals("FLOODING")) {
            return DisasterType.FLOOD;
        }

        return DisasterType.valueOf(normalized);
    }

    private static Integer parseOptionalInteger(String value) {

        String trimmed = value.trim();

        if (trimmed.isEmpty()) {
            return null;
        }

        return Integer.parseInt(trimmed);
    }

    /*
     * Supports commas inside quoted CSV fields.
     * Example:
     * "A shelter, located in Umapad",Umapad
     */
    private static List<String> parseCsvLine(String line) {

        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();

        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char character = line.charAt(i);

            if (character == '"') {

                if (insideQuotes
                        && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {

                    currentField.append('"');
                    i++;

                } else {
                    insideQuotes = !insideQuotes;
                }

            } else if (character == ',' && !insideQuotes) {

                fields.add(currentField.toString());
                currentField.setLength(0);

            } else {
                currentField.append(character);
            }
        }

        fields.add(currentField.toString());

        return fields;
    }
}
