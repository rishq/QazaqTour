package defpackage;

import android.content.res.Resources;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q31 extends v4e implements y3e {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q31(sm3 sm3Var, byte b) {
        super(3, sm3Var, sm3.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        this.b = b;
        switch (b) {
            case 2:
                super(3, sm3Var, sm3.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Integer num;
        boolean zB = false;
        byte b = 0;
        zB = false;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        zB = false;
        switch (this.b) {
            case 0:
                if (obj != null) {
                    rbc.f();
                    return null;
                }
                a41 a41Var = (a41) this.receiver;
                Resources resources = a41Var.getContext().getResources();
                return Boolean.valueOf(j41.a.a(a41Var, null, new yi5(new m39(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), ((bhw) obj2).a, (Function1) obj3)));
            case 1:
                Function1 function1 = ((sm3) this.receiver).c;
                function1.getClass();
                rzi.B(function1, obj2, (CoroutineContext) obj3);
                return Unit.a;
            case 2:
                Object obj4 = ((sh4) obj2).a;
                Function1 function2 = ((sm3) this.receiver).c;
                function2.getClass();
                Object objB = sh4.b(obj4);
                objB.getClass();
                rzi.B(function2, objB, (CoroutineContext) obj3);
                return Unit.a;
            case 3:
                ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                ((g9f) obj).getClass();
                ((o6v) this.receiver).getClass();
                return Unit.a;
            case 4:
                long jLongValue = ((Number) obj).longValue();
                int iIntValue = ((Number) obj2).intValue();
                String str = (String) obj3;
                str.getClass();
                idf idfVar = (idf) ((v8f) this.receiver);
                idfVar.getClass();
                idfVar.j.c(new zaf(0L, new jaf(jLongValue, iIntValue + 1)));
                ln1.f0(a930.G(idfVar), null, null, new ji1(idfVar, (Continuation) null, jLongValue, str), 3);
                return Unit.a;
            case 5:
                ((Number) obj2).intValue();
                dc8 dc8Var = ((cc8) this.receiver).e;
                return khg.z0(dc8Var.a, true, false, new yb8((hvt) obj, dc8Var), (Continuation) obj3);
            case 6:
                long jLongValue2 = ((Number) obj).longValue();
                String str2 = (String) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                str2.getClass();
                wpn wpnVar = (wpn) this.receiver;
                wpnVar.getClass();
                if (Intrinsics.f(wpnVar.g.a(), jxm.c) || !zBooleanValue) {
                    ln1.f0(a930.G(wpnVar), null, null, new mpn(wpnVar, jLongValue2, str2, zBooleanValue, (Continuation) null), 3);
                } else {
                    wpnVar.i.a.b(new uln((byte) 3));
                    Long lValueOf = Long.valueOf(jLongValue2);
                    e6x e6xVar = wpnVar.t;
                    Boolean bool = Boolean.TRUE;
                    e6xVar.getClass();
                    e6xVar.m(null, bool);
                    wpnVar.r.l(lValueOf);
                }
                return Unit.a;
            case 7:
                v7a v7aVar = (v7a) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                d5a d5aVar = (d5a) obj3;
                d5aVar.getClass();
                p27 p27Var = (p27) ((n27) this.receiver);
                p27Var.getClass();
                o27 o27Var = p27Var.l;
                if (o27Var != null && o27Var.a.c() && (v7aVar == null || v7aVar.f() != null)) {
                    zdk zdkVar = p27Var.h.c.g;
                    if (!zBooleanValue2) {
                        AtomicInteger atomicInteger = o27Var.c;
                        int i4 = 500;
                        if (zdkVar != null) {
                            v88 v88Var = (v88) zdkVar.e;
                            num = v88Var != null ? v88Var.c : null;
                            if (num != null) {
                                int iIntValue2 = num.intValue();
                                if (iIntValue2 >= 0) {
                                    i = iIntValue2;
                                }
                            } else {
                                i = 500;
                            }
                            i4 = i;
                        }
                        zB = p27Var.b(atomicInteger, i4, "span");
                    } else if (d5aVar.equals(e4a.c)) {
                        AtomicInteger atomicInteger2 = o27Var.e;
                        int i5 = 2000;
                        if (zdkVar != null) {
                            v88 v88Var2 = (v88) zdkVar.e;
                            num = v88Var2 != null ? v88Var2.e : null;
                            if (num != null) {
                                int iIntValue3 = num.intValue();
                                if (iIntValue3 >= 0) {
                                    i2 = iIntValue3;
                                }
                            } else {
                                i2 = 2000;
                            }
                            i5 = i2;
                        }
                        zB = p27Var.b(atomicInteger2, i5, "network_span");
                    } else {
                        AtomicInteger atomicInteger3 = o27Var.d;
                        int i6 = 1500;
                        if (zdkVar != null) {
                            v88 v88Var3 = (v88) zdkVar.e;
                            num = v88Var3 != null ? v88Var3.d : null;
                            if (num != null) {
                                int iIntValue4 = num.intValue();
                                if (iIntValue4 >= 0) {
                                    i3 = iIntValue4;
                                }
                            } else {
                                i3 = 1500;
                            }
                            i6 = i3;
                        }
                        zB = p27Var.b(atomicInteger3, i6, "span");
                    }
                }
                return Boolean.valueOf(zB);
            case 8:
                g9f g9fVar = (g9f) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                g9fVar.getClass();
                ((e4p) this.receiver).L3(g9fVar, iIntValue5);
                return Unit.a;
            case 9:
                ((String) obj3).getClass();
                return ((ubx) this.receiver).b((Uri) obj, (String) obj2);
            case 10:
                ((String) obj3).getClass();
                return ((ubx) this.receiver).c((Uri) obj, (String) obj2);
            case 11:
                rl4 rl4Var = (rl4) obj;
                ch10 ch10Var = (ch10) obj2;
                rhl rhlVar = (rhl) obj3;
                rl4Var.getClass();
                ch10Var.getClass();
                rhlVar.getClass();
                ((dh10) this.receiver).getClass();
                return new yl4(rl4Var, ch10Var, rhlVar);
            case 12:
                long j = ((l220) obj).a;
                nhi nhiVar = (nhi) obj2;
                int iIntValue6 = ((Number) obj3).intValue();
                nhiVar.getClass();
                rhi rhiVar = (rhi) this.receiver;
                rhiVar.getClass();
                ofy ofyVar = rhiVar.a;
                caz cazVar = rhi.b;
                ofyVar.f(cazVar);
                try {
                    new laz(ofyVar, cazVar).a(new tz0(new mfi(Long.valueOf(iIntValue6), String.valueOf(j), rhi.a(nhiVar))));
                    ofyVar.c(cazVar);
                    return Unit.a;
                } catch (Exception e) {
                    ofyVar.e(cazVar);
                    throw e;
                }
            case 13:
                long j2 = ((l220) obj).a;
                nhi nhiVar2 = (nhi) obj2;
                int iIntValue7 = ((Number) obj3).intValue();
                nhiVar2.getClass();
                rhi rhiVar2 = (rhi) this.receiver;
                rhiVar2.getClass();
                ofy ofyVar2 = rhiVar2.a;
                caz cazVar2 = rhi.b;
                ofyVar2.f(cazVar2);
                try {
                    laz lazVar = new laz(ofyVar2, cazVar2);
                    lazVar.a(new tz0(new nfi(Long.valueOf(iIntValue7), String.valueOf(j2), rhi.a(nhiVar2))));
                    if (!(nhiVar2 instanceof lhi)) {
                        b = nhiVar2 instanceof mhi ? (byte) 1 : (byte) -2;
                    }
                    if (b == 0) {
                        lazVar.a(new tz0(new hc4(6, null, null, String.valueOf(j2))));
                    } else if (b != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ofyVar2.c(cazVar2);
                    return Unit.a;
                } catch (Exception e2) {
                    ofyVar2.e(cazVar2);
                    throw e2;
                }
            default:
                long j3 = ((l220) obj).a;
                nhi nhiVar3 = (nhi) obj2;
                int iIntValue8 = ((Number) obj3).intValue();
                nhiVar3.getClass();
                rhi rhiVar3 = (rhi) this.receiver;
                rhiVar3.getClass();
                ofy ofyVar3 = rhiVar3.a;
                caz cazVar3 = rhi.b;
                ofyVar3.f(cazVar3);
                try {
                    new laz(ofyVar3, cazVar3).a(new tz0(new ofi(Long.valueOf(iIntValue8), String.valueOf(j3), rhi.a(nhiVar3))));
                    ofyVar3.c(cazVar3);
                    return Unit.a;
                } catch (Exception e3) {
                    ofyVar3.e(cazVar3);
                    throw e3;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q31(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
