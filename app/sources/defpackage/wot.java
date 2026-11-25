package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wot implements xot {
    public final int a;
    public final String b;

    public wot(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wot)) {
            return false;
        }
        wot wotVar = (wot) obj;
        return this.a == wotVar.a && Intrinsics.f(this.b, wotVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + d6e.a(this.a, Integer.hashCode(R.plurals.plural_reviews_mention) * 31, 31);
    }

    public final String toString() {
        return u.p(d6e.s(R.plurals.plural_reviews_mention, this.a, "PluralResourceWithSearchTerm(pluralResource=", ", count=", ", searchTerm="), this.b, ")");
    }
}
