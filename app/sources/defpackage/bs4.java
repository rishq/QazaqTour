package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bs4 {
    public static final bs4 FNC_1;
    public static final bs4 ONE_DIGIT;
    public static final bs4 TWO_DIGITS;
    public static final bs4 UNCODABLE;
    public static final /* synthetic */ bs4[] b;

    static {
        bs4 bs4Var = new bs4("UNCODABLE", 0);
        UNCODABLE = bs4Var;
        bs4 bs4Var2 = new bs4("ONE_DIGIT", 1);
        ONE_DIGIT = bs4Var2;
        bs4 bs4Var3 = new bs4("TWO_DIGITS", 2);
        TWO_DIGITS = bs4Var3;
        bs4 bs4Var4 = new bs4("FNC_1", 3);
        FNC_1 = bs4Var4;
        b = new bs4[]{bs4Var, bs4Var2, bs4Var3, bs4Var4};
    }

    public static bs4 valueOf(String str) {
        return (bs4) Enum.valueOf(bs4.class, str);
    }

    public static bs4[] values() {
        return (bs4[]) b.clone();
    }
}
