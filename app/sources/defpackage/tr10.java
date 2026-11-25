package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tr10 {
    public final cdo a;
    public final to6 b;
    public final e6x c;
    public final g1s d;
    public final gv6 e;
    public final g1s f;

    public tr10(s0o s0oVar, cdo cdoVar, to6 to6Var) {
        ycd gv6Var;
        this.a = cdoVar;
        this.b = to6Var;
        e6x e6xVarO = al6.O(xr10.c);
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
        this.e = new gv6(e6xVarO.j(), (byte) 8);
        byte b = 2;
        try {
            gv6Var = cn1.i(s0oVar.d());
        } catch (SecurityException e) {
            y.b("UserConnectionsCache", "failed to listen for connection update", e);
            gv6Var = new gv6(Boolean.FALSE, (byte) 2);
        }
        Continuation continuation = null;
        g1s g1sVarU = oo3.U(new nfd(gv6Var, this.e, new nti(3, continuation, b)), this.b, i5w.a, Boolean.FALSE);
        this.f = g1sVarU;
        uq50.O(new ced(ued.c(g1sVarU, new kwj(continuation, this, b)), new fh5(2, this, tr10.class, "update", "update(Lcom/qazaqtour/qazaqtour/community/service/connections/ConnectionUpdate;)V", 4, (byte) 1), (byte) 2), this.b);
        uq50.O(new ced(g1sVarU, new ra0((Object) this, continuation, (byte) 16), (byte) 2), this.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, hr10 hr10Var, yk6 yk6Var) {
        qr10 qr10Var;
        Object fctVar;
        if (yk6Var instanceof qr10) {
            qr10Var = (qr10) yk6Var;
            int i = qr10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                qr10Var.j = i - Level.ALL_INT;
            } else {
                qr10Var = new qr10(this, yk6Var);
            }
        } else {
            qr10Var = new qr10(this, yk6Var);
        }
        Object objI = qr10Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qr10Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objI);
                ect ectVar = gct.c;
                cdo cdoVar = this.a;
                qr10Var.j = 1;
                objI = cdoVar.i(j, hr10Var, qr10Var);
                if (objI == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objI);
            }
            fctVar = (g36) objI;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return or10.a;
        }
        y.b("UserConnectionsCache", "Problem updating connection", thB);
        return nr10.a;
    }

    public final void b(List list) {
        e6x e6xVar;
        Object value;
        Map map;
        LinkedHashMap linkedHashMap;
        list.getClass();
        if (((Boolean) this.f.b.getValue()).booleanValue()) {
            y.e("UserConnectionsCache", "Updating connections cache with " + list.size() + " connections");
            do {
                e6xVar = this.c;
                value = e6xVar.getValue();
                xr10 xr10Var = (xr10) value;
                xr10Var.getClass();
                map = xr10Var.b;
                List list2 = list;
                int iA = rjk.a(jz4.q(10, list2));
                if (iA < 16) {
                    iA = 16;
                }
                linkedHashMap = new LinkedHashMap(iA);
                for (Object obj : list2) {
                    linkedHashMap.put(Long.valueOf(((uz5) obj).getUser().getRemoteId()), obj);
                }
            } while (!e6xVar.k(value, new xr10(sjk.h(map, linkedHashMap))));
        }
    }
}
