package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cuy {
    public static final cuy SixtyMinutes;
    public static final cuy ThirtyMinutes;
    public static final /* synthetic */ cuy[] b;
    public static final /* synthetic */ yra c;

    static {
        cuy cuyVar = new cuy("ThirtyMinutes", 0);
        ThirtyMinutes = cuyVar;
        cuy cuyVar2 = new cuy("SixtyMinutes", 1);
        SixtyMinutes = cuyVar2;
        cuy[] cuyVarArr = {cuyVar, cuyVar2};
        b = cuyVarArr;
        c = new yra(cuyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static cuy valueOf(String str) {
        return (cuy) Enum.valueOf(cuy.class, str);
    }

    public static cuy[] values() {
        return (cuy[]) b.clone();
    }
}
