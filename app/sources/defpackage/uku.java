package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uku extends bl20 implements a6x, cku, hxa {
    public final /* synthetic */ b6x c;
    public final /* synthetic */ dl20 d;
    public final wku e;
    public final ofy f;
    public final vhi g;
    public final yif h;
    public final i550 i;
    public final ykg j;
    public final g1s k;

    public uku(wku wkuVar, ofy ofyVar, vhi vhiVar, yif yifVar, i550 i550Var, ykg ykgVar) {
        ofyVar.getClass();
        yifVar.getClass();
        this.c = new b6x(new vku(isg.H(new qz1[0]), lku.a, new iku()));
        this.d = new dl20(null, 3);
        this.e = wkuVar;
        this.f = ofyVar;
        this.g = vhiVar;
        this.h = yifVar;
        this.i = i550Var;
        this.j = ykgVar;
        this.k = oo3.U(vhiVar.c(), a930.G(this), new t4x(5000L, Long.MAX_VALUE), y9a.b);
        ln1.f0(a930.G(this), null, null, new egt(this, null, (byte) 8), 3);
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final vku U4() {
        return (vku) this.c.U4();
    }

    @Override // defpackage.cku
    public final void H0(long j) {
        ln1.f0(a930.G(this), null, null, new lv8(this, j, null, (byte) 12), 3);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.cku
    public final void K0() {
        Object value;
        oku okuVar = U4().c;
        if (okuVar != null) {
            boolean z = okuVar instanceof mku;
            i550 i550Var = this.i;
            if (z) {
                i550Var.getClass();
                i550Var.s(yl0.RemoveDownloadedArea, wl0.KeepAreaDownload);
            } else if (okuVar instanceof kku) {
                i550Var.getClass();
                i550Var.s(yl0.DownloadInProgress, wl0.ProceedWithAreaDownload);
            }
        }
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((vku) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, vku.c(U4(), null, lku.a, null, 5)));
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.d.K2(function0);
    }

    @Override // defpackage.cku
    public final void Z(long j) {
        Object value;
        Continuation continuation = null;
        tfj.b(this.f.a(), "SavedAreasViewModel", d6e.i(j, "cancelAreaDownload: areaId="), null, 12);
        i550 i550Var = this.i;
        i550Var.getClass();
        i550Var.s(yl0.DownloadInProgress, wl0.CancelAreaDownload);
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((vku) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, vku.c(U4(), null, lku.a, null, 5)));
        ln1.f0(a930.G(this), null, null, new z32((Object) this, j, continuation, (byte) 9), 3);
    }

    @Override // defpackage.cku
    public final void o5(long j) {
        Object value;
        Continuation continuation = null;
        tfj.b(this.f.a(), "SavedAreasViewModel", d6e.i(j, "retryAreaDownload: areaId="), null, 12);
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((vku) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, vku.c(U4(), null, lku.a, null, 5)));
        ln1.f0(a930.G(this), null, null, new tku(this, j, continuation, (byte) 1), 3);
    }

    @Override // defpackage.cku
    public final void s5() {
        dl20 dl20Var = this.d;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        qku qkuVar = qku.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(qkuVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) qkuVar, (Continuation) null, (byte) 29), 3);
    }

    @Override // defpackage.cku
    public final void t3(long j) {
        Object value;
        Continuation continuation = null;
        tfj.b(this.f.a(), "SavedAreasViewModel", d6e.i(j, "removeAreaDownload: areaId="), null, 12);
        i550 i550Var = this.i;
        i550Var.getClass();
        i550Var.s(yl0.RemoveDownloadedArea, wl0.RemoveAreaDownload);
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((vku) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, vku.c(U4(), null, lku.a, null, 5)));
        ln1.f0(a930.G(this), null, null, new tku(this, j, continuation, (byte) 0), 3);
    }

    @Override // defpackage.cku
    public final void u3(long j) {
        Object next;
        Object value;
        Object value2;
        i550 i550Var = this.i;
        ((hz0) i550Var.c).b(new r02(null, kh0.SavedAreaList, null, 5));
        Iterator it = ((Iterable) this.k.b.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((l22) next).a.a != j);
        l22 l22Var = (l22) next;
        if (l22Var != null) {
            nn9 nn9Var = l22Var.b;
            if (nn9Var.equals(ln9.a)) {
                k530.f("If it's not downloaded it shouldn't be showing up in downloads.");
                return;
            }
            boolean zEquals = nn9Var.equals(fn9.a);
            b6x b6xVar = this.c;
            if (zEquals) {
                b6xVar.I4(new bz0((Object) this, j, (byte) 18));
                return;
            }
            if ((nn9Var instanceof in9) || nn9Var.equals(kn9.a)) {
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((vku) b6xVar.U4()).getClass();
                    ((hz0) i550Var.c).b(new c02(yl0.DownloadInProgress, ((kx50) i550Var.d).m().a.getAnalyticsValue()));
                } while (!e6xVar.k(value, vku.c(U4(), null, new kku(j), null, 5)));
                return;
            }
            if (!nn9Var.equals(gn9.a) && !nn9Var.equals(mn9.a)) {
                k530.a();
                return;
            }
            b6xVar.getClass();
            e6x e6xVar2 = b6xVar.c;
            do {
                value2 = e6xVar2.getValue();
                ((vku) b6xVar.U4()).getClass();
            } while (!e6xVar2.k(value2, vku.c(U4(), null, new nku(j), null, 5)));
        }
    }
}
