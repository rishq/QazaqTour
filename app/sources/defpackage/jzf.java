package defpackage;

import com.qazaqtour.model.filter.Filter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jzf implements qzf {
    public final Filter a;

    public jzf(Filter filter) {
        filter.getClass();
        this.a = filter;
    }

    public final Filter a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jzf) && Intrinsics.f(this.a, ((jzf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FilterExploreItemSelected(filter=" + this.a + ")";
    }
}
