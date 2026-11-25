package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s4l extends n7l implements fm5, suh {
    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        boolean z = this.o && ((Boolean) yg8.u(this, lvg.a)).booleanValue();
        long j2 = lvg.b;
        jdq jdqVarS = znkVar.S(j);
        int iMax = jdqVarS.b;
        if (z) {
            iMax = Math.max(iMax, ookVar.N(ip9.b(j2)));
        }
        int iMax2 = jdqVarS.c;
        if (z) {
            iMax2 = Math.max(iMax2, ookVar.N(ip9.a(j2)));
        }
        return ook.w0(ookVar, iMax, iMax2, new r4l(iMax, jdqVarS, iMax2));
    }
}
