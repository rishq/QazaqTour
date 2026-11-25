package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ovh implements chx {
    public final kgl a;
    public final /* synthetic */ pvh b;
    public final /* synthetic */ Object c;

    public ovh(pvh pvhVar, Object obj) {
        this.b = pvhVar;
        this.c = obj;
        int[] iArr = tug.a;
        this.a = new kgl();
    }

    @Override // defpackage.chx
    public final int a() {
        bvh bvhVar = (bvh) this.b.k.g(this.c);
        if (bvhVar != null) {
            return ((ail) bvhVar.o()).b.d;
        }
        return 0;
    }

    @Override // defpackage.chx
    public final long b(int i) {
        bvh bvhVar = (bvh) this.b.k.g(this.c);
        if (bvhVar == null || !bvhVar.I()) {
            return 0L;
        }
        int i2 = ((ail) bvhVar.o()).b.d;
        if (i < 0 || i >= i2) {
            gmg.d("Index (" + i + ") is out of bound of [0, " + i2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        if (!this.a.c(i)) {
            return 0L;
        }
        int i3 = ((bvh) ((ail) bvhVar.o()).get(i)).H.p.b;
        return (((long) ((bvh) ((ail) bvhVar.o()).get(i)).H.p.c) & 4294967295L) | (((long) i3) << 32);
    }

    @Override // defpackage.chx
    public final void c(f3b f3bVar) {
        xs2 xs2Var;
        bvh bvhVar = (bvh) this.b.k.g(this.c);
        n7l n7lVar = (bvhVar == null || (xs2Var = bvhVar.G) == null) ? null : (n7l) xs2Var.g;
        if (n7lVar == null || !n7lVar.o) {
            return;
        }
        gr00.f(n7lVar, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", f3bVar);
    }

    @Override // defpackage.chx
    public final void d(int i, long j) {
        pvh pvhVar = this.b;
        bvh bvhVar = (bvh) pvhVar.k.g(this.c);
        if (bvhVar == null || !bvhVar.I()) {
            return;
        }
        int i2 = ((ail) bvhVar.o()).b.d;
        if (i < 0 || i >= i2) {
            gmg.d("Index (" + i + ") is out of bound of [0, " + i2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        if (bvhVar.J()) {
            gmg.a("Pre-measure called on node that is not placed");
        }
        bvh bvhVar2 = pvhVar.b;
        bvhVar2.r = true;
        ((a41) evh.a(bvhVar)).u((bvh) ((ail) bvhVar.o()).get(i), j);
        Unit unit = Unit.a;
        bvhVar2.r = false;
        this.a.a(i);
    }

    @Override // defpackage.chx
    public final void dispose() {
        this.b.h(this.c);
    }
}
