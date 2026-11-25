package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w7w {
    public final dkg a;
    public final byte b;
    public final float c;
    public final List d;
    public final List e;
    public final float f;

    /* JADX WARN: Multi-variable type inference failed */
    public w7w(dkg dkgVar, int i, float f, List list, List list2, float f2) {
        this.a = dkgVar;
        this.b = i;
        this.c = f;
        this.d = list;
        this.e = list2;
        this.f = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w7w)) {
            return false;
        }
        w7w w7wVar = (w7w) obj;
        return this.a.equals(w7wVar.a) && this.b == w7wVar.b && Float.compare(this.c, w7wVar.c) == 0 && Intrinsics.f(this.d, w7wVar.d) && Intrinsics.f(this.e, w7wVar.e) && fp9.b(this.f, w7wVar.f);
    }

    public final int hashCode() {
        int iB = fbu.b(h18.b(d6e.a(this.b, this.a.hashCode() * 31, 31), this.c, 31), 31, this.d);
        List list = this.e;
        return Float.hashCode(this.f) + ((iB + (list == null ? 0 : list.hashCode())) * 31);
    }

    public final String toString() {
        return "ShimmerTheme(animationSpec=" + this.a + ", blendMode=" + ((Object) de3.a(this.b)) + ", rotation=" + this.c + ", shaderColors=" + this.d + ", shaderColorStops=" + this.e + ", shimmerWidth=" + ((Object) fp9.c(this.f)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
