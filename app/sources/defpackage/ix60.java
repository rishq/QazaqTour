package defpackage;

import android.media.metrics.LogSessionId;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ix60 {
    public final fx60 a;
    public final Object b;

    static {
        if (vi50.a < 31) {
            new ix60();
        } else {
            int i = fx60.b;
        }
    }

    public ix60() {
        i150.f(vi50.a < 31);
        this.a = null;
        this.b = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ix60) {
            ix60 ix60Var = (ix60) obj;
            return "".equals("") && this.a == ix60Var.a && this.b == ix60Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash("", this.a, this.b);
    }

    public ix60(LogSessionId logSessionId) {
        this.a = new fx60(logSessionId);
        this.b = new Object();
    }
}
