package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dee {
    public static final dee PostLaunch;
    public static final dee PreLaunch;
    public static final /* synthetic */ dee[] b;
    public static final /* synthetic */ yra c;

    static {
        dee deeVar = new dee("PreLaunch", 0);
        PreLaunch = deeVar;
        dee deeVar2 = new dee("PostLaunch", 1);
        PostLaunch = deeVar2;
        dee[] deeVarArr = {deeVar, deeVar2};
        b = deeVarArr;
        c = new yra(deeVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static dee valueOf(String str) {
        return (dee) Enum.valueOf(dee.class, str);
    }

    public static dee[] values() {
        return (dee[]) b.clone();
    }
}
