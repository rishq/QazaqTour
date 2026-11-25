package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class je1 {
    public static final je1 BoundReached;
    public static final je1 Finished;
    public static final /* synthetic */ je1[] b;
    public static final /* synthetic */ yra c;

    static {
        je1 je1Var = new je1("BoundReached", 0);
        BoundReached = je1Var;
        je1 je1Var2 = new je1("Finished", 1);
        Finished = je1Var2;
        je1[] je1VarArr = {je1Var, je1Var2};
        b = je1VarArr;
        c = new yra(je1VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static je1 valueOf(String str) {
        return (je1) Enum.valueOf(je1.class, str);
    }

    public static je1[] values() {
        return (je1[]) b.clone();
    }
}
