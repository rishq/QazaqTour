package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class src {
    public final yza a;
    public final mpv b;
    public final ofy c;

    public src(yza yzaVar, mpv mpvVar, ofy ofyVar, byte b) {
        yzaVar.getClass();
        mpvVar.getClass();
        ofyVar.getClass();
        switch (b) {
            case 1:
                this.a = yzaVar;
                this.b = mpvVar;
                this.c = ofyVar;
                break;
            default:
                this.a = yzaVar;
                this.b = mpvVar;
                this.c = ofyVar;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(long j, yk6 yk6Var) {
        prc prcVar;
        Object objA;
        fb20 fb20Var;
        if (yk6Var instanceof prc) {
            prcVar = (prc) yk6Var;
            int i = prcVar.k;
            if ((i & Level.ALL_INT) != 0) {
                prcVar.k = i - Level.ALL_INT;
            } else {
                prcVar = new prc(this, yk6Var);
            }
        } else {
            prcVar = new prc(this, yk6Var);
        }
        Object obj = prcVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = prcVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            fb20 fb20Var2 = fb20.m;
            qrc qrcVar = new qrc(this, j, null);
            rrc rrcVar = new rrc(2, null);
            prcVar.h = fb20Var2;
            prcVar.k = 1;
            objA = this.a.a(qrcVar, rrcVar, prcVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            fb20Var = fb20Var2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fb20Var = prcVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            tfj.k(this.c.a(), "FetchParkAlertsFromNetworkUseCase", "Error fetching park alerts", thB, null, null, 24);
        }
        fb20Var.getClass();
        Throwable thB2 = gct.b(objA);
        if (thB2 == null) {
            return new n5p((i5p) objA);
        }
        return thB2 instanceof NetworkDisconnectedException ? l5p.a : k5p.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(long j, tmp tmpVar, yk6 yk6Var) {
        hsc hscVar;
        src srcVar;
        Object objA;
        fb20 fb20Var;
        tmp tmpVar2;
        if (yk6Var instanceof hsc) {
            hscVar = (hsc) yk6Var;
            int i = hscVar.l;
            if ((i & Level.ALL_INT) != 0) {
                hscVar.l = i - Level.ALL_INT;
            } else {
                hscVar = new hsc(this, yk6Var);
            }
        } else {
            hscVar = new hsc(this, yk6Var);
        }
        Object obj = hscVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hscVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            fb20 fb20Var2 = fb20.m;
            srcVar = this;
            isc iscVar = new isc(srcVar, j, tmpVar, null);
            jsc jscVar = new jsc(2, null);
            hscVar.h = tmpVar;
            hscVar.i = fb20Var2;
            hscVar.l = 1;
            objA = srcVar.a.a(iscVar, jscVar, hscVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            fb20Var = fb20Var2;
            tmpVar2 = tmpVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fb20Var = hscVar.i;
            tmpVar2 = hscVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
            srcVar = this;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            tfj.k(srcVar.c.a(), "FetchParkVisitorInfoFromNetworkUseCase", rr4.l("Error fetching park visitor info ", tmpVar2.name()), thB, null, null, 24);
        }
        fb20Var.getClass();
        Throwable thB2 = gct.b(objA);
        if (thB2 == null) {
            return new ymp((smp) objA);
        }
        return thB2 instanceof NetworkDisconnectedException ? wmp.a : vmp.a;
    }
}
