package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sdv {
    public float a;
    public float b;
    public int c;
    public List d;
    public List e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sdv)) {
            return false;
        }
        sdv sdvVar = (sdv) obj;
        return Float.compare(this.a, sdvVar.a) == 0 && Float.compare(this.b, sdvVar.b) == 0 && this.c == sdvVar.c && this.d.equals(sdvVar.d) && this.e.equals(sdvVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.b(d6e.a(this.c, h18.b(Float.hashCode(this.a) * 31, this.b, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SegmentsConfiguration(unitDistance=");
        sb.append(this.a);
        sb.append(", unitBarWidth=");
        sb.append(this.b);
        sb.append(", rectCount=");
        sb.append(this.c);
        sb.append(", labelTexts=");
        sb.append(this.d);
        sb.append(", labelMarginsAndAnchor=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.e, sb);
    }
}
