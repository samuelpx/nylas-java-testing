package com.nylas.examples;

import com.nylas.NylasClient;
import com.nylas.models.*;
import okhttp3.OkHttpClient;

public class UpdateEventExample {
    public static void main(String[] args) {
        try {
            // Initialize the Nylas client
            NylasClient nylas = new NylasClient(
                "YOUR_API_KEY",
                new OkHttpClient.Builder(),
                "https://api.us.nylas.com"
            );

            // Replace with your actual values
            String grantId = "YOUR_GRANT_ID";
            String eventId = "YOUR_EVENT_ID";
            String calendarId = "YOUR_CALENDAR_ID";

            // Simple event update - only update title, description and location
            UpdateEventRequest updateRequest = new UpdateEventRequest(
                null,                             // whenObj (keep existing time)
                "Updated Meeting Title",          // title
                "Updated meeting description",    // description
                "New Conference Room",            // location
                null,                             // participants (keep existing)
                true,                             // busy
                null,                             // conferencing (keep existing)
                null,                             // reminders (keep existing)
                null,                             // metadata (keep existing)
                null,                             // recurrence (keep existing)
                null,                             // calendarId (using query param instead)
                null,                             // readOnly
                null,                             // visibility
                null,                             // capacity
                null,                             // hideParticipant
                null                              // notetaker
            );

            UpdateEventQueryParams queryParams = new UpdateEventQueryParams(
                calendarId,
                true  // notify participants
            );

            // Update the event
            Response<Event> response = nylas.events().update(grantId, eventId, updateRequest, queryParams);

            System.out.println("✅ Event updated successfully!");
            System.out.println("Updated event ID: " + response.getData().getId());
            System.out.println("New title: " + response.getData().getTitle());

        } catch (NylasApiError e) {
            System.out.println("❌ API Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}