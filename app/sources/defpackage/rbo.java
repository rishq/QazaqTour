package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rbo {
    public static final rbo MapWorker;
    public static final rbo TrailWorker;
    public static final /* synthetic */ rbo[] b;
    public static final /* synthetic */ yra c;

    static {
        rbo rboVar = new rbo("MapWorker", 0);
        MapWorker = rboVar;
        rbo rboVar2 = new rbo("TrailWorker", 1);
        TrailWorker = rboVar2;
        rbo[] rboVarArr = {rboVar, rboVar2};
        b = rboVarArr;
        c = new yra(rboVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rbo valueOf(String str) {
        return (rbo) Enum.valueOf(rbo.class, str);
    }

    public static rbo[] values() {
        return (rbo[]) b.clone();
    }
}
