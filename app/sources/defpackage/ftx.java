package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ftx {
    public static final ftx CAPTURE_SESSION_TABLES;
    public static final ftx FEATURE_COMBINATION_TABLE;
    public static final /* synthetic */ ftx[] b;
    public static final /* synthetic */ yra c;

    static {
        ftx ftxVar = new ftx("FEATURE_COMBINATION_TABLE", 0);
        FEATURE_COMBINATION_TABLE = ftxVar;
        ftx ftxVar2 = new ftx("CAPTURE_SESSION_TABLES", 1);
        CAPTURE_SESSION_TABLES = ftxVar2;
        ftx[] ftxVarArr = {ftxVar, ftxVar2};
        b = ftxVarArr;
        c = new yra(ftxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ftx valueOf(String str) {
        return (ftx) Enum.valueOf(ftx.class, str);
    }

    public static ftx[] values() {
        return (ftx[]) b.clone();
    }
}
