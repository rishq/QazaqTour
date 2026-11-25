package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ny1 implements ly1 {
    public final lda a;
    public final yza b;
    public final ofy c;

    public ny1(lda ldaVar, yza yzaVar, ofy ofyVar, hz1 hz1Var) {
        this.a = ldaVar;
        this.b = yzaVar;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(vie vieVar, yk6 yk6Var) {
        my1 my1Var;
        Object objA;
        vie vieVar2 = vieVar;
        if (yk6Var instanceof my1) {
            my1Var = (my1) yk6Var;
            int i = my1Var.k;
            if ((i & Level.ALL_INT) != 0) {
                my1Var.k = i - Level.ALL_INT;
            } else {
                my1Var = new my1(this, yk6Var);
            }
        } else {
            my1Var = new my1(this, yk6Var);
        }
        Object obj = my1Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = my1Var.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            g60 g60Var = new g60(this, new crb(new crb.a(crb.a.C0044a.c, null), new frb(new fnb(new Double(vieVar2.b), new Double(vieVar2.c))), new enb(new Integer(35), null, null, null, null, null, null, jaa.b, null, null, null, null, null, false, null), crb.e.PeakFinder, null, new Integer(56327), new Integer(1), a.c(gnb.Poi), new crb.c(null, null, new Integer(35)), iz4.j(crb.d.SearchResults, crb.d.BoundingBox), null, Boolean.FALSE, null, false, null, null), continuation, (byte) 4);
            fl flVar = new fl((Object) this, continuation, (byte) 6);
            my1Var.h = vieVar2;
            my1Var.k = 1;
            objA = this.b.a(g60Var, flVar, my1Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vieVar2 = my1Var.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return objA;
        }
        tfj.k(this.c.a(), "ArFinderSearchRepositoryImpl", "Error searching for POIs at " + vieVar2, thB, null, null, 24);
        return y9a.b;
    }
}
