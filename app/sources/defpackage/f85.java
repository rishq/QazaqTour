package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f85 extends lwx implements c4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f85(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i = 5;
        switch (this.h) {
            case 0:
                f85 f85Var = new f85(i, (Continuation) obj5, (byte) 0);
                f85Var.i = (p0p) obj;
                f85Var.j = (xr10) obj2;
                f85Var.k = (Map) obj3;
                f85Var.l = (Boolean) obj4;
                return f85Var.invokeSuspend(Unit.a);
            case 1:
                f85 f85Var2 = new f85(i, (Continuation) obj5, (byte) 1);
                f85Var2.i = (sob) obj;
                f85Var2.j = (sbb) obj2;
                f85Var2.k = (wc5) obj3;
                f85Var2.l = (psw) obj4;
                return f85Var2.invokeSuspend(Unit.a);
            case 2:
                f85 f85Var3 = new f85(i, (Continuation) obj5, (byte) 2);
                f85Var3.i = (ld00) obj;
                f85Var3.j = (xw00) obj2;
                f85Var3.k = (m0q) obj3;
                f85Var3.l = (List) obj4;
                return f85Var3.invokeSuspend(Unit.a);
            default:
                f85 f85Var4 = new f85(i, (Continuation) obj5, (byte) 3);
                f85Var4.i = (List) obj;
                f85Var4.j = (uo9) obj2;
                f85Var4.k = (wo9) obj3;
                f85Var4.l = (vie) obj4;
                return f85Var4.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        List listB0;
        switch (this.h) {
            case 0:
                p0p p0pVar = (p0p) this.i;
                xr10 xr10Var = (xr10) this.j;
                Map map = (Map) this.k;
                Boolean bool = (Boolean) this.l;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new y75(bti.N(p0pVar, new e85(bool, null)), xr10Var, map);
            case 1:
                sob sobVar = (sob) this.i;
                sbb sbbVar = (sbb) this.j;
                wc5 wc5Var = (wc5) this.k;
                psw pswVar = (psw) this.l;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new yu6(sobVar, sbbVar, wc5Var, pswVar);
            case 2:
                ld00 ld00Var = (ld00) this.i;
                xw00 xw00Var = (xw00) this.j;
                m0q m0qVar = (m0q) this.k;
                List list = (List) this.l;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return waj.n0(ld00Var, xw00Var, m0qVar, list);
            default:
                List list2 = (List) this.i;
                uo9 uo9Var = (uo9) this.j;
                wo9 wo9Var = (wo9) this.k;
                vie vieVar = (vie) this.l;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (true) {
                    boolean z = true;
                    z = true;
                    z = true;
                    if (!it.hasNext()) {
                        wo9Var.getClass();
                        int i = llu.b[wo9Var.ordinal()];
                        if (i == 1) {
                            listB0 = CollectionsKt.B0(arrayList, new y0o((byte) 19));
                        } else if (i == 2) {
                            listB0 = CollectionsKt.B0(arrayList, new y0o((byte) 18));
                        } else {
                            if (i != 3) {
                                k530.a();
                                return null;
                            }
                            listB0 = CollectionsKt.B0(arrayList, new qx1(vieVar, z ? (byte) 1 : (byte) 0));
                        }
                        return new hsu(listB0, uo9Var, wo9Var);
                    }
                    Object next = it.next();
                    klu kluVar = (klu) next;
                    if (!(kluVar instanceof hlu)) {
                        kluVar.getClass();
                        uo9Var.getClass();
                        int i2 = llu.a[uo9Var.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                z = kluVar instanceof glu;
                            } else {
                                if (i2 != 3) {
                                    k530.a();
                                    return null;
                                }
                                z = kluVar instanceof elu;
                            }
                        } else if (!(kluVar instanceof ilu) && !(kluVar instanceof flu) && !(kluVar instanceof jlu)) {
                            z = false;
                        }
                        if (z) {
                            arrayList.add(next);
                        }
                    }
                }
                break;
        }
    }
}
