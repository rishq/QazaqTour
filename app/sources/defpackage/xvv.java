package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xvv {
    public static final xvv Assert;
    public static final xvv Debug;
    public static final xvv Error;
    public static final xvv Info;
    public static final xvv Verbose;
    public static final xvv Warn;
    public static final /* synthetic */ xvv[] b;
    public static final /* synthetic */ yra c;

    static {
        xvv xvvVar = new xvv("Verbose", 0);
        Verbose = xvvVar;
        xvv xvvVar2 = new xvv("Debug", 1);
        Debug = xvvVar2;
        xvv xvvVar3 = new xvv("Info", 2);
        Info = xvvVar3;
        xvv xvvVar4 = new xvv("Warn", 3);
        Warn = xvvVar4;
        xvv xvvVar5 = new xvv("Error", 4);
        Error = xvvVar5;
        xvv xvvVar6 = new xvv("Assert", 5);
        Assert = xvvVar6;
        xvv[] xvvVarArr = {xvvVar, xvvVar2, xvvVar3, xvvVar4, xvvVar5, xvvVar6};
        b = xvvVarArr;
        c = new yra(xvvVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xvv valueOf(String str) {
        return (xvv) Enum.valueOf(xvv.class, str);
    }

    public static xvv[] values() {
        return (xvv[]) b.clone();
    }
}
