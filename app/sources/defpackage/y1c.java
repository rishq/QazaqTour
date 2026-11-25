package defpackage;

import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y1c extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public /* synthetic */ int j;
    public final /* synthetic */ long k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1c(q3c q3cVar, dpb dpbVar, long j, int i, Continuation continuation) {
        super(2, continuation);
        this.l = q3cVar;
        this.m = dpbVar;
        this.k = j;
        this.j = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                return new y1c((q3c) obj3, (dpb) obj2, this.k, this.j, continuation);
            default:
                y1c y1cVar = new y1c((o84) obj3, this.k, (Set) obj2, continuation);
                y1cVar.j = ((Number) obj).intValue();
                return y1cVar;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((y1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((y1c) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ce0 ce0Var;
        Object objK0;
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        ce0 ce0Var2 = null;
        switch (b) {
            case 0:
                q3c q3cVar = (q3c) obj3;
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    int i = q3c.V2;
                    switch (r0c.b[((dpb) obj2).ordinal()]) {
                        case 1:
                            ce0Var2 = ce0.Trail;
                            ce0Var = ce0Var2;
                            if (ce0Var != null) {
                                int i2 = this.j;
                                s39 s39Var = q3cVar.y;
                                this.i = true;
                                objK0 = ln1.K0((io6) s39Var.c, new x8b(i2, this.k, ce0Var, s39Var, null), this);
                                if (objK0 != obj4) {
                                    objK0 = Unit.a;
                                }
                                if (objK0 == obj4) {
                                    return obj4;
                                }
                            }
                            break;
                        case 2:
                            ce0Var2 = ce0.Park;
                            ce0Var = ce0Var2;
                            if (ce0Var != null) {
                                int i3 = this.j;
                                s39 s39Var2 = q3cVar.y;
                                this.i = true;
                                objK0 = ln1.K0((io6) s39Var2.c, new x8b(i3, this.k, ce0Var, s39Var2, null), this);
                                if (objK0 != obj4) {
                                    objK0 = Unit.a;
                                }
                                if (objK0 == obj4) {
                                    return obj4;
                                }
                            }
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            ce0Var = ce0Var2;
                            if (ce0Var != null) {
                                int i4 = this.j;
                                s39 s39Var3 = q3cVar.y;
                                this.i = true;
                                objK0 = ln1.K0((io6) s39Var3.c, new x8b(i4, this.k, ce0Var, s39Var3, null), this);
                                if (objK0 != obj4) {
                                    objK0 = Unit.a;
                                }
                                if (objK0 == obj4) {
                                    return obj4;
                                }
                            }
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                o84 o84Var = (o84) obj3;
                int i5 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    tfj tfjVarA = ((ofy) o84Var.l).a();
                    long j = this.k;
                    StringBuilder sbN = yjx.n(j, "Re-reading videos for map ", ", poll ", i5);
                    sbN.append(", processing=");
                    sbN.append((Set) obj2);
                    tfj.i(tfjVarA, "RecordingDetailVideo", sbN.toString(), null, 12);
                    this.j = i5;
                    this.i = true;
                    if (o84Var.p(j, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1c(o84 o84Var, long j, Set set, Continuation continuation) {
        super(2, continuation);
        this.l = o84Var;
        this.k = j;
        this.m = set;
    }
}
