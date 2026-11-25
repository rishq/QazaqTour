package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sac {
    public final wov a;
    public final yza b;
    public final ofy c;
    public final String d;
    public final sx5 e;
    public nac f;

    public sac(wov wovVar, yza yzaVar, ofy ofyVar, String str) {
        wovVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = wovVar;
        this.b = yzaVar;
        this.c = ofyVar;
        this.d = str;
        this.e = new sx5();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        rac racVar;
        Object objA;
        if (yk6Var instanceof rac) {
            racVar = (rac) yk6Var;
            int i = racVar.j;
            if ((i & Level.ALL_INT) != 0) {
                racVar.j = i - Level.ALL_INT;
            } else {
                racVar = new rac(this, yk6Var);
            }
        } else {
            racVar = new rac(this, yk6Var);
        }
        Object obj = racVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = racVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            nac nacVar = this.f;
            if (nacVar != null) {
                return nacVar;
            }
            hp2 hp2Var = new hp2((Object) this, continuation, (byte) 6);
            mf9 mf9Var = new mf9((Object) this, continuation, (byte) 17);
            racVar.j = 1;
            objA = this.b.a(hp2Var, mf9Var, racVar);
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
        ofy ofyVar = this.c;
        if (thB != null) {
            tfj.h(ofyVar.a(), "FallFoliageStyleRepository", "Failed to fetch fall foliage style, using default tiers", thB, null, null, 24);
            return nac.e;
        }
        nac nacVar2 = (nac) objA;
        if (nacVar2 != null) {
            this.f = nacVar2;
            return nacVar2;
        }
        tfj.h(ofyVar.a(), "FallFoliageStyleRepository", "Fall foliage style had no usable layers, using default tiers", null, null, null, 28);
        return nac.e;
    }
}
