package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hn7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ yq7 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hn7(yq7 yq7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = yq7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        yq7 yq7Var = this.j;
        switch (b) {
            case 0:
                hn7 hn7Var = new hn7(yq7Var, continuation, (byte) 0);
                hn7Var.i = obj;
                return hn7Var;
            case 1:
                hn7 hn7Var2 = new hn7(yq7Var, continuation, (byte) 1);
                hn7Var2.i = obj;
                return hn7Var2;
            case 2:
                hn7 hn7Var3 = new hn7(yq7Var, continuation, (byte) 2);
                hn7Var3.i = obj;
                return hn7Var3;
            default:
                hn7 hn7Var4 = new hn7(yq7Var, continuation, (byte) 3);
                hn7Var4.i = obj;
                return hn7Var4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((hn7) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((hn7) create((x67) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((hn7) create((qj7) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((hn7) create((qj7) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        eg0 eg0Var;
        byte b = this.h;
        yq7 yq7Var = this.j;
        switch (b) {
            case 0:
                Pair pair = (Pair) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
                if (!((Boolean) pair.c).booleanValue()) {
                    yq7Var.t2();
                } else if (zBooleanValue) {
                    yq7Var.A.z(f7w.Collapsed);
                }
                return Unit.a;
            case 1:
                yq7 yq7Var2 = this.j;
                io6 io6Var = yq7Var2.z;
                e6x e6xVar = yq7Var2.V;
                io6 io6Var2 = yq7Var2.y;
                x67 x67Var = (x67) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (x67Var != null) {
                    boolean z = false;
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    Continuation continuation = null;
                    if (x67Var instanceof w67) {
                        w67 w67Var = (w67) x67Var;
                        if (w67Var instanceof q67) {
                            yq7.j7(yq7Var2, io6Var2, null, new cq7(yq7Var2, ((q67) w67Var).a, null, (byte) 0), 2);
                        } else if (w67Var instanceof l67) {
                            yq7.j7(yq7Var2, io6Var2, null, new vm7(yq7Var2, z, continuation, objArr2 == true ? 1 : 0), 2);
                        } else if (w67Var instanceof m67) {
                            yq7Var2.p7(false);
                        } else if (w67Var instanceof r67) {
                            yq7Var2.r7(false);
                        } else if (w67Var instanceof t67) {
                            if (cd2.D((br7) e6xVar.getValue())) {
                                yq7Var2.x7(0);
                            }
                        } else if (w67Var instanceof s67) {
                            br7 br7Var = (br7) e6xVar.getValue();
                            if (cd2.D(br7Var)) {
                                yq7Var2.x7(iz4.i(br7Var.a));
                            }
                        } else if (w67Var instanceof k67) {
                            yq7Var2.H6(((k67) w67Var).a);
                        } else if (w67Var instanceof n67) {
                            yq7Var2.q7(fcv.TO_NEXT);
                        } else if (w67Var instanceof o67) {
                            yq7Var2.q7(fcv.TO_PREVIOUS);
                        } else if (w67Var instanceof u67) {
                            yq7Var2.t7(fcv.TO_NEXT);
                        } else if (w67Var instanceof v67) {
                            yq7Var2.t7(fcv.TO_PREVIOUS);
                        } else if (!(w67Var instanceof p67)) {
                            k530.a();
                            return null;
                        }
                    } else if (x67Var instanceof i67) {
                        i67 i67Var = (i67) x67Var;
                        at7 at7Var = yq7Var2.N;
                        byte b2 = 1;
                        char c = 1;
                        if (i67Var instanceof f67) {
                            f67 f67Var = (f67) i67Var;
                            br7 br7Var2 = (br7) e6xVar.getValue();
                            qg0 qg0VarY6 = yq7Var2.Y6();
                            int i = fm7.b[f67Var.e.ordinal()];
                            if (i == 1) {
                                eg0Var = eg0.ReduceElevationGain;
                            } else if (i == 2) {
                                eg0Var = eg0.MakeShorter;
                            } else {
                                if (i != 3) {
                                    k530.a();
                                    return null;
                                }
                                eg0Var = eg0.TakeTheScenicRoute;
                            }
                            yq7.l7(yq7Var2, qg0VarY6, eg0Var, null, true, 4);
                            yq7Var2.E7();
                            ln1.f0(a930.G(yq7Var2), io6Var, null, new ia(yq7Var2, f67Var, br7Var2, continuation, (byte) 12), 2);
                        } else if (i67Var instanceof a67) {
                            a67 a67Var = (a67) i67Var;
                            yq7Var2.t.c(new bnw(false, cd2.I(a67Var.b)));
                            ln1.f0(a930.G(yq7Var2), null, null, new ym7(yq7Var2, a67Var, continuation, b2), 3);
                        } else if (i67Var instanceof e67) {
                            yq7Var2.B7();
                        } else if (i67Var instanceof y57) {
                            yq7Var2.d7();
                        } else if (i67Var instanceof w57) {
                            yq7.j7(yq7Var2, io6Var2, null, new vm7(yq7Var2, c == true ? 1 : 0, continuation, objArr == true ? 1 : 0), 2);
                        } else if (i67Var instanceof x57) {
                            yq7Var2.p7(true);
                        } else if (i67Var instanceof c67) {
                            yq7Var2.r7(true);
                        } else if (i67Var instanceof b67) {
                            br7 br7Var3 = (br7) e6xVar.getValue();
                            List list = (List) at7Var.j.b.getValue();
                            bfl bflVar = (bfl) at7Var.o.getValue();
                            tfg tfgVar = bflVar.c;
                            if (tfgVar == null || !tfgVar.b.isEmpty()) {
                                Iterator it = tfgVar.b.iterator();
                                while (it.hasNext()) {
                                    if (!((r0u) it.next()).d.isEmpty()) {
                                        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                                        for (r0u r0uVar : tfgVar.b) {
                                            yq7Var2.F.getClass();
                                            arrayList.add(new bt7(r0uVar, u1b.d(r0uVar).a));
                                        }
                                        ln1.f0(a930.G(yq7Var2), null, null, new zz0(yq7Var2, arrayList, bflVar, list, br7Var3, (Continuation) null), 3);
                                    }
                                }
                            }
                        } else if (i67Var instanceof d67) {
                            if (!((bfl) at7Var.o.getValue()).c.b.isEmpty()) {
                                yq7Var2.d7();
                                i77 i77Var = yq7Var2.t;
                                i77Var.getClass();
                                i77Var.c(new uln((byte) 22));
                                yq7Var2.F7(((Boolean) yq7Var2.S1.b.getValue()).booleanValue());
                            }
                        } else if (i67Var instanceof g67) {
                            yq7Var2.e0();
                        } else if (i67Var instanceof h67) {
                            br7 br7Var4 = (br7) e6xVar.getValue();
                            yq7Var2.E7();
                            ln1.f0(a930.G(yq7Var2), io6Var, null, new ia(yq7Var2, (h67) i67Var, br7Var4, continuation, HttpConstants.CR), 2);
                        } else {
                            if (!(i67Var instanceof z57)) {
                                k530.a();
                                return null;
                            }
                            e6x e6xVar2 = yq7Var2.y1;
                            do {
                                value = e6xVar2.getValue();
                            } while (!e6xVar2.k(value, ((z57) i67Var).a ? kur.a : nur.a));
                        }
                    } else if (x67Var instanceof j67) {
                        yq7.G6(yq7Var2, ((j67) x67Var).a.c, null, eg0.AddOsmPoiToRoute, 2);
                        yq7Var2.O6();
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 2:
                xs4 xs4Var = yq7Var.A;
                qj7 qj7Var = (qj7) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if ((qj7Var instanceof kj7) || (qj7Var instanceof oj7)) {
                    xs4Var.z(f7w.MidExpanded);
                } else if (qj7Var instanceof hj7) {
                    xs4Var.z(f7w.Expanded);
                } else if (!Intrinsics.f(qj7Var, ij7.a) && !(qj7Var instanceof jj7) && !(qj7Var instanceof mj7) && !(qj7Var instanceof pj7) && !(qj7Var instanceof nj7) && !(qj7Var instanceof lj7)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            default:
                qj7 qj7Var2 = (qj7) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (qj7Var2 == null) {
                    yq7Var.N();
                } else if (qj7Var2 instanceof nj7) {
                    nj7 nj7Var = (nj7) qj7Var2;
                    yq7Var.Q7(nj7Var.a, nj7Var.b);
                } else if (qj7Var2 instanceof pj7) {
                    pj7 pj7Var = (pj7) qj7Var2;
                    yq7Var.Q7(pj7Var.a, pj7Var.b);
                } else {
                    yq7Var.N();
                }
                return Unit.a;
        }
    }
}
