package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d15 {
    public static final d15 INITIAL;
    public static final d15 OTHER;
    public static final d15 RECEIVER;
    public static final /* synthetic */ d15[] b;
    public static final /* synthetic */ yra c;

    static {
        d15 d15Var = new d15("INITIAL", 0);
        INITIAL = d15Var;
        d15 d15Var2 = new d15("RECEIVER", 1);
        RECEIVER = d15Var2;
        d15 d15Var3 = new d15("OTHER", 2);
        OTHER = d15Var3;
        d15[] d15VarArr = {d15Var, d15Var2, d15Var3};
        b = d15VarArr;
        c = new yra(d15VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static d15 valueOf(String str) {
        return (d15) Enum.valueOf(d15.class, str);
    }

    public static d15[] values() {
        return (d15[]) b.clone();
    }
}
