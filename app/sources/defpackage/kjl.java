package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kjl {
    public static final kjl RETRY;
    public static final kjl SETTINGS;
    public static final /* synthetic */ kjl[] b;
    public static final /* synthetic */ yra c;

    static {
        kjl kjlVar = new kjl("RETRY", 0);
        RETRY = kjlVar;
        kjl kjlVar2 = new kjl("SETTINGS", 1);
        SETTINGS = kjlVar2;
        kjl[] kjlVarArr = {kjlVar, kjlVar2};
        b = kjlVarArr;
        c = new yra(kjlVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kjl valueOf(String str) {
        return (kjl) Enum.valueOf(kjl.class, str);
    }

    public static kjl[] values() {
        return (kjl[]) b.clone();
    }
}
