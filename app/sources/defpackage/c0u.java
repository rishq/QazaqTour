package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c0u {
    public static final long h;
    public static final /* synthetic */ int i = 0;
    public final cma a;
    public final yza b;
    public final tfj c;
    public final dc8 d;
    public final to6 e;
    public final io6 f;
    public final g4y g;

    static {
        vu9 vu9Var = wu9.c;
        h = wu9.q(bb20.G0(7, cv9.DAYS), cv9.SECONDS);
    }

    public c0u(cma cmaVar, yza yzaVar, tfj tfjVar, dc8 dc8Var, to6 to6Var, io6 io6Var, g4y g4yVar) {
        cmaVar.getClass();
        yzaVar.getClass();
        tfjVar.getClass();
        dc8Var.getClass();
        to6Var.getClass();
        io6Var.getClass();
        g4yVar.getClass();
        this.a = cmaVar;
        this.b = yzaVar;
        this.c = tfjVar;
        this.d = dc8Var;
        this.e = to6Var;
        this.f = io6Var;
        this.g = g4yVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(long j, yk6 yk6Var) {
        zzt zztVar;
        if (yk6Var instanceof zzt) {
            zztVar = (zzt) yk6Var;
            int i2 = zztVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                zztVar.j = i2 - Level.ALL_INT;
            } else {
                zztVar = new zzt(this, yk6Var);
            }
        } else {
            zztVar = new zzt(this, yk6Var);
        }
        Object objZ0 = zztVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = zztVar.j;
        Object[] objArr = 0;
        if (i3 == 0) {
            hzg.W(objZ0);
            zztVar.j = 1;
            dc8 dc8Var = this.d;
            objZ0 = khg.z0(dc8Var.a, true, false, new nb8(j, dc8Var, objArr == true ? 1 : 0), zztVar);
            if (objZ0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objZ0);
        }
        List list = (List) objZ0;
        if (list.isEmpty()) {
            return dv3.a;
        }
        boolean z = ((ira) CollectionsKt.U(list)).f + h < wu9.q(((duy) this.g).a(), cv9.SECONDS);
        if (list.isEmpty()) {
            k530.f("List of route directions is empty");
            return null;
        }
        long j2 = ((ira) CollectionsKt.U(list)).b;
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((ira) obj).c == wpa.Forward) {
                arrayList.add(obj);
            }
        }
        List listB0 = CollectionsKt.B0(arrayList, new y0o(HttpConstants.CR));
        ArrayList arrayList2 = new ArrayList(jz4.q(10, listB0));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList2.add(s9j.L(((ira) it.next()).e));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            if (((ira) obj2).c == wpa.Backward) {
                arrayList3.add(obj2);
            }
        }
        List listB1 = CollectionsKt.B0(arrayList3, new y0o((byte) 14));
        ArrayList arrayList4 = new ArrayList(jz4.q(10, listB1));
        Iterator it2 = listB1.iterator();
        while (it2.hasNext()) {
            arrayList4.add(s9j.L(((ira) it2.next()).e));
        }
        return new cv3(new azt(j2, new p17(arrayList2, arrayList4)), z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        a0u a0uVar;
        if (yk6Var instanceof a0u) {
            a0uVar = (a0u) yk6Var;
            int i2 = a0uVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                a0uVar.k = i2 - Level.ALL_INT;
            } else {
                a0uVar = new a0u(this, yk6Var);
            }
        } else {
            a0uVar = new a0u(this, yk6Var);
        }
        Object objA = a0uVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = a0uVar.k;
        if (i3 == 0) {
            hzg.W(objA);
            if (j == 0) {
                return i0u.a;
            }
            a0uVar.h = j;
            a0uVar.k = 1;
            objA = a(j, a0uVar);
            if (objA != obj) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                hzg.W(objA);
                return objA;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = a0uVar.h;
        hzg.W(objA);
        long j2 = j;
        ev3 ev3Var = (ev3) objA;
        if (ev3Var != null) {
            if (ev3Var instanceof cv3) {
                cv3 cv3Var = (cv3) ev3Var;
                if (cv3Var.b) {
                    ln1.f0(this.e, null, null, new ji1((Object) this, j2, (Object) ev3Var, (Continuation) null, (byte) 24), 3);
                }
                return new j0u(cv3Var.a);
            }
            if (ev3Var instanceof dv3) {
                a0uVar.h = j2;
                a0uVar.k = 2;
                Object objC = c(j2, ev3Var, a0uVar);
                return objC == obj ? obj : objC;
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, ev3 ev3Var, yk6 yk6Var) {
        b0u b0uVar;
        c0u c0uVar;
        Object objA;
        long j2;
        if (yk6Var instanceof b0u) {
            b0uVar = (b0u) yk6Var;
            int i2 = b0uVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                b0uVar.l = i2 - Level.ALL_INT;
            } else {
                b0uVar = new b0u(this, yk6Var);
            }
        } else {
            b0uVar = new b0u(this, yk6Var);
        }
        Object obj = b0uVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = b0uVar.l;
        if (i3 == 0) {
            hzg.W(obj);
            Continuation continuation = null;
            c0uVar = this;
            ii1 ii1Var = new ii1(c0uVar, j, continuation, (byte) 26);
            gmq gmqVar = new gmq(c0uVar, continuation, (byte) 22);
            b0uVar.i = ev3Var;
            b0uVar.h = j;
            b0uVar.l = 1;
            objA = c0uVar.b.a(ii1Var, gmqVar, b0uVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            j2 = j;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = b0uVar.h;
            ev3Var = b0uVar.i;
            hzg.W(obj);
            objA = ((gct) obj).b;
            c0uVar = this;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new j0u((azt) objA);
        }
        boolean z = thB instanceof NetworkDisconnectedException;
        if (!z) {
            tfj.k(c0uVar.c, "RouteDirectionsRepositoryImpl", "Failed to get route directions for canonicalMapId=".concat(r30.c(j2)), thB, null, null, 24);
        }
        if (ev3Var != null) {
            if (ev3Var instanceof cv3) {
                return new j0u(((cv3) ev3Var).a);
            }
            if (ev3Var instanceof dv3) {
                return z ? h0u.a : g0u.a;
            }
        }
        k530.a();
        return null;
    }
}
