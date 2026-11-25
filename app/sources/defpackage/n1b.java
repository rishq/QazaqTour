package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n1b {
    public static final n1b IGNORE;
    public static final n1b RESPECT_ALL;
    public static final n1b RESPECT_PERFORMANCE;
    public static final /* synthetic */ n1b[] b;
    public static final /* synthetic */ yra c;

    static {
        n1b n1bVar = new n1b("IGNORE", 0);
        IGNORE = n1bVar;
        n1b n1bVar2 = new n1b("RESPECT_PERFORMANCE", 1);
        RESPECT_PERFORMANCE = n1bVar2;
        n1b n1bVar3 = new n1b("RESPECT_ALL", 2);
        RESPECT_ALL = n1bVar3;
        n1b[] n1bVarArr = {n1bVar, n1bVar2, n1bVar3};
        b = n1bVarArr;
        c = new yra(n1bVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static n1b valueOf(String str) {
        return (n1b) Enum.valueOf(n1b.class, str);
    }

    public static n1b[] values() {
        return (n1b[]) b.clone();
    }
}
