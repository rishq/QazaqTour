package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cs4 {
    public static final cs4 PLAIN;
    public static final cs4 S256;
    public static final /* synthetic */ cs4[] b;

    static {
        cs4 cs4Var = new cs4("S256", 0);
        S256 = cs4Var;
        cs4 cs4Var2 = new cs4("PLAIN", 1);
        PLAIN = cs4Var2;
        b = new cs4[]{cs4Var, cs4Var2};
    }

    public static cs4 valueOf(String str) {
        str.getClass();
        return (cs4) Enum.valueOf(cs4.class, str);
    }

    public static cs4[] values() {
        return (cs4[]) Arrays.copyOf(b, 2);
    }
}
