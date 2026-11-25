package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iav extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ Integer i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ m1i k;
    public final /* synthetic */ e1i l;
    public final /* synthetic */ Function0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iav(Integer num, boolean z, m1i m1iVar, e1i e1iVar, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.i = num;
        this.j = z;
        this.k = m1iVar;
        this.l = e1iVar;
        this.m = function0;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new iav(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((iav) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objI;
        x9v x9vVar;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            this.h = true;
            Integer num = this.i;
            if (num != null) {
                int iIntValue = num.intValue();
                boolean z2 = this.j;
                m1i m1iVar = this.k;
                e1i e1iVar = this.l;
                if (z2) {
                    objI = f9j.A(iIntValue, m1iVar, e1iVar, this.m, this);
                    if (objI != obj2) {
                        objI = Unit.a;
                    }
                } else {
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    Integer numValueOf = null;
                    while (i <= iIntValue && i2 < m1iVar.c() && (x9vVar = (x9v) m1iVar.d().get(i2)) != null) {
                        if (x9vVar instanceof t9v) {
                            numValueOf = Integer.valueOf(i2);
                            if (i3 > 0) {
                                i++;
                                i3 = 0;
                            }
                            i++;
                            i2++;
                        } else {
                            if (!(x9vVar instanceof w9v)) {
                                k530.a();
                                return null;
                            }
                            i3++;
                            i2++;
                            if (i3 == 3) {
                                i++;
                                i3 = 0;
                            }
                        }
                    }
                    objI = e1i.i(e1iVar, numValueOf != null ? numValueOf.intValue() : iIntValue * 3, this);
                    Object obj3 = vo6.COROUTINE_SUSPENDED;
                    if (objI != obj3) {
                        objI = Unit.a;
                    }
                    if (objI != obj3) {
                        objI = Unit.a;
                    }
                }
            } else {
                objI = Unit.a;
            }
            if (objI == obj2) {
                return obj2;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
