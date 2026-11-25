package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hjy implements ejy {
    public final long b;
    public final /* synthetic */ ijy c;

    public hjy(ijy ijyVar, long j) {
        this.c = ijyVar;
        this.b = j;
    }

    @Override // defpackage.ejy
    public final djy C() {
        return b3j.u(this.c);
    }

    @Override // defpackage.ejy
    public final long V(guh guhVar) {
        guh guhVar2 = (guh) ((nqw) this.c.s).getValue();
        if (guhVar2 != null) {
            return guhVar.w(guhVar2, this.b);
        }
        jmg.d("Tried to open context menu before the anchor was placed.");
        lr6.f();
        return 0L;
    }

    @Override // defpackage.ejy
    public final zis Z(guh guhVar) {
        return cn1.e(V(guhVar), 0L);
    }
}
