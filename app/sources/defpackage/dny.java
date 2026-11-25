package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dny {
    public final vf1 a;
    public final ioy b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final j39 g;
    public final huh h;
    public final fqd i;
    public final long j;

    public dny(vf1 vf1Var, ioy ioyVar, List list, int i, boolean z, int i2, j39 j39Var, huh huhVar, fqd fqdVar, long j) {
        this.a = vf1Var;
        this.b = ioyVar;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = j39Var;
        this.h = huhVar;
        this.i = fqdVar;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dny)) {
            return false;
        }
        dny dnyVar = (dny) obj;
        return Intrinsics.f(this.a, dnyVar.a) && Intrinsics.f(this.b, dnyVar.b) && Intrinsics.f(this.c, dnyVar.c) && this.d == dnyVar.d && this.e == dnyVar.e && this.f == dnyVar.f && Intrinsics.f(this.g, dnyVar.g) && this.h == dnyVar.h && Intrinsics.f(this.i, dnyVar.i) && b96.b(this.j, dnyVar.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + d6e.a(this.f, jg3.b((fbu.b(jwo.b(this.b, this.a.hashCode() * 31, 31), 31, this.c) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.a) + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + ((Object) pny.e(this.f)) + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + ((Object) b96.k(this.j)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
