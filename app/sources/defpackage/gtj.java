package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.shared.flexmap.android.models.FlexMapPadding$Dp;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gtj {
    public final boolean a;
    public final boolean b;
    public final e9d c;
    public final e9d d;
    public final boolean e;
    public final boolean f;
    public final int g;
    public final boolean h;
    public final boolean i;

    public gtj(boolean z, boolean z2, int i, boolean z3) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, null, null, false, (i & 32) != 0 ? false : z3, SyslogConstants.LOG_CLOCK, false, false);
    }

    public static gtj a(gtj gtjVar, e9d e9dVar, FlexMapPadding$Dp flexMapPadding$Dp, int i, boolean z, boolean z2, int i2) {
        boolean z3 = gtjVar.a;
        boolean z4 = (i2 & 2) != 0 ? gtjVar.b : true;
        if ((i2 & 4) != 0) {
            e9dVar = gtjVar.c;
        }
        e9d e9dVar2 = flexMapPadding$Dp;
        if ((i2 & 8) != 0) {
            e9dVar2 = gtjVar.d;
        }
        e9d e9dVar3 = e9dVar2;
        boolean z5 = (i2 & 16) != 0 ? gtjVar.e : true;
        boolean z6 = gtjVar.f;
        if ((i2 & 64) != 0) {
            i = gtjVar.g;
        }
        int i3 = i;
        if ((i2 & 128) != 0) {
            z = gtjVar.h;
        }
        boolean z7 = z;
        boolean z8 = (i2 & 256) != 0 ? gtjVar.i : z2;
        gtjVar.getClass();
        return new gtj(z3, z4, e9dVar, e9dVar3, z5, z6, i3, z7, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gtj)) {
            return false;
        }
        gtj gtjVar = (gtj) obj;
        return this.a == gtjVar.a && this.b == gtjVar.b && Intrinsics.f(this.c, gtjVar.c) && Intrinsics.f(this.d, gtjVar.d) && this.e == gtjVar.e && this.f == gtjVar.f && this.g == gtjVar.g && this.h == gtjVar.h && this.i == gtjVar.i;
    }

    public final int hashCode() {
        int iB = jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b);
        e9d e9dVar = this.c;
        int iHashCode = (iB + (e9dVar == null ? 0 : e9dVar.hashCode())) * 31;
        e9d e9dVar2 = this.d;
        return Boolean.hashCode(this.i) + jg3.b(d6e.a(this.g, jg3.b(jg3.b((iHashCode + (e9dVar2 != null ? e9dVar2.hashCode() : 0)) * 31, 31, this.e), 31, this.f), 31), 31, this.h);
    }

    public final String toString() {
        String strA = nek.a(this.g);
        StringBuilder sbE = phd.e("MapConfigurationState(isMetric=", this.a, ", isLocationEnabled=", this.b, ", mapScaleBarPadding=");
        sbE.append(this.c);
        sbE.append(", mapAttributionPadding=");
        sbE.append(this.d);
        sbE.append(", isLoaded=");
        cy3.r(", isMapRenderingSupported=", ", targetFps=", sbE, this.e, this.f);
        hza.j(strA, ", showDebugZoomLevel=", ", isMapboxDebugModeEnabled=", sbE, this.h);
        return u.m(")", sbE, this.i);
    }

    public gtj(boolean z, boolean z2, e9d e9dVar, e9d e9dVar2, boolean z3, boolean z4, int i, boolean z5, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = e9dVar;
        this.d = e9dVar2;
        this.e = z3;
        this.f = z4;
        this.g = i;
        this.h = z5;
        this.i = z6;
    }
}
