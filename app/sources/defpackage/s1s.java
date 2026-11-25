package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s1s {
    public final mxc a;
    public final zh9 b;

    public s1s(long j, io6 io6Var, mxc mxcVar, oqp oqpVar) {
        this.a = mxcVar;
        this.b = new zh9(j, io6Var, mxcVar, oqpVar);
    }

    public final r1s a(String str) {
        cs3 cs3Var = cs3.e;
        uh9 uh9VarC = this.b.c(hct.s(str).c("SHA-256").e());
        if (uh9VarC != null) {
            return new r1s(uh9VarC);
        }
        return null;
    }
}
