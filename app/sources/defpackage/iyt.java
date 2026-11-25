package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iyt {
    public static final iyt PATH;
    public static final iyt QUERY;
    public static final /* synthetic */ iyt[] b;
    public static final /* synthetic */ yra c;

    static {
        iyt iytVar = new iyt("PATH", 0);
        PATH = iytVar;
        iyt iytVar2 = new iyt("QUERY", 1);
        QUERY = iytVar2;
        iyt[] iytVarArr = {iytVar, iytVar2};
        b = iytVarArr;
        c = new yra(iytVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static iyt valueOf(String str) {
        return (iyt) Enum.valueOf(iyt.class, str);
    }

    public static iyt[] values() {
        return (iyt[]) b.clone();
    }
}
