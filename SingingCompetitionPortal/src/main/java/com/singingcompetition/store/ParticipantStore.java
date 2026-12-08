package com.singingcompetition.store;

import com.singingcompetition.model.Participant;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * In-memory storage manager for participant data.
 * Demonstrates thread-safe data operations using Java Collections (ArrayList)
 * without requiring an external database, fulfilling CLO3 requirements.
 */
public class ParticipantStore {

    // Central in-memory list storing all registered participants
    private static final List<Participant> participants = new ArrayList<>();

    // Numeric sequence counter for generating distinct Registration IDs (e.g., SC001, SC002)
    private static int idSequence = 1;

    // Static block to preload demo participants for academic evaluation and testing
    static {
        seedSampleData();
    }

    private static synchronized void seedSampleData() {
        participants.add(new Participant(
            "SC001", "Ankita Chanda", 21, "Female", 
            "ankita.chanda@college.edu", "9876543210", "Kolkata, West Bengal", 
            "Classical", "Advanced", "Bengali / Hindi", "Raga Bhairavi Classical", 
            "2026-10-01 10:30 AM"
        ));
        participants.add(new Participant(
            "SC002", "Rahul Sharma", 23, "Male", 
            "rahul.sharma@example.com", "9812345678", "New Delhi, India", 
            "Solo", "Intermediate", "Hindi", "Bollywood Melody", 
            "2026-10-02 02:15 PM"
        ));
        participants.add(new Participant(
            "SC003", "Priya Patel", 19, "Female", 
            "priya.patel@example.com", "9765432190", "Ahmedabad, Gujarat", 
            "Western", "Advanced", "English", "Acoustic Pop Vocal", 
            "2026-10-03 11:45 AM"
        ));
        participants.add(new Participant(
            "SC004", "Vikram Sen", 22, "Male", 
            "vikram.sen@example.com", "9654321098", "Guwahati, Assam", 
            "Folk", "Intermediate", "Assamese / Hindi", "Bihu & Traditional Folk", 
            "2026-10-04 04:00 PM"
        ));
        participants.add(new Participant(
            "SC005", "Aarav & Meera", 20, "Other", 
            "aarav.duet@example.com", "9543210987", "Mumbai, Maharashtra", 
            "Duet", "Advanced", "Hindi / English", "Harmonic Duet Medley", 
            "2026-10-05 01:20 PM"
        ));
        idSequence = 6;
    }

    /**
     * Generates the next sequential registration ID formatted as SC001, SC002, etc.
     */
    public static synchronized String generateNextId() {
        String nextId = String.format("SC%03d", idSequence);
        idSequence++;
        return nextId;
    }

    /**
     * Adds a newly registered participant to the in-memory ArrayList.
     */
    public static synchronized void addParticipant(Participant participant) {
        if (participant != null) {
            if (participant.getRegistrationTime() == null || participant.getRegistrationTime().isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm a");
                participant.setRegistrationTime(sdf.format(new Date()));
            }
            participants.add(participant);
        }
    }

    /**
     * Returns a copy of all participants stored in the list.
     */
    public static synchronized List<Participant> getAllParticipants() {
        return new ArrayList<>(participants);
    }

    /**
     * Finds a single participant by exact Registration ID (case-insensitive).
     */
    public static synchronized Participant findById(String registrationId) {
        if (registrationId == null || registrationId.trim().isEmpty()) {
            return null;
        }
        String cleanId = registrationId.trim().toUpperCase();
        for (Participant p : participants) {
            if (p.getRegistrationId().equalsIgnoreCase(cleanId)) {
                return p;
            }
        }
        return null;
    }

    /**
     * Searches participants by Registration ID or Name (case-insensitive substring match).
     */
    public static synchronized List<Participant> search(String query) {
        List<Participant> results = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            return results;
        }
        String cleanQuery = query.trim().toLowerCase();
        for (Participant p : participants) {
            boolean matchesId = p.getRegistrationId() != null && 
                                p.getRegistrationId().toLowerCase().contains(cleanQuery);
            boolean matchesName = p.getName() != null && 
                                  p.getName().toLowerCase().contains(cleanQuery);
            if (matchesId || matchesName) {
                results.add(p);
            }
        }
        return results;
    }

    /**
     * Filters participants by category (e.g. Solo, Duet, Classical, Western, Folk).
     */
    public static synchronized List<Participant> filterByCategory(String category) {
        List<Participant> results = new ArrayList<>();
        if (category == null || category.trim().isEmpty() || category.equalsIgnoreCase("All")) {
            return getAllParticipants();
        }
        String cleanCategory = category.trim().toLowerCase();
        for (Participant p : participants) {
            if (p.getCategory() != null && p.getCategory().toLowerCase().equals(cleanCategory)) {
                results.add(p);
            }
        }
        return results;
    }

    /**
     * Returns total count of all registered participants.
     */
    public static synchronized int getTotalCount() {
        return participants.size();
    }

    /**
     * Counts the number of participants registered under a specific singing category.
     */
    public static synchronized int getCountByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            return 0;
        }
        int count = 0;
        for (Participant p : participants) {
            if (p.getCategory() != null && p.getCategory().equalsIgnoreCase(category.trim())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Resets data to initial state (useful for lab demonstrations and testing).
     */
    public static synchronized void reset() {
        participants.clear();
        seedSampleData();
    }
}
