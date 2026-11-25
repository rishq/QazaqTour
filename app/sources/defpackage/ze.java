package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ze {
    public static final ze Created;
    public static final ze Destroyed;
    public static final ze Paused;
    public static final ze Resumed;
    public static final ze Started;
    public static final ze Stopped;
    public static final /* synthetic */ ze[] b;
    public static final /* synthetic */ yra c;

    static {
        ze zeVar = new ze("Created", 0);
        Created = zeVar;
        ze zeVar2 = new ze("Started", 1);
        Started = zeVar2;
        ze zeVar3 = new ze("Resumed", 2);
        Resumed = zeVar3;
        ze zeVar4 = new ze("Paused", 3);
        Paused = zeVar4;
        ze zeVar5 = new ze("Stopped", 4);
        Stopped = zeVar5;
        ze zeVar6 = new ze("Destroyed", 5);
        Destroyed = zeVar6;
        ze[] zeVarArr = {zeVar, zeVar2, zeVar3, zeVar4, zeVar5, zeVar6};
        b = zeVarArr;
        c = new yra(zeVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ze valueOf(String str) {
        return (ze) Enum.valueOf(ze.class, str);
    }

    public static ze[] values() {
        return (ze[]) b.clone();
    }
}
