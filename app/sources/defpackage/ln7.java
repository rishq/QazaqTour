package defpackage;

import com.alltrails.shared.flexmap.android.models.FlexMapPadding$Dp;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ln7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ yq7 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ln7(yq7 yq7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = yq7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        yq7 yq7Var = this.k;
        switch (b) {
            case 0:
                ln7 ln7Var = new ln7(yq7Var, continuation, (byte) 0);
                ln7Var.j = obj;
                return ln7Var;
            case 1:
                ln7 ln7Var2 = new ln7(yq7Var, continuation, (byte) 1);
                ln7Var2.j = obj;
                return ln7Var2;
            default:
                ln7 ln7Var3 = new ln7(yq7Var, continuation, (byte) 2);
                ln7Var3.j = obj;
                return ln7Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ln7) create((ht7) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ln7) create((i1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ln7) create((vie) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object value3;
        byte b = this.h;
        yq7 yq7Var = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                final yq7 yq7Var2 = this.k;
                e6x e6xVar = yq7Var2.V;
                ofy ofyVar = yq7Var2.r;
                ht7 ht7Var = (ht7) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    if (ht7Var != null) {
                        if (ht7Var instanceof gt7) {
                            gt7 gt7Var = (gt7) ht7Var;
                            at7 at7Var = yq7Var2.N;
                            xe7 xe7Var = yq7Var2.d;
                            jg7 jg7Var = gt7Var.a;
                            List list = gt7Var.d;
                            uz uzVar = gt7Var.i;
                            if (jg7Var != null) {
                                ofyVar.c(jg7Var);
                            }
                            byte b2 = 9;
                            if (gt7Var.b.a.b.isEmpty()) {
                                yq7Var2.t.c(new w((byte) 9));
                            }
                            final br7 br7Var = gt7Var.b;
                            boolean z2 = uzVar != null;
                            final List list2 = gt7Var.c;
                            List list3 = gt7Var.k;
                            final uz uzVar2 = z2 ? xe7Var.g().a : null;
                            final bfl bflVar = (bfl) at7Var.o.getValue();
                            if (list3 == null) {
                                list3 = bflVar.a;
                            }
                            final List list4 = list3;
                            yq7Var2.u.a(new ta10() { // from class: sl7
                                @Override // defpackage.ta10
                                public final void invoke() {
                                    Object value4;
                                    br7 br7Var2;
                                    yq7 yq7Var3 = yq7Var2;
                                    e6x e6xVar2 = yq7Var3.V;
                                    at7 at7Var2 = yq7Var3.N;
                                    do {
                                        value4 = e6xVar2.getValue();
                                        br7Var2 = br7Var;
                                    } while (!e6xVar2.k(value4, br7Var2));
                                    List list5 = list2;
                                    yq7Var3.O7(list5, false);
                                    at7Var2.i(br7Var2.a, list5);
                                    at7Var2.v(list4);
                                    at7Var2.w(bflVar.b);
                                    at7Var2.x(list5);
                                    uz uzVar3 = uzVar2;
                                    if (uzVar3 != null) {
                                        yq7Var3.d.q(uzVar3);
                                    }
                                    yq7Var3.P7();
                                }
                            });
                            do {
                                value2 = e6xVar.getValue();
                            } while (!e6xVar.k(value2, br7.a((br7) value2, isg.c0(gt7Var.e), gt7Var.g, null, false, false, 28)));
                            yq7Var2.O7(list, gt7Var.h);
                            if (gt7Var.l) {
                                at7Var.x(list);
                            }
                            if (gt7Var.j) {
                                yq7Var2.P6();
                            }
                            yq7Var2.P7();
                            ln1.f0(a930.G(yq7Var2), null, null, new ym7(yq7Var2, gt7Var, continuation, b2), 3);
                            if (uzVar != null) {
                                xe7Var.q(uzVar);
                            }
                        } else if (ht7Var instanceof ft7) {
                            jg7 jg7VarA = ht7Var.a();
                            if (jg7VarA != null) {
                                ofyVar.e(jg7VarA);
                            }
                            do {
                                value = e6xVar.getValue();
                            } while (!e6xVar.k(value, ht7Var.b()));
                            bpy message = ((ft7) ht7Var).getMessage();
                            mx8 mx8Var = mx8.a;
                            List listC = a.c(new yk7(ax8.D, message));
                            this.j = null;
                            this.i = true;
                            if (yq7Var2.e.P(listC, this) == vo6Var) {
                                return vo6Var;
                            }
                        }
                    }
                    k530.a();
                    return null;
                }
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                return Unit.a;
            case 1:
                i1r i1rVar = (i1r) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    e6x e6xVar2 = (e6x) yq7Var.e.c;
                    do {
                        value3 = e6xVar2.getValue();
                    } while (!e6xVar2.k(value3, kl7.a((kl7) value3, null, null, null, false, i1rVar, 15)));
                    if (Unit.a == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vie vieVar = (vie) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    dg7 dg7Var = new dg7(vieVar, new FlexMapPadding$Dp(7, 0.0f, 0.0f, 300.0f));
                    ((e6x) yq7Var.I.d).m(null, sh7.a);
                    e6x e6xVar3 = yq7Var.Y1;
                    this.j = null;
                    this.i = true;
                    e6xVar3.getClass();
                    e6xVar3.m(null, dg7Var);
                    if (Unit.a == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
