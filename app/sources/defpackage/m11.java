package defpackage;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m11 extends lwx implements a4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m11(fdn fdnVar, Continuation continuation) {
        super(4, continuation);
        this.h = (byte) 4;
        this.k = fdnVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 4;
        switch (this.h) {
            case 0:
                m11 m11Var = new m11(i, (Continuation) obj4, (byte) 0);
                m11Var.i = (z11) obj;
                m11Var.j = (hm8) obj2;
                m11Var.k = obj3;
                return m11Var.invokeSuspend(Unit.a);
            case 1:
                m11 m11Var2 = new m11(i, (Continuation) obj4, (byte) 1);
                m11Var2.i = (p1a) obj;
                m11Var2.j = (p1a) obj2;
                m11Var2.k = (eez) obj3;
                return m11Var2.invokeSuspend(Unit.a);
            case 2:
                m11 m11Var3 = new m11(i, (Continuation) obj4, (byte) 2);
                m11Var3.i = (List) obj;
                m11Var3.j = (Map) obj2;
                m11Var3.k = (Map) obj3;
                return m11Var3.invokeSuspend(Unit.a);
            case 3:
                m11 m11Var4 = new m11(i, (Continuation) obj4, (byte) 3);
                m11Var4.i = (List) obj;
                m11Var4.j = (azt) obj2;
                m11Var4.k = (mx10) obj3;
                return m11Var4.invokeSuspend(Unit.a);
            case 4:
                m11 m11Var5 = new m11((fdn) this.k, (Continuation) obj4);
                m11Var5.i = (p0p) obj;
                m11Var5.j = (Map) obj2;
                return m11Var5.invokeSuspend(Unit.a);
            case 5:
                m11 m11Var6 = new m11(i, (Continuation) obj4, (byte) 5);
                m11Var6.i = (fa00) obj;
                m11Var6.j = (ZonedDateTime) obj2;
                m11Var6.k = (qlo) obj3;
                return m11Var6.invokeSuspend(Unit.a);
            default:
                m11 m11Var7 = new m11(i, (Continuation) obj4, (byte) 6);
                m11Var7.i = (ld00) obj;
                m11Var7.j = (xw00) obj2;
                m11Var7.k = (m0q) obj3;
                return m11Var7.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object[] objArr = 0;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                z11 z11Var = (z11) this.i;
                float fE = ((hm8) this.j).e(this.k);
                if (!Float.isNaN(fE)) {
                    z11Var.a(fE, 0.0f);
                }
                return Unit.a;
            case 1:
                p1a p1aVar = (p1a) this.i;
                p1a p1aVar2 = (p1a) this.j;
                eez eezVar = (eez) this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfg tfgVarD = p1aVar2 != null ? p1aVar2.d() : eezVar == eez.OFF ? p1aVar.d() : null;
                if (tfgVarD == null || tfgVarD.b.isEmpty()) {
                    return null;
                }
                return tfgVarD;
            case 2:
                List list = (List) this.i;
                Map map = (Map) this.j;
                Map map2 = (Map) this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new tz00(list, map, map2);
            case 3:
                List list2 = (List) this.i;
                azt aztVar = (azt) this.j;
                mx10 mx10Var = (mx10) this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (aztVar != null) {
                    p17 p17Var = aztVar.b;
                    if (!list2.isEmpty()) {
                        int i = q9m.a[mx10Var.ordinal()];
                        if (i == 1) {
                            ArrayList arrayListC0 = t2j.c0(list2);
                            ArrayList<xz6> arrayList = p17Var.a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                            for (xz6 xz6Var : arrayList) {
                                arrayList2.add(new dam(tsi.R(xz6Var.a), t2j.V(arrayListC0, xz6Var.c)));
                            }
                            return arrayList2;
                        }
                        if (i != 2) {
                            k530.a();
                            return null;
                        }
                        ArrayList arrayListC1 = t2j.c0(CollectionsKt.v0(list2));
                        ArrayList<xz6> arrayList3 = p17Var.b;
                        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                        for (xz6 xz6Var2 : arrayList3) {
                            arrayList4.add(new dam(tsi.R(xz6Var2.a), t2j.V(arrayListC1, xz6Var2.c)));
                        }
                        return arrayList4;
                    }
                }
                return y9a.b;
            case 4:
                p0p p0pVar = (p0p) this.i;
                Map map3 = (Map) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return bti.b0(p0pVar, new n4l(this.k, (Object) map3, (Continuation) (objArr == true ? 1 : 0), (byte) 4));
            case 5:
                fa00 fa00Var = (fa00) this.i;
                ZonedDateTime zonedDateTime = (ZonedDateTime) this.j;
                qlo qloVar = (qlo) this.k;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zonedDateTime.getClass();
                return new ino(fa00Var, zonedDateTime, qloVar);
            default:
                ld00 ld00Var = (ld00) this.i;
                xw00 xw00Var = (xw00) this.j;
                m0q m0qVar = (m0q) this.k;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                jd00 jd00Var = ld00Var instanceof jd00 ? (jd00) ld00Var : null;
                return waj.n0(ld00Var, xw00Var, m0qVar, jd00Var != null ? jd00Var.a.n : null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m11(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
