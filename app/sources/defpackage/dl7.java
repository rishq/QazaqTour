package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dl7 extends gl7 {
    public final apy f;

    /* JADX WARN: Illegal instructions before constructor call */
    public dl7(apy apyVar) {
        String strI = d6e.i(UUID.randomUUID().getLeastSignificantBits(), "routing_alert.");
        mx8 mx8Var = mx8.a;
        bx8 bx8Var = bx8.I;
        c39 c39Var = c39.SHORT;
        super(strI, bx8Var, null, apyVar, true);
        this.f = apyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dl7) && this.f.equals(((dl7) obj).f);
    }

    public final int hashCode() {
        return this.f.a.hashCode();
    }

    public final String toString() {
        return "RoutingAlertError(message=" + this.f + ")";
    }
}
