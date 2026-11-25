package bo.p000app;

import ch.qos.logback.core.CoreConstants;
import defpackage.k530;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lbo/app/d5;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lbo/app/c5;", "session", "Lbo/app/c5;", "a", "()Lbo/app/c5;", "<init>", "(Lbo/app/c5;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final /* data */ class d5 {
    private final c5 a;

    public d5(c5 c5Var) {
        c5Var.getClass();
        this.a = c5Var;
        if (c5Var.getE()) {
            k530.l("Session created events cannot be created with already sealed sessions.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c5 getA() {
        return this.a;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof d5) && Intrinsics.f(this.a, ((d5) other).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "SessionCreatedEvent(session=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
