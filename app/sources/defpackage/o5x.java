package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o5x {
    public static final o5x BOTTOM;
    public static final o5x END;
    public static final o5x LEFT;
    public static final o5x RIGHT;
    public static final o5x START;
    public static final o5x TOP;
    public static final /* synthetic */ o5x[] b;

    static {
        o5x o5xVar = new o5x("LEFT", 0);
        LEFT = o5xVar;
        o5x o5xVar2 = new o5x("RIGHT", 1);
        RIGHT = o5xVar2;
        o5x o5xVar3 = new o5x("START", 2);
        START = o5xVar3;
        o5x o5xVar4 = new o5x("END", 3);
        END = o5xVar4;
        o5x o5xVar5 = new o5x("TOP", 4);
        TOP = o5xVar5;
        o5x o5xVar6 = new o5x("BOTTOM", 5);
        BOTTOM = o5xVar6;
        b = new o5x[]{o5xVar, o5xVar2, o5xVar3, o5xVar4, o5xVar5, o5xVar6};
    }

    public static o5x valueOf(String str) {
        return (o5x) Enum.valueOf(o5x.class, str);
    }

    public static o5x[] values() {
        return (o5x[]) b.clone();
    }
}
