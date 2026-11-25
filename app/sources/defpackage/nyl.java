package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nyl extends f0m {
    public final a b;

    public nyl(a aVar) {
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nyl) && this.b.equals(((nyl) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "OnPrivacyLevelUpdatedForShare(privacyPreferenceLevel=" + this.b + ")";
    }
}
