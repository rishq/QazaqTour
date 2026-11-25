package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ajp implements g8e, kae {
    public final g9e a;
    public final yza b;
    public final ofy c;

    public ajp(g9e g9eVar, yza yzaVar, d9e d9eVar, ofy ofyVar) {
        this.a = g9eVar;
        this.b = yzaVar;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.g8e
    public final Object a(doj dojVar, String str, int i, zae zaeVar, yk6 yk6Var) {
        vip vipVar;
        Object objA;
        if (yk6Var instanceof vip) {
            vipVar = (vip) yk6Var;
            int i2 = vipVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                vipVar.j = i2 - Level.ALL_INT;
            } else {
                vipVar = new vip(this, yk6Var);
            }
        } else {
            vipVar = new vip(this, yk6Var);
        }
        vip vipVar2 = vipVar;
        Object obj = vipVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = vipVar2.j;
        if (i3 == 0) {
            hzg.W(obj);
            wip wipVar = new wip(this, dojVar, str, i, zaeVar, null, (byte) 0);
            xip xipVar = new xip(this, null, (byte) 0);
            vipVar2.j = 1;
            objA = this.b.a(wipVar, xipVar, vipVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new oyi((h9e) objA);
        }
        tfj.k(this.c.a(), "ParkPhotosRepositoryImpl", "Error fetching park gallery highlights", thB, null, null, 24);
        return new lyi(thB);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.kae
    public final Object d(doj dojVar, String str, String str2, String str3, Integer num, zae zaeVar, yk6 yk6Var) {
        yip yipVar;
        Object objA;
        if (yk6Var instanceof yip) {
            yipVar = (yip) yk6Var;
            int i = yipVar.j;
            if ((i & Level.ALL_INT) != 0) {
                yipVar.j = i - Level.ALL_INT;
            } else {
                yipVar = new yip(this, yk6Var);
            }
        } else {
            yipVar = new yip(this, yk6Var);
        }
        yip yipVar2 = yipVar;
        Object obj = yipVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yipVar2.j;
        if (i2 == 0) {
            hzg.W(obj);
            zip zipVar = new zip(this, dojVar, zaeVar, str, str2, str3, num, (Continuation) null);
            xip xipVar = new xip(this, null, (byte) 1);
            yipVar2.j = 1;
            objA = this.b.a(zipVar, xipVar, yipVar2);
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
            return new oyi((h9e) objA);
        }
        tfj.k(this.c.a(), "ParkPhotosRepositoryImpl", "Error fetching park gallery section", thB, null, null, 24);
        return new lyi(thB);
    }
}
