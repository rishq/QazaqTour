package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class doe {
    public final bov a;
    public final yza b;
    public final ofy c;

    public doe(bov bovVar, yza yzaVar, ofy ofyVar, ga6 ga6Var) {
        bovVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = bovVar;
        this.b = yzaVar;
        this.c = ofyVar;
    }

    public static Object b(doe doeVar, List list, pau pauVar, boolean z, kbu kbuVar, yk6 yk6Var) {
        return doeVar.a(list, pauVar, null, z, kbuVar, yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(List list, pau pauVar, List list2, boolean z, kbu kbuVar, yk6 yk6Var) {
        boe boeVar;
        Object objA;
        if (yk6Var instanceof boe) {
            boeVar = (boe) yk6Var;
            int i = boeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                boeVar.j = i - Level.ALL_INT;
            } else {
                boeVar = new boe(this, yk6Var);
            }
        } else {
            boeVar = new boe(this, yk6Var);
        }
        boe boeVar2 = boeVar;
        Object obj = boeVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = boeVar2.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            coe coeVar = new coe(list, this, pauVar, list2, z, kbuVar, null);
            nm9 nm9Var = new nm9(2, continuation, (byte) 3);
            boeVar2.j = 1;
            objA = this.b.a(coeVar, nm9Var, boeVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new tue((tyt) objA);
        }
        tfj.k(this.c.a(), "GetCustomRouteImpl", "Error fetching route data", thB, null, null, 24);
        return ga6.c(thB);
    }
}
