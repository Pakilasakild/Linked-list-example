public class Main {
    static LinkedList bookings = new LinkedList();

    public static Client[] todayClients(Dates today) {
        Client[] arrivalsToday = new Client[bookings.getListSize()];
        int c = 0;
        for (int i = 0; i < bookings.getListSize(); i++) {
            arrivalsToday[c] = bookings.findNode(today);
            bookings.deleteNthNode(arrivalsToday[c].getLocatedAt());
            c++;
        }
        for (int i = 0; i < c - 1; i++) {
            for (int j = 0; j < c - i - 1; j++) {
                if (arrivalsToday[j + 1].getArrive().equals(Dates.compareDate(arrivalsToday[j].getArrive(), arrivalsToday[j + 1].getArrive()))) {
                    Client temp = arrivalsToday[j];
                    arrivalsToday[j] = arrivalsToday[j + 1];
                    arrivalsToday[j + 1] = temp;
                }
            }
        }
        return arrivalsToday;
    }

    public static void main(String[] args) {
        Dates dateA = new Dates(5, 12, 2025);
        Dates dateB = new Dates(2, 1, 2026);
        Client client = new Client(1, "Paulius", dateA, dateB);
        bookings.newClient(client);

        Client[] arrivalsToday = todayClients(dateA);
    }
}