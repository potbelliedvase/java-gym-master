package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        if (timetable.containsKey(trainingSession.getDayOfWeek())) {
            TreeMap<TimeOfDay, List<TrainingSession>> sessionsForTime = timetable.get(trainingSession.getDayOfWeek());
            List<TrainingSession> trainingSessions;

            if (sessionsForTime.containsKey(trainingSession.getTimeOfDay())) {
                trainingSessions = sessionsForTime.get(trainingSession.getTimeOfDay());
                trainingSessions.add(trainingSession);
            } else {
                trainingSessions = new ArrayList<>();
                trainingSessions.add(trainingSession);
                sessionsForTime.put(trainingSession.getTimeOfDay(), trainingSessions);
            }
        } else {
            TreeMap<TimeOfDay, List<TrainingSession>> sessionsForTime = new TreeMap<>();
            List<TrainingSession> trainingSessions = new ArrayList<>();

            trainingSessions.add(trainingSession);
            sessionsForTime.put(trainingSession.getTimeOfDay(), trainingSessions);
            timetable.put(trainingSession.getDayOfWeek(), sessionsForTime);
        }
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

        Comparator<CounterOfTrainings> comparator = new Comparator<>() {
            @Override
            public int compare(CounterOfTrainings o1, CounterOfTrainings o2) {
                return Integer.compare(o2.getCount(), o1.getCount());
            }
        };
        coaches.sort(comparator);
        return coaches;
    }
}
