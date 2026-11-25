package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hb00 {
    public static final hb00 Closed;
    public static final hb00 Completed;
    public static final hb00 Default;
    public static final hb00 Saved;
    public static final /* synthetic */ hb00[] b;
    public static final /* synthetic */ yra c;

    static {
        hb00 hb00Var = new hb00("Default", 0);
        Default = hb00Var;
        hb00 hb00Var2 = new hb00("Saved", 1);
        Saved = hb00Var2;
        hb00 hb00Var3 = new hb00("Completed", 2);
        Completed = hb00Var3;
        hb00 hb00Var4 = new hb00("Closed", 3);
        Closed = hb00Var4;
        hb00[] hb00VarArr = {hb00Var, hb00Var2, hb00Var3, hb00Var4};
        b = hb00VarArr;
        c = new yra(hb00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static hb00 valueOf(String str) {
        return (hb00) Enum.valueOf(hb00.class, str);
    }

    public static hb00[] values() {
        return (hb00[]) b.clone();
    }
}
