package androidx.datastore.preferences.protobuf;

import defpackage.a6c;
import defpackage.d6c;
import defpackage.fbu;
import defpackage.kwu;
import defpackage.nhe;
import defpackage.ns4;
import defpackage.s0f;
import defpackage.xhe;
import defpackage.yr3;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements kwu {
    public final a a;
    public final j b;
    public final d6c c;

    public h(j jVar, d6c d6cVar, a aVar) {
        this.b = jVar;
        d6cVar.getClass();
        this.c = d6cVar;
        this.a = aVar;
    }

    public static h j(j jVar, d6c d6cVar, a aVar) {
        return new h(jVar, d6cVar, aVar);
    }

    @Override // defpackage.kwu
    public final void a(Object obj, Object obj2) {
        i.k(this.b, obj, obj2);
    }

    @Override // defpackage.kwu
    public final void b(Object obj) {
        ((l) this.b).getClass();
        k kVar = ((e) obj).unknownFields;
        if (kVar.e) {
            kVar.e = false;
        }
        this.c.getClass();
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.kwu
    public final boolean c(Object obj) {
        this.c.getClass();
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.kwu
    public final e d() {
        a aVar = this.a;
        return aVar instanceof e ? ((e) aVar).h() : ((nhe) ((e) aVar).b(xhe.NEW_BUILDER)).b();
    }

    @Override // defpackage.kwu
    public final void e(Object obj, s0f s0fVar) {
        this.c.getClass();
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.kwu
    public final void f(Object obj, d dVar, a6c a6cVar) {
        this.b.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.kwu
    public final int g(e eVar) {
        ((l) this.b).getClass();
        k kVar = eVar.unknownFields;
        int i = kVar.d;
        if (i != -1) {
            return i;
        }
        int iF = 0;
        for (int i2 = 0; i2 < kVar.a; i2++) {
            int i3 = kVar.b[i2] >>> 3;
            iF += ns4.f(3, (yr3) kVar.c[i2]) + ns4.i(i3) + ns4.h(2) + (ns4.h(1) * 2);
        }
        kVar.d = iF;
        return iF;
    }

    @Override // defpackage.kwu
    public final int h(e eVar) {
        ((l) this.b).getClass();
        return eVar.unknownFields.hashCode();
    }

    @Override // defpackage.kwu
    public final boolean i(e eVar, e eVar2) {
        l lVar = (l) this.b;
        lVar.getClass();
        k kVar = eVar.unknownFields;
        lVar.getClass();
        return kVar.equals(eVar2.unknownFields);
    }
}
