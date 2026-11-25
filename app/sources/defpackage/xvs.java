package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xvs {
    public static final xvs Default;
    public static final xvs Primary;
    public static final /* synthetic */ xvs[] b;
    public static final /* synthetic */ yra c;

    static {
        xvs xvsVar = new xvs("Primary", 0);
        Primary = xvsVar;
        xvs xvsVar2 = new xvs("Default", 1);
        Default = xvsVar2;
        xvs[] xvsVarArr = {xvsVar, xvsVar2};
        b = xvsVarArr;
        c = new yra(xvsVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xvs valueOf(String str) {
        return (xvs) Enum.valueOf(xvs.class, str);
    }

    public static xvs[] values() {
        return (xvs[]) b.clone();
    }
}
