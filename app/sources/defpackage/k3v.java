package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.qazaqtour.qazaqtour.ui.user.reviews.selfreviews.SelfReviewsFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k3v extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3v(ged gedVar, Continuation continuation, b8v b8vVar, SelfReviewsFragment selfReviewsFragment) {
        super(2, continuation);
        this.h = (byte) 3;
        this.j = gedVar;
        this.k = b8vVar;
        this.l = selfReviewsFragment;
    }

    private final Object b(Object obj) {
        Object objM6;
        Map map = (Map) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            nmx nmxVar = (nmx) this.k;
            nnx nnxVar = (nnx) this.l;
            this.j = null;
            this.i = true;
            Collection collectionValues = map.values();
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                Object obj2 = ((gct) it.next()).b;
                if (obj2 instanceof fct) {
                    obj2 = null;
                }
                y20 y20Var = (y20) obj2;
                if (y20Var != null) {
                    arrayList.add(y20Var);
                }
            }
            if (arrayList.isEmpty()) {
                objM6 = Unit.a;
            } else {
                b20 b20Var = y20.Companion;
                String strA = ((y20) CollectionsKt.U(arrayList)).a();
                b20Var.getClass();
                if (!Intrinsics.f(b20.c(strA), nnxVar) || (objM6 = nmxVar.M6((y20) CollectionsKt.U(arrayList), nnxVar, this)) != vo6.COROUTINE_SUSPENDED) {
                    objM6 = Unit.a;
                }
            }
            if (objM6 == vo6Var) {
                return vo6Var;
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

    private final Object e(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        boolean z = this.i;
        uhl uhlVar = (uhl) this.j;
        float f = wxx.a;
        if (((Boolean) uhlVar.getValue()).booleanValue() != z) {
            Function1 function1 = (Function1) ((uhl) this.k).getValue();
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
            uhl uhlVar2 = (uhl) this.l;
            uhlVar2.setValue(Boolean.valueOf(!((Boolean) uhlVar2.getValue()).booleanValue()));
        }
        return Unit.a;
    }

    private final Object f(Object obj) {
        Object next;
        pyx pyxVar = (pyx) this.j;
        vyx vyxVar = pyxVar.a;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            vei veiVarO = vyxVar.o();
            List<i1y> listP = CollectionsKt.P((List) this.k);
            ArrayList arrayList = new ArrayList();
            for (i1y i1yVar : listP) {
                ListIterator listIterator = veiVarO.listIterator(0);
                do {
                    uei ueiVar = (uei) listIterator;
                    if (!ueiVar.hasNext()) {
                        next = null;
                        break;
                    }
                    next = ueiVar.next();
                } while (((v63) next).x() != i1yVar);
                v63 v63Var = (v63) next;
                if (v63Var != null) {
                    arrayList.add(v63Var);
                }
            }
            if (arrayList.isEmpty()) {
                return Unit.a;
            }
            p2y p2yVar = (p2y) this.l;
            vyxVar.getClass();
            p2yVar.getClass();
            ne5 ne5VarK = new de5(new f8k(vyxVar, p2yVar, arrayList, (byte) 3), (byte) 2).k(pyxVar.e);
            this.i = true;
            if (p45.m(ne5VarK, this) == vo6Var) {
                return vo6Var;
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

    private final Object g(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        y1y y1yVar = (y1y) this.j;
        y830 y830Var = (y830) this.k;
        s1y s1yVar = (s1y) this.l;
        this.i = true;
        int i = y1y.d;
        Enum enumA = y1yVar.a(y830Var, s1yVar, this);
        return enumA == vo6Var ? vo6Var : enumA;
    }

    private final Object h(Object obj) {
        to6 to6Var = (to6) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            ycd ycdVar = (ycd) this.k;
            zjp zjpVar = new zjp(to6Var, (s6w) this.l, (byte) 26);
            this.j = null;
            this.i = true;
            if (ycdVar.collect(zjpVar, this) == vo6Var) {
                return vo6Var;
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

    private final Object j(Object obj) {
        Iterator it;
        x9y x9yVar;
        x9y x9yVar2 = (x9y) this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            it = x9yVar2.b.a().iterator();
            x9yVar = x9yVar2;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) this.k;
            x9y x9yVar3 = (x9y) this.j;
            hzg.W(obj);
            x9yVar = x9yVar3;
        }
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            tfj.i(x9yVar.e.a(), "TakeMeThereRouteSessionCoordinator", d6e.i(jLongValue, "discarding dismissed take me there map "), null, 12);
            this.j = x9yVar;
            this.k = it;
            this.i = true;
            if (x9yVar.c(jLongValue, this) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    private final Object k(Object obj) {
        Object objK;
        efv efvVar = (efv) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            ddy ddyVar = (ddy) this.k;
            tev tevVar = (tev) this.l;
            this.j = null;
            this.i = true;
            Object value = ddyVar.o.getValue();
            hcy hcyVar = value instanceof hcy ? (hcy) value : null;
            if (hcyVar == null) {
                objK = Unit.a;
            } else {
                hcy hcyVar2 = Intrinsics.f(hcyVar.a, tevVar) ? hcyVar : null;
                if (hcyVar2 != null) {
                    hcy hcyVar3 = hcyVar2;
                    tev tevVar2 = hcyVar3.a;
                    long j = hcyVar3.b;
                    boolean z2 = hcyVar3.d;
                    boolean z3 = hcyVar3.e;
                    boolean z4 = hcyVar3.f;
                    boolean z5 = hcyVar3.g;
                    boolean z6 = hcyVar3.h;
                    tevVar2.getClass();
                    efvVar.getClass();
                    objK = ddyVar.k(new hcy(tevVar2, j, efvVar, z2, z3, z4, z5, z6), this);
                    if (objK != vo6Var) {
                        objK = Unit.a;
                    }
                } else {
                    objK = Unit.a;
                }
            }
            if (objK == vo6Var) {
                return vo6Var;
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

    private final Object l(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            ddy ddyVar = (ddy) this.j;
            vie vieVar = (vie) this.k;
            tev tevVar = (tev) this.l;
            this.i = true;
            if (ddyVar.b(vieVar, tevVar, this) == vo6Var) {
                return vo6Var;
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

    private final Object m(Object obj) {
        xdy xdyVar = (xdy) this.l;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        byte b = 1;
        if (!z) {
            hzg.W(obj);
            ln1.f0((to6) this.j, null, yo6.UNDISPATCHED, new c1w(xdyVar, null, (byte) 3), 1);
            wsq wsqVar = (wsq) this.k;
            wdy wdyVar = new wdy(xdyVar, (byte) 0);
            wdy wdyVar2 = new wdy(xdyVar, b);
            wdy wdyVar3 = new wdy(xdyVar, (byte) 2);
            this.i = true;
            Object objJ = bb20.j(wsqVar, new vdy(wdyVar, null, null, wsqVar, wdyVar3, wdyVar2, null), this);
            if (objJ != obj2) {
                objJ = Unit.a;
            }
            if (objJ == obj2) {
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

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                k3v k3vVar = new k3v(this.k, obj2, continuation, (byte) 0);
                k3vVar.j = obj;
                return k3vVar;
            case 1:
                return new k3v((o8v) this.j, (ip4) this.k, (Activity) obj2, continuation, (byte) 1);
            case 2:
                return new k3v((Float) this.j, (zyu) this.k, (te1) obj2, continuation, (byte) 2);
            case 3:
                return new k3v((ged) this.j, continuation, (b8v) this.k, (SelfReviewsFragment) obj2);
            case 4:
                return new k3v((xiv) this.j, (Intent) this.k, (Context) obj2, continuation, (byte) 4);
            case 5:
                return new k3v((vjv) this.j, (String) this.k, (String) obj2, continuation, (byte) 5);
            case 6:
                return new k3v((blv) this.j, (hfn) this.k, (String) obj2, continuation, (byte) 6);
            case 7:
                return new k3v((blv) this.j, (String) this.k, (String) obj2, continuation, (byte) 7);
            case 8:
                return new k3v((blv) this.j, (r30) this.k, (v30) obj2, continuation, (byte) 8);
            case 9:
                return new k3v((g3w) this.j, (Function0) this.k, (tnt) obj2, continuation, (byte) 9);
            case 10:
                return new k3v(this.k, obj2, continuation, (byte) 10);
            case 11:
                return new k3v((nrv) this.j, (zks) this.k, (jxs) obj2, continuation, (byte) 11);
            case 12:
                k3v k3vVar2 = new k3v(this.k, obj2, continuation, (byte) 12);
                k3vVar2.j = obj;
                return k3vVar2;
            case 13:
                return new k3v((wiw) this.j, (fil) this.k, (Function2) obj2, continuation, HttpConstants.CR);
            case 14:
                return new k3v((zt9) this.j, (zks) this.k, (cr9) obj2, continuation, (byte) 14);
            case 15:
                return new k3v((cmw) obj2, continuation, (byte) 15);
            case 16:
                k3v k3vVar3 = new k3v(this.k, obj2, continuation, (byte) 16);
                k3vVar3.j = obj;
                return k3vVar3;
            case 17:
                return new k3v((qbx) this.j, (tfg) this.k, (Function1) obj2, continuation, (byte) 17);
            case 18:
                return new k3v((nmx) this.j, (beq) this.k, (jk4) obj2, continuation, (byte) 18);
            case 19:
                k3v k3vVar4 = new k3v(this.k, obj2, continuation, (byte) 19);
                k3vVar4.j = obj;
                return k3vVar4;
            case 20:
                return new k3v((nmx) this.j, (y2r) this.k, (nnx) obj2, continuation, (byte) 20);
            case 21:
                k3v k3vVar5 = new k3v((uhl) this.j, (uhl) this.k, (uhl) obj2, continuation, (byte) 21);
                k3vVar5.i = ((Boolean) obj).booleanValue();
                return k3vVar5;
            case 22:
                return new k3v((pyx) this.j, (List) this.k, (p2y) obj2, continuation, (byte) 22);
            case 23:
                return new k3v((y1y) this.j, (y830) this.k, (s1y) obj2, continuation, (byte) 23);
            case 24:
                k3v k3vVar6 = new k3v(this.k, obj2, continuation, (byte) 24);
                k3vVar6.j = obj;
                return k3vVar6;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new k3v((x9y) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                k3v k3vVar7 = new k3v(this.k, obj2, continuation, (byte) 26);
                k3vVar7.j = obj;
                return k3vVar7;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new k3v((ddy) this.j, (vie) this.k, (tev) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                k3v k3vVar8 = new k3v(this.k, obj2, continuation, (byte) 28);
                k3vVar8.j = obj;
                return k3vVar8;
            default:
                k3v k3vVar9 = new k3v(this.k, obj2, continuation, (byte) 29);
                k3vVar9.j = obj;
                return k3vVar9;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((k3v) create((Map) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((k3v) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((k3v) create((efv) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((k3v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:356:0x08b7  */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x007b, code lost:
    
        if (r0 == r1) goto L13;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3v.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k3v(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k3v(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k3v(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
    }
}
