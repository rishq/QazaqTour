package defpackage;

import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n820 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ v820 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n820(byte b, v820 v820Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = v820Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        v820 v820Var = this.j;
        switch (b) {
            case 0:
                n820 n820Var = new n820((byte) 0, v820Var, continuation);
                n820Var.i = obj;
                return n820Var;
            case 1:
                n820 n820Var2 = new n820((byte) 1, v820Var, continuation);
                n820Var2.i = obj;
                return n820Var2;
            case 2:
                n820 n820Var3 = new n820((byte) 2, v820Var, continuation);
                n820Var3.i = obj;
                return n820Var3;
            case 3:
                n820 n820Var4 = new n820((byte) 3, v820Var, continuation);
                n820Var4.i = obj;
                return n820Var4;
            default:
                n820 n820Var5 = new n820((byte) 4, v820Var, continuation);
                n820Var5.i = obj;
                return n820Var5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((n820) create((pyi) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((n820) create((tgr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((n820) create((tz00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((n820) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((n820) create((i1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objInvoke;
        Object value;
        w820 w820VarU4;
        Object inhVar;
        xow xowVar;
        byte b = this.h;
        v820 v820Var = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                pyi pyiVar = (pyi) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                g820 g820Var = new g820(v820Var, (byte) 1);
                pyiVar.getClass();
                if (pyiVar instanceof oyi) {
                    objInvoke = g820Var.invoke(((oyi) pyiVar).a);
                } else {
                    if (!(pyiVar instanceof lyi)) {
                        k530.a();
                        return null;
                    }
                    objInvoke = rb.b;
                }
                ub ubVar = (ub) objInvoke;
                b6x b6xVar = v820Var.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    kmu kmuVar = v820Var.e;
                    w820VarU4 = v820Var.U4();
                    kmuVar.getClass();
                    w820VarU4.getClass();
                } while (!e6xVar.k(value, w820.c(w820VarU4, null, ubVar, null, null, false, 0, null, null, null, null, 1021)));
                if (v820Var.r != null && (v820Var.U4().c instanceof tb)) {
                    Iterator it = v820Var.U4().c.b().b.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                        } else if (!Intrinsics.f(((za) it.next()).h, v820Var.r)) {
                            i++;
                        }
                    }
                    v820Var.E6(i >= 0 ? i : 0);
                    v820Var.r = null;
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                v820Var.c.I4(new z320(v820Var, (tgr) obj2, (byte) 2));
                return Unit.a;
            case 2:
                tz00 tz00Var = (tz00) obj2;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pyi pyiVar2 = (pyi) tz00Var.b;
                y5z y5zVar = new y5z((bgr) tz00Var.d, v820Var, (tgr) tz00Var.c, HttpConstants.CR);
                pyiVar2.getClass();
                if (pyiVar2 instanceof oyi) {
                    inhVar = y5zVar.invoke(((oyi) pyiVar2).a);
                } else {
                    if (!(pyiVar2 instanceof lyi)) {
                        k530.a();
                        return null;
                    }
                    Throwable th = ((lyi) pyiVar2).a;
                    th.getClass();
                    inhVar = new inh(th instanceof NetworkDisconnectedException ? c8x.c : c8x.b);
                }
                lnh lnhVar = (lnh) inhVar;
                if (lnhVar != null) {
                    v820Var.c.I4(new z320(v820Var, lnhVar, (byte) 3));
                }
                return Unit.a;
            case 3:
                Pair pair = (Pair) obj2;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pyi pyiVar3 = (pyi) pair.b;
                pyi pyiVar4 = (pyi) pair.c;
                pyiVar3.getClass();
                boolean z = pyiVar3 instanceof oyi;
                if (z && !v820Var.h.isConnected()) {
                    xowVar = xow.Offline;
                } else if (z) {
                    pyiVar4.getClass();
                    if (pyiVar4 instanceof lyi) {
                        xowVar = xow.AchievementsError;
                    } else {
                        xowVar = xow.None;
                    }
                } else {
                    xowVar = xow.None;
                }
                v820Var.c.I4(new z320(v820Var, xowVar, (byte) 4));
                return Unit.a;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                v820Var.c.I4(new z320(v820Var, (i1r) obj2, (byte) 5));
                return Unit.a;
        }
    }
}
