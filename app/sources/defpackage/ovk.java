package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ovk {
    public final dte a;
    public final xmx b;

    public ovk(dte dteVar, xmx xmxVar) {
        dteVar.getClass();
        xmxVar.getClass();
        this.a = dteVar;
        this.b = xmxVar;
    }

    public static kvk a(hvk hvkVar) {
        apy apyVar = new apy(hvkVar.a);
        apy apyVar2 = new apy(hvkVar.b);
        String str = hvkVar.c;
        return new kvk(apyVar, apyVar2, str != null ? new apy(str) : null);
    }
}
