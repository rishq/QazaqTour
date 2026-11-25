package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i1r {
    public static final h1r Companion;
    public static final i1r Peak;
    public static final i1r Plus;
    public static final /* synthetic */ i1r[] b;
    public static final /* synthetic */ yra c;

    static {
        i1r i1rVar = new i1r("Plus", 0);
        Plus = i1rVar;
        i1r i1rVar2 = new i1r("Peak", 1);
        Peak = i1rVar2;
        i1r[] i1rVarArr = {i1rVar, i1rVar2};
        b = i1rVarArr;
        c = new yra(i1rVarArr);
        Companion = new h1r();
    }

    public static wra getEntries() {
        return c;
    }

    public static i1r valueOf(String str) {
        return (i1r) Enum.valueOf(i1r.class, str);
    }

    public static i1r[] values() {
        return (i1r[]) b.clone();
    }
}
