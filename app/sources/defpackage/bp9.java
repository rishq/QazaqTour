package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bp9 {
    public static final bp9 MEMORY;
    public static final bp9 QUALITY;
    public static final /* synthetic */ bp9[] b;

    static {
        bp9 bp9Var = new bp9("MEMORY", 0);
        MEMORY = bp9Var;
        bp9 bp9Var2 = new bp9("QUALITY", 1);
        QUALITY = bp9Var2;
        b = new bp9[]{bp9Var, bp9Var2};
    }

    public static bp9 valueOf(String str) {
        return (bp9) Enum.valueOf(bp9.class, str);
    }

    public static bp9[] values() {
        return (bp9[]) b.clone();
    }
}
