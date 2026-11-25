package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f25 {
    public static final e25 Companion;
    public static final f25 OneLine;
    public static final f25 ThreeLines;
    public static final f25 TwoLines;
    public static final /* synthetic */ f25[] b;
    public static final /* synthetic */ yra c;

    static {
        f25 f25Var = new f25("OneLine", 0);
        OneLine = f25Var;
        f25 f25Var2 = new f25("TwoLines", 1);
        TwoLines = f25Var2;
        f25 f25Var3 = new f25("ThreeLines", 2);
        ThreeLines = f25Var3;
        f25[] f25VarArr = {f25Var, f25Var2, f25Var3};
        b = f25VarArr;
        c = new yra(f25VarArr);
        Companion = new e25();
    }

    public static wra getEntries() {
        return c;
    }

    public static f25 valueOf(String str) {
        return (f25) Enum.valueOf(f25.class, str);
    }

    public static f25[] values() {
        return (f25[]) b.clone();
    }
}
