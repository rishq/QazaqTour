package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class si20 {
    public static final si20 Active;
    public static final si20 Deleted;
    public static final si20 Pending;
    public static final si20 Unknown;
    public static final /* synthetic */ si20[] b;
    public static final /* synthetic */ yra c;

    static {
        si20 si20Var = new si20("Pending", 0);
        Pending = si20Var;
        si20 si20Var2 = new si20("Active", 1);
        Active = si20Var2;
        si20 si20Var3 = new si20("Deleted", 2);
        Deleted = si20Var3;
        si20 si20Var4 = new si20("Unknown", 3);
        Unknown = si20Var4;
        si20[] si20VarArr = {si20Var, si20Var2, si20Var3, si20Var4};
        b = si20VarArr;
        c = new yra(si20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static si20 valueOf(String str) {
        return (si20) Enum.valueOf(si20.class, str);
    }

    public static si20[] values() {
        return (si20[]) b.clone();
    }
}
