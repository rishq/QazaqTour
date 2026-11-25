package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v1y {
    public static final v1y CANCELLED;
    public static final v1y FAILED;
    public static final v1y SUCCEEDED;
    public static final v1y TIMED_OUT;
    public static final /* synthetic */ v1y[] b;
    public static final /* synthetic */ yra c;

    static {
        v1y v1yVar = new v1y("SUCCEEDED", 0);
        SUCCEEDED = v1yVar;
        v1y v1yVar2 = new v1y("FAILED", 1);
        FAILED = v1yVar2;
        v1y v1yVar3 = new v1y("CANCELLED", 2);
        CANCELLED = v1yVar3;
        v1y v1yVar4 = new v1y("TIMED_OUT", 3);
        TIMED_OUT = v1yVar4;
        v1y[] v1yVarArr = {v1yVar, v1yVar2, v1yVar3, v1yVar4};
        b = v1yVarArr;
        c = new yra(v1yVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static v1y valueOf(String str) {
        return (v1y) Enum.valueOf(v1y.class, str);
    }

    public static v1y[] values() {
        return (v1y[]) b.clone();
    }
}
