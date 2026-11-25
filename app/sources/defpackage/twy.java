package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class twy implements swy {
    public final thc a;

    public twy(thc thcVar) {
        thcVar.getClass();
        this.a = thcVar;
    }

    @Override // defpackage.swy
    public final ycd a(x3b x3bVar) {
        x3bVar.getClass();
        return this.a.a(x3bVar);
    }

    @Override // defpackage.swy
    public final Object b(ggc ggcVar, g6b g6bVar) {
        if (!ggcVar.getDebuggable()) {
            return mf8.AMPLITUDE;
        }
        thc thcVar = this.a;
        return ln1.K0(thcVar.d, new rhc(thcVar, ggcVar, null, (byte) 0), g6bVar);
    }

    @Override // defpackage.swy
    public final Object c(isp ispVar, i6b i6bVar) {
        thc thcVar = this.a;
        return ln1.K0(thcVar.d, new shc(thcVar, ispVar, null, (byte) 0), i6bVar);
    }

    @Override // defpackage.swy
    public final ycd d(ggc ggcVar) {
        ggcVar.getClass();
        return ggcVar.getDebuggable() ? this.a.b(ggcVar) : new gv6(mf8.AMPLITUDE, (byte) 2);
    }

    @Override // defpackage.swy
    public final Object e(x3b x3bVar, h6b h6bVar) {
        return cn3.M(this.a.a(x3bVar), h6bVar);
    }
}
