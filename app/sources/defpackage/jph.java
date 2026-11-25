package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jph {
    public final int a;
    public final tfg b;
    public final int c;
    public final iph d;

    public jph(int i, tfg tfgVar) {
        tfgVar.getClass();
        this.a = i;
        this.b = tfgVar;
        this.c = tfgVar.b.size();
        this.d = (iph) tfgVar.b.get(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jph)) {
            return false;
        }
        jph jphVar = (jph) obj;
        return this.a == jphVar.a && Intrinsics.f(this.b, jphVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "LandmarkLensOnboardingViewState(stepIndex=" + this.a + ", onboardingList=" + this.b + ")";
    }
}
