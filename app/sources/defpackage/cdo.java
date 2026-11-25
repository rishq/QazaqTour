package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cdo {
    public final p56 a;
    public final yza b;
    public final hm2 c;
    public final xco d;
    public final x320 e;
    public final q0b f;
    public final io6 g;
    public final to6 h;
    public final k930 i;
    public final hpr j = new hpr();
    public final hpr k = new hpr();
    public final hpr l = new hpr();

    public cdo(p56 p56Var, yza yzaVar, hm2 hm2Var, xco xcoVar, x320 x320Var, q0b q0bVar, io6 io6Var, to6 to6Var, k930 k930Var) {
        this.a = p56Var;
        this.b = yzaVar;
        this.c = hm2Var;
        this.d = xcoVar;
        this.e = x320Var;
        this.f = q0bVar;
        this.g = io6Var;
        this.h = to6Var;
        this.i = k930Var;
    }

    public static void c(cdo cdoVar, long j, sdi sdiVar) {
        cdoVar.getClass();
        sdiVar.getClass();
        Object domain = s06.toDomain(sdiVar);
        hzg.W(domain);
        cdoVar.b(j, (hr10) domain, null, null);
    }

    public final ycd a(long j) {
        return p45.G(cn1.i(new qin(new qin(new qin(mwr.M(new qin(new qin(this.a.getConnectionToOtherUser(this.c.k.p(), j).l(this.f).m(), new lgk(new ixn((byte) 6), (byte) 21), (byte) 0), new lgk(new ixn((byte) 7), (byte) 22), (byte) 0), h()), new lgk(new ixn((byte) 8), (byte) 23), (byte) 0).q(new lgk(new ixn((byte) 9), (byte) 24)), new f5e(kvp.class), (byte) 0), new lgk(new ixn((byte) 10), (byte) 26), (byte) 0)), this.g);
    }

    public final void b(long j, hr10 hr10Var, shg shgVar, thg thgVar) {
        this.k.g(Long.valueOf(j));
        qvu qvuVar = awu.b;
        cn1.d0(TimeUnit.SECONDS, "unit is null");
        cn1.d0(qvuVar, "scheduler is null");
        pin pinVar = new pin(qvuVar, (byte) 3);
        ddw<uz5> ddwVarPatchConnectionUpdate = this.a.patchConnectionUpdate(hr10Var.a());
        wco wcoVar = new wco(new egn((Object) this, (byte) 8), (byte) 1);
        ddwVarPatchConnectionUpdate.getClass();
        cn1.h0(ddw.n(pinVar, new bfw(ddwVarPatchConnectionUpdate, wcoVar, (byte) 0), new ga6()).l(tvu.a), new x32((Object) this, j, (Object) thgVar, (byte) 14), new agm((Object) this, (Object) shgVar, (byte) 9));
    }

    public final qgn d() {
        ddw<e56> connectionContactSuggestionsManualPath = this.a.getConnectionContactSuggestionsManualPath(this.c.k.p());
        lgk lgkVar = new lgk(new ixn((byte) 11), (byte) 28);
        connectionContactSuggestionsManualPath.getClass();
        return mwr.M(new bfw(connectionContactSuggestionsManualPath, lgkVar, (byte) 1).l(this.f).m(), h());
    }

    public final qgn e() {
        ddw<rv5> connectionSuggestions = this.a.getConnectionSuggestions(this.c.k.p());
        lgk lgkVar = new lgk(new ixn((byte) 5), (byte) 20);
        connectionSuggestions.getClass();
        return mwr.M(new bfw(connectionSuggestions, lgkVar, (byte) 1).l(this.f).m(), h());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j, yk6 yk6Var) {
        ado adoVar;
        Object objM;
        if (yk6Var instanceof ado) {
            adoVar = (ado) yk6Var;
            int i = adoVar.j;
            if ((i & Level.ALL_INT) != 0) {
                adoVar.j = i - Level.ALL_INT;
            } else {
                adoVar = new ado(this, yk6Var);
            }
        } else {
            adoVar = new ado(this, yk6Var);
        }
        Object obj = adoVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = adoVar.j;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            adoVar.j = 1;
            objM = this.i.m(j, adoVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objM = ((gct) obj).b;
        }
        d1o d1oVar = new d1o(new gv6(new gct(objM), (byte) 2), this, b);
        io6 io6Var = this.g;
        return p45.G(cn1.i(mwr.M(cn1.j(d1oVar, io6Var), h())), io6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(long j, yk6 yk6Var) {
        bdo bdoVar;
        Object objA;
        long j2;
        if (yk6Var instanceof bdo) {
            bdoVar = (bdo) yk6Var;
            int i = bdoVar.k;
            if ((i & Level.ALL_INT) != 0) {
                bdoVar.k = i - Level.ALL_INT;
            } else {
                bdoVar = new bdo(this, yk6Var);
            }
        } else {
            bdoVar = new bdo(this, yk6Var);
        }
        Object obj = bdoVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bdoVar.k;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            ii1 ii1Var = new ii1(this, j, null, (byte) 23);
            lpn lpnVar = new lpn(b);
            bdoVar.h = j;
            bdoVar.k = 1;
            objA = this.b.a(ii1Var, lpnVar, bdoVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = bdoVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        return thB == null ? new h56(j2, (j36) objA) : new g56(thB);
    }

    public final qgn h() {
        qin qinVar = new qin(this.j, new lgk(new ixn((byte) 4), (byte) 25), (byte) 0);
        qin qinVar2 = new qin(this.k, new lgk(new ixn((byte) 12), (byte) 29), (byte) 0);
        return qinVar.v(qinVar2).v(new qin(this.l, new wco(new ixn(HttpConstants.CR), (byte) 0), (byte) 0));
    }

    public final Object i(long j, hr10 hr10Var, yk6 yk6Var) {
        bgu bguVar = new bgu(ozg.b(yk6Var));
        byte b = 1;
        b(j, hr10Var, new shg(bguVar, b), new thg(bguVar, b));
        Object objA = bguVar.a();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objA;
    }
}
