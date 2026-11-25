package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ur7 {
    public static final ur7 Empty;
    public static final ur7 FreeDraw;
    public static final ur7 SmartTap;
    public static final /* synthetic */ ur7[] b;
    public static final /* synthetic */ yra c;

    static {
        ur7 ur7Var = new ur7("FreeDraw", 0);
        FreeDraw = ur7Var;
        ur7 ur7Var2 = new ur7("SmartTap", 1);
        SmartTap = ur7Var2;
        ur7 ur7Var3 = new ur7("Empty", 2);
        Empty = ur7Var3;
        ur7[] ur7VarArr = {ur7Var, ur7Var2, ur7Var3};
        b = ur7VarArr;
        c = new yra(ur7VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ur7 valueOf(String str) {
        return (ur7) Enum.valueOf(ur7.class, str);
    }

    public static ur7[] values() {
        return (ur7[]) b.clone();
    }
}
