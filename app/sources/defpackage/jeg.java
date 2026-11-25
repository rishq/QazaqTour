package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jeg extends leg {
    public static final jeg c = new jeg("small_wide");

    @Override // defpackage.leg
    public final int b() {
        return SyslogConstants.LOG_CLOCK;
    }

    @Override // defpackage.leg
    public final int c() {
        return SyslogConstants.LOG_LOCAL4;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof jeg);
    }

    public final int hashCode() {
        return -371668744;
    }

    public final String toString() {
        return "SmallWide";
    }
}
