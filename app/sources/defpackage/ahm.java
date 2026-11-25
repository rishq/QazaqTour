package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ahm {
    public static final ahm b = new ahm(SyslogConstants.LOG_CLOCK);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public ahm(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ahm) && this.a == ((ahm) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("NavigatorMapSurfaceViewState(targetFps=", nek.a(this.a), ")");
    }
}
