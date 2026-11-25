package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b2r {
    public static final b2r AfterInitialDuration;
    public static final b2r Immediate;
    public static final /* synthetic */ b2r[] b;
    public static final /* synthetic */ yra c;

    static {
        b2r b2rVar = new b2r("Immediate", 0);
        Immediate = b2rVar;
        b2r b2rVar2 = new b2r("AfterInitialDuration", 1);
        AfterInitialDuration = b2rVar2;
        b2r[] b2rVarArr = {b2rVar, b2rVar2};
        b = b2rVarArr;
        c = new yra(b2rVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static b2r valueOf(String str) {
        return (b2r) Enum.valueOf(b2r.class, str);
    }

    public static b2r[] values() {
        return (b2r[]) b.clone();
    }

    public final boolean isAfterInitialDuration() {
        return this == AfterInitialDuration;
    }

    public final boolean isImmediate() {
        return this == Immediate;
    }
}
