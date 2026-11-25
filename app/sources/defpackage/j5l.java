package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j5l {
    public static final ExecuteNetworkCall$ResponseFailureException e = new ExecuteNetworkCall$ResponseFailureException(500, "Permits debug mock failure", null);
    public final zxm a;
    public final l1q b;
    public volatile List c = y9a.b;
    public volatile Set d = jaa.b;

    public j5l(zxm zxmVar, l1q l1qVar) {
        this.a = zxmVar;
        this.b = l1qVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, LocalDate localDate, yk6 yk6Var) {
        d5l d5lVar;
        if (yk6Var instanceof d5l) {
            d5lVar = (d5l) yk6Var;
            int i = d5lVar.j;
            if ((i & Level.ALL_INT) != 0) {
                d5lVar.j = i - Level.ALL_INT;
            } else {
                d5lVar = new d5l(this, yk6Var);
            }
        } else {
            d5lVar = new d5l(this, yk6Var);
        }
        Object obj = d5lVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = d5lVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        Function0 b5lVar = new b5l(this, localDate, (byte) 4);
        ZoneId zoneId = z4l.a;
        if (v30.b(j, 10006571L)) {
            ect ectVar = gct.c;
            return a.c(b5lVar.invoke());
        }
        d5lVar.j = 1;
        Object objF = f(j, b5lVar, d5lVar);
        return objF == obj2 ? obj2 : objF;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        e5l e5lVar;
        if (yk6Var instanceof e5l) {
            e5lVar = (e5l) yk6Var;
            int i = e5lVar.j;
            if ((i & Level.ALL_INT) != 0) {
                e5lVar.j = i - Level.ALL_INT;
            } else {
                e5lVar = new e5l(this, yk6Var);
            }
        } else {
            e5lVar = new e5l(this, yk6Var);
        }
        Object obj = e5lVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = e5lVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        Function1 ii1Var = new ii1(this, j, null, (byte) 18);
        Function0 giVar = new gi(this, j, (byte) 2);
        e5lVar.j = 1;
        Object objG = g(ii1Var, giVar, e5lVar);
        return objG == obj2 ? obj2 : objG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(j0q j0qVar, yk6 yk6Var) {
        f5l f5lVar;
        if (yk6Var instanceof f5l) {
            f5lVar = (f5l) yk6Var;
            int i = f5lVar.j;
            if ((i & Level.ALL_INT) != 0) {
                f5lVar.j = i - Level.ALL_INT;
            } else {
                f5lVar = new f5l(this, yk6Var);
            }
        } else {
            f5lVar = new f5l(this, yk6Var);
        }
        Object obj = f5lVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = f5lVar.j;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        Function1 f4kVar = new f4k((Object) this, (Object) j0qVar, continuation, (byte) 2);
        Function0 xfiVar = new xfi((Object) this, (Object) j0qVar, (byte) 20);
        f5lVar.j = 1;
        Object objG = g(f4kVar, xfiVar, f5lVar);
        return objG == obj2 ? obj2 : objG;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, yk6 yk6Var) {
        g5l g5lVar;
        if (yk6Var instanceof g5l) {
            g5lVar = (g5l) yk6Var;
            int i = g5lVar.j;
            if ((i & Level.ALL_INT) != 0) {
                g5lVar.j = i - Level.ALL_INT;
            } else {
                g5lVar = new g5l(this, yk6Var);
            }
        } else {
            g5lVar = new g5l(this, yk6Var);
        }
        Object obj = g5lVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        switch (g5lVar.j) {
            case 0:
                hzg.W(obj);
                LocalDate localDateNow = LocalDate.now();
                byte b = 1;
                byte b2 = 3;
                switch (c5l.a[this.b.a().ordinal()]) {
                    case 1:
                        g5lVar.j = 1;
                        Object objT = this.a.t(j, g5lVar);
                        if (objT == obj2) {
                            return obj2;
                        }
                        return objT;
                    case 2:
                        Function0 b5lVar = new b5l(this, localDateNow, (byte) 0);
                        g5lVar.j = 2;
                        Object objF = f(j, b5lVar, g5lVar);
                        if (objF == obj2) {
                            return obj2;
                        }
                        return objF;
                    case 3:
                        Function0 b5lVar2 = new b5l(this, localDateNow, b);
                        g5lVar.j = 3;
                        Object objF2 = f(j, b5lVar2, g5lVar);
                        if (objF2 == obj2) {
                            return obj2;
                        }
                        return objF2;
                    case 4:
                        Function0 b5lVar3 = new b5l(localDateNow, this);
                        g5lVar.j = 4;
                        Object objF3 = f(j, b5lVar3, g5lVar);
                        if (objF3 == obj2) {
                            return obj2;
                        }
                        return objF3;
                    case 5:
                        ect ectVar = gct.c;
                        return y9a.b;
                    case 6:
                        Function0 b5lVar4 = new b5l(this, localDateNow, b2);
                        g5lVar.j = 5;
                        Object objF4 = f(j, b5lVar4, g5lVar);
                        if (objF4 == obj2) {
                            return obj2;
                        }
                        return objF4;
                    case 7:
                        localDateNow.getClass();
                        g5lVar.j = 6;
                        Object objA = a(j, localDateNow, g5lVar);
                        if (objA == obj2) {
                            return obj2;
                        }
                        return objA;
                    case 8:
                        ect ectVar2 = gct.c;
                        return hzg.p(e);
                    default:
                        k530.a();
                        return null;
                }
            case 1:
                hzg.W(obj);
                return ((gct) obj).b;
            case 2:
                hzg.W(obj);
                return ((gct) obj).b;
            case 3:
                hzg.W(obj);
                return ((gct) obj).b;
            case 4:
                hzg.W(obj);
                return ((gct) obj).b;
            case 5:
                hzg.W(obj);
                return ((gct) obj).b;
            case 6:
                hzg.W(obj);
                return ((gct) obj).b;
            default:
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final defpackage.id00 e(java.time.LocalDate r29, java.util.List r30) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5l.e(java.time.LocalDate, java.util.List):id00");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j, Function0 function0, yk6 yk6Var) {
        h5l h5lVar;
        Object objT;
        if (yk6Var instanceof h5l) {
            h5lVar = (h5l) yk6Var;
            int i = h5lVar.k;
            if ((i & Level.ALL_INT) != 0) {
                h5lVar.k = i - Level.ALL_INT;
            } else {
                h5lVar = new h5l(this, yk6Var);
            }
        } else {
            h5lVar = new h5l(this, yk6Var);
        }
        Object obj = h5lVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h5lVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            h5lVar.h = function0;
            h5lVar.k = 1;
            objT = this.a.t(j, h5lVar);
            if (objT == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function0 = h5lVar.h;
            hzg.W(obj);
            objT = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objT instanceof fct) {
            return objT;
        }
        List list = (List) objT;
        return list.isEmpty() ? list : a.c(function0.invoke());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(Function1 function1, Function0 function0, yk6 yk6Var) {
        i5l i5lVar;
        if (yk6Var instanceof i5l) {
            i5lVar = (i5l) yk6Var;
            int i = i5lVar.j;
            if ((i & Level.ALL_INT) != 0) {
                i5lVar.j = i - Level.ALL_INT;
            } else {
                i5lVar = new i5l(this, yk6Var);
            }
        } else {
            i5lVar = new i5l(this, yk6Var);
        }
        Object objInvoke = i5lVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = i5lVar.j;
        if (i2 == 0) {
            hzg.W(objInvoke);
            switch (c5l.a[this.b.a().ordinal()]) {
                case 1:
                    i5lVar.j = 1;
                    objInvoke = function1.invoke(i5lVar);
                    if (objInvoke == obj) {
                        return obj;
                    }
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    ect ectVar = gct.c;
                    function0.invoke();
                    return Unit.a;
                case 8:
                    ect ectVar2 = gct.c;
                    return hzg.p(e);
                default:
                    k530.a();
                    return null;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objInvoke);
        }
        return ((gct) objInvoke).b;
    }

    public final id00 h(id00 id00Var) {
        ArrayList arrayListS0 = CollectionsKt.s0(id00Var.p, this.c);
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListS0.iterator();
        while (true) {
            if (!it.hasNext()) {
                return id00.a(id00Var, null, arrayList, 98303);
            }
            Object next = it.next();
            Set set = this.d;
            Long l = ((qzp) next).a;
            if (!CollectionsKt.O(l != null ? new f0q(l.longValue()) : null, set)) {
                arrayList.add(next);
            }
        }
    }
}
