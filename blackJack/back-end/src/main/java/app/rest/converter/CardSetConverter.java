package app.rest.converter;

import app.models.Card;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Converter
public class CardSetConverter implements AttributeConverter<Set<Card>, String> {

    @Override
    public String convertToDatabaseColumn(Set<Card> cardSet) {
        if (cardSet != null) {
            return cardSet.stream()
                    .map(Card::toString)
                    .collect(Collectors.joining(","));
        } else {
            return null;
        }
    }

    @Override
    public Set<Card> convertToEntityAttribute(String dbData) {
        if (dbData != null) {
            return Arrays.stream(dbData.split(","))
                    .map(Card::fromString)
                    .collect(Collectors.toSet());  // Convert to Set<Card> instead of List<Card>
        } else {
            return new HashSet<>();  // Return an empty set instead of null
        }
    }
}