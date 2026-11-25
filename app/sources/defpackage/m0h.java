package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m0h {
    public final b0h a;
    public final yza b;
    public final ofy c;

    public m0h(b0h b0hVar, yza yzaVar, ofy ofyVar) {
        b0hVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = b0hVar;
        this.b = yzaVar;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, yk6 yk6Var) {
        j0h j0hVar;
        m0h m0hVar;
        Object objA;
        String str3;
        if (yk6Var instanceof j0h) {
            j0hVar = (j0h) yk6Var;
            int i = j0hVar.k;
            if ((i & Level.ALL_INT) != 0) {
                j0hVar.k = i - Level.ALL_INT;
            } else {
                j0hVar = new j0h(this, yk6Var);
            }
        } else {
            j0hVar = new j0h(this, yk6Var);
        }
        Object obj = j0hVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = j0hVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            m0hVar = this;
            x11 x11Var = new x11(m0hVar, str, str2, null, (byte) 8);
            k0h k0hVar = new k0h(2, null);
            j0hVar.h = str;
            j0hVar.k = 1;
            objA = m0hVar.b.a(x11Var, k0hVar, j0hVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            str3 = str;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = j0hVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
            m0hVar = this;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            Pair pair = (Pair) objA;
            return new e0h(((l220) pair.b).a, ((h0t) pair.c).a);
        }
        if (!(thB instanceof NetworkDisconnectedException)) {
            tfj.k(m0hVar.c.a(), "InvitationRepositoryImpl", rr4.l("Problem accepting collaborative list invite for list with slug ", str3), thB, null, null, 24);
        }
        return d0h.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        l0h l0hVar;
        m0h m0hVar;
        Object objA;
        if (yk6Var instanceof l0h) {
            l0hVar = (l0h) yk6Var;
            int i = l0hVar.j;
            if ((i & Level.ALL_INT) != 0) {
                l0hVar.j = i - Level.ALL_INT;
            } else {
                l0hVar = new l0h(this, yk6Var);
            }
        } else {
            l0hVar = new l0h(this, yk6Var);
        }
        Object obj = l0hVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l0hVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            Continuation continuation = null;
            m0hVar = this;
            ii1 ii1Var = new ii1(m0hVar, j, continuation, (byte) 15);
            nm9 nm9Var = new nm9(2, continuation, (byte) 15);
            l0hVar.j = 1;
            objA = m0hVar.b.a(ii1Var, nm9Var, l0hVar);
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
            m0hVar = this;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new h0h(((n0h) objA).a);
        }
        if (!(thB instanceof NetworkDisconnectedException)) {
            tfj.k(m0hVar.c.a(), "InvitationRepositoryImpl", "Problem fetching invite link", thB, null, null, 24);
        }
        return g0h.a;
    }
}
