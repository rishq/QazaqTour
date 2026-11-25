package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class v5x {
    public static final v5x AFTER_DOT;
    public static final v5x BEGINNING;
    public static final v5x MIDDLE;
    public static final /* synthetic */ v5x[] b;

    static {
        v5x v5xVar = new v5x("BEGINNING", 0);
        BEGINNING = v5xVar;
        v5x v5xVar2 = new v5x("MIDDLE", 1);
        MIDDLE = v5xVar2;
        v5x v5xVar3 = new v5x("AFTER_DOT", 2);
        AFTER_DOT = v5xVar3;
        b = new v5x[]{v5xVar, v5xVar2, v5xVar3};
    }

    public static v5x valueOf(String str) {
        return (v5x) Enum.valueOf(v5x.class, str);
    }

    public static v5x[] values() {
        return (v5x[]) b.clone();
    }
}
