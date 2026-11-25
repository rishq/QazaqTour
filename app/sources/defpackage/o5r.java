package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o5r {
    public static final o5r HIGH;
    public static final o5r IMMEDIATE;
    public static final o5r LOW;
    public static final o5r NORMAL;
    public static final /* synthetic */ o5r[] b;

    static {
        o5r o5rVar = new o5r("IMMEDIATE", 0);
        IMMEDIATE = o5rVar;
        o5r o5rVar2 = new o5r("HIGH", 1);
        HIGH = o5rVar2;
        o5r o5rVar3 = new o5r("NORMAL", 2);
        NORMAL = o5rVar3;
        o5r o5rVar4 = new o5r("LOW", 3);
        LOW = o5rVar4;
        b = new o5r[]{o5rVar, o5rVar2, o5rVar3, o5rVar4};
    }

    public static o5r valueOf(String str) {
        return (o5r) Enum.valueOf(o5r.class, str);
    }

    public static o5r[] values() {
        return (o5r[]) b.clone();
    }
}
