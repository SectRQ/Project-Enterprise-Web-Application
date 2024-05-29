package app.rest.converter;

import app.models.Card;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Converter
public class CardSetConverter implements AttributeConverter<List<Card>, String> {

    @Override
    public String convertToDatabaseColumn(List<Card> cardSet) {
        if (cardSet != null) {
            return cardSet.stream()
                    .map(Card::toString)
                    .collect(Collectors.joining(","));
        } else {
            return null;
        }
    }

    @Override
    public List<Card> convertToEntityAttribute(String dbData) {
        if (dbData != null) {
            return Arrays.stream(dbData.split(","))
                    .map(Card::fromString)
                    .collect(Collectors.toList());  // Convert to List<Card> instead of Set<Card>
        } else {
            return null;
        }
    }
}