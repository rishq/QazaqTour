package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l5n {
    public final uzu a;
    public final Function2 b;
    public j39 c;
    public boolean d;
    public final zk60 e = new zk60((byte) 27);

    public l5n(uzu uzuVar, Function2 function2, j39 j39Var) {
        this.a = uzuVar;
        this.b = function2;
        this.c = j39Var;
    }

    public static void a(msq msqVar) {
        List list = msqVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ssq) list.get(i)).a();
        }
    }

    public final void b(j39 j39Var) {
        this.c = j39Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Function2 function2, yk6 yk6Var) {
        k5n k5nVar;
        if (yk6Var instanceof k5n) {
            k5nVar = (k5n) yk6Var;
            int i = k5nVar.j;
            if ((i & Level.ALL_INT) != 0) {
                k5nVar.j = i - Level.ALL_INT;
            } else {
                k5nVar = new k5n(this, yk6Var);
            }
        } else {
            k5nVar = new k5n(this, yk6Var);
        }
        Object obj = k5nVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k5nVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            this.d = true;
            tim timVar = new tim((Object) this, (Object) function2, continuation, (byte) 9);
            k5nVar.j = 1;
            xrx xrxVar = new xrx(k5nVar, k5nVar.getContext());
            if (wsy.e(xrxVar, true, xrxVar, timVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        this.d = false;
        return Unit.a;
    }
}
