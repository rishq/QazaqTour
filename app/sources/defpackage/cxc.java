package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cxc extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public /* synthetic */ int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxc(dxc dxcVar, String str, d33 d33Var, int i, String str2, Continuation continuation) {
        super(2, continuation);
        this.j = dxcVar;
        this.k = str;
        this.m = d33Var;
        this.i = i;
        this.l = str2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        switch (b) {
            case 0:
                return new cxc((dxc) this.j, (String) obj4, (d33) obj2, this.i, (String) obj3, continuation);
            case 1:
                cxc cxcVar = new cxc((sqw) obj4, this.i, (tfg) obj3, (yu9) obj2, continuation);
                cxcVar.j = obj;
                return cxcVar;
            case 2:
                cxc cxcVar2 = new cxc((l9z) this.j, (kif) obj4, (Function1) obj3, (uhl) obj2, continuation);
                cxcVar2.i = ((Number) obj).intValue();
                return cxcVar2;
            default:
                return new cxc((HashSet) this.j, (lnh) obj4, (w5x) obj3, this.i, (Context) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((cxc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((cxc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((cxc) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((cxc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        int i = 0;
        Object obj2 = this.m;
        Object obj3 = this.k;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dxc dxcVar = (dxc) this.j;
                eza ezaVar = dxcVar.a;
                String str = (String) obj3;
                l91 l91Var = (l91) ezaVar;
                l91Var.getClass();
                y3e y3eVar = (y3e) l91Var.e.get(str);
                if (y3eVar != null) {
                    try {
                        try {
                            y3eVar.invoke((d33) obj2, Integer.valueOf(this.i), (String) obj4);
                        } catch (Exception e) {
                            zgj zgjVar = dxcVar.e;
                            if (zgjVar != null) {
                                ghj.L(e, zgjVar, "Event callback failed");
                            }
                        }
                    } finally {
                        l91 l91Var2 = (l91) ezaVar;
                        l91Var2.getClass();
                        l91Var2.e.remove(str);
                    }
                    break;
                }
                return Unit.a;
            case 1:
                to6 to6Var = (to6) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i2 = this.i;
                List list = (List) ((sqw) obj3).get(new Integer(i2));
                if (list == null) {
                    return Unit.a;
                }
                tfg tfgVar = (tfg) obj4;
                yu9 yu9Var = (yu9) obj2;
                for (Object obj5 : list) {
                    int i3 = i + 1;
                    Continuation continuation = null;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    hb1 hb1Var = (hb1) obj5;
                    x3f x3fVar = (x3f) CollectionsKt.W(i, ((mai) tfgVar.b.get(i2)).a);
                    if (x3fVar != null) {
                        x3f x3fVar2 = d0f.E0(x3fVar) ? x3fVar : null;
                        if (x3fVar2 != null) {
                            ln1.f0(to6Var, null, null, new z1c((Object) hb1Var, (Object) x3fVar2, (Object) yu9Var, continuation, (byte) 25), 3);
                        }
                    }
                    i = i3;
                }
                return Unit.a;
            case 2:
                int i4 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                l9z l9zVar = (l9z) this.j;
                if (i4 != l9zVar.b) {
                    ((dfq) ((kif) obj3)).a(0);
                    ((Function1) obj4).invoke(new ehq(((o8z) l9zVar.a.b.get(i4)).c));
                }
                ((uhl) obj2).setValue(Boolean.FALSE);
                return Unit.a;
            default:
                HashSet hashSet = (HashSet) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((Boolean) ((w5x) obj4).getValue()).booleanValue()) {
                    y.a("TryPreloadParkListItemIconImages", "Starting park icon preload, the following park IDs are already loaded: " + hashSet);
                    lnh lnhVar = (lnh) obj3;
                    lnhVar.getClass();
                    bgf bgfVar = ((dgf) ((knh) lnhVar).a).c;
                    bgfVar.getClass();
                    List listF0 = CollectionsKt.F0(10, ((agf) bgfVar).a);
                    ArrayList<zff> arrayList = new ArrayList();
                    for (Object obj6 : listF0) {
                        if (!hashSet.contains(new Long(((zff) obj6).a))) {
                            arrayList.add(obj6);
                        }
                    }
                    int i5 = this.i;
                    Context context = (Context) obj2;
                    for (zff zffVar : arrayList) {
                        y.a("TryPreloadParkListItemIconImages", "Preloading park icon for park " + zffVar.a);
                        pgj.L(context, nw4.q(i5, i5, zffVar.f), new zd00(hashSet, zffVar, (byte) 15));
                    }
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxc(sqw sqwVar, int i, tfg tfgVar, yu9 yu9Var, Continuation continuation) {
        super(2, continuation);
        this.k = sqwVar;
        this.i = i;
        this.l = tfgVar;
        this.m = yu9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxc(l9z l9zVar, kif kifVar, Function1 function1, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.j = l9zVar;
        this.k = kifVar;
        this.l = function1;
        this.m = uhlVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxc(HashSet hashSet, lnh lnhVar, w5x w5xVar, int i, Context context, Continuation continuation) {
        super(2, continuation);
        this.j = hashSet;
        this.k = lnhVar;
        this.l = w5xVar;
        this.i = i;
        this.m = context;
    }
}
