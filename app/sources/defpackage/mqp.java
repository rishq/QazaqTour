package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mqp {
    public static final mqp Clockwise;
    public static final mqp CounterClockwise;
    public static final /* synthetic */ mqp[] b;
    public static final /* synthetic */ yra c;

    static {
        mqp mqpVar = new mqp("CounterClockwise", 0);
        CounterClockwise = mqpVar;
        mqp mqpVar2 = new mqp("Clockwise", 1);
        Clockwise = mqpVar2;
        mqp[] mqpVarArr = {mqpVar, mqpVar2};
        b = mqpVarArr;
        c = new yra(mqpVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mqp valueOf(String str) {
        return (mqp) Enum.valueOf(mqp.class, str);
    }

    public static mqp[] values() {
        return (mqp[]) b.clone();
    }
}
