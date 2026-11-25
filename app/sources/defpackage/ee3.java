package defpackage;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ee3 extends wz4 {
    public final long b;
    public final int c;

    /* JADX WARN: Illegal instructions before constructor call */
    public ee3(long j, int i) {
        ColorFilter porterDuffColorFilter;
        if (Build.VERSION.SDK_INT >= 29) {
            fe3.c();
            porterDuffColorFilter = fe3.a(uq50.g0(j), c31.k(i));
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(uq50.g0(j), c31.l(i));
        }
        super(porterDuffColorFilter);
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ee3)) {
            return false;
        }
        ee3 ee3Var = (ee3) obj;
        long j = ee3Var.b;
        int i = vz4.k;
        return l610.a(this.b, j) && this.c == ee3Var.c;
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        coi.u(sb, ", blendMode=", this.b);
        sb.append((Object) de3.a(this.c));
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
