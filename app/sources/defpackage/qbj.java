package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qbj {
    public static final qbj Fused;
    public static final qbj GpsBatching;
    public static final qbj GpsOnly;
    public static final /* synthetic */ qbj[] b;
    public static final /* synthetic */ yra c;

    static {
        qbj qbjVar = new qbj("Fused", 0);
        Fused = qbjVar;
        qbj qbjVar2 = new qbj("GpsOnly", 1);
        GpsOnly = qbjVar2;
        qbj qbjVar3 = new qbj("GpsBatching", 2);
        GpsBatching = qbjVar3;
        qbj[] qbjVarArr = {qbjVar, qbjVar2, qbjVar3};
        b = qbjVarArr;
        c = new yra(qbjVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qbj valueOf(String str) {
        return (qbj) Enum.valueOf(qbj.class, str);
    }

    public static qbj[] values() {
        return (qbj[]) b.clone();
    }
}
