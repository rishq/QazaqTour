package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ol30 {
    public static final ol30 a;
    public static final ol30 b;
    public static final /* synthetic */ ol30[] c;

    static {
        ol30 ol30Var = new ol30("OKHTTP", 0);
        a = ol30Var;
        ol30 ol30Var2 = new ol30("MANUAL", 1);
        b = ol30Var2;
        c = new ol30[]{ol30Var, ol30Var2};
    }

    public static ol30 valueOf(String str) {
        return (ol30) Enum.valueOf(ol30.class, str);
    }

    public static ol30[] values() {
        return (ol30[]) c.clone();
    }
}
