package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j510 {
    public final gqd a;
    public final grd b;
    public final int c;
    public final int d;
    public final Object e;

    public j510(gqd gqdVar, grd grdVar, int i, int i2, Object obj) {
        this.a = gqdVar;
        this.b = grdVar;
        this.c = i;
        this.d = i2;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j510)) {
            return false;
        }
        j510 j510Var = (j510) obj;
        return Intrinsics.f(this.a, j510Var.a) && Intrinsics.f(this.b, j510Var.b) && this.c == j510Var.c && this.d == j510Var.d && Intrinsics.f(this.e, j510Var.e);
    }

    public final int hashCode() {
        gqd gqdVar = this.a;
        int iA = d6e.a(this.d, d6e.a(this.c, (((gqdVar == null ? 0 : gqdVar.hashCode()) * 31) + this.b.b) * 31, 31), 31);
        Object obj = this.e;
        return iA + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.a);
        sb.append(", fontWeight=");
        sb.append(this.b);
        sb.append(", fontStyle=");
        String str2 = "Invalid";
        int i = this.c;
        if (i == 0) {
            str = "Normal";
        } else {
            str = i == 1 ? "Italic" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", fontSynthesis=");
        int i2 = this.d;
        if (i2 == 0) {
            str2 = "None";
        } else if (i2 == 1) {
            str2 = "Weight";
        } else if (i2 == 2) {
            str2 = "Style";
        } else if (i2 == 65535) {
            str2 = "All";
        }
        sb.append((Object) str2);
        sb.append(", resourceLoaderCacheKey=");
        return coi.k(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
