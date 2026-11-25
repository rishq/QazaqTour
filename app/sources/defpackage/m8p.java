package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m8p implements ahz {
    public final long a;
    public final g1s b;
    public final hxa c;
    public final hz0 d;
    public final a6x e;

    public m8p(long j, g1s g1sVar, hxa hxaVar, phm phmVar, ga6 ga6Var, hz0 hz0Var, a6x a6xVar) {
        hz0Var.getClass();
        this.a = j;
        this.b = g1sVar;
        this.c = hxaVar;
        this.d = hz0Var;
        this.e = a6xVar;
    }

    @Override // defpackage.ahz
    public final void a(long j, b40.c cVar, b40.a aVar) {
        this.d.b(new ba4(j, ae0.SavedTabParksListsView, ol0.Trail, null, String.valueOf(this.a), 8));
        this.c.K2(new l32(j, cVar, aVar, (byte) 1));
    }

    @Override // defpackage.ahz
    public final void b(long j) {
        long j2;
        Object next;
        Iterator it = ((Iterable) this.b.b.getValue()).iterator();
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
            this.c.K2(new k32(t60Var, (byte) 3));
            this.d.b(new chz(ov0.SavedDownloads, ae0.SavedTabDownloadsView, null, null, null, null, null, String.valueOf(this.a), null, cv0.StaticMap, v30.d(j2), 1703417));
        }
    }

    @Override // defpackage.ahz
    public final void c(long j) {
        a6x a6xVar = this.e;
        a6xVar.I4(new bz0(this, (y8p) a6xVar.U4(), j, (byte) 15));
    }

    @Override // defpackage.ahz
    public final void f(long j) {
        ae0 ae0Var = ae0.SavedTabParksListsView;
        ol0 ol0Var = ol0.Trail;
        kl0 kl0Var = kl0.ParkList;
        this.d.b(new fhu(ae0Var, null, Long.valueOf(j), ol0Var, null, String.valueOf(this.a), kl0Var, Long.valueOf(j), 550));
        this.c.K2(new m32(j, (byte) 1));
    }

    @Override // defpackage.ahz
    public final void i(long j) {
        Object next;
        Iterator it = ((Iterable) this.b.b.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!v30.b(((t60) next).f.b, j));
        t60 t60Var = (t60) next;
        if (t60Var != null) {
            this.c.K2(new k32(t60Var, (byte) 2));
            this.d.b(new chz(null, ae0.SavedTabDownloadsView, null, null, null, null, null, null, null, cv0.Card, String.valueOf(t60Var.f.b), 1703931));
        }
    }

    @Override // defpackage.ahz
    public final void e() {
    }

    @Override // defpackage.ahz
    public final void d(int i, long j) {
    }
}
