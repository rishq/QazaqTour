package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p5x {
    public static final p5x ALIGN_HORIZONTALLY;
    public static final p5x ALIGN_VERTICALLY;
    public static final p5x BARRIER;
    public static final p5x COLUMN;
    public static final p5x FLOW;
    public static final p5x GRID;
    public static final p5x HORIZONTAL_CHAIN;
    public static final p5x HORIZONTAL_FLOW;
    public static final p5x LAYER;
    public static final p5x ROW;
    public static final p5x VERTICAL_CHAIN;
    public static final p5x VERTICAL_FLOW;
    public static final /* synthetic */ p5x[] b;

    static {
        p5x p5xVar = new p5x("HORIZONTAL_CHAIN", 0);
        HORIZONTAL_CHAIN = p5xVar;
        p5x p5xVar2 = new p5x("VERTICAL_CHAIN", 1);
        VERTICAL_CHAIN = p5xVar2;
        p5x p5xVar3 = new p5x("ALIGN_HORIZONTALLY", 2);
        ALIGN_HORIZONTALLY = p5xVar3;
        p5x p5xVar4 = new p5x("ALIGN_VERTICALLY", 3);
        ALIGN_VERTICALLY = p5xVar4;
        p5x p5xVar5 = new p5x("BARRIER", 4);
        BARRIER = p5xVar5;
        p5x p5xVar6 = new p5x("LAYER", 5);
        LAYER = p5xVar6;
        p5x p5xVar7 = new p5x("HORIZONTAL_FLOW", 6);
        HORIZONTAL_FLOW = p5xVar7;
        p5x p5xVar8 = new p5x("VERTICAL_FLOW", 7);
        VERTICAL_FLOW = p5xVar8;
        p5x p5xVar9 = new p5x("GRID", 8);
        GRID = p5xVar9;
        p5x p5xVar10 = new p5x("ROW", 9);
        ROW = p5xVar10;
        p5x p5xVar11 = new p5x("COLUMN", 10);
        COLUMN = p5xVar11;
        p5x p5xVar12 = new p5x("FLOW", 11);
        FLOW = p5xVar12;
        b = new p5x[]{p5xVar, p5xVar2, p5xVar3, p5xVar4, p5xVar5, p5xVar6, p5xVar7, p5xVar8, p5xVar9, p5xVar10, p5xVar11, p5xVar12};
    }

    public static p5x valueOf(String str) {
        return (p5x) Enum.valueOf(p5x.class, str);
    }

    public static p5x[] values() {
        return (p5x[]) b.clone();
    }
}
