package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r8r extends zti {
    public final long a;
    public final String b;
    public final PrivacyPreferenceType c;
    public final String d;
    public final a e;

    public r8r(long j, String str, PrivacyPreferenceType privacyPreferenceType, String str2, a aVar) {
        str.getClass();
        privacyPreferenceType.getClass();
        str2.getClass();
        aVar.getClass();
        this.a = j;
        this.b = str;
        this.c = privacyPreferenceType;
        this.d = str2;
        this.e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r8r)) {
            return false;
        }
        r8r r8rVar = (r8r) obj;
        return this.a == r8rVar.a && Intrinsics.f(this.b, r8rVar.b) && Intrinsics.f(this.c, r8rVar.c) && Intrinsics.f(this.d, r8rVar.d) && Intrinsics.f(this.e, r8rVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a((this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "SettingItemBindingModel(id=", ", title=", this.b);
        sbS.append(", type=");
        sbS.append(this.c);
        sbS.append(", currentLevelLabel=");
        sbS.append(this.d);
        sbS.append(", currentLevel=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
