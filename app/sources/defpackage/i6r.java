package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i6r {
    public final a a;
    public final boolean b;
    public final w7r c;
    public final x8g d;
    public final Integer e;

    public i6r(a aVar, boolean z, w7r w7rVar) {
        int i;
        aVar.getClass();
        this.a = aVar;
        this.b = z;
        this.c = w7rVar;
        this.d = i7r.a(aVar);
        Integer numValueOf = null;
        if (aVar instanceof a.c) {
            int i2 = h7r.a[((a.c) aVar).getLevel().ordinal()];
            if (i2 == 1) {
                i = R.string.privacy_preference_level_public_content_desc;
            } else if (i2 == 2) {
                i = R.string.privacy_preference_level_followers_only_content_desc;
            } else {
                if (i2 != 3) {
                    k530.a();
                    throw null;
                }
                i = R.string.privacy_preference_level_private_content_desc;
            }
            numValueOf = Integer.valueOf(i);
        } else if (!(aVar instanceof a.C0032a) && !(aVar instanceof a.d)) {
            k530.a();
            throw null;
        }
        this.e = numValueOf;
    }

    public static i6r a(i6r i6rVar, a aVar, boolean z, w7r w7rVar, int i) {
        if ((i & 1) != 0) {
            aVar = i6rVar.a;
        }
        if ((i & 2) != 0) {
            z = i6rVar.b;
        }
        if ((i & 4) != 0) {
            w7rVar = i6rVar.c;
        }
        i6rVar.getClass();
        aVar.getClass();
        return new i6r(aVar, z, w7rVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i6r)) {
            return false;
        }
        i6r i6rVar = (i6r) obj;
        return Intrinsics.f(this.a, i6rVar.a) && this.b == i6rVar.b && Intrinsics.f(this.c, i6rVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        w7r w7rVar = this.c;
        return iB + (w7rVar == null ? 0 : w7rVar.hashCode());
    }

    public final String toString() {
        return "PrivacyLevelChooserViewState(currentPrivacyLevel=" + this.a + ", isPrivacyLevelSheetShown=" + this.b + ", uiConfig=" + this.c + ")";
    }
}
