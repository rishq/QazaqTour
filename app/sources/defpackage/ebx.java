package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ebx {
    public final long a;
    public final String b;
    public final String c;
    public final vsx d;
    public final boolean e;
    public final otp f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;

    public ebx(long j, String str, String str2, vsx vsxVar, boolean z, otp otpVar, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        vsxVar.getClass();
        otpVar.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = vsxVar;
        this.e = z;
        this.f = otpVar;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        String priority = vsxVar.getPriority();
        String filenameComponent = otpVar.getFilenameComponent();
        str4 = str4.length() == 0 ? "none" : str4;
        str5 = str5.length() == 0 ? "none" : str5;
        StringBuilder sb = new StringBuilder();
        sb.append(priority);
        sb.append("_");
        sb.append(j);
        sb.append("_");
        rr4.B(sb, str, "_", str2, "_");
        jg3.n("_", filenameComponent, "_", sb, z);
        this.j = rr4.r(sb, str4, "_", str5, "_v2.json");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ebx)) {
            return false;
        }
        ebx ebxVar = (ebx) obj;
        return this.a == ebxVar.a && Intrinsics.f(this.b, ebxVar.b) && Intrinsics.f(this.c, ebxVar.c) && this.d == ebxVar.d && this.e == ebxVar.e && this.f == ebxVar.f && Intrinsics.f(this.g, ebxVar.g) && Intrinsics.f(this.h, ebxVar.h) && Intrinsics.f(this.i, ebxVar.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + fbu.a(fbu.a((this.f.hashCode() + jg3.b((this.d.hashCode() + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31, 31, this.e)) * 31, 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "StoredTelemetryMetadata(timestamp=", ", uuid=", this.b);
        sbS.append(", processIdentifier=");
        sbS.append(this.c);
        sbS.append(", envelopeType=");
        sbS.append(this.d);
        sbS.append(", complete=");
        sbS.append(this.e);
        sbS.append(", payloadType=");
        sbS.append(this.f);
        rr4.B(sbS, ", payloadTypesHeader=", this.g, ", userSessionId=", this.h);
        return u.q(sbS, ", sessionPartId=", this.i, ")");
    }

    public /* synthetic */ ebx(long j, String str, String str2, vsx vsxVar, boolean z, otp otpVar, String str3, String str4, int i) {
        this(j, str, str2, vsxVar, (i & 16) != 0 ? true : z, otpVar, otpVar.getValue(), (i & 128) != 0 ? "" : str3, (i & 256) != 0 ? "" : str4);
    }
}
