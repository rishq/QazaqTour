package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseBodyNotPresentException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yza {
    public final de1 a;
    public final io6 b;

    public yza(de1 de1Var, io6 io6Var) {
        this.a = de1Var;
        this.b = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Function1 function1, Function2 function2, Continuation continuation) {
        wza wzaVar;
        if (continuation instanceof wza) {
            wzaVar = (wza) continuation;
            int i = wzaVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wzaVar.j = i - Level.ALL_INT;
            } else {
                wzaVar = new wza(this, continuation);
            }
        } else {
            wzaVar = new wza(this, continuation);
        }
        Object objK0 = wzaVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wzaVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            a88 a88Var = new a88(this, function1, function2, (Continuation) null);
            wzaVar.j = 1;
            objK0 = ln1.K0(this.b, a88Var, wzaVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Function1 function1, Continuation continuation) {
        vza vzaVar;
        if (continuation instanceof vza) {
            vzaVar = (vza) continuation;
            int i = vzaVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vzaVar.j = i - Level.ALL_INT;
            } else {
                vzaVar = new vza(this, continuation);
            }
        } else {
            vzaVar = new vza(this, continuation);
        }
        Object obj = vzaVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = vzaVar.j;
        byte b = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        Function2 nm9Var = new nm9(b);
        vzaVar.j = 1;
        Object objA = a(function1, nm9Var, vzaVar);
        return objA == obj2 ? obj2 : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Function1 function1, yk6 yk6Var) {
        xza xzaVar;
        Object objA;
        if (yk6Var instanceof xza) {
            xzaVar = (xza) yk6Var;
            int i = xzaVar.j;
            if ((i & Level.ALL_INT) != 0) {
                xzaVar.j = i - Level.ALL_INT;
            } else {
                xzaVar = new xza(this, yk6Var);
            }
        } else {
            xzaVar = new xza(this, yk6Var);
        }
        Object obj = xzaVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = xzaVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            Function2 x91Var = new x91((byte) 3);
            xzaVar.j = 1;
            objA = a(function1, x91Var, xzaVar);
            if (objA == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            return thB instanceof ExecuteNetworkCall$ResponseBodyNotPresentException ? Unit.a : new fct(thB);
        }
        return Unit.a;
    }
}
