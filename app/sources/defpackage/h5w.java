package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h5w {
    public static final h5w START;
    public static final h5w STOP;
    public static final h5w STOP_AND_RESET_REPLAY_CACHE;
    public static final /* synthetic */ h5w[] b;
    public static final /* synthetic */ yra c;

    static {
        h5w h5wVar = new h5w("START", 0);
        START = h5wVar;
        h5w h5wVar2 = new h5w("STOP", 1);
        STOP = h5wVar2;
        h5w h5wVar3 = new h5w("STOP_AND_RESET_REPLAY_CACHE", 2);
        STOP_AND_RESET_REPLAY_CACHE = h5wVar3;
        h5w[] h5wVarArr = {h5wVar, h5wVar2, h5wVar3};
        b = h5wVarArr;
        c = new yra(h5wVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static h5w valueOf(String str) {
        return (h5w) Enum.valueOf(h5w.class, str);
    }

    public static h5w[] values() {
        return (h5w[]) b.clone();
    }
}
