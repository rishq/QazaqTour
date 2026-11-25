package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class xwm {
    public static final wwm Companion = new wwm();
    public static final xvh[] i = {null, null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new m4m(24))};
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final int g;
    public final Set h;

    public xwm(int i2, String str, Long l, String str2, String str3, long j, long j2, int i3, Set set) {
        if (15 != (i2 & 15)) {
            waj.j0(i2, 15, vwm.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
        if ((i2 & 16) == 0) {
            this.e = 0L;
        } else {
            this.e = j;
        }
        if ((i2 & 32) == 0) {
            this.f = 102400L;
        } else {
            this.f = j2;
        }
        if ((i2 & 64) == 0) {
            this.g = 5;
        } else {
            this.g = i3;
        }
        if ((i2 & 128) == 0) {
            this.h = jaa.b;
        } else {
            this.h = set;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xwm)) {
            return false;
        }
        xwm xwmVar = (xwm) obj;
        return Intrinsics.f(this.a, xwmVar.a) && Intrinsics.f(this.b, xwmVar.b) && Intrinsics.f(this.c, xwmVar.c) && Intrinsics.f(this.d, xwmVar.d) && this.e == xwmVar.e && this.f == xwmVar.f && this.g == xwmVar.g && Intrinsics.f(this.h, xwmVar.h);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return this.h.hashCode() + d6e.a(this.g, u.b(u.b(fbu.a(fbu.a((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("NetworkCaptureRuleRemoteConfig(id=", this.a, ", duration=", this.b, ", method=");
        rr4.B(sbH, this.c, ", urlRegex=", this.d, ", expiresIn=");
        sbH.append(this.e);
        u.B(this.f, ", maxSize=", ", maxCount=", sbH);
        sbH.append(this.g);
        sbH.append(", statusCodes=");
        sbH.append(this.h);
        sbH.append(")");
        return sbH.toString();
    }
}
