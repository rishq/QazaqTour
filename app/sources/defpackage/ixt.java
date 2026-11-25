package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ixt {
    public static final hxt Companion;
    public static final ixt Descriptions;
    public static final ixt SplitOptions;
    public static final /* synthetic */ ixt[] b;
    public static final /* synthetic */ yra c;

    static {
        ixt ixtVar = new ixt("SplitOptions", 0);
        SplitOptions = ixtVar;
        ixt ixtVar2 = new ixt("Descriptions", 1);
        Descriptions = ixtVar2;
        ixt[] ixtVarArr = {ixtVar, ixtVar2};
        b = ixtVarArr;
        c = new yra(ixtVarArr);
        Companion = new hxt();
    }

    public static wra getEntries() {
        return c;
    }

    public static ixt valueOf(String str) {
        return (ixt) Enum.valueOf(ixt.class, str);
    }

    public static ixt[] values() {
        return (ixt[]) b.clone();
    }
}
