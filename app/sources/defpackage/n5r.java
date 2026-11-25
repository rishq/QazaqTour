package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n5r {
    public static final n5r DEFAULT;
    public static final n5r HIGHEST;
    public static final n5r VERY_LOW;
    public static final /* synthetic */ n5r[] b;

    static {
        n5r n5rVar = new n5r("DEFAULT", 0);
        DEFAULT = n5rVar;
        n5r n5rVar2 = new n5r("VERY_LOW", 1);
        VERY_LOW = n5rVar2;
        n5r n5rVar3 = new n5r("HIGHEST", 2);
        HIGHEST = n5rVar3;
        b = new n5r[]{n5rVar, n5rVar2, n5rVar3};
    }

    public static n5r valueOf(String str) {
        return (n5r) Enum.valueOf(n5r.class, str);
    }

    public static n5r[] values() {
        return (n5r[]) b.clone();
    }
}
