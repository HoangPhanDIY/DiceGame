package db;

import core.Entry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class HighScore {
    protected static HighScore hs = null;
    protected List<Entry> entries = new ArrayList<>();

    protected HighScore() {
    }

    public static HighScore getInstance() {
        return hs;
    }

    public static void setInstance(HighScore instance) {
        hs = instance;
    }

    public void add(Entry entry) {
        entries.add(entry);
        Collections.sort(entries);
    }

    public List<Entry> getEntries() {
        return Collections.unmodifiableList(entries);
    }

    public abstract void load();
    public abstract void save();
}