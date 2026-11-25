package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uhv implements Comparable {
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    public uhv(int i, int i2, int i3, String str) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        uhv uhvVar = (uhv) obj;
        uhvVar.getClass();
        int i = uhvVar.b;
        String str = uhvVar.e;
        int i2 = this.b;
        if (i2 > i) {
            return 1;
        }
        if (i2 < i) {
            return -1;
        }
        int i3 = uhvVar.c;
        int i4 = this.c;
        if (i4 > i3) {
            return 1;
        }
        if (i4 < i3) {
            return -1;
        }
        int i5 = uhvVar.d;
        int i6 = this.d;
        if (i6 > i5) {
            return 1;
        }
        if (i6 < i5) {
            return -1;
        }
        String str2 = this.e;
        if (str2 != null && str == null) {
            return -1;
        }
        if (str2 == null && str != null) {
            return 1;
        }
        if (str2 == null || str == null) {
            return 0;
        }
        return str2.compareTo(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uhv)) {
            return false;
        }
        uhv uhvVar = (uhv) obj;
        return this.b == uhvVar.b && this.c == uhvVar.c && this.d == uhvVar.d && Intrinsics.f(this.e, uhvVar.e);
    }

    public final int hashCode() {
        int iA = d6e.a(this.d, d6e.a(this.c, Integer.hashCode(this.b) * 31, 31), 31);
        String str = this.e;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SemanticVersion(major=");
        sb.append(this.b);
        sb.append(", minor=");
        sb.append(this.c);
        sb.append(", patch=");
        sb.append(this.d);
        sb.append(", preRelease=");
        return u.o(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
