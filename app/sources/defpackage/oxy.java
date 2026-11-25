package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oxy {
    public static final oxy CLOSE_CURLY;
    public static final oxy CLOSE_SQUARE;
    public static final oxy COLON;
    public static final oxy COMMA;
    public static final oxy COMMENT;
    public static final oxy END;
    public static final oxy EQUALS;
    public static final oxy IGNORED_WHITESPACE;
    public static final oxy NEWLINE;
    public static final oxy OPEN_CURLY;
    public static final oxy OPEN_SQUARE;
    public static final oxy PLUS_EQUALS;
    public static final oxy PROBLEM;
    public static final oxy START;
    public static final oxy SUBSTITUTION;
    public static final oxy UNQUOTED_TEXT;
    public static final oxy VALUE;
    public static final /* synthetic */ oxy[] b;

    static {
        oxy oxyVar = new oxy("START", 0);
        START = oxyVar;
        oxy oxyVar2 = new oxy("END", 1);
        END = oxyVar2;
        oxy oxyVar3 = new oxy("COMMA", 2);
        COMMA = oxyVar3;
        oxy oxyVar4 = new oxy("EQUALS", 3);
        EQUALS = oxyVar4;
        oxy oxyVar5 = new oxy("COLON", 4);
        COLON = oxyVar5;
        oxy oxyVar6 = new oxy("OPEN_CURLY", 5);
        OPEN_CURLY = oxyVar6;
        oxy oxyVar7 = new oxy("CLOSE_CURLY", 6);
        CLOSE_CURLY = oxyVar7;
        oxy oxyVar8 = new oxy("OPEN_SQUARE", 7);
        OPEN_SQUARE = oxyVar8;
        oxy oxyVar9 = new oxy("CLOSE_SQUARE", 8);
        CLOSE_SQUARE = oxyVar9;
        oxy oxyVar10 = new oxy("VALUE", 9);
        VALUE = oxyVar10;
        oxy oxyVar11 = new oxy("NEWLINE", 10);
        NEWLINE = oxyVar11;
        oxy oxyVar12 = new oxy("UNQUOTED_TEXT", 11);
        UNQUOTED_TEXT = oxyVar12;
        oxy oxyVar13 = new oxy("IGNORED_WHITESPACE", 12);
        IGNORED_WHITESPACE = oxyVar13;
        oxy oxyVar14 = new oxy("SUBSTITUTION", 13);
        SUBSTITUTION = oxyVar14;
        oxy oxyVar15 = new oxy("PROBLEM", 14);
        PROBLEM = oxyVar15;
        oxy oxyVar16 = new oxy("COMMENT", 15);
        COMMENT = oxyVar16;
        oxy oxyVar17 = new oxy("PLUS_EQUALS", 16);
        PLUS_EQUALS = oxyVar17;
        b = new oxy[]{oxyVar, oxyVar2, oxyVar3, oxyVar4, oxyVar5, oxyVar6, oxyVar7, oxyVar8, oxyVar9, oxyVar10, oxyVar11, oxyVar12, oxyVar13, oxyVar14, oxyVar15, oxyVar16, oxyVar17};
    }

    public static oxy valueOf(String str) {
        return (oxy) Enum.valueOf(oxy.class, str);
    }

    public static oxy[] values() {
        return (oxy[]) b.clone();
    }
}
