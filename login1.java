import java.util.*;

public class VotingSystem {

    private final Map<String, Integer> candidates = new LinkedHashMap<>();
    private final Set<String> voters = new HashSet<>();

    public void addCandidate(String name) {
        if (candidates.containsKey(name)) {
            System.out.println("Candidate already exists: " + name);
            return;
        }
        candidates.put(name, 0);
        System.out.println("Candidate added: " + name);
    }

    public void castVote(String voterId, String candidate) {
        if (voters.contains(voterId)) {
            System.out.println("Error: voter " + voterId + " has already voted.");
            return;
        }
        if (!candidates.containsKey(candidate)) {
            System.out.println("Error: candidate '" + candidate + "' not found.");
            return;
        }
        candidates.put(candidate, candidates.get(candidate) + 1);
        voters.add(voterId);
        System.out.println("Vote recorded for " + candidate + ".");
    }

    public void showResults() {
        if (candidates.isEmpty()) {
            System.out.println("No candidates registered.");
            return;
        }
        int total = voters.size();
        System.out.println("\n--- Results ---");
        for (Map.Entry<String, Integer> entry : candidates.entrySet()) {
            int votes = entry.getValue();
            double pct = total == 0 ? 0 : (votes * 100.0) / total;
            System.out.printf("%-15s %5d votes (%.1f%%)%n", entry.getKey(), votes, pct);
        }
        System.out.println("Total votes: " + total);
        declareWinner();
    }

    private void declareWinner() {
        int max = -1;
        List<String> leaders = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : candidates.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                leaders.clear();
                leaders.add(entry.getKey());
            } else if (entry.getValue() == max) {
                leaders.add(entry.getKey());
            }
        }
        if (max == 0) {
            System.out.println("No votes cast yet.");
        } else if (leaders.size() == 1) {
            System.out.println("Winner: " + leaders.get(0));
        } else {
            System.out.println("Tie between: " + String.join(", ", leaders));
        }
    }

    public static void main(String[] args) {
        VotingSystem system = new VotingSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add candidate");
            System.out.println("2. Cast vote");
            System.out.println("3. Show results");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Candidate name: ");
                    system.addCandidate(sc.nextLine().trim());
                    break;
                case "2":
                    System.out.print("Voter ID: ");
                    String voterId = sc.nextLine().trim();
                    System.out.print("Candidate name: ");
                    String candidate = sc.nextLine().trim();
                    system.castVote(voterId, candidate);
                    break;
                case "3":
                    system.showResults();
                    break;
                case "4":
                    System.out.println("Exiting. Goodbye.");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }
}
