package defpackage;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class gzs implements dor {
    public static cu a(pk5 pk5Var, hm2 hm2Var, mk1 mk1Var, u8h u8hVar) {
        pk5Var.getClass();
        hm2Var.getClass();
        mk1Var.getClass();
        u8hVar.getClass();
        return new cu(hm2Var, mk1Var, u8hVar);
    }

    public static iu b(pk5 pk5Var, mk1 mk1Var, cu cuVar, w9t w9tVar, w120 w120Var, to6 to6Var, baw bawVar) {
        pk5Var.getClass();
        mk1Var.getClass();
        to6Var.getClass();
        bawVar.getClass();
        w8r w8rVar = new w8r(mk1Var, (byte) 29);
        bawVar.getClass();
        to6Var.getClass();
        iu iuVar = new iu();
        iuVar.a = cuVar;
        iuVar.b = w120Var;
        iuVar.c = w9tVar;
        iuVar.d = w8rVar;
        iuVar.e = mk1Var;
        iuVar.f = bawVar;
        iuVar.g = to6Var;
        iuVar.i = new hu(iuVar);
        return iuVar;
    }

    public static j4d c(ug5 ug5Var, ezs ezsVar, to6 to6Var, io6 io6Var) throws Throwable {
        ezsVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        long j = ezsVar.a;
        k4d k4dVar = new k4d();
        if (j >= 0) {
            k4dVar.b = j;
        } else {
            k530.l(d6e.j(j, "Minimum interval between fetches has to be a non-negative number. ", " is an invalid argument"));
        }
        k4d k4dVar2 = new k4d(k4dVar);
        g4d g4dVarB = ((czs) a3d.c().b(czs.class)).b("firebase");
        g4dVarB.getClass();
        return new j4d(g4dVarB, ezsVar, k4dVar2, to6Var, io6Var);
    }

    public static wwi d(qyx qyxVar, Context context, h8s h8sVar, v78 v78Var, uwi uwiVar, ofy ofyVar, fzx fzxVar) {
        h8sVar.getClass();
        v78Var.getClass();
        uwiVar.getClass();
        ofyVar.getClass();
        fzxVar.getClass();
        return new wwi(context, h8sVar, v78Var, uwiVar, ofyVar, fzxVar);
    }

    public static ezs e(ug5 ug5Var, Resources resources) {
        resources.getClass();
        return new ezs(resources);
    }

    public static jiu f(pk5 pk5Var, cu cuVar, w120 w120Var, o220 o220Var, hm2 hm2Var, ky10 ky10Var, to6 to6Var, ofy ofyVar, ts tsVar, g1t g1tVar) {
        pk5Var.getClass();
        o220Var.getClass();
        hm2Var.getClass();
        ky10Var.getClass();
        to6Var.getClass();
        ofyVar.getClass();
        return new jiu(cuVar, w120Var, o220Var, hm2Var, ky10Var, to6Var, ofyVar, tsVar, g1tVar);
    }

    public static gif g(c66 c66Var) {
        c66Var.getClass();
        gif gifVar = tvu.e;
        cn3.D(gifVar);
        return gifVar;
    }

    public static w120 h(pk5 pk5Var, o220 o220Var, p120 p120Var) {
        pk5Var.getClass();
        o220Var.getClass();
        p120Var.getClass();
        return new w120(p120Var, o220Var);
    }

    public static q0b i(c66 c66Var) {
        c66Var.getClass();
        q0b q0bVar = tvu.a;
        cn3.D(q0bVar);
        return q0bVar;
    }

    public static yvx j(dwx dwxVar, jzw jzwVar, tfj tfjVar) {
        jzwVar.getClass();
        tfjVar.getClass();
        return new yvx(jzwVar, tfjVar);
    }
}
