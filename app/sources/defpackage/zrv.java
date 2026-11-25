package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zrv {
    public final ilg a;
    public final zsv b;

    public zrv(ilg ilgVar, zsv zsvVar) {
        this.a = ilgVar;
        this.b = zsvVar;
    }

    public final asv a() {
        xsv xsvVar = this.b.e;
        if (xsvVar != null) {
            return new asv(xsvVar.b, xsvVar.a);
        }
        f620 f620VarE = ((qsv) ((isv) this.a.invoke())).e();
        String strA = f620VarE != null ? f620VarE.a() : null;
        if (strA == null) {
            strA = "";
        }
        return new asv(strA, "");
    }

    public final String b() {
        String strA;
        f620 f620VarE = ((qsv) ((isv) this.a.invoke())).e();
        return (f620VarE == null || (strA = f620VarE.a()) == null) ? "" : strA;
    }
}
