package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y3n {
    public static final y3n FOR_ALREADY_TRACKED;
    public static final y3n FOR_DEFAULT_IMPORTS;
    public static final y3n FOR_NON_TRACKED_SCOPE;
    public static final y3n FOR_SCRIPT;
    public static final y3n FROM_BACKEND;
    public static final y3n FROM_BUILTINS;
    public static final y3n FROM_DESERIALIZATION;
    public static final y3n FROM_IDE;
    public static final y3n FROM_JAVA_LOADER;
    public static final y3n FROM_REFLECTION;
    public static final y3n FROM_SYNTHETIC_SCOPE;
    public static final y3n FROM_TEST;
    public static final y3n WHEN_CHECK_DECLARATION_CONFLICTS;
    public static final y3n WHEN_CHECK_OVERRIDES;
    public static final y3n WHEN_FIND_BY_FQNAME;
    public static final y3n WHEN_GET_ALL_DESCRIPTORS;
    public static final y3n WHEN_GET_COMPANION_OBJECT;
    public static final y3n WHEN_GET_DECLARATION_SCOPE;
    public static final y3n WHEN_GET_LOCAL_VARIABLE;
    public static final y3n WHEN_GET_SUPER_MEMBERS;
    public static final y3n WHEN_RESOLVE_DECLARATION;
    public static final y3n WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS;
    public static final y3n WHEN_TYPING;
    public static final /* synthetic */ y3n[] b;

    static {
        y3n y3nVar = new y3n("FROM_IDE", 0);
        FROM_IDE = y3nVar;
        y3n y3nVar2 = new y3n("FROM_BACKEND", 1);
        FROM_BACKEND = y3nVar2;
        y3n y3nVar3 = new y3n("FROM_TEST", 2);
        FROM_TEST = y3nVar3;
        y3n y3nVar4 = new y3n("FROM_BUILTINS", 3);
        FROM_BUILTINS = y3nVar4;
        y3n y3nVar5 = new y3n("WHEN_CHECK_DECLARATION_CONFLICTS", 4);
        WHEN_CHECK_DECLARATION_CONFLICTS = y3nVar5;
        y3n y3nVar6 = new y3n("WHEN_CHECK_OVERRIDES", 5);
        WHEN_CHECK_OVERRIDES = y3nVar6;
        y3n y3nVar7 = new y3n("FOR_SCRIPT", 6);
        FOR_SCRIPT = y3nVar7;
        y3n y3nVar8 = new y3n("FROM_REFLECTION", 7);
        FROM_REFLECTION = y3nVar8;
        y3n y3nVar9 = new y3n("WHEN_RESOLVE_DECLARATION", 8);
        WHEN_RESOLVE_DECLARATION = y3nVar9;
        y3n y3nVar10 = new y3n("WHEN_GET_DECLARATION_SCOPE", 9);
        WHEN_GET_DECLARATION_SCOPE = y3nVar10;
        y3n y3nVar11 = new y3n("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);
        WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS = y3nVar11;
        y3n y3nVar12 = new y3n("FOR_ALREADY_TRACKED", 11);
        FOR_ALREADY_TRACKED = y3nVar12;
        y3n y3nVar13 = new y3n("WHEN_GET_ALL_DESCRIPTORS", 12);
        WHEN_GET_ALL_DESCRIPTORS = y3nVar13;
        y3n y3nVar14 = new y3n("WHEN_TYPING", 13);
        WHEN_TYPING = y3nVar14;
        y3n y3nVar15 = new y3n("WHEN_GET_SUPER_MEMBERS", 14);
        WHEN_GET_SUPER_MEMBERS = y3nVar15;
        y3n y3nVar16 = new y3n("FOR_NON_TRACKED_SCOPE", 15);
        FOR_NON_TRACKED_SCOPE = y3nVar16;
        y3n y3nVar17 = new y3n("FROM_SYNTHETIC_SCOPE", 16);
        FROM_SYNTHETIC_SCOPE = y3nVar17;
        y3n y3nVar18 = new y3n("FROM_DESERIALIZATION", 17);
        FROM_DESERIALIZATION = y3nVar18;
        y3n y3nVar19 = new y3n("FROM_JAVA_LOADER", 18);
        FROM_JAVA_LOADER = y3nVar19;
        y3n y3nVar20 = new y3n("WHEN_GET_LOCAL_VARIABLE", 19);
        WHEN_GET_LOCAL_VARIABLE = y3nVar20;
        y3n y3nVar21 = new y3n("WHEN_FIND_BY_FQNAME", 20);
        WHEN_FIND_BY_FQNAME = y3nVar21;
        y3n y3nVar22 = new y3n("WHEN_GET_COMPANION_OBJECT", 21);
        WHEN_GET_COMPANION_OBJECT = y3nVar22;
        y3n y3nVar23 = new y3n("FOR_DEFAULT_IMPORTS", 22);
        FOR_DEFAULT_IMPORTS = y3nVar23;
        b = new y3n[]{y3nVar, y3nVar2, y3nVar3, y3nVar4, y3nVar5, y3nVar6, y3nVar7, y3nVar8, y3nVar9, y3nVar10, y3nVar11, y3nVar12, y3nVar13, y3nVar14, y3nVar15, y3nVar16, y3nVar17, y3nVar18, y3nVar19, y3nVar20, y3nVar21, y3nVar22, y3nVar23};
    }

    public static y3n valueOf(String str) {
        return (y3n) Enum.valueOf(y3n.class, str);
    }

    public static y3n[] values() {
        return (y3n[]) b.clone();
    }

    public q9j getLocation() {
        return null;
    }
}
