package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nkg {
    public static final nkg Content;
    public static final nkg Measure;
    public static final /* synthetic */ nkg[] b;
    public static final /* synthetic */ yra c;

    static {
        nkg nkgVar = new nkg("Measure", 0);
        Measure = nkgVar;
        nkg nkgVar2 = new nkg("Content", 1);
        Content = nkgVar2;
        nkg[] nkgVarArr = {nkgVar, nkgVar2};
        b = nkgVarArr;
        c = new yra(nkgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nkg valueOf(String str) {
        return (nkg) Enum.valueOf(nkg.class, str);
    }

    public static nkg[] values() {
        return (nkg[]) b.clone();
    }
}
