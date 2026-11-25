package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mgw extends zpw {
    public Object c;
    public Object d;
    public ohl e;
    public ohl f;
    public yiv g;
    public final kiu h;
    public final o6s i;

    public mgw() {
        super((byte) 0);
        this.h = new kiu(this, (byte) 26);
        sau sauVar = new sau(this, (byte) 20);
        cqw.b(cqw.a);
        synchronized (cqw.c) {
            cqw.h = CollectionsKt.t0(cqw.h, sauVar);
            Unit unit = Unit.a;
        }
        this.i = new o6s(sauVar, (byte) 6);
    }

    @Override // defpackage.zpw
    public final void a(yiv yivVar) {
        this.d = null;
        this.f = null;
    }

    @Override // defpackage.zpw
    public final void b() {
        synchronized (this.a) {
            try {
                this.c = this.d;
                if (this.f == null) {
                    this.e = null;
                } else {
                    ohl ohlVar = this.e;
                    if (ohlVar == null) {
                        ohl ohlVar2 = kuu.a;
                        ohlVar = new ohl();
                        this.e = ohlVar;
                    }
                    this.e = this.f;
                    this.f = ohlVar;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zpw
    public final void c() {
        this.i.d();
        this.d = null;
        this.f = null;
        synchronized (this.a) {
            this.g = null;
            this.c = null;
            this.e = null;
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.zpw
    public final Function1 d(yiv yivVar) {
        yiv yivVar2 = this.g;
        if (yivVar2 != null && !yivVar2.equals(yivVar)) {
            fyq.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.g = yivVar;
        return this.h;
    }

    @Override // defpackage.zpw
    public final void e(ch4 ch4Var) {
        this.g = null;
        this.d = null;
        this.f = null;
        b();
    }
}
