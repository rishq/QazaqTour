package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jjq extends bvd {
    public final tuy c;

    public jjq(avy avyVar) {
        super(avyVar);
        this.c = new tuy();
    }

    @Override // defpackage.bvd, defpackage.avy
    public final suy f(int i, suy suyVar, boolean z) {
        avy avyVar = this.b;
        suy suyVarF = avyVar.f(i, suyVar, z);
        if (!avyVar.m(suyVarF.c, this.c, 0L).a()) {
            suyVarF.f = true;
            return suyVarF;
        }
        Object obj = suyVar.a;
        Object obj2 = suyVar.b;
        int i2 = suyVar.c;
        long j = suyVar.d;
        long j2 = suyVar.e;
        so soVar = so.c;
        suyVarF.h(obj, obj2, i2, j, j2, true);
        return suyVarF;
    }
}
