package app.rest.converter;

import app.models.Card;
import jakarta.persistence.AttributeConverter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CardSetConverter implements AttributeConverter<List<Card>, String> {

    @Override
    public String convertToDatabaseColumn(List<Card> cardSet) {
        if (cardSet == null || cardSet.isEmpty()) {
            return "";
        }
        return cardSet.stream()
                .map(Card::toString)
                .collect(Collectors.joining(","));
    }

    @Override
    public List<Card> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return null; // Return an empty set if dbData is null or empty
        }

        try {
            return Arrays.stream(dbData.split(","))
                    .map(Card::fromString)
                    .collect(Collectors.toList());
        } catch (IllegalArgumentException e) {
            // Log the error and handle it gracefully
            // Use your logging framework, e.g., logger.error("Failed to convert dbData to Card set: " + dbData, e);
            System.err.println("Failed to convert dbData to Card set: " + dbData);
            e.printStackTrace();
            return null;// Return an empty set if there's a conversion error
        }
    }
}
