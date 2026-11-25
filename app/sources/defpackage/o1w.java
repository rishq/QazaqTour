package defpackage;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o1w extends lwx implements d4e {
    public boolean h;
    public /* synthetic */ vek i;
    public /* synthetic */ pe1 j;
    public /* synthetic */ m27 k;
    public /* synthetic */ boolean l;
    public /* synthetic */ Pair m;
    public final /* synthetic */ p1w n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1w(p1w p1wVar, Continuation continuation) {
        super(6, continuation);
        this.n = p1wVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        vek vekVar = this.i;
        pe1 pe1Var = this.j;
        m27 m27Var = this.k;
        boolean z = this.l;
        Pair pair = this.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.h;
        if (z2) {
            if (z2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        k84 k84Var = (k84) pair.b;
        t4i t4iVar = (t4i) pair.c;
        p1w p1wVar = this.n;
        x1w x1wVar = p1wVar.e;
        b40 b40Var = vekVar.a;
        jd3 jd3Var = jd3.Portrait;
        jd3Var.getClass();
        ld3 ld3Var = new ld3(kd3.HD_720, jd3Var);
        boolean zI6 = p1wVar.I6();
        List list = vekVar.b;
        this.i = null;
        this.j = null;
        this.k = null;
        this.m = null;
        this.l = z;
        this.h = true;
        x1wVar.getClass();
        if (pe1Var != null) {
            if (pe1Var instanceof me1) {
                objA = q1w.a;
            } else if (pe1Var instanceof ne1) {
                objA = x1wVar.a(b40Var, (ne1) pe1Var, m27Var, ld3Var, zI6, z, k84Var, list, t4iVar, this);
                if (objA != vo6Var) {
                    objA = (v1w) objA;
                }
            }
            return objA == vo6Var ? vo6Var : objA;
        }
        k530.a();
        return null;
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        o1w o1wVar = new o1w(this.n, (Continuation) obj6);
        o1wVar.i = (vek) obj;
        o1wVar.j = (pe1) obj2;
        o1wVar.k = (m27) obj3;
        o1wVar.l = zBooleanValue;
        o1wVar.m = (Pair) obj5;
        return o1wVar.invokeSuspend(Unit.a);
    }
}
