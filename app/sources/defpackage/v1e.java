package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v1e {
    public long a;
    public long b;
    public float d;
    public float e;
    public final w1e f;
    public final ArrayList g;
    public final fn20 h;
    public final String i;
    public int c = 1;
    public y1x j = null;

    public v1e(long j, long j2, float f, float f2, w1e w1eVar, ArrayList arrayList, fn20 fn20Var, String str) {
        this.a = j;
        this.b = j2;
        this.d = f;
        this.e = f2;
        this.f = w1eVar;
        this.g = arrayList;
        this.h = fn20Var;
        this.i = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1e)) {
            return false;
        }
        v1e v1eVar = (v1e) obj;
        return this.a == v1eVar.a && this.b == v1eVar.b && this.c == v1eVar.c && Float.compare(this.d, v1eVar.d) == 0 && Float.compare(this.e, v1eVar.e) == 0 && this.f.equals(v1eVar.f) && this.g.equals(v1eVar.g) && this.h.equals(v1eVar.h) && this.i.equals(v1eVar.i) && Intrinsics.f(this.j, v1eVar.j);
    }

    public final int hashCode() {
        int iA = fbu.a((this.h.hashCode() + jwo.c(this.g, (this.f.hashCode() + h18.b(h18.b(d6e.a(this.c, u.b(Long.hashCode(this.a) * 31, 31, this.b), 31), this.d, 31), this.e, 31)) * 31, 31)) * 31, 31, this.i);
        y1x y1xVar = this.j;
        return iA + (y1xVar == null ? 0 : y1xVar.hashCode());
    }

    public final String toString() {
        return "RageClickSession(firstClickTime=" + this.a + ", lastClickTime=" + this.b + ", clickCount=" + this.c + ", firstClickX=" + this.d + ", firstClickY=" + this.e + ", targetInfo=" + this.f + ", clicks=" + this.g + ", target=" + this.h + ", activityName=" + this.i + ", job=" + this.j + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
