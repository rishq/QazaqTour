package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e0p extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ h0p j;
    public final /* synthetic */ int k;
    public final /* synthetic */ float l;
    public final /* synthetic */ te1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0p(h0p h0pVar, int i, float f, te1 te1Var, Continuation continuation) {
        super(2, continuation);
        this.j = h0pVar;
        this.k = i;
        this.l = f;
        this.m = te1Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        e0p e0pVar = new e0p(this.j, this.k, this.l, this.m, continuation);
        e0pVar.i = obj;
        return e0pVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e0p) create((xyu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        int i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        byte b = 1;
        if (!z) {
            hzg.W(obj);
            xyu xyuVar = (xyu) this.i;
            h0p h0pVar = this.j;
            u0i u0iVar = new u0i(xyuVar, h0pVar, b);
            this.h = true;
            j0p j0pVar = k0p.a;
            int i2 = this.k;
            h0pVar.q.h(h0pVar.j(new Integer(i2).intValue()));
            Unit unit = Unit.a;
            boolean z2 = i2 > h0pVar.e;
            int iE = (u0iVar.e() - h0pVar.e) + 1;
            if (((z2 && i2 > u0iVar.e()) || (!z2 && i2 < h0pVar.e)) && Math.abs(i2 - h0pVar.e) >= 3) {
                if (z2) {
                    i = i2 - iE;
                    int i3 = h0pVar.e;
                    if (i < i3) {
                        i = i3;
                    }
                } else {
                    int i4 = iE + i2;
                    i = h0pVar.e;
                    if (i4 <= i) {
                        i = i4;
                    }
                }
                u0iVar.f(i, 0);
            }
            Object objR = cn3.r(0.0f, u0iVar.b(i2) + this.l, this.m, new clo(new bls(), u0iVar, b), this, 4);
            if (objR != obj2) {
                objR = Unit.a;
            }
            if (objR == obj2) {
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
