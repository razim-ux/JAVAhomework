package hw38;

public class Task3 {
    public static void main(String[] args) {
        Runner[] runners = {
                new Runner("Артур", new int[]{3, 4, 4}),
                new Runner("Иван", new int[]{3, 5, 7}),
                new Runner("Леха", new int[]{8, 6, 4})
        };
        Runner bestRunner = runners[0];
        for (Runner runner : runners) {
            if (runner.averageLap() < bestRunner.averageLap()) {
                bestRunner = runner;
            }
        }

        System.out.println("Лучший бегун по среднему времени: " + bestRunner.name);
    }

    public static class Runner {
        String name;
        int[] lapTimes;

        Runner(String name, int[] lapTimes) {
            this.name = name;
            this.lapTimes = lapTimes;
        }

        double averageLap() {
            int sum = 0;
            for (int runner : lapTimes) {
                sum += runner;
            }
            return (double) sum / lapTimes.length;
        }

        public int bestLap() {
            int minTime = lapTimes[0];
            for (int time : lapTimes) {
                if (time < minTime) {
                    minTime = time;
                }
            }
            return minTime;
        }

        public boolean hasSlowLap() {
            for (int time : lapTimes) {
                if (time > 90) {
                    return true;
                }
            }
            return false;
        }

    }
}
