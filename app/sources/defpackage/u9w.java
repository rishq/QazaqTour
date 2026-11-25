package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u9w {
    public final int a;
    public final List b;
    public final int c;
    public final qqn d;

    public u9w(int i, List list) {
        list.getClass();
        this.a = i;
        this.b = list;
        this.c = list.size();
        this.d = (qqn) list.get(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u9w)) {
            return false;
        }
        u9w u9wVar = (u9w) obj;
        return this.a == u9wVar.a && Intrinsics.f(this.b, u9wVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ObservationOnboardingViewState(stepIndex=" + this.a + ", onboardingList=" + this.b + ")";
    }
}
