package defpackage;

import android.location.Location;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ig50 extends m570 {
    public final ka50 d;

    public ig50(ka50 ka50Var) {
        super("com.google.android.gms.location.ILocationListener", (byte) 3);
        this.d = ka50Var;
    }

    public final void E3() {
        this.d.mo405b().a(new ug10(this, (byte) 15));
    }

    public final void n3(Location location) {
        this.d.mo405b().a(new sk40(this, location));
    }
}
