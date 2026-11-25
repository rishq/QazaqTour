package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z1y {
    public static final z1y CANCELLED;
    public static final z1y COMPLETE;
    public static final z1y FAILED;
    public static final z1y INCOMPLETE;
    public static final z1y RUNNING;
    public static final /* synthetic */ z1y[] b;
    public static final /* synthetic */ yra c;

    static {
        z1y z1yVar = new z1y("RUNNING", 0);
        RUNNING = z1yVar;
        z1y z1yVar2 = new z1y("INCOMPLETE", 1);
        INCOMPLETE = z1yVar2;
        z1y z1yVar3 = new z1y("COMPLETE", 2);
        COMPLETE = z1yVar3;
        z1y z1yVar4 = new z1y("FAILED", 3);
        FAILED = z1yVar4;
        z1y z1yVar5 = new z1y("CANCELLED", 4);
        CANCELLED = z1yVar5;
        z1y[] z1yVarArr = {z1yVar, z1yVar2, z1yVar3, z1yVar4, z1yVar5};
        b = z1yVarArr;
        c = new yra(z1yVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static z1y valueOf(String str) {
        return (z1y) Enum.valueOf(z1y.class, str);
    }

    public static z1y[] values() {
        return (z1y[]) b.clone();
    }
}
