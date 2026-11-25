package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wax {
    public static final wax FAILURE;
    public static final wax SUCCESS;
    public static final /* synthetic */ wax[] b;
    public static final /* synthetic */ yra c;

    static {
        wax waxVar = new wax("SUCCESS", 0);
        SUCCESS = waxVar;
        wax waxVar2 = new wax("FAILURE", 1);
        FAILURE = waxVar2;
        wax[] waxVarArr = {waxVar, waxVar2};
        b = waxVarArr;
        c = new yra(waxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wax valueOf(String str) {
        return (wax) Enum.valueOf(wax.class, str);
    }

    public static wax[] values() {
        return (wax[]) b.clone();
    }
}
