package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xob {
    public static final xob NATIONAL_PARK;
    public static final xob UNKNOWN;
    public static final /* synthetic */ xob[] b;
    public static final /* synthetic */ yra c;

    static {
        xob xobVar = new xob("NATIONAL_PARK", 0);
        NATIONAL_PARK = xobVar;
        xob xobVar2 = new xob("UNKNOWN", 1);
        UNKNOWN = xobVar2;
        xob[] xobVarArr = {xobVar, xobVar2};
        b = xobVarArr;
        c = new yra(xobVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xob valueOf(String str) {
        return (xob) Enum.valueOf(xob.class, str);
    }

    public static xob[] values() {
        return (xob[]) b.clone();
    }
}
