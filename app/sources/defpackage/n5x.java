package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n5x {
    public static final n5x BASELINE_TO_BASELINE;
    public static final n5x BASELINE_TO_BOTTOM;
    public static final n5x BASELINE_TO_TOP;
    public static final n5x BOTTOM_TO_BASELINE;
    public static final n5x BOTTOM_TO_BOTTOM;
    public static final n5x BOTTOM_TO_TOP;
    public static final n5x CENTER_HORIZONTALLY;
    public static final n5x CENTER_VERTICALLY;
    public static final n5x CIRCULAR_CONSTRAINT;
    public static final n5x END_TO_END;
    public static final n5x END_TO_START;
    public static final n5x LEFT_TO_LEFT;
    public static final n5x LEFT_TO_RIGHT;
    public static final n5x RIGHT_TO_LEFT;
    public static final n5x RIGHT_TO_RIGHT;
    public static final n5x START_TO_END;
    public static final n5x START_TO_START;
    public static final n5x TOP_TO_BASELINE;
    public static final n5x TOP_TO_BOTTOM;
    public static final n5x TOP_TO_TOP;
    public static final /* synthetic */ n5x[] b;

    static {
        n5x n5xVar = new n5x("LEFT_TO_LEFT", 0);
        LEFT_TO_LEFT = n5xVar;
        n5x n5xVar2 = new n5x("LEFT_TO_RIGHT", 1);
        LEFT_TO_RIGHT = n5xVar2;
        n5x n5xVar3 = new n5x("RIGHT_TO_LEFT", 2);
        RIGHT_TO_LEFT = n5xVar3;
        n5x n5xVar4 = new n5x("RIGHT_TO_RIGHT", 3);
        RIGHT_TO_RIGHT = n5xVar4;
        n5x n5xVar5 = new n5x("START_TO_START", 4);
        START_TO_START = n5xVar5;
        n5x n5xVar6 = new n5x("START_TO_END", 5);
        START_TO_END = n5xVar6;
        n5x n5xVar7 = new n5x("END_TO_START", 6);
        END_TO_START = n5xVar7;
        n5x n5xVar8 = new n5x("END_TO_END", 7);
        END_TO_END = n5xVar8;
        n5x n5xVar9 = new n5x("TOP_TO_TOP", 8);
        TOP_TO_TOP = n5xVar9;
        n5x n5xVar10 = new n5x("TOP_TO_BOTTOM", 9);
        TOP_TO_BOTTOM = n5xVar10;
        n5x n5xVar11 = new n5x("TOP_TO_BASELINE", 10);
        TOP_TO_BASELINE = n5xVar11;
        n5x n5xVar12 = new n5x("BOTTOM_TO_TOP", 11);
        BOTTOM_TO_TOP = n5xVar12;
        n5x n5xVar13 = new n5x("BOTTOM_TO_BOTTOM", 12);
        BOTTOM_TO_BOTTOM = n5xVar13;
        n5x n5xVar14 = new n5x("BOTTOM_TO_BASELINE", 13);
        BOTTOM_TO_BASELINE = n5xVar14;
        n5x n5xVar15 = new n5x("BASELINE_TO_BASELINE", 14);
        BASELINE_TO_BASELINE = n5xVar15;
        n5x n5xVar16 = new n5x("BASELINE_TO_TOP", 15);
        BASELINE_TO_TOP = n5xVar16;
        n5x n5xVar17 = new n5x("BASELINE_TO_BOTTOM", 16);
        BASELINE_TO_BOTTOM = n5xVar17;
        n5x n5xVar18 = new n5x("CENTER_HORIZONTALLY", 17);
        CENTER_HORIZONTALLY = n5xVar18;
        n5x n5xVar19 = new n5x("CENTER_VERTICALLY", 18);
        CENTER_VERTICALLY = n5xVar19;
        n5x n5xVar20 = new n5x("CIRCULAR_CONSTRAINT", 19);
        CIRCULAR_CONSTRAINT = n5xVar20;
        b = new n5x[]{n5xVar, n5xVar2, n5xVar3, n5xVar4, n5xVar5, n5xVar6, n5xVar7, n5xVar8, n5xVar9, n5xVar10, n5xVar11, n5xVar12, n5xVar13, n5xVar14, n5xVar15, n5xVar16, n5xVar17, n5xVar18, n5xVar19, n5xVar20};
    }

    public static n5x valueOf(String str) {
        return (n5x) Enum.valueOf(n5x.class, str);
    }

    public static n5x[] values() {
        return (n5x[]) b.clone();
    }
}
