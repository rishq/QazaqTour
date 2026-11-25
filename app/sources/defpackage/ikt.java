package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ikt implements rkt {
    public final Set a;
    public final Set b;
    public final long c;

    public ikt(Set set, Set set2, long j) {
        set.getClass();
        set2.getClass();
        this.a = set;
        this.b = set2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ikt)) {
            return false;
        }
        ikt iktVar = (ikt) obj;
        return Intrinsics.f(this.a, iktVar.a) && Intrinsics.f(this.b, iktVar.b) && this.c == iktVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + jg3.b(fbu.c(this.b, this.a.hashCode() * 31, 31), 31, false);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdatePhotos(photoItems=");
        sb.append(this.a);
        sb.append(", photosToRemove=");
        sb.append(this.b);
        sb.append(", isReviewFlowMovement=false, numSuggestedPhotos=");
        return d6e.r(sb, ")", this.c);
    }
}
