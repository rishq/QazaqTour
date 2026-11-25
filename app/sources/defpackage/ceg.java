package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ceg extends leg {
    public static final ceg c = new ceg("large_square");

    @Override // defpackage.leg
    public final int b() {
        return SyslogConstants.LOG_LOCAL4;
    }

    @Override // defpackage.leg
    public final int c() {
        return SyslogConstants.LOG_LOCAL4;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ceg);
    }

    public final int hashCode() {
        return -1449710282;
    }

    public final String toString() {
        return "LargeSquare";
    }
}
