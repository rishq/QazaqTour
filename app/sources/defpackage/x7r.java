package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x7r {
    public static final x7r d = new x7r(PrivacyPreferenceType.None.INSTANCE, a.d.INSTANCE, false);
    public final PrivacyPreferenceType a;
    public final a b;
    public final boolean c;

    public x7r(PrivacyPreferenceType privacyPreferenceType, a aVar, boolean z) {
        privacyPreferenceType.getClass();
        aVar.getClass();
        this.a = privacyPreferenceType;
        this.b = aVar;
        this.c = z;
    }

    public static x7r a(x7r x7rVar, PrivacyPreferenceType privacyPreferenceType, a aVar, boolean z, int i) {
        if ((i & 1) != 0) {
            privacyPreferenceType = x7rVar.a;
        }
        if ((i & 2) != 0) {
            aVar = x7rVar.b;
        }
        if ((i & 4) != 0) {
            z = x7rVar.c;
        }
        x7rVar.getClass();
        privacyPreferenceType.getClass();
        aVar.getClass();
        return new x7r(privacyPreferenceType, aVar, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x7r)) {
            return false;
        }
        x7r x7rVar = (x7r) obj;
        return Intrinsics.f(this.a, x7rVar.a) && Intrinsics.f(this.b, x7rVar.b) && this.c == x7rVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivacyPreferenceViewState(type=");
        sb.append(this.a);
        sb.append(", currentLevel=");
        sb.append(this.b);
        sb.append(", loading=");
        return u.m(")", sb, this.c);
    }
}
