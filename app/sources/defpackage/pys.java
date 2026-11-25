package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pys {
    public static final pys CACHE;
    public static final pys REMOTE;
    public static final /* synthetic */ pys[] b;
    public static final /* synthetic */ yra c;

    static {
        pys pysVar = new pys("CACHE", 0);
        CACHE = pysVar;
        pys pysVar2 = new pys("REMOTE", 1);
        REMOTE = pysVar2;
        pys[] pysVarArr = {pysVar, pysVar2};
        b = pysVarArr;
        c = new yra(pysVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pys valueOf(String str) {
        return (pys) Enum.valueOf(pys.class, str);
    }

    public static pys[] values() {
        return (pys[]) b.clone();
    }
}
