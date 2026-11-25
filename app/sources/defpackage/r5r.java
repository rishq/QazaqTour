package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r5r {
    public static final r5r PrioritizeBraze;
    public static final r5r PrioritizeNative;
    public static final /* synthetic */ r5r[] b;
    public static final /* synthetic */ yra c;

    static {
        r5r r5rVar = new r5r("PrioritizeBraze", 0);
        PrioritizeBraze = r5rVar;
        r5r r5rVar2 = new r5r("PrioritizeNative", 1);
        PrioritizeNative = r5rVar2;
        r5r[] r5rVarArr = {r5rVar, r5rVar2};
        b = r5rVarArr;
        c = new yra(r5rVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static r5r valueOf(String str) {
        return (r5r) Enum.valueOf(r5r.class, str);
    }

    public static r5r[] values() {
        return (r5r[]) b.clone();
    }
}
