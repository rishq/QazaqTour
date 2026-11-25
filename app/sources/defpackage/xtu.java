package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xtu {
    public static final xtu FILL;
    public static final xtu FIT;
    public static final /* synthetic */ xtu[] b;
    public static final /* synthetic */ yra c;

    static {
        xtu xtuVar = new xtu("FILL", 0);
        FILL = xtuVar;
        xtu xtuVar2 = new xtu("FIT", 1);
        FIT = xtuVar2;
        xtu[] xtuVarArr = {xtuVar, xtuVar2};
        b = xtuVarArr;
        c = new yra(xtuVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xtu valueOf(String str) {
        return (xtu) Enum.valueOf(xtu.class, str);
    }

    public static xtu[] values() {
        return (xtu[]) b.clone();
    }
}
