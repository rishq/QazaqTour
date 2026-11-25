package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class k620 {
    public static final j620 Companion = new j620();
    public final Integer a;
    public final Integer b;

    public /* synthetic */ k620(int i, Integer num, Integer num2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k620)) {
            return false;
        }
        k620 k620Var = (k620) obj;
        return Intrinsics.f(this.a, k620Var.a) && Intrinsics.f(this.b, k620Var.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "UserSessionRemoteConfig(maxDurationSeconds=" + this.a + ", inactivityTimeoutSeconds=" + this.b + ")";
    }
}
