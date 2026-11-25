package defpackage;

import android.location.Location;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class laj implements g9j {
    public final /* synthetic */ qaj a;

    public laj(qaj qajVar) {
        this.a = qajVar;
    }

    @Override // defpackage.g9j
    public final void a(String str) {
        str.getClass();
        nbj nbjVar = this.a.s;
        nbjVar.getClass();
        nbjVar.f = str;
    }

    @Override // defpackage.g9j
    public final long b() {
        return 0L;
    }

    @Override // defpackage.u9j
    public final void onLocationChanged(Location location) {
        location.getClass();
        qaj qajVar = this.a;
        qajVar.s.e = location;
        vie vieVar = new vie(location.getLatitude(), location.getLongitude(), (n3l) null);
        it9 it9Var = qajVar.g;
        it9Var.getClass();
        it9Var.g = vieVar;
    }
}
