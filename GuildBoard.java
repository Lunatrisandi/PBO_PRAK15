import java.util.ArrayList;
import java.util.List;

public class GuildBoard {
    private List<GuildMember> members = new ArrayList<>();

    public void addMember(GuildMember m) {
        members.add(m);
    }

    public void terbitkanMisi(String namaMisi) {
        LoggerSingleton.getInstance().catat("Misi baru diterbitkan: " + namaMisi);
        for (GuildMember m : members) {
            m.terimaMisi(namaMisi);
        }
    }
}
