package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q1h {
    public static final q1h Free;
    public static final q1h OwnsPlus;
    public static final /* synthetic */ q1h[] b;
    public static final /* synthetic */ yra c;

    static {
        q1h q1hVar = new q1h("Free", 0);
        Free = q1hVar;
        q1h q1hVar2 = new q1h("OwnsPlus", 1);
        OwnsPlus = q1hVar2;
        q1h[] q1hVarArr = {q1hVar, q1hVar2};
        b = q1hVarArr;
        c = new yra(q1hVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static q1h valueOf(String str) {
        return (q1h) Enum.valueOf(q1h.class, str);
    }

    public static q1h[] values() {
        return (q1h[]) b.clone();
    }
}
