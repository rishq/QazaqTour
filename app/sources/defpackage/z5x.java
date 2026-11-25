package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z5x extends e98 implements ssv, rsv {
    public final qtg i;
    public final Function1 j;
    public final String k;
    public final AtomicReference l;
    public final AtomicReference m;
    public final AtomicReference n;
    public final AtomicBoolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5x(qtg qtgVar, Function1 function1, Object obj, final int i) {
        super(qtgVar, new t040(new Function0() { // from class: y5x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(i);
            }
        }), ((zwu) function1.invoke(obj)).c.concat("_state_data_source"));
        obj.getClass();
        this.i = qtgVar;
        this.j = function1;
        this.k = "emb.state.".concat(((zwu) function1.invoke(obj)).c);
        this.l = new AtomicReference(obj);
        this.m = new AtomicReference();
        this.n = new AtomicReference(c0f.h);
        this.o = new AtomicBoolean(false);
    }

    public static void i(AtomicReference atomicReference, int i, int i2) {
        synchronized (atomicReference) {
            uc10 uc10Var = (uc10) atomicReference.get();
            atomicReference.set(new uc10(uc10Var.a + i, uc10Var.b + i2));
            Unit unit = Unit.a;
        }
    }

    public static void j(z5x z5xVar, Object obj, long j) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        AtomicReference atomicReference = z5xVar.n;
        AtomicReference atomicReference2 = z5xVar.l;
        obj.getClass();
        AtomicBoolean atomicBoolean = z5xVar.o;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            Object obj2 = atomicReference2.get();
            obj2.getClass();
            z5xVar.g(obj2);
        }
        Object andSet = atomicReference2.getAndSet(obj);
        rfy rfyVar = (rfy) z5xVar.m.get();
        i(atomicReference, 0, 0);
        if (rfyVar != null) {
        } else {
            i(atomicReference, 1, 0);
        }
    }

    @Override // defpackage.rsv
    public final void a() {
        Object obj = this.l.get();
        obj.getClass();
        g(obj);
    }

    @Override // defpackage.ssv
    public final void d() {
        rfy rfyVar = (rfy) this.m.getAndSet(null);
        if (rfyVar != null) {
            Object obj = this.n.get();
            obj.getClass();
            uc10 uc10Var = (uc10) obj;
            sfy sfyVar = rfyVar.a;
            int i = uc10Var.a;
            if (i > 0) {
                sfyVar.a("emb.state.not_in_session", String.valueOf(i));
            }
            int i2 = uc10Var.b;
            if (i2 > 0) {
                sfyVar.a("emb.state.dropped_by_instrumentation", String.valueOf(i2));
            }
            baj.e0(sfyVar, null, 3);
        }
    }

    @Override // defpackage.e98
    public void f() {
        if (h() && this.o.compareAndSet(false, true)) {
            Object obj = this.l.get();
            obj.getClass();
            g(obj);
        }
    }

    public final void g(Object obj) {
        qtg qtgVar = this.i;
        if (this.o.get()) {
            xsv xsvVar = ((zsv) qtgVar.o).e;
            if ((xsvVar != null ? xsvVar.a : null) != null) {
                try {
                    AtomicReference atomicReference = this.m;
                    ufy ufyVar = qtgVar.b;
                    zwu zwuVar = (zwu) this.j.invoke(obj);
                    ufyVar.getClass();
                    zwuVar.getClass();
                    atomicReference.set(new rfy(zti.T(ufyVar, zwuVar, ufyVar.a.d(), null, null, null, 92)));
                } catch (Throwable th) {
                    ((zxg) this.e).c(mxg.d, th);
                }
            }
        }
    }

    public boolean h() {
        return true;
    }
}
