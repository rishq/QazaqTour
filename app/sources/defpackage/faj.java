package defpackage;

import android.location.Location;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class faj {
    public final daj a;
    public final anc b;
    public final ofy c;

    public faj(daj dajVar, anc ancVar, ofy ofyVar) {
        dajVar.getClass();
        ofyVar.getClass();
        this.a = dajVar;
        this.b = ancVar;
        this.c = ofyVar;
    }

    public final ycd a(io6 io6Var, String str) {
        io6Var.getClass();
        daj dajVar = this.a;
        return p45.G(new ced(cn1.i(new vf3(iaj.Q(dajVar.e(dajVar.k, caj.Accurate), this.c, str), (byte) 5)), new lki(this, null, (byte) 15)), io6Var);
    }

    public final ehd b(String str) {
        vie vieVarU = this.b.u();
        daj dajVar = this.a;
        ofy ofyVar = this.c;
        if (vieVarU == null) {
            tfj.i(ofyVar.a(), "LocationObservableUseCase", "No recent location, starting with empty", null, 12);
            return iaj.Q(dajVar.e(dajVar.k, caj.Accurate), ofyVar, str);
        }
        Location locationM = c0f.M(vieVarU);
        tfj.i(ofyVar.a(), "LocationObservableUseCase", "Starting with last known location: " + locationM, null, 12);
        return iaj.Q(new ngd(new ipr[]{new bid(locationM), dajVar.e(dajVar.k, caj.Accurate)}, (byte) 0), ofyVar, str);
    }
}
