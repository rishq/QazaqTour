package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o0a {
    public static final n0a Companion;
    public static final o0a DOWN;
    public static final o0a FLAT;
    public static final o0a UP;
    public static final /* synthetic */ o0a[] b;
    public static final /* synthetic */ yra c;

    static {
        o0a o0aVar = new o0a("UP", 0);
        UP = o0aVar;
        o0a o0aVar2 = new o0a("DOWN", 1);
        DOWN = o0aVar2;
        o0a o0aVar3 = new o0a("FLAT", 2);
        FLAT = o0aVar3;
        o0a[] o0aVarArr = {o0aVar, o0aVar2, o0aVar3};
        b = o0aVarArr;
        c = new yra(o0aVarArr);
        Companion = new n0a();
    }

    public static wra getEntries() {
        return c;
    }

    public static o0a valueOf(String str) {
        return (o0a) Enum.valueOf(o0a.class, str);
    }

    public static o0a[] values() {
        return (o0a[]) b.clone();
    }
}
