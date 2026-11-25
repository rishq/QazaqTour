package defpackage;

import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ic50 extends d370 {
    public final ka50 d;

    public ic50(ka50 ka50Var) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 3);
        this.d = ka50Var;
    }

    public final void E3(LocationAvailability locationAvailability) {
        this.d.mo405b().a(new gfz(this, locationAvailability));
    }

    public final void d() {
        this.d.mo405b().a(new ug10(this, HttpConstants.CR));
    }

    public final void n3(LocationResult locationResult) {
        this.d.mo405b().a(new w030(this, locationResult));
    }
}
