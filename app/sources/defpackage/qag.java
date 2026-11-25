package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qag {
    public static final qag Initialized;
    public static final qag Updated;
    public static final /* synthetic */ qag[] b;
    public static final /* synthetic */ yra c;

    static {
        qag qagVar = new qag("Initialized", 0);
        Initialized = qagVar;
        qag qagVar2 = new qag("Updated", 1);
        Updated = qagVar2;
        qag[] qagVarArr = {qagVar, qagVar2};
        b = qagVarArr;
        c = new yra(qagVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qag valueOf(String str) {
        return (qag) Enum.valueOf(qag.class, str);
    }

    public static qag[] values() {
        return (qag[]) b.clone();
    }
}
