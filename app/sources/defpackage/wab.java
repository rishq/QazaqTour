package defpackage;

import com.google.gson.Gson;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wab implements il20 {
    public final /* synthetic */ iz7 a;
    public final /* synthetic */ eab b;
    public final /* synthetic */ g1d c;

    public wab(iz7 iz7Var, eab eabVar, g1d g1dVar) {
        this.a = iz7Var;
        this.b = eabVar;
        this.c = g1dVar;
    }

    @Override // defpackage.il20
    public final bl20 c(Class cls) {
        kx7 kx7Var = this.a.a;
        p28 p28Var = kx7Var.b;
        k1d k1dVar = (k1d) p28Var.Gb.get();
        lz7 lz7Var = (lz7) kx7Var.e;
        mpd mpdVar = new mpd((tbb) lz7Var.e.aa.get());
        zz7 zz7Var = lz7Var.f;
        iu iuVarE = zz7Var.e();
        wku wkuVar = zz7Var.d;
        p28 p28Var2 = zz7Var.e;
        p9b p9bVar = new p9b(iuVarE, kzw.e(wkuVar, (jpi) p28Var2.a6.get(), (hm2) p28Var2.U2.get()));
        wbb wbbVar = (wbb) p28Var.Fb.get();
        p28 p28Var3 = lz7Var.e;
        hz0 hz0Var = (hz0) p28Var3.T2.get();
        v7b v7bVar = (v7b) p28Var3.wb.get();
        hz0Var.getClass();
        v7bVar.getClass();
        tab tabVar = new tab();
        tabVar.b = hz0Var;
        tabVar.c = v7bVar;
        gaj gajVar = (gaj) p28Var3.wa.get();
        yct yctVar = (yct) p28Var3.P3.get();
        yza yzaVar = (yza) p28Var3.y4.get();
        Gson gson = (Gson) p28Var3.M0.get();
        ofy ofyVar = (ofy) p28Var3.c3.get();
        yctVar.getClass();
        yzaVar.getClass();
        gson.getClass();
        ofyVar.getClass();
        Object objB = yctVar.b(ada.class);
        objB.getClass();
        ada adaVar = (ada) objB;
        adaVar.getClass();
        opv opvVar = new opv();
        opvVar.b = adaVar;
        opvVar.c = yzaVar;
        opvVar.d = gson;
        opvVar.e = ofyVar;
        jje jjeVar = (jje) zz7Var.n2.get();
        ofy ofyVar2 = (ofy) p28Var3.c3.get();
        jjeVar.getClass();
        ofyVar2.getClass();
        rt60 rt60Var = new rt60();
        rt60Var.b = opvVar;
        rt60Var.c = jjeVar;
        rt60Var.d = ofyVar2;
        return new nbb(this.b, this.c, k1dVar, mpdVar, p9bVar, wbbVar, tabVar, new mq50(gajVar, rt60Var, (io6) p28Var3.M2.get()), (io6) p28Var.M2.get());
    }
}
