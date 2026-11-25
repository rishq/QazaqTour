package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class blj {
    public static final blj Immediately;
    public static final blj OnIterationFinish;
    public static final /* synthetic */ blj[] b;
    public static final /* synthetic */ yra c;

    static {
        blj bljVar = new blj("Immediately", 0);
        Immediately = bljVar;
        blj bljVar2 = new blj("OnIterationFinish", 1);
        OnIterationFinish = bljVar2;
        blj[] bljVarArr = {bljVar, bljVar2};
        b = bljVarArr;
        c = new yra(bljVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static blj valueOf(String str) {
        return (blj) Enum.valueOf(blj.class, str);
    }

    public static blj[] values() {
        return (blj[]) b.clone();
    }
}
