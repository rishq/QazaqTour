package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wu implements tn6 {
    public final tn6 a;
    public final float b;

    public wu(float f, tn6 tn6Var) {
        while (tn6Var instanceof wu) {
            tn6Var = ((wu) tn6Var).a;
            f += ((wu) tn6Var).b;
        }
        this.a = tn6Var;
        this.b = f;
    }

    @Override // defpackage.tn6
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wu)) {
            return false;
        }
        wu wuVar = (wu) obj;
        return this.a.equals(wuVar.a) && this.b == wuVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
