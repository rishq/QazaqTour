package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class geg extends leg {
    public static final geg c = new geg("medium_square");

    @Override // defpackage.leg
    public final int b() {
        return SyslogConstants.LOG_CLOCK;
    }

    @Override // defpackage.leg
    public final int c() {
        return SyslogConstants.LOG_CLOCK;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof geg);
    }

    public final int hashCode() {
        return 1529578420;
    }

    public final String toString() {
        return "MediumSquare";
    }
}
