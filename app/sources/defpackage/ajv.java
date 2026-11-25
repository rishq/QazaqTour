package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ajv {
    public static final ziv Companion;
    public static final ajv DEFAULT;
    public static final ajv DEFER;
    public static final ajv IMMEDIATE;
    public static final /* synthetic */ ajv[] b;
    public static final /* synthetic */ yra c;

    static {
        ajv ajvVar = new ajv("DEFAULT", 0);
        DEFAULT = ajvVar;
        ajv ajvVar2 = new ajv("IMMEDIATE", 1);
        IMMEDIATE = ajvVar2;
        ajv ajvVar3 = new ajv("DEFER", 2);
        DEFER = ajvVar3;
        ajv[] ajvVarArr = {ajvVar, ajvVar2, ajvVar3};
        b = ajvVarArr;
        c = new yra(ajvVarArr);
        Companion = new ziv();
    }

    public static wra getEntries() {
        return c;
    }

    public static ajv valueOf(String str) {
        return (ajv) Enum.valueOf(ajv.class, str);
    }

    public static ajv[] values() {
        return (ajv[]) b.clone();
    }
}
