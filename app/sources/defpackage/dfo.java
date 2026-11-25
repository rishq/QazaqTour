package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dfo {
    public static final long e;
    public final rt60 a;
    public final ofy b;
    public final g4y c;
    public final un8 d;

    static {
        vu9 vu9Var = wu9.c;
        e = bb20.G0(5, cv9.SECONDS);
    }

    public dfo(rt60 rt60Var, ofy ofyVar, g4y g4yVar, un8 un8Var) {
        ofyVar.getClass();
        g4yVar.getClass();
        this.a = rt60Var;
        this.b = ofyVar;
        this.c = g4yVar;
        this.d = un8Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(arb arbVar, yk6 yk6Var) {
        cfo cfoVar;
        laz lazVarF;
        lvw lvwVar;
        String str;
        q3y q3yVar;
        long j;
        if (yk6Var instanceof cfo) {
            cfoVar = (cfo) yk6Var;
            int i = cfoVar.o;
            if ((i & Level.ALL_INT) != 0) {
                cfoVar.o = i - Level.ALL_INT;
            } else {
                cfoVar = new cfo(this, yk6Var);
            }
        } else {
            cfoVar = new cfo(this, yk6Var);
        }
        Object obj = cfoVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cfoVar.o;
        g4y g4yVar = this.c;
        ofy ofyVar = this.b;
        if (i2 == 0) {
            hzg.W(obj);
            lazVarF = ofyVar.f(xsb.ExploreApiSearchFetchOver5Seconds);
            ((duy) g4yVar).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj2 = ((eor) this.d.c).get();
            obj2.getClass();
            q3y q3yVar2 = new q3y();
            q3yVar2.b = (g4y) obj2;
            q3yVar2.c = new rt60("network_fetch");
            q3yVar2.d = new rt60("domain_convert");
            q3yVar2.e = new rt60("failure_log");
            lvw lvwVar2 = new lvw(lazVarF.e(), lazVarF.f(), new ruw("exploreSearch_repositorySearch", lazVarF.d()));
            lazVarF.e().o().n(lazVarF.f(), lvwVar2.d(), hvw.a("exploreSearch_repositorySearch"));
            try {
                rt60 rt60Var = this.a;
                cfoVar.h = q3yVar2;
                cfoVar.i = lazVarF;
                cfoVar.j = "exploreSearch_repositorySearch";
                cfoVar.k = lvwVar2;
                cfoVar.l = jCurrentTimeMillis;
                cfoVar.o = 1;
                Object objE = rt60Var.E(arbVar, q3yVar2, cfoVar);
                if (objE == vo6Var) {
                    return vo6Var;
                }
                obj = objE;
                q3yVar = q3yVar2;
                lvwVar = lvwVar2;
                j = jCurrentTimeMillis;
                str = "exploreSearch_repositorySearch";
            } catch (Throwable th) {
                th = th;
                lvwVar = lvwVar2;
                str = "exploreSearch_repositorySearch";
                vfy vfyVarO = lazVarF.e().o();
                eaz eazVarF = lazVarF.f();
                ruw ruwVarD = lvwVar.d();
                hvw.b(str);
                vfyVarO.y(eazVarF, ruwVarD, hvw.a(str));
                throw th;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = cfoVar.l;
            lvwVar = cfoVar.k;
            str = cfoVar.j;
            lazVarF = cfoVar.i;
            q3yVar = cfoVar.h;
            try {
                hzg.W(obj);
            } catch (Throwable th2) {
                th = th2;
                vfy vfyVarO2 = lazVarF.e().o();
                eaz eazVarF2 = lazVarF.f();
                ruw ruwVarD2 = lvwVar.d();
                hvw.b(str);
                vfyVarO2.y(eazVarF2, ruwVarD2, hvw.a(str));
                throw th;
            }
        }
        fqb fqbVar = (fqb) obj;
        vfy vfyVarO3 = lazVarF.e().o();
        eaz eazVarF3 = lazVarF.f();
        ruw ruwVarD3 = lvwVar.d();
        hvw.b(str);
        vfyVarO3.y(eazVarF3, ruwVarD3, hvw.a(str));
        vu9 vu9Var = wu9.c;
        ((duy) g4yVar).getClass();
        if (wu9.c(bb20.H0(System.currentTimeMillis() - j, cv9.MILLISECONDS), e) < 0) {
            ofyVar.e(xsb.ExploreApiSearchFetchOver5Seconds);
            return fqbVar;
        }
        String strB0 = CollectionsKt.b0(w52.v(new String[]{((rt60) q3yVar.c).c(), ((rt60) q3yVar.d).c(), ((rt60) q3yVar.e).c()}), ",", null, null, null, 62);
        nn3.Companion.getClass();
        nn3 nn3VarA = mn3.a();
        ofyVar.a().f("OverFiveSecondsTracedExploreFetchUseCase", "Explore API Fetch over 5 seconds", new IllegalStateException("Explore API Fetch over 5 seconds"), sjk.e(new Pair("flavor", nn3VarA.getFlavorName()), new Pair("bundle_id", nn3VarA.getBundleId()), new Pair("build_type", "release"), new Pair("timing_stats_csv", strB0)), luv.b(pfj.a));
        Pair pair = new Pair("timing_stats_csv", strB0);
        xsb xsbVar = xsb.ExploreApiSearchFetchOver5Seconds;
        ofyVar.n(pair, xsbVar);
        ofyVar.c(xsbVar);
        return fqbVar;
    }
}
