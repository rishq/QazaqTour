package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tkk extends bvd {
    public static final Object e = new Object();
    public final Object c;
    public final Object d;

    public tkk(avy avyVar, Object obj, Object obj2) {
        super(avyVar);
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.bvd, defpackage.avy
    public final int b(Object obj) {
        Object obj2;
        if (e == obj && (obj2 = this.d) != null) {
            obj = obj2;
        }
        return this.b.b(obj);
    }

    @Override // defpackage.bvd, defpackage.avy
    public final suy f(int i, suy suyVar, boolean z) {
        this.b.f(i, suyVar, z);
        if (Objects.equals(suyVar.b, this.d) && z) {
            suyVar.b = e;
        }
        return suyVar;
    }

    @Override // defpackage.bvd, defpackage.avy
    public final Object l(int i) {
        Object objL = this.b.l(i);
        return Objects.equals(objL, this.d) ? e : objL;
    }

    @Override // defpackage.bvd, defpackage.avy
    public final tuy m(int i, tuy tuyVar, long j) {
        this.b.m(i, tuyVar, j);
        if (Objects.equals(tuyVar.a, this.c)) {
            tuyVar.a = tuy.p;
        }
        return tuyVar;
    }
}
