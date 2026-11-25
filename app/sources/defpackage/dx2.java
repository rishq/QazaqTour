package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dx2 extends p7h {
    public static final /* synthetic */ long k = rp.a.objectFieldOffset(dx2.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final d74 h;
    public ij9 i;
    public final /* synthetic */ fx2 j;

    public dx2(fx2 fx2Var, d74 d74Var) {
        this.j = fx2Var;
        this.h = d74Var;
    }

    @Override // defpackage.p7h
    public final boolean j() {
        return false;
    }

    @Override // defpackage.p7h
    public final void k(Throwable th) throws DispatchException {
        d74 d74Var = this.h;
        if (th != null) {
            pq8 pq8VarE = d74Var.E(new gf5(th, false), null);
            if (pq8VarE != null) {
                d74Var.x(pq8VarE);
                ex2 ex2Var = (ex2) rp.a.getObjectVolatile(this, k);
                if (ex2Var != null) {
                    ex2Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = fx2.b;
        fx2 fx2Var = this.j;
        if (atomicIntegerFieldUpdater.decrementAndGet(fx2Var) == 0) {
            dt8[] dt8VarArr = fx2Var.a;
            ArrayList arrayList = new ArrayList(dt8VarArr.length);
            for (dt8 dt8Var : dt8VarArr) {
                arrayList.add(dt8Var.b());
            }
            ect ectVar = gct.c;
            d74Var.resumeWith(arrayList);
        }
    }
}
