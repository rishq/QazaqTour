package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yrp implements lal {
    public final lal b;
    public final oh9 c = new oh9((byte) 3);

    public yrp(lal lalVar) {
        this.b = lalVar;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(g gVar) {
        return f.b(this, gVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.lal
    public final Object j(Function1 function1, Continuation continuation) {
        xrp xrpVar;
        boolean z;
        Object objO;
        if (continuation instanceof xrp) {
            xrpVar = (xrp) continuation;
            int i = xrpVar.k;
            if ((i & Level.ALL_INT) != 0) {
                xrpVar.k = i - Level.ALL_INT;
            } else {
                xrpVar = new xrp(this, continuation);
            }
        } else {
            xrpVar = new xrp(this, continuation);
        }
        Object obj = xrpVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xrpVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            oh9 oh9Var = this.c;
            xrpVar.h = function1;
            xrpVar.k = 1;
            synchronized (oh9Var.c) {
                z = oh9Var.a;
            }
            if (z) {
                objO = Unit.a;
            } else {
                d74 d74Var = new d74(1, ozg.b(xrpVar));
                d74Var.q();
                synchronized (oh9Var.c) {
                    ((ArrayList) oh9Var.b).add(d74Var);
                }
                d74Var.i(new z5(oh9Var, d74Var, (byte) 16));
                objO = d74Var.o();
                if (objO != vo6Var) {
                    objO = Unit.a;
                }
            }
            if (objO != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function1 = xrpVar.h;
        hzg.W(obj);
        lal lalVar = this.b;
        xrpVar.h = null;
        xrpVar.k = 2;
        Object objJ = lalVar.j(function1, xrpVar);
        return objJ == vo6Var ? vo6Var : objJ;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(g gVar) {
        return f.c(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return f.d(this, coroutineContext);
    }
}
