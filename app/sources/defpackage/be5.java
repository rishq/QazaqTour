package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class be5 extends qgn {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public be5(gjn gjnVar) {
        this.b = (byte) 1;
        this.c = gjnVar;
        this.d = new AtomicInteger();
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        cjn cjnVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ae5 ae5Var = new ae5(mznVar, (qgn) obj, (byte) 0);
                mznVar.c(ae5Var);
                ((xd5) obj2).i(ae5Var);
                break;
            case 1:
                gjn gjnVar = (gjn) obj2;
                gjnVar.b(mznVar);
                if (((AtomicInteger) obj).incrementAndGet() == 1) {
                    AtomicReference atomicReference = gjnVar.c;
                    while (true) {
                        cjnVar = (cjn) atomicReference.get();
                        if (cjnVar == null || cjnVar.isDisposed()) {
                            cjn cjnVar2 = new cjn(gjnVar.d.call());
                            while (true) {
                                if (atomicReference.compareAndSet(cjnVar, cjnVar2)) {
                                    cjnVar = cjnVar2;
                                } else if (atomicReference.get() != cjnVar) {
                                }
                            }
                        }
                    }
                    AtomicBoolean atomicBoolean = cjnVar.e;
                    if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
                        gjnVar.b.b(cjnVar);
                        break;
                    }
                }
                break;
            case 2:
                try {
                    Object objApply = ((x3e) obj).apply(obj2);
                    cn1.d0(objApply, "The mapper returned a null ObservableSource");
                    njn njnVar = (njn) objApply;
                    if (!(njnVar instanceof Callable)) {
                        njnVar.b(mznVar);
                    } else {
                        try {
                            Object objCall = ((Callable) njnVar).call();
                            if (objCall != null) {
                                hjn hjnVar = new hjn(objCall, mznVar);
                                mznVar.c(hjnVar);
                                hjnVar.run();
                            } else {
                                v9a.complete(mznVar);
                            }
                        } catch (Throwable th) {
                            hvo.K(th);
                            v9a.error(th, mznVar);
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    v9a.error(th2, mznVar);
                    return;
                }
                break;
            default:
                ((gfw) obj2).j(new cfw(mznVar, (au6) obj));
                break;
        }
    }

    public /* synthetic */ be5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
