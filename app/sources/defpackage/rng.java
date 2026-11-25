package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rng {
    public static final rng Focused;
    public static final rng UnfocusedEmpty;
    public static final rng UnfocusedNotEmpty;
    public static final /* synthetic */ rng[] b;
    public static final /* synthetic */ yra c;

    static {
        rng rngVar = new rng("Focused", 0);
        Focused = rngVar;
        rng rngVar2 = new rng("UnfocusedEmpty", 1);
        UnfocusedEmpty = rngVar2;
        rng rngVar3 = new rng("UnfocusedNotEmpty", 2);
        UnfocusedNotEmpty = rngVar3;
        rng[] rngVarArr = {rngVar, rngVar2, rngVar3};
        b = rngVarArr;
        c = new yra(rngVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rng valueOf(String str) {
        return (rng) Enum.valueOf(rng.class, str);
    }

    public static rng[] values() {
        return (rng[]) b.clone();
    }
}
