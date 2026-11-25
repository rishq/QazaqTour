package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xiy {
    public static final xiy Heading;
    public static final xiy None;
    public static final /* synthetic */ xiy[] b;
    public static final /* synthetic */ yra c;

    static {
        xiy xiyVar = new xiy("Heading", 0);
        Heading = xiyVar;
        xiy xiyVar2 = new xiy("None", 1);
        None = xiyVar2;
        xiy[] xiyVarArr = {xiyVar, xiyVar2};
        b = xiyVarArr;
        c = new yra(xiyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xiy valueOf(String str) {
        return (xiy) Enum.valueOf(xiy.class, str);
    }

    public static xiy[] values() {
        return (xiy[]) b.clone();
    }
}
