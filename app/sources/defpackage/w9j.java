package defpackage;

import android.location.Location;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w9j implements g9j {
    public final ofy a;
    public final v93 b;
    public final fpr c;
    public boolean d;
    public long e;
    public final iid f;
    public final zhd g;

    public w9j(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
        v93 v93Var = new v93();
        this.b = v93Var;
        fpr fprVar = new fpr();
        this.c = fprVar;
        this.d = true;
        v93Var.g(Boolean.FALSE);
        this.f = fprVar.k(egd.b, true);
        this.g = new zhd(v93Var, (byte) 1);
    }

    @Override // defpackage.g9j
    public final void a(String str) {
        str.getClass();
        this.b.g(Boolean.FALSE);
    }

    @Override // defpackage.g9j
    public final long b() {
        return this.e;
    }

    public final iid c() {
        return this.f;
    }

    @Override // defpackage.u9j
    public final void onLocationChanged(Location location) {
        Object fctVar;
        ofy ofyVar = this.a;
        location.getClass();
        try {
            ect ectVar = gct.c;
            jbj jbjVar = jbj.d;
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            ofyVar.d(new lbj(location, jbjVar, aaaVar));
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.k(ofyVar.a(), "LocationListenerEmitter", "Unable to log raw location", thB, null, null, 24);
        }
        tfj.i(ofyVar.a(), "LocFix", j61.n0(location, true), null, 12);
        try {
            this.c.g(location);
            this.e++;
            if (this.d) {
                y.e("LocationListenerEmitter", "First location received");
                this.d = false;
                this.b.g(Boolean.TRUE);
            }
        } catch (Exception e) {
            y.b("LocationListenerEmitter", "Unable to emit location", e);
        }
    }
}
