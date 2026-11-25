package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j6s {
    public static final j6s Idle;
    public static final j6s Inactive;
    public static final j6s InactivePendingWork;
    public static final j6s PendingWork;
    public static final j6s ShutDown;
    public static final j6s ShuttingDown;
    public static final /* synthetic */ j6s[] b;
    public static final /* synthetic */ yra c;

    static {
        j6s j6sVar = new j6s("ShutDown", 0);
        ShutDown = j6sVar;
        j6s j6sVar2 = new j6s("ShuttingDown", 1);
        ShuttingDown = j6sVar2;
        j6s j6sVar3 = new j6s("Inactive", 2);
        Inactive = j6sVar3;
        j6s j6sVar4 = new j6s("InactivePendingWork", 3);
        InactivePendingWork = j6sVar4;
        j6s j6sVar5 = new j6s("Idle", 4);
        Idle = j6sVar5;
        j6s j6sVar6 = new j6s("PendingWork", 5);
        PendingWork = j6sVar6;
        j6s[] j6sVarArr = {j6sVar, j6sVar2, j6sVar3, j6sVar4, j6sVar5, j6sVar6};
        b = j6sVarArr;
        c = new yra(j6sVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static j6s valueOf(String str) {
        return (j6s) Enum.valueOf(j6s.class, str);
    }

    public static j6s[] values() {
        return (j6s[]) b.clone();
    }
}
