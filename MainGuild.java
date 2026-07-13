public class MainGuild {
    public static void main(String[] args) {
        GuildBoard board = new GuildBoard();

        Hero h1 = new Hero("Arthur");
        Hero h2 = new Hero("Lancelot");
        Hero h3 = new Hero("Guinevere");

        board.addMember(h1);
        board.addMember(h2);
        board.addMember(h3);

        board.terbitkanMisi("Mengalahkan Naga Hitam");
    }
}
