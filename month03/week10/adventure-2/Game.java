import java.util.ArrayList;

/**
 * Game — iCode кампусын текст адал явдал.
 * Өрөөнүүдийг үүсгэж холбоно, тоглогч аль өрөөнд байгаа, цүнхэнд юу байгааг санана.
 */
public class Game {
    private Room currentRoom;
    private Parser parser;
    private ArrayList<Item> bag;

    /** Газрын зургийг үүсгээд гудамжнаас эхэлнэ. */
    public Game() {
        Room outside = new Room("гудамжинд");
        Room lobby = new Room("iCode Академийн лоббид");
        Room classroom = new Room("ангид");
        Room lab = new Room("компьютерын лабораторид");
        Room library = new Room("номын санд");
        Room cafe = new Room("цайны газарт");

        outside.setExit("east", lobby);
        lobby.setExit("west", outside);
        lobby.setExit("north", classroom);
        lobby.setExit("east", lab);
        lobby.setExit("south", cafe);
        classroom.setExit("south", lobby);
        classroom.setExit("east", library);
        lab.setExit("west", lobby);
        library.setExit("west", classroom);
        cafe.setExit("north", lobby);

        classroom.addItem(new Item("ном"));
        classroom.addItem(new Item("маркер"));
        lab.addItem(new Item("ноутбук"));
        cafe.addItem(new Item("түлхүүр"));

        currentRoom = outside;
        parser = new Parser();
        bag = new ArrayList<>();
    }

    /** Одоо байгаа өрөө. */
    public Room getCurrentRoom() {
        return currentRoom;
    }

    /** direction зүгт явна; гарц байвал шинэ өрөөний урт тайлбар, үгүй бол "Тэр зүгт гарц алга!". */
    public String goRoom(String direction) {
        Room next = currentRoom.getExit(direction);
        if (next == null) {
            return "Тэр зүгт гарц алга!";
        }
        currentRoom = next;
        return currentRoom.getLongDescription();
    }

    /** Тоглогчийн бичсэн мөрийг гүйцэтгээд хариуг буцаана. */
    public String play(String line) {
        return processCommand(parser.parse(line));
    }

    /** name нэртэй эд зүйл цүнхэнд байвал true. */
    public boolean carries(String name) {
        for (Item item : bag) {
            if (item.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * name нэртэй эд зүйлийг өрөөнөөс цүнхэнд хийнэ: "Авлаа: ном"; байхгүй бол "Энд тийм зүйл алга!".
     * TODO: currentRoom.removeItem; null бол алга, үгүй бол bag-д нэм.
     */
    public String takeItem(String name) {
        return "";
    }

    /**
     * Командын эхний үгээр go, look, take, quit-ийн аль нэгийг хийнэ.
     * TODO: эхлээд null-ийг шалга, дараа нь үг бүрийг equals-ээр.
     */
    public String processCommand(Command command) {
        return "";
    }
}
