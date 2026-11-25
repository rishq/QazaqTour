package bo.p000app;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¨\u0006\u0011"}, d2 = {"Lbo/app/i6;", "", "Lbo/app/s2;", "a", "Lbo/app/x2;", "b", "", "toString", "", "hashCode", "other", "", "equals", "originalTriggerEvent", "failedTriggeredAction", "<init>", "(Lbo/app/s2;Lbo/app/x2;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final /* data */ class i6 {
    private final s2 a;
    private final x2 b;

    public i6(s2 s2Var, x2 x2Var) {
        s2Var.getClass();
        x2Var.getClass();
        this.a = s2Var;
        this.b = x2Var;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final s2 getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final x2 getB() {
        return this.b;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof i6)) {
            return false;
        }
        i6 i6Var = (i6) other;
        return Intrinsics.f(this.a, i6Var.a) && Intrinsics.f(this.b, i6Var.b);
    }

    public int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public String toString() {
        return "TriggeredActionRetryEvent(originalTriggerEvent=" + this.a + ", failedTriggeredAction=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
