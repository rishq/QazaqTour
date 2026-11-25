package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t23 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ t23(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:77:0x0146  */
    /* JADX WARN: Code duplicated, block: B:93:0x0187  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        q23 q23Var;
        hv6 hv6Var;
        lv6 lv6Var;
        syf syfVar;
        xui xuiVar;
        cxj cxjVar;
        byte b = this.b;
        byte b2 = 0;
        byte b3 = 3;
        byte b4 = 1;
        Continuation continuation2 = null;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof q23) {
                    q23Var = (q23) continuation;
                    int i = q23Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        q23Var.i = i - Level.ALL_INT;
                    } else {
                        q23Var = new q23(this, continuation);
                    }
                } else {
                    q23Var = new q23(this, continuation);
                }
                Object obj3 = q23Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = q23Var.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    s23 s23Var = new s23(addVar, (v23) obj, b2);
                    q23Var.i = 1;
                    if (((ycd) obj2).collect(s23Var, q23Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof hv6) {
                    hv6Var = (hv6) continuation;
                    int i3 = hv6Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        hv6Var.i = i3 - Level.ALL_INT;
                    } else {
                        hv6Var = new hv6(this, continuation);
                    }
                } else {
                    hv6Var = new hv6(this, continuation);
                }
                Object obj4 = hv6Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = hv6Var.i;
                if (i4 == 0) {
                    hzg.W(obj4);
                    jv6 jv6Var = new jv6(addVar, (x930) obj, b2);
                    hv6Var.i = 1;
                    if (((gv6) obj2).collect(jv6Var, hv6Var) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof lv6) {
                    lv6Var = (lv6) continuation;
                    int i5 = lv6Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        lv6Var.i = i5 - Level.ALL_INT;
                    } else {
                        lv6Var = new lv6(this, continuation);
                    }
                } else {
                    lv6Var = new lv6(this, continuation);
                }
                Object obj5 = lv6Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = lv6Var.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    jv6 jv6Var2 = new jv6(addVar, (x930) obj, b4);
                    lv6Var.i = 1;
                    if (((t23) obj2).collect(jv6Var2, lv6Var) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 3:
                Object objCollect = ((qv6) obj2).collect(new s23(addVar, (qs) obj, b3), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            case 4:
                Object objH = ln1.H(addVar, new ted(continuation2, (a4e) obj, b4), continuation, va6.e, (ycd[]) obj2);
                return objH == vo6.COROUTINE_SUSPENDED ? objH : Unit.a;
            case 5:
                Object objH2 = ln1.H(addVar, new ted(continuation2, (b4e) obj, (byte) 2), continuation, va6.e, (ycd[]) obj2);
                return objH2 == vo6.COROUTINE_SUSPENDED ? objH2 : Unit.a;
            case 6:
                Object objH3 = ln1.H(addVar, new ted(continuation2, (d4e) obj, b3), continuation, va6.e, (ycd[]) obj2);
                return objH3 == vo6.COROUTINE_SUSPENDED ? objH3 : Unit.a;
            case 7:
                if (continuation instanceof syf) {
                    syfVar = (syf) continuation;
                    int i7 = syfVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        syfVar.i = i7 - Level.ALL_INT;
                    } else {
                        syfVar = new syf(this, continuation);
                    }
                } else {
                    syfVar = new syf(this, continuation);
                }
                Object obj6 = syfVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = syfVar.i;
                if (i8 == 0) {
                    hzg.W(obj6);
                    tcb tcbVar = new tcb(addVar, (c) obj, (byte) 18);
                    syfVar.i = 1;
                    if (((yyf) obj2).collect(tcbVar, syfVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof xui) {
                    xuiVar = (xui) continuation;
                    int i9 = xuiVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        xuiVar.i = i9 - Level.ALL_INT;
                    } else {
                        xuiVar = new xui(this, continuation);
                    }
                } else {
                    xuiVar = new xui(this, continuation);
                }
                Object obj7 = xuiVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = xuiVar.i;
                if (i10 == 0) {
                    hzg.W(obj7);
                    s23 s23Var2 = new s23(addVar, (gvi) obj, (byte) 6);
                    xuiVar.i = 1;
                    if (((dgd) obj2).collect(s23Var2, xuiVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            default:
                if (continuation instanceof cxj) {
                    cxjVar = (cxj) continuation;
                    int i11 = cxjVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        cxjVar.i = i11 - Level.ALL_INT;
                    } else {
                        cxjVar = new cxj(this, continuation);
                    }
                } else {
                    cxjVar = new cxj(this, continuation);
                }
                Object obj8 = cxjVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = cxjVar.i;
                if (i12 == 0) {
                    hzg.W(obj8);
                    s23 s23Var3 = new s23(addVar, (gxj) obj, (byte) 7);
                    cxjVar.i = 1;
                    if (((g1s) obj2).b.collect(s23Var3, cxjVar) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
        }
    }
}
