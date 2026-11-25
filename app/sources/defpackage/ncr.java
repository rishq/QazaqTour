package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ncr {
    public static final ncr c = new ncr(null, null);
    public final Long a;
    public final i1r b;

    public ncr(Long l, i1r i1rVar) {
        this.a = l;
        this.b = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ncr)) {
            return false;
        }
        ncr ncrVar = (ncr) obj;
        return Intrinsics.f(this.a, ncrVar.a) && this.b == ncrVar.b;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        i1r i1rVar = this.b;
        return iHashCode + (i1rVar != null ? i1rVar.hashCode() : 0);
    }

    public final String toString() {
        return "ProfileAvatarViewState(userRemoteId=" + this.a + ", premiumBadge=" + this.b + ")";
    }
}
