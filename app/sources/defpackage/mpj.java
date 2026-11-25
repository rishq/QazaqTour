package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mpj {
    public final boolean a;
    public final boolean b;

    public mpj(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!mpj.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        mpj mpjVar = (mpj) obj;
        return this.a == mpjVar.a && this.b == mpjVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Boolean.valueOf(this.b));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserConsentState(telemetryEnableState=");
        sb.append(this.a);
        sb.append(",geofencingUserConsentState=");
        return fbu.n(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
