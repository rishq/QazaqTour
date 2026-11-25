package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l0n {
    public static final l0n CONNECTED;
    public static final l0n METERED;
    public static final l0n NOT_REQUIRED;
    public static final l0n NOT_ROAMING;
    public static final l0n TEMPORARILY_UNMETERED;
    public static final l0n UNMETERED;
    public static final /* synthetic */ l0n[] b;

    static {
        l0n l0nVar = new l0n("NOT_REQUIRED", 0);
        NOT_REQUIRED = l0nVar;
        l0n l0nVar2 = new l0n("CONNECTED", 1);
        CONNECTED = l0nVar2;
        l0n l0nVar3 = new l0n("UNMETERED", 2);
        UNMETERED = l0nVar3;
        l0n l0nVar4 = new l0n("NOT_ROAMING", 3);
        NOT_ROAMING = l0nVar4;
        l0n l0nVar5 = new l0n("METERED", 4);
        METERED = l0nVar5;
        l0n l0nVar6 = new l0n("TEMPORARILY_UNMETERED", 5);
        TEMPORARILY_UNMETERED = l0nVar6;
        b = new l0n[]{l0nVar, l0nVar2, l0nVar3, l0nVar4, l0nVar5, l0nVar6};
    }

    public static l0n valueOf(String str) {
        return (l0n) Enum.valueOf(l0n.class, str);
    }

    public static l0n[] values() {
        return (l0n[]) b.clone();
    }
}
