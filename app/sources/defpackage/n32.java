package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n32 implements ahz {
    public final g1s a;
    public final hxa b;
    public final hz0 c;
    public final a6x d;

    public n32(g1s g1sVar, hxa hxaVar, elv elvVar, hz0 hz0Var, a6x a6xVar) {
        hz0Var.getClass();
        this.a = g1sVar;
        this.b = hxaVar;
        this.c = hz0Var;
        this.d = a6xVar;
    }

    @Override // defpackage.ahz
    public final void a(long j, b40.c cVar, b40.a aVar) {
        this.c.b(new ba4(j, ae0.SavedTabAreasListView, ol0.Trail, null, null, 24));
        this.b.K2(new l32(j, cVar, aVar, (byte) 0));
    }

    @Override // defpackage.ahz
    public final void b(long j) {
        long j2;
        Object next;
        Iterator it = ((Iterable) this.a.b.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                j2 = j;
                next = null;
                break;
            } else {
                next = it.next();
                j2 = j;
            }
        } while (!v30.b(((t60) next).f.b, j2));
        t60 t60Var = (t60) next;
        if (t60Var != null) {
            this.b.K2(new k32(t60Var, (byte) 1));
            this.c.b(new chz(ov0.SavedDownloads, ae0.SavedTabDownloadsView, null, null, null, null, null, null, null, cv0.StaticMap, v30.d(j2), 1703929));
        }
    }

    @Override // defpackage.ahz
    public final void c(long j) {
        a6x a6xVar = this.d;
        a6xVar.I4(new bz0(this, (b42) a6xVar.U4(), j, (byte) 1));
    }

    @Override // defpackage.ahz
    public final void f(long j) {
        this.c.b(new fhu(ae0.SavedTabAreasListView, null, Long.valueOf(j), ol0.Trail, null, null, kl0.SavedTabAreasMapView, Long.valueOf(j), 614));
        this.b.K2(new m32(j, (byte) 0));
    }

    @Override // defpackage.ahz
    public final void i(long j) {
        Object next;
        Iterator it = ((Iterable) this.a.b.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!v30.b(((t60) next).f.b, j));
        t60 t60Var = (t60) next;
        if (t60Var != null) {
            this.b.K2(new k32(t60Var, (byte) 0));
            this.c.b(new chz(null, ae0.SavedTabAreasListView, null, null, null, null, null, null, null, cv0.Card, String.valueOf(t60Var.f.b), 1703931));
        }
    }

    @Override // defpackage.ahz
    public final void e() {
    }

    @Override // defpackage.ahz
    public final void d(int i, long j) {
    }
}
