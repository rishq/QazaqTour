package androidx.health.platform.client.proto;

import defpackage.b6c;
import defpackage.fbu;
import defpackage.ic10;
import defpackage.iwu;
import defpackage.jwo;
import defpackage.khe;
import defpackage.kx50;
import defpackage.ls4;
import defpackage.v42;
import defpackage.vhe;
import defpackage.wr3;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements iwu {
    public final a a;
    public final u b;
    public final b6c c;

    public o(u uVar, b6c b6cVar, a aVar) {
        this.b = uVar;
        b6cVar.getClass();
        this.c = b6cVar;
        this.a = aVar;
    }

    @Override // defpackage.iwu
    public final void a(Object obj, Object obj2) {
        t.w(this.b, obj, obj2);
    }

    @Override // defpackage.iwu
    public final void b(Object obj) {
        ((ic10) this.b).getClass();
        ((l) obj).unknownFields.e = false;
        this.c.getClass();
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.iwu
    public final boolean c(Object obj) {
        this.c.getClass();
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.iwu
    public final l d() {
        a aVar = this.a;
        if (aVar instanceof l) {
            return ((l) aVar).l();
        }
        khe kheVar = (khe) ((l) aVar).d(vhe.NEW_BUILDER);
        boolean zH = kheVar.c.h();
        l lVar = kheVar.c;
        if (!zH) {
            return lVar;
        }
        lVar.i();
        return kheVar.c;
    }

    @Override // defpackage.iwu
    public final void e(Object obj, kx50 kx50Var) {
        this.c.getClass();
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.iwu
    public final int f(l lVar) {
        ((ic10) this.b).getClass();
        return lVar.unknownFields.hashCode();
    }

    @Override // defpackage.iwu
    public final boolean g(l lVar, l lVar2) {
        ic10 ic10Var = (ic10) this.b;
        ic10Var.getClass();
        v vVar = lVar.unknownFields;
        ic10Var.getClass();
        return vVar.equals(lVar2.unknownFields);
    }

    @Override // defpackage.iwu
    public final int h(l lVar) {
        ((ic10) this.b).getClass();
        v vVar = lVar.unknownFields;
        int i = vVar.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < vVar.a; i2++) {
            int i3 = vVar.b[i2] >>> 3;
            iA += ls4.a(3, (wr3) vVar.c[i2]) + ls4.i(i3) + ls4.h(2) + (ls4.h(1) * 2);
        }
        vVar.d = iA;
        return iA;
    }

    @Override // defpackage.iwu
    public final void i(Object obj, byte[] bArr, int i, int i2, v42 v42Var) {
        l lVar = (l) obj;
        if (lVar.unknownFields == v.f) {
            lVar.unknownFields = v.c();
        }
        throw jwo.i(obj);
    }
}
