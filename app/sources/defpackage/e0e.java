package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e0e implements t3e, w2t {
    public final /* synthetic */ i0e b;

    public /* synthetic */ e0e(i0e i0eVar) {
        this.b = i0eVar;
    }

    @Override // defpackage.t3e
    public Object apply(Object obj) {
        bbz bbzVar = (bbz) obj;
        if (bbzVar == null) {
            return null;
        }
        if ((this.b.b & 2048) == 0 || !gs4.e(bbzVar.g)) {
            return bbzVar;
        }
        return null;
    }

    @Override // defpackage.w2t
    public void c(long j, lop lopVar) {
        hj30.H(j, lopVar, this.b.J);
    }
}
