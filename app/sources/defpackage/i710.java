package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i710 {
    public final m930 a;
    public final q3y b;
    public final opv c;
    public final rt60 d;
    public final ofy e;
    public final io6 f;
    public final s9 g;
    public final e6x h;
    public final g1s i;
    public final sm3 j;
    public final sm3 k;

    public i710(to6 to6Var, m930 m930Var, q3y q3yVar, opv opvVar, rt60 rt60Var, ofy ofyVar, io6 io6Var, s9 s9Var) {
        to6Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        s9Var.getClass();
        this.a = m930Var;
        this.b = q3yVar;
        this.c = opvVar;
        this.d = rt60Var;
        this.e = ofyVar;
        this.f = io6Var;
        this.g = s9Var;
        e6x e6xVarO = al6.O(ue3.b);
        this.h = e6xVarO;
        this.i = oo3.s(e6xVarO);
        sm3 sm3VarI = ut3.I(10, null, null, 6);
        this.j = sm3VarI;
        sm3 sm3VarI2 = ut3.I(10, null, null, 6);
        this.k = sm3VarI2;
        int i = 0;
        Class<i710> cls = i710.class;
        byte b = 2;
        uq50.O(new ced(j740.S(sm3VarI), new m9h(2, this, cls, "handleBlockUser", "handleBlockUser-_-b5leA(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 2), b), to6Var);
        uq50.O(new ced(j740.S(sm3VarI2), new m9h(2, this, cls, "handleUnblockUser", "handleUnblockUser-_-b5leA(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 3), b), to6Var);
    }

    public static ArrayList b(ue3 ue3Var, e710 e710Var, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (cd2.G(ue3Var, e710Var, obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean a(long j) {
        e6x e6xVar;
        Object value;
        ue3 ue3Var;
        long jLongValue = ((Number) new gl00((byte) 26).invoke(this.g.a.k)).longValue();
        ofy ofyVar = this.e;
        if (j == jLongValue) {
            tfj.i(ofyVar.a(), "UgcFilterService", d6e.j(j, "Not adding user ", " to in-memory blocklist, reason: Is Self"), null, 12);
            return false;
        }
        tfj.i(ofyVar.a(), "UgcFilterService", d6e.j(j, "Adding user ", " to in-memory blocklist"), null, 12);
        do {
            e6xVar = this.h;
            value = e6xVar.getValue();
            ue3Var = (ue3) value;
            ue3Var.getClass();
        } while (!e6xVar.k(value, new ue3(new HashSet(nuv.g(new h0t(j), ue3Var.a)))));
        this.j.mo44trySendJP2dKIU(new h0t(j));
        return true;
    }

    public final nfd c(e710 e710Var, ycd ycdVar) {
        ycdVar.getClass();
        return new nfd(this.h, ycdVar, new ay5((Object) this, (Object) e710Var, (Continuation) null, (byte) 6));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(kyx kyxVar, yk6 yk6Var) {
        h710 h710Var;
        e6x e6xVar;
        Object value;
        if (yk6Var instanceof h710) {
            h710Var = (h710) yk6Var;
            int i = h710Var.j;
            if ((i & Level.ALL_INT) != 0) {
                h710Var.j = i - Level.ALL_INT;
            } else {
                h710Var = new h710(this, yk6Var);
            }
        } else {
            h710Var = new h710(this, yk6Var);
        }
        Object objU = h710Var.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = h710Var.j;
        ofy ofyVar = this.e;
        if (i2 == 0) {
            hzg.W(objU);
            int i3 = f710.a[kyxVar.ordinal()];
            if (i3 == 1) {
                tfj.i(ofyVar.a(), "UgcFilterService", "No authenticated user: cannot sync blocked users from server", null, 12);
            } else if (i3 == 2) {
                tfj.i(ofyVar.a(), "UgcFilterService", "No connection: cannot sync blocked users from server", null, 12);
            } else {
                if (i3 != 3) {
                    k530.a();
                    return null;
                }
                tfj.i(ofyVar.a(), "UgcFilterService", "Failed to sync blocked users from server", null, 12);
            }
            h710Var.j = 1;
            objU = this.d.u(h710Var);
            if (objU == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objU);
        }
        Set set = (Set) objU;
        tfj.i(ofyVar.a(), "UgcFilterService", d6e.h(set.size(), "Loaded persisted blocklist of ", " users into memory"), null, 12);
        do {
            e6xVar = this.h;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, new ue3(CollectionsKt.K0(set))));
        return Unit.a;
    }
}
