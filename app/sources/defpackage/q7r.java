package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q7r {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final a e;

    public q7r(String str, String str2, boolean z, boolean z2, a aVar) {
        str.getClass();
        str2.getClass();
        aVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
        this.e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q7r)) {
            return false;
        }
        q7r q7rVar = (q7r) obj;
        return Intrinsics.f(this.a, q7rVar.a) && Intrinsics.f(this.b, q7rVar.b) && this.c == q7rVar.c && this.d == q7rVar.d && Intrinsics.f(this.e, q7rVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.b(jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PrivacyPreferenceOptionBindingModel(title=", this.a, ", description=", this.b, ", selected=");
        cy3.r(", showDivider=", ", level=", sbW, this.c, this.d);
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
