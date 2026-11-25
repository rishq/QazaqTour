package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ddg {
    public static final ddg BestMatchSize;
    public static final ddg BucketedSize;
    public static final ddg RealSize;
    public static final /* synthetic */ ddg[] b;
    public static final /* synthetic */ yra c;

    static {
        ddg ddgVar = new ddg("RealSize", 0);
        RealSize = ddgVar;
        ddg ddgVar2 = new ddg("BucketedSize", 1);
        BucketedSize = ddgVar2;
        ddg ddgVar3 = new ddg("BestMatchSize", 2);
        BestMatchSize = ddgVar3;
        ddg[] ddgVarArr = {ddgVar, ddgVar2, ddgVar3};
        b = ddgVarArr;
        c = new yra(ddgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ddg valueOf(String str) {
        return (ddg) Enum.valueOf(ddg.class, str);
    }

    public static ddg[] values() {
        return (ddg[]) b.clone();
    }
}
