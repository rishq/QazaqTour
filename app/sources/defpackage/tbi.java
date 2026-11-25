package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tbi {
    public static final tbi d = new tbi(17, qbi.c, 0);
    public final float a;
    public final int b;
    public final int c;

    public tbi(int i, float f, int i2) {
        this.a = f;
        this.b = i;
        this.c = i2;
    }

    public static tbi a(tbi tbiVar) {
        float f = tbiVar.a;
        int i = tbiVar.c;
        tbiVar.getClass();
        return new tbi(0, f, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tbi)) {
            return false;
        }
        tbi tbiVar = (tbi) obj;
        float f = tbiVar.a;
        float f2 = qbi.b;
        return Float.compare(this.a, f) == 0 && this.b == tbiVar.b && rbi.b(this.c, tbiVar.c);
    }

    public final int hashCode() {
        float f = qbi.b;
        return rbi.c(this.c) + d6e.a(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        sb.append((Object) qbi.b(this.a));
        sb.append(", trim=");
        int i = this.b;
        if (i == 1) {
            str = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i == 16) {
            str = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i == 17) {
            str = "LineHeightStyle.Trim.Both";
        } else {
            str = i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(",mode=");
        sb.append((Object) rbi.d(this.c));
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
