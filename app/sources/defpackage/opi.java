package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class opi extends ppi {
    public final z58 a;

    public opi(z58 z58Var) {
        this.a = z58Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || opi.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((opi) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (opi.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.a + CoreConstants.CURLY_RIGHT;
    }
}
