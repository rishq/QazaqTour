package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r6r implements Serializable {
    public final a b;
    public final a c;
    public final PrivacyPreferenceType d;

    public r6r(a aVar, a aVar2, PrivacyPreferenceType privacyPreferenceType) {
        aVar.getClass();
        aVar2.getClass();
        privacyPreferenceType.getClass();
        this.b = aVar;
        this.c = aVar2;
        this.d = privacyPreferenceType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r6r)) {
            return false;
        }
        r6r r6rVar = (r6r) obj;
        return Intrinsics.f(this.b, r6rVar.b) && Intrinsics.f(this.c, r6rVar.c) && Intrinsics.f(this.d, r6rVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PrivacyPreferenceChooserResult(previousLevel=" + this.b + ", currentLevel=" + this.c + ", preferenceType=" + this.d + ")";
    }
}
