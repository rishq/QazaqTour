package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rs9 {
    public static final rs9 Left;
    public static final rs9 Right;
    public static final /* synthetic */ rs9[] b;
    public static final /* synthetic */ yra c;

    static {
        rs9 rs9Var = new rs9("Left", 0);
        Left = rs9Var;
        rs9 rs9Var2 = new rs9("Right", 1);
        Right = rs9Var2;
        rs9[] rs9VarArr = {rs9Var, rs9Var2};
        b = rs9VarArr;
        c = new yra(rs9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rs9 valueOf(String str) {
        return (rs9) Enum.valueOf(rs9.class, str);
    }

    public static rs9[] values() {
        return (rs9[]) b.clone();
    }
}
