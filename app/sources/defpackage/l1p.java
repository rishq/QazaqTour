package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l1p {
    public static final l1p Park;
    public static final l1p Trail;
    public static final /* synthetic */ l1p[] b;
    public static final /* synthetic */ yra c;

    static {
        l1p l1pVar = new l1p("Trail", 0);
        Trail = l1pVar;
        l1p l1pVar2 = new l1p("Park", 1);
        Park = l1pVar2;
        l1p[] l1pVarArr = {l1pVar, l1pVar2};
        b = l1pVarArr;
        c = new yra(l1pVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static l1p valueOf(String str) {
        return (l1p) Enum.valueOf(l1p.class, str);
    }

    public static l1p[] values() {
        return (l1p[]) b.clone();
    }
}
