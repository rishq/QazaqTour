package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qh8 {
    public static final qh8 DATA_CACHE;
    public static final qh8 ENCODE;
    public static final qh8 FINISHED;
    public static final qh8 INITIALIZE;
    public static final qh8 RESOURCE_CACHE;
    public static final qh8 SOURCE;
    public static final /* synthetic */ qh8[] b;

    static {
        qh8 qh8Var = new qh8("INITIALIZE", 0);
        INITIALIZE = qh8Var;
        qh8 qh8Var2 = new qh8("RESOURCE_CACHE", 1);
        RESOURCE_CACHE = qh8Var2;
        qh8 qh8Var3 = new qh8("DATA_CACHE", 2);
        DATA_CACHE = qh8Var3;
        qh8 qh8Var4 = new qh8("SOURCE", 3);
        SOURCE = qh8Var4;
        qh8 qh8Var5 = new qh8("ENCODE", 4);
        ENCODE = qh8Var5;
        qh8 qh8Var6 = new qh8("FINISHED", 5);
        FINISHED = qh8Var6;
        b = new qh8[]{qh8Var, qh8Var2, qh8Var3, qh8Var4, qh8Var5, qh8Var6};
    }

    public static qh8 valueOf(String str) {
        return (qh8) Enum.valueOf(qh8.class, str);
    }

    public static qh8[] values() {
        return (qh8[]) b.clone();
    }
}
