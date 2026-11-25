package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mpi extends ppi {
    public final z58 a = z58.c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mpi.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((mpi) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (mpi.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.a + CoreConstants.CURLY_RIGHT;
    }
}
