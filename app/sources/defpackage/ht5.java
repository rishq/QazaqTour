package defpackage;

import ch.qos.logback.core.joran.action.ActionConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ht5 {
    public static final ht5 BOOLEAN;
    public static final ht5 LIST;
    public static final ht5 NULL;
    public static final ht5 NUMBER;
    public static final ht5 OBJECT;
    public static final ht5 STRING;
    public static final /* synthetic */ ht5[] b;

    static {
        ht5 ht5Var = new ht5("OBJECT", 0);
        OBJECT = ht5Var;
        ht5 ht5Var2 = new ht5("LIST", 1);
        LIST = ht5Var2;
        ht5 ht5Var3 = new ht5("NUMBER", 2);
        NUMBER = ht5Var3;
        ht5 ht5Var4 = new ht5("BOOLEAN", 3);
        BOOLEAN = ht5Var4;
        ht5 ht5Var5 = new ht5(ActionConst.NULL, 4);
        NULL = ht5Var5;
        ht5 ht5Var6 = new ht5("STRING", 5);
        STRING = ht5Var6;
        b = new ht5[]{ht5Var, ht5Var2, ht5Var3, ht5Var4, ht5Var5, ht5Var6};
    }

    public static ht5 valueOf(String str) {
        return (ht5) Enum.valueOf(ht5.class, str);
    }

    public static ht5[] values() {
        return (ht5[]) b.clone();
    }
}
