package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tz6 {
    public static final tz6 EndTimeUpdate;
    public static final tz6 Exit;
    public static final tz6 ShareLink;
    public static final tz6 TurnOff;
    public static final /* synthetic */ tz6[] b;
    public static final /* synthetic */ yra c;

    static {
        tz6 tz6Var = new tz6("ShareLink", 0);
        ShareLink = tz6Var;
        tz6 tz6Var2 = new tz6("EndTimeUpdate", 1);
        EndTimeUpdate = tz6Var2;
        tz6 tz6Var3 = new tz6("TurnOff", 2);
        TurnOff = tz6Var3;
        tz6 tz6Var4 = new tz6("Exit", 3);
        Exit = tz6Var4;
        tz6[] tz6VarArr = {tz6Var, tz6Var2, tz6Var3, tz6Var4};
        b = tz6VarArr;
        c = new yra(tz6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static tz6 valueOf(String str) {
        return (tz6) Enum.valueOf(tz6.class, str);
    }

    public static tz6[] values() {
        return (tz6[]) b.clone();
    }
}
