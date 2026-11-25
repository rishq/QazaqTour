package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qnj extends yy3 {
    public zna e;

    @Override // defpackage.yy3
    public final int g(Object obj) {
        iat iatVar = (iat) obj;
        if (iatVar == null) {
            return 1;
        }
        return iatVar.getSize();
    }

    @Override // defpackage.yy3
    public final void h(Object obj, Object obj2) {
        iat iatVar = (iat) obj2;
        zna znaVar = this.e;
        if (znaVar == null || iatVar == null) {
            return;
        }
        znaVar.e.f(iatVar, true);
    }
}
