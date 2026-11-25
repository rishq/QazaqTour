package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xof {
    public static final wof Companion;
    public static final xof Error;
    public static final xof Loading;
    public static final xof Success;
    public static final /* synthetic */ xof[] b;
    public static final /* synthetic */ yra c;

    static {
        xof xofVar = new xof("Loading", 0);
        Loading = xofVar;
        xof xofVar2 = new xof("Error", 1);
        Error = xofVar2;
        xof xofVar3 = new xof("Success", 2);
        Success = xofVar3;
        xof[] xofVarArr = {xofVar, xofVar2, xofVar3};
        b = xofVarArr;
        c = new yra(xofVarArr);
        Companion = new wof();
    }

    public static wra getEntries() {
        return c;
    }

    public static xof valueOf(String str) {
        return (xof) Enum.valueOf(xof.class, str);
    }

    public static xof[] values() {
        return (xof[]) b.clone();
    }
}
