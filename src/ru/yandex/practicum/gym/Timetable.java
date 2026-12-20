package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        TreeMap<TimeOfDay, List<TrainingSession>> sessionsForTime = timetable.get(trainingSession.getDayOfWeek());
        if (sessionsForTime == null) {
            sessionsForTime = new TreeMap<>();
            timetable.put(trainingSession.getDayOfWeek(), sessionsForTime);
        }

        List<TrainingSession> trainingSessions = sessionsForTime.get(trainingSession.getTimeOfDay());
        if (trainingSessions == null) {
            trainingSessions = new ArrayList<>();
            sessionsForTime.put(trainingSession.getTimeOfDay(), trainingSessions);
        }
        trainingSessions.add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> sessionsForTime = timetable.get(dayOfWeek);

        if (sessionsForTime == null) {
            return new ArrayList<>();
        }

        List<TrainingSession> result = new ArrayList<>();
        for (List<TrainingSession> sessions : sessionsForTime.values()) {
            result.addAll(sessions);
        }
        return result;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> sessionsForTime =  timetable.get(dayOfWeek);

        if (sessionsForTime == null) {
            return new ArrayList<>();
        }

        return sessionsForTime.getOrDefault(timeOfDay, new ArrayList<>());
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        HashMap<Coach, Integer> coachCounters = new HashMap<>();

        for (TreeMap<TimeOfDay, List<TrainingSession>> sessionsByTime : timetable.values()) {
            for (List<TrainingSession> sessions : sessionsByTime.values()) {
                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();
                    coachCounters.put(coach, coachCounters.getOrDefault(coach, 0) + 1);
                }
            }
        }

        List<CounterOfTrainings> coaches = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : coachCounters.entrySet()) {
            coaches.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }

        Collections.sort(coaches);
        return coaches;
    }
}
