package com.greencity.api.utils;

import com.greencity.api.models.events.AddEventRequestDto;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

public final class EventTestData {

    private EventTestData() {
    }

    public static AddEventRequestDto validEvent() {
        ZonedDateTime start = ZonedDateTime.now(ZoneOffset.UTC)
                .plusDays(7)
                .withSecond(0)
                .withNano(0);
        ZonedDateTime finish = start.plusHours(2);

        AddEventRequestDto.DateLocationDto dateLocation = AddEventRequestDto.DateLocationDto.builder()
                .startDate(start.toString())
                .finishDate(finish.toString())
                .onlineLink("https://www.greencity.cx.ua/#/greenCity/events/create-update-event")
                .build();

        return AddEventRequestDto.builder()
                .title("Auto test event " + UUID.randomUUID().toString().substring(0, 8))
                .description("<p>Description for automated API test, long enough</p>")
                .open(true)
                .tags(List.of("Economic"))
                .datesLocations(List.of(dateLocation))
                .build();
    }
}
