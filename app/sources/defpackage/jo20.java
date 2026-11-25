package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jo20 {
    public static final jo20 b = new jo20("IDLE_REQUESTED");
    public static final jo20 c = new jo20("TRANSITION_STARTED");
    public static final jo20 d = new jo20("TRANSITION_SUCCEEDED");
    public static final jo20 e = new jo20("TRANSITION_FAILED");
    public static final jo20 f = new jo20("USER_INTERACTION");
    public final String a;

    public jo20(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jo20) {
            return this.a.equals(((jo20) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return u.o(new StringBuilder("ViewportStatusChangeReason(reason="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
