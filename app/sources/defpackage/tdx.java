package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tdx extends vbh {
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final w71 k;

    public tdx(float f, float f2, int i, int i2, w71 w71Var, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        w71Var = (i3 & 16) != 0 ? null : w71Var;
        this.g = f;
        this.h = f2;
        this.i = i;
        this.j = i2;
        this.k = w71Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tdx)) {
            return false;
        }
        tdx tdxVar = (tdx) obj;
        return this.g == tdxVar.g && this.h == tdxVar.h && this.i == tdxVar.i && this.j == tdxVar.j && Intrinsics.f(this.k, tdxVar.k);
    }

    public final int hashCode() {
        int iA = d6e.a(this.j, d6e.a(this.i, h18.b(Float.hashCode(this.g) * 31, this.h, 31), 31), 31);
        w71 w71Var = this.k;
        return iA + (w71Var != null ? w71Var.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.g);
        sb.append(", miter=");
        sb.append(this.h);
        sb.append(", cap=");
        String str2 = "Unknown";
        int i = this.i;
        if (i == 0) {
            str = "Butt";
        } else if (i == 1) {
            str = "Round";
        } else {
            str = i == 2 ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i2 = this.j;
        if (i2 == 0) {
            str2 = "Miter";
        } else if (i2 == 1) {
            str2 = "Round";
        } else if (i2 == 2) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=");
        sb.append(this.k);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
