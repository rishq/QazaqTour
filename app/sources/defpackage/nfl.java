package defpackage;

import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nfl extends zpw {
    public final nhl c;
    public final ArrayList d;
    public final ohl e;
    public final nhl f;
    public final o6s g;

    public nfl() {
        super((byte) 0);
        this.c = hzg.l();
        this.d = new ArrayList();
        ohl ohlVar = kuu.a;
        this.e = new ohl();
        this.f = new nhl();
        w5l w5lVar = new w5l(this, (byte) 2);
        cqw.b(cqw.a);
        synchronized (cqw.c) {
            cqw.h = CollectionsKt.t0(cqw.h, w5lVar);
            Unit unit = Unit.a;
        }
        this.g = new o6s(w5lVar, (byte) 6);
    }

    @Override // defpackage.zpw
    public final void a(yiv yivVar) {
        this.d.add(new lfl(yivVar));
    }

    @Override // defpackage.zpw
    public final void b() {
        synchronized (this.a) {
            try {
                ArrayList arrayList = this.d;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    mfl mflVar = (mfl) arrayList.get(i);
                    if (mflVar instanceof kfl) {
                        hzg.d(this.c, ((kfl) mflVar).a, ((kfl) mflVar).b);
                    } else {
                        if (!(mflVar instanceof lfl)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        hzg.R(this.c, ((lfl) mflVar).a);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d.clear();
    }

    @Override // defpackage.zpw
    public final void c() {
        this.g.d();
        this.d.clear();
        this.f.a();
        synchronized (this.a) {
            this.c.a();
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.zpw
    public final Function1 d(yiv yivVar) {
        nhl nhlVar = this.f;
        Function1 v5kVar = (Function1) nhlVar.g(yivVar);
        if (v5kVar == null) {
            v5kVar = new v5k((Object) this, (Object) yivVar, (byte) 21);
            int iF = nhlVar.f(yivVar);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = nhlVar.c;
            Object obj = objArr[iF];
            nhlVar.b[iF] = yivVar;
            objArr[iF] = v5kVar;
        }
        return v5kVar;
    }

    @Override // defpackage.zpw
    public final void e(ch4 ch4Var) {
        this.f.j(ch4Var);
        a(ch4Var);
        b();
    }
}
