package defpackage;

import ch.qos.logback.classic.spi.CallerData;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vnx {
    public final nqp a;
    public final boolean b;

    public vnx(nqp nqpVar, boolean z) {
        this.a = nqpVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vnx) {
            vnx vnxVar = (vnx) obj;
            if (vnxVar.a.equals(this.a) && vnxVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() + 41) * 41) + (this.b ? 1 : 0)) * 41;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("${");
        sb.append(this.b ? CallerData.NA : "");
        sb.append(this.a.d());
        sb.append("}");
        return sb.toString();
    }
}
