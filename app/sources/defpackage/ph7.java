package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ph7 extends lwx implements a4e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ph7(Object obj, Continuation continuation, byte b) {
        super(4, continuation);
        this.h = b;
        this.m = obj;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.h;
        Object obj5 = this.m;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ph7 ph7Var = new ph7((n640) obj5, (Continuation) obj4, (byte) 0);
                ph7Var.k = (rie) obj;
                ph7Var.j = zBooleanValue;
                ph7Var.l = (rie) obj3;
                return ph7Var.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                ph7 ph7Var2 = new ph7((rgg) obj5, (Continuation) obj4, (byte) 1);
                ph7Var2.k = (tfg) obj;
                ph7Var2.l = (Long) obj2;
                ph7Var2.j = zBooleanValue2;
                return ph7Var2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objK;
        byte b = this.h;
        Object obj2 = this.m;
        boolean z = true;
        Continuation continuation = null;
        switch (b) {
            case 0:
                rie rieVar = (rie) this.k;
                boolean z2 = this.j;
                rie rieVar2 = (rie) this.l;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                n640 n640Var = (n640) obj2;
                this.k = null;
                this.l = null;
                this.j = z2;
                this.i = true;
                n640Var.getClass();
                Object obj3 = sh7.a;
                if (rieVar2 != null) {
                    rieVar.getClass();
                    boolean z4 = rieVar.f() <= rieVar2.d() && rieVar2.f() <= rieVar.d();
                    List listC = rieVar.c();
                    if ((listC instanceof Collection) && listC.isEmpty()) {
                        z = false;
                    } else {
                        Iterator it = listC.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                pr4 pr4Var = (pr4) it.next();
                                List listC2 = rieVar2.c();
                                if (!(listC2 instanceof Collection) || !listC2.isEmpty()) {
                                    Iterator it2 = listC2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            pr4 pr4Var2 = (pr4) it2.next();
                                            if (((Number) pr4Var.f()).doubleValue() > ((Number) pr4Var2.l()).doubleValue() || ((Number) pr4Var2.f()).doubleValue() > ((Number) pr4Var.l()).doubleValue()) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            } else {
                                z = false;
                            }
                        }
                    }
                    if (!z4 || !z) {
                        objK = new th7(rieVar2);
                        obj3 = objK;
                    }
                } else if (!z2) {
                    objK = n640Var.K(rieVar, this);
                    obj3 = objK;
                }
                return obj3 == vo6Var ? vo6Var : obj3;
            default:
                tfg tfgVar = (tfg) this.k;
                Long l = (Long) this.l;
                boolean z5 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    if (!z5 || tfgVar.b.isEmpty()) {
                        return zel.d;
                    }
                    io6 io6Var = ((rgg) obj2).j;
                    tzf tzfVar = new tzf(tfgVar, l, continuation, (byte) 2);
                    this.k = null;
                    this.l = null;
                    this.j = z5;
                    this.i = true;
                    obj = ln1.K0(io6Var, tzfVar, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return (zel) obj;
        }
    }
}
