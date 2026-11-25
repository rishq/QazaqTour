package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xn7 extends lwx implements a4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn7(Object obj, Continuation continuation, byte b) {
        super(4, continuation);
        this.h = b;
        this.l = obj;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.h;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                xn7 xn7Var = new xn7((yq7) obj5, (Continuation) obj4, (byte) 0);
                xn7Var.k = (qj7) obj;
                xn7Var.i = zBooleanValue;
                xn7Var.j = zBooleanValue2;
                return xn7Var.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj3).booleanValue();
                xn7 xn7Var2 = new xn7((pim) obj5, (Continuation) obj4, (byte) 1);
                xn7Var2.i = zBooleanValue3;
                xn7Var2.k = (mim) obj2;
                xn7Var2.j = zBooleanValue4;
                return xn7Var2.invokeSuspend(Unit.a);
            case 2:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                xn7 xn7Var3 = new xn7((k0n) obj5, (Continuation) obj4, (byte) 2);
                xn7Var3.i = zBooleanValue5;
                xn7Var3.j = zBooleanValue6;
                xn7Var3.k = (List) obj3;
                return xn7Var3.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue7 = ((Boolean) obj).booleanValue();
                boolean zBooleanValue8 = ((Boolean) obj2).booleanValue();
                xn7 xn7Var4 = new xn7((euw) obj5, (Continuation) obj4, (byte) 3);
                xn7Var4.i = zBooleanValue7;
                xn7Var4.j = zBooleanValue8;
                xn7Var4.k = (lm00) obj3;
                return xn7Var4.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        List listJ;
        boolean z = false;
        switch (this.h) {
            case 0:
                qj7 qj7Var = (qj7) this.k;
                boolean z2 = this.i;
                boolean z3 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (Intrinsics.f(qj7Var, ij7.a) && z2 && z3) {
                    z = true;
                }
                e6x e6xVar = ((yq7) this.l).F1;
                do {
                    value = e6xVar.getValue();
                    ((Boolean) value).getClass();
                } while (!e6xVar.k(value, Boolean.valueOf(z)));
                return Unit.a;
            case 1:
                boolean z4 = this.i;
                mim mimVar = (mim) this.k;
                boolean z5 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z4) {
                    return null;
                }
                pim pimVar = (pim) this.l;
                if (mimVar == null) {
                    pimVar.k = false;
                    ((pim) this.l).j.m(null, Boolean.FALSE);
                    return null;
                }
                if (!pimVar.k && mimVar.b) {
                    ((pim) this.l).k = true;
                }
                if (((pim) this.l).k && mimVar.a) {
                    lim limVar = ((pim) this.l).c;
                    if (!((Boolean) limVar.a.getValue(limVar, lim.b[0])).booleanValue()) {
                        z = true;
                    }
                }
                if (!z) {
                    ((pim) this.l).j.m(null, Boolean.FALSE);
                }
                if (!z || z5) {
                    return null;
                }
                return d5m.a;
            case 2:
                boolean z6 = this.i;
                boolean z7 = this.j;
                List list = (List) this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new e0n(z6, z7, ((k0n) this.l).e.c, list);
            default:
                boolean z8 = this.i;
                boolean z9 = this.j;
                lm00 lm00Var = (lm00) this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ws10 ws10Var = ((s9) ((euw) this.l).e).a.k;
                ws10Var.getClass();
                boolean zS = ws10Var.s();
                z = lm00Var == lm00.Near;
                vey veyVar = z ? vey.Start : vey.Map;
                vey veyVar2 = z9 ? vey.SavedHeart : vey.Save;
                if (!zS) {
                    vey veyVar3 = z8 ? vey.DownloadedIndicator : vey.Download;
                    if (z) {
                        listJ = iz4.j(kdw.l(veyVar), kdw.m(veyVar3), kdw.m(veyVar2));
                    } else {
                        listJ = !z8 ? iz4.j(kdw.l(vey.Download), kdw.m(veyVar2), kdw.m(veyVar)) : iz4.j(kdw.m(veyVar3), kdw.m(veyVar2), kdw.l(veyVar));
                    }
                } else if (z) {
                    listJ = iz4.j(kdw.l(veyVar), kdw.m(vey.Download), kdw.m(veyVar2));
                } else {
                    listJ = !z9 ? iz4.j(kdw.l(vey.Save), kdw.m(vey.Download), kdw.m(veyVar)) : iz4.j(kdw.m(veyVar2), kdw.m(veyVar), kdw.l(vey.Download));
                }
                return new yey(new pz6(listJ));
        }
    }
}
