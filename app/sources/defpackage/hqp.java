package defpackage;

import android.database.SQLException;
import ch.qos.logback.classic.Level;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hqp implements un00, xyr {
    public final Function2 a;
    public final ofu b;
    public final AtomicInteger c;
    public tn00 d;

    public hqp(Function2 function2, ofu ofuVar) {
        ofuVar.getClass();
        this.a = function2;
        this.b = ofuVar;
        this.c = new AtomicInteger(0);
    }

    @Override // defpackage.un00
    public final Object a(tn00 tn00Var, Function2 function2, lwx lwxVar) {
        Object objInvoke = this.a.invoke(new x11(this, tn00Var, function2, null, (byte) 10), lwxVar);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.hvq
    public final Object b(String str, Function1 function1, yk6 yk6Var) {
        fqp fqpVar;
        if (yk6Var instanceof fqp) {
            fqpVar = (fqp) yk6Var;
            int i = fqpVar.l;
            if ((i & Level.ALL_INT) != 0) {
                fqpVar.l = i - Level.ALL_INT;
            } else {
                fqpVar = new fqp(this, yk6Var);
            }
        } else {
            fqpVar = new fqp(this, yk6Var);
        }
        Object objC = fqpVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = fqpVar.l;
        if (i2 == 0) {
            hzg.W(objC);
            fqpVar.h = str;
            fqpVar.i = function1;
            fqpVar.l = 1;
            objC = c(fqpVar);
            if (objC != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objC);
                return objC;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function1 = fqpVar.i;
        str = fqpVar.h;
        hzg.W(objC);
        String str2 = str;
        Function1 function2 = function1;
        Continuation continuation = null;
        if (((Boolean) objC).booleanValue()) {
            gqp gqpVar = new gqp(this, str2, function2, continuation, (byte) 0);
            fqpVar.h = null;
            fqpVar.i = null;
            fqpVar.l = 2;
            Object objInvoke = this.a.invoke(gqpVar, fqpVar);
            return objInvoke == obj ? obj : objInvoke;
        }
        ufu ufuVarI1 = this.b.i1(str2);
        try {
            Object objInvoke2 = function2.invoke(ufuVarI1);
            sm30.p(ufuVarI1, null);
            return objInvoke2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.un00
    public final Boolean c(Continuation continuation) {
        return Boolean.valueOf(this.d != null || this.b.X0());
    }

    @Override // defpackage.xyr
    public final ofu d() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(tn00 tn00Var, Function2 function2, yk6 yk6Var) {
        eqp eqpVar;
        if (yk6Var instanceof eqp) {
            eqpVar = (eqp) yk6Var;
            int i = eqpVar.k;
            if ((i & Level.ALL_INT) != 0) {
                eqpVar.k = i - Level.ALL_INT;
            } else {
                eqpVar = new eqp(this, yk6Var);
            }
        } else {
            eqpVar = new eqp(this, yk6Var);
        }
        Object objInvoke = eqpVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = eqpVar.k;
        AtomicInteger atomicInteger = this.c;
        boolean z = true;
        ofu ofuVar = this.b;
        try {
            if (i2 == 0) {
                hzg.W(objInvoke);
                int i3 = dqp.a[tn00Var.ordinal()];
                if (i3 == 1) {
                    p2j.K(ofuVar, "BEGIN DEFERRED TRANSACTION");
                } else if (i3 == 2) {
                    p2j.K(ofuVar, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i3 != 3) {
                        k530.a();
                        return null;
                    }
                    p2j.K(ofuVar, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.d = tn00Var;
                }
                Object cqpVar = new cqp(this, (byte) 0);
                eqpVar.h = true;
                eqpVar.k = 1;
                objInvoke = function2.invoke(cqpVar, eqpVar);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = eqpVar.h;
                hzg.W(objInvoke);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.d = null;
            }
            if (z) {
                p2j.K(ofuVar, "END TRANSACTION");
                return objInvoke;
            }
            p2j.K(ofuVar, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.d = null;
                    }
                    p2j.K(ofuVar, "ROLLBACK TRANSACTION");
                } catch (SQLException e) {
                    lza.a(th, e);
                }
                throw th2;
            }
        }
    }
}
