package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gee {
    public static final gee ACTIVITY_EXPORT;
    public static final gee COURSE_IMPORT;
    public static final /* synthetic */ gee[] b;
    public static final /* synthetic */ yra c;

    static {
        gee geeVar = new gee("ACTIVITY_EXPORT", 0);
        ACTIVITY_EXPORT = geeVar;
        gee geeVar2 = new gee("COURSE_IMPORT", 1);
        COURSE_IMPORT = geeVar2;
        gee[] geeVarArr = {geeVar, geeVar2};
        b = geeVarArr;
        c = new yra(geeVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gee valueOf(String str) {
        return (gee) Enum.valueOf(gee.class, str);
    }

    public static gee[] values() {
        return (gee[]) b.clone();
    }
}
