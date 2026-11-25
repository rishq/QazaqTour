package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tgt {
    public final p56 a;
    public final tr10 b;
    public final hm2 c;
    public final cdo d;
    public final to6 e;
    public final io6 f;

    public tgt(p56 p56Var, tr10 tr10Var, hm2 hm2Var, cdo cdoVar, to6 to6Var, io6 io6Var) {
        this.a = p56Var;
        this.b = tr10Var;
        this.c = hm2Var;
        this.d = cdoVar;
        this.e = to6Var;
        this.f = io6Var;
    }

    public static hr10 a(opd opdVar, lr10 lr10Var) {
        hr10 hr10VarW = a3j.w(lr10Var);
        if (hr10VarW == null) {
            bwm.v(String.valueOf(lr10Var.b().a()), "No update link available for user ");
            return null;
        }
        if (opdVar == opd.Follow && hr10VarW.b() != gr10.RequestFollow) {
            qfu.i("Expected follow link for user ", String.valueOf(lr10Var.b().a()), ", but got ", hr10VarW.b(), " instead");
            return null;
        }
        if (opdVar == opd.Unfollow) {
            List list = hr10.e;
            if (!x2j.X().contains(hr10VarW.b())) {
                qfu.i("Expected unfollow link for user ", String.valueOf(lr10Var.b().a()), ", but got ", hr10VarW.b(), " instead");
                return null;
            }
        }
        return hr10VarW;
    }

    public final void b(List list) {
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(bst.a((wzs) it.next()));
        }
        ln1.f0(this.e, null, null, new g5t((Object) this, (Object) arrayList, (Continuation) null, (byte) 3), 3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(long j, wnd wndVar, lr10 lr10Var, yk6 yk6Var) {
        sgt sgtVar;
        opd opdVar;
        if (yk6Var instanceof sgt) {
            sgtVar = (sgt) yk6Var;
            int i = sgtVar.j;
            if ((i & Level.ALL_INT) != 0) {
                sgtVar.j = i - Level.ALL_INT;
            } else {
                sgtVar = new sgt(this, yk6Var);
            }
        } else {
            sgtVar = new sgt(this, yk6Var);
        }
        sgt sgtVar2 = sgtVar;
        Object objD = sgtVar2.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = sgtVar2.j;
        if (i2 == 0) {
            hzg.W(objD);
            int i3 = qgt.a[wndVar.ordinal()];
            if (i3 == 1) {
                opdVar = opd.Follow;
            } else {
                if (i3 != 2) {
                    k530.a();
                    return null;
                }
                opdVar = opd.Unfollow;
            }
            sgtVar2.j = 1;
            objD = d(j, opdVar, lr10Var, sgtVar2);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        pgt pgtVar = (pgt) objD;
        if (pgtVar instanceof ogt) {
            return new y26(j3i.a(((ogt) pgtVar).a()));
        }
        if (Intrinsics.f(pgtVar, ngt.a)) {
            return x26.a;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object d(long j, opd opdVar, lr10 lr10Var, yk6 yk6Var) {
        rgt rgtVar;
        long j2;
        long j3;
        Object fctVar;
        if (yk6Var instanceof rgt) {
            rgtVar = (rgt) yk6Var;
            int i = rgtVar.k;
            if ((i & Level.ALL_INT) != 0) {
                rgtVar.k = i - Level.ALL_INT;
            } else {
                rgtVar = new rgt(this, yk6Var);
            }
        } else {
            rgtVar = new rgt(this, yk6Var);
        }
        rgt rgtVar2 = rgtVar;
        Object objK0 = rgtVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rgtVar2.k;
        if (i2 == 0) {
            hzg.W(objK0);
            try {
                ect ectVar = gct.c;
                hr10 hr10VarA = a(opdVar, lr10Var);
                io6 io6Var = this.f;
                ji1 ji1Var = new ji1((Object) this, j, (Object) hr10VarA, (Continuation) null, (byte) 23);
                rgtVar2.h = j;
                rgtVar2.k = 1;
                objK0 = ln1.K0(io6Var, ji1Var, rgtVar2);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                j3 = j;
            } catch (Throwable th) {
                th = th;
                j2 = j;
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
                j3 = j2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = rgtVar2.h;
            try {
                hzg.W(objK0);
            } catch (Throwable th2) {
                th = th2;
                j2 = j3;
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
                j3 = j2;
            }
        }
        fctVar = (g36) objK0;
        ect ectVar4 = gct.c;
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return new ogt(((g36) fctVar).a());
        }
        y.b("ReviewConnectionStatusWorker", "Could not update connection status for " + j3, thB);
        return ngt.a;
    }
}
