package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uan extends s2j {
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final hrm f;

    public uan(long j, String str, String str2, String str3, hrm hrmVar) {
        d6e.y(str, str2, str3);
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = hrmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uan)) {
            return false;
        }
        uan uanVar = (uan) obj;
        return this.b == uanVar.b && Intrinsics.f(this.c, uanVar.c) && Intrinsics.f(this.d, uanVar.d) && Intrinsics.f(this.e, uanVar.e) && this.f.equals(uanVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.a(fbu.a(fbu.a(Long.hashCode(this.b) * 31, 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "DisabledAlertBindingModel(id=", ", title=", this.c);
        rr4.B(sbS, ", message=", this.d, ", clickableText=", this.e);
        sbS.append(", onOpenSettingsClicked=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
