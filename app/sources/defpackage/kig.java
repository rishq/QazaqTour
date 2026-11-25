package defpackage;

import com.alltrails.alltrails.community.service.feed.models.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kig {
    public final int a;
    public final a b;

    public kig(int i, a aVar) {
        aVar.getClass();
        this.a = i;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kig)) {
            return false;
        }
        kig kigVar = (kig) obj;
        return this.a == kigVar.a && Intrinsics.f(this.b, kigVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "IndexedFeedSection(index=" + this.a + ", feedSection=" + this.b + ")";
    }
}
