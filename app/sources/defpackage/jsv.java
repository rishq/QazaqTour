package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jsv implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qsv c;

    public /* synthetic */ jsv(qsv qsvVar, byte b) {
        this.b = b;
        this.c = qsvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d620 d620Var;
        boolean z = true;
        switch (this.b) {
            case 0:
                qsv qsvVar = this.c;
                qsvVar.getClass();
                synchronized (qsvVar.s) {
                    try {
                        f620 f620VarE = qsvVar.e();
                        if (f620VarE instanceof e620) {
                            AtomicReference atomicReference = qsvVar.q.a;
                            y4x y4xVar = y4x.BACKGROUND;
                            while (!atomicReference.compareAndSet(null, y4xVar) && atomicReference.get() == null) {
                            }
                            if (((y4x) qsvVar.q.a.get()) == y4x.BACKGROUND) {
                                e620 e620Var = (e620) f620VarE;
                                qsvVar.k(new d620(e620Var.a, e620Var.b, e620Var.c, e620Var.d, e620Var.e, e620Var.f, e620Var.g, true));
                                qsvVar.i.a("emb.is_background_only_part", "1");
                            }
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                qsv qsvVar2 = this.c;
                synchronized (qsvVar2.s) {
                    f620 f620VarE2 = qsvVar2.e();
                    d620Var = f620VarE2 instanceof d620 ? (d620) f620VarE2 : null;
                    if (d620Var != null && !d620Var.h) {
                        long jD = qsvVar2.c.d();
                        qsv.n(qsvVar2, dq00.INACTIVITY_TIMEOUT, jD, new msv(qsvVar2, jD, (byte) 1), new ksv(qsvVar2, jD, (byte) 3), new lsv(qsvVar2, (byte) 3), null, 32);
                        Unit unit2 = Unit.a;
                    }
                    break;
                }
                return;
            default:
                final qsv qsvVar3 = this.c;
                synchronized (qsvVar3.s) {
                    try {
                        f620 f620VarE3 = qsvVar3.e();
                        d620Var = f620VarE3 instanceof d620 ? (d620) f620VarE3 : null;
                        if (d620Var != null && !d620Var.h) {
                            final lbr lbrVar = qsvVar3.u;
                            final long jD2 = qsvVar3.c.d();
                            if (lbrVar == lbr.BACKGROUND && !((zs5) qsvVar3.d).i.q()) {
                                z = false;
                            }
                            final boolean z2 = z;
                            qsv.n(qsvVar3, dq00.MAX_DURATION, jD2, new suu(qsvVar3, lbrVar, jD2), new Function0() { // from class: nsv
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    if (!z2) {
                                        return null;
                                    }
                                    qsv qsvVar4 = qsvVar3;
                                    int i = 0;
                                    int i2 = 0;
                                    Class<qsv> cls = qsv.class;
                                    return qsvVar4.b.L(lbrVar, jD2, false, new djv(i2, qsvVar4, cls, "incrementPartIndex", "incrementPartIndex()I", i, (byte) 17), new djv(i2, qsvVar4, cls, "incrementSessionPartNumber", "incrementSessionPartNumber()I", i, (byte) 18));
                                }
                            }, null, null, 48);
                            Unit unit3 = Unit.a;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
