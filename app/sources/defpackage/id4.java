package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class id4 {
    public static final id4 Active;
    public static final id4 Ended;
    public static final id4 Upcoming;
    public static final /* synthetic */ id4[] b;
    public static final /* synthetic */ yra c;

    static {
        id4 id4Var = new id4("Upcoming", 0);
        Upcoming = id4Var;
        id4 id4Var2 = new id4("Active", 1);
        Active = id4Var2;
        id4 id4Var3 = new id4("Ended", 2);
        Ended = id4Var3;
        id4[] id4VarArr = {id4Var, id4Var2, id4Var3};
        b = id4VarArr;
        c = new yra(id4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static id4 valueOf(String str) {
        return (id4) Enum.valueOf(id4.class, str);
    }

    public static id4[] values() {
        return (id4[]) b.clone();
    }
}
