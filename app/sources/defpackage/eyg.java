package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eyg {
    public static final eyg ARRAY;
    public static final eyg BOOL;
    public static final eyg BOOL_ARRAY;
    public static final eyg BOOL_NULLABLE;
    public static final eyg DOUBLE;
    public static final eyg DOUBLE_ARRAY;
    public static final eyg DOUBLE_NULLABLE;
    public static final eyg ENUM;
    public static final eyg ENUM_NULLABLE;
    public static final eyg FLOAT;
    public static final eyg FLOAT_ARRAY;
    public static final eyg FLOAT_NULLABLE;
    public static final eyg INT;
    public static final eyg INT_ARRAY;
    public static final eyg INT_NULLABLE;
    public static final eyg LIST;
    public static final eyg LONG;
    public static final eyg LONG_ARRAY;
    public static final eyg LONG_NULLABLE;
    public static final eyg STRING;
    public static final eyg STRING_NULLABLE;
    public static final eyg UNKNOWN;
    public static final /* synthetic */ eyg[] b;
    public static final /* synthetic */ yra c;

    static {
        eyg eygVar = new eyg("INT", 0);
        INT = eygVar;
        eyg eygVar2 = new eyg("INT_NULLABLE", 1);
        INT_NULLABLE = eygVar2;
        eyg eygVar3 = new eyg("BOOL", 2);
        BOOL = eygVar3;
        eyg eygVar4 = new eyg("BOOL_NULLABLE", 3);
        BOOL_NULLABLE = eygVar4;
        eyg eygVar5 = new eyg("DOUBLE", 4);
        DOUBLE = eygVar5;
        eyg eygVar6 = new eyg("DOUBLE_NULLABLE", 5);
        DOUBLE_NULLABLE = eygVar6;
        eyg eygVar7 = new eyg("FLOAT", 6);
        FLOAT = eygVar7;
        eyg eygVar8 = new eyg("FLOAT_NULLABLE", 7);
        FLOAT_NULLABLE = eygVar8;
        eyg eygVar9 = new eyg("LONG", 8);
        LONG = eygVar9;
        eyg eygVar10 = new eyg("LONG_NULLABLE", 9);
        LONG_NULLABLE = eygVar10;
        eyg eygVar11 = new eyg("STRING", 10);
        STRING = eygVar11;
        eyg eygVar12 = new eyg("STRING_NULLABLE", 11);
        STRING_NULLABLE = eygVar12;
        eyg eygVar13 = new eyg("INT_ARRAY", 12);
        INT_ARRAY = eygVar13;
        eyg eygVar14 = new eyg("BOOL_ARRAY", 13);
        BOOL_ARRAY = eygVar14;
        eyg eygVar15 = new eyg("DOUBLE_ARRAY", 14);
        DOUBLE_ARRAY = eygVar15;
        eyg eygVar16 = new eyg("FLOAT_ARRAY", 15);
        FLOAT_ARRAY = eygVar16;
        eyg eygVar17 = new eyg("LONG_ARRAY", 16);
        LONG_ARRAY = eygVar17;
        eyg eygVar18 = new eyg("ARRAY", 17);
        ARRAY = eygVar18;
        eyg eygVar19 = new eyg("LIST", 18);
        LIST = eygVar19;
        eyg eygVar20 = new eyg("ENUM", 19);
        ENUM = eygVar20;
        eyg eygVar21 = new eyg("ENUM_NULLABLE", 20);
        ENUM_NULLABLE = eygVar21;
        eyg eygVar22 = new eyg("UNKNOWN", 21);
        UNKNOWN = eygVar22;
        eyg[] eygVarArr = {eygVar, eygVar2, eygVar3, eygVar4, eygVar5, eygVar6, eygVar7, eygVar8, eygVar9, eygVar10, eygVar11, eygVar12, eygVar13, eygVar14, eygVar15, eygVar16, eygVar17, eygVar18, eygVar19, eygVar20, eygVar21, eygVar22};
        b = eygVarArr;
        c = new yra(eygVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static eyg valueOf(String str) {
        return (eyg) Enum.valueOf(eyg.class, str);
    }

    public static eyg[] values() {
        return (eyg[]) b.clone();
    }
}
