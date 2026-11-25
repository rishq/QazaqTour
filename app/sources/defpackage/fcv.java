package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fcv {
    public static final fcv TO_NEXT;
    public static final fcv TO_PREVIOUS;
    public static final /* synthetic */ fcv[] b;
    public static final /* synthetic */ yra c;

    static {
        fcv fcvVar = new fcv("TO_NEXT", 0);
        TO_NEXT = fcvVar;
        fcv fcvVar2 = new fcv("TO_PREVIOUS", 1);
        TO_PREVIOUS = fcvVar2;
        fcv[] fcvVarArr = {fcvVar, fcvVar2};
        b = fcvVarArr;
        c = new yra(fcvVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fcv valueOf(String str) {
        return (fcv) Enum.valueOf(fcv.class, str);
    }

    public static fcv[] values() {
        return (fcv[]) b.clone();
    }
}
