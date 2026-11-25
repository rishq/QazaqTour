package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yeg {
    public static final yeg g = new yeg(false, 0, true, 1, 1, w7j.d);
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final w7j f;

    public yeg(boolean z, int i, boolean z2, int i2, int i3, w7j w7jVar) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = w7jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yeg)) {
            return false;
        }
        yeg yegVar = (yeg) obj;
        return this.a == yegVar.a && this.b == yegVar.b && this.c == yegVar.c && this.d == yegVar.d && this.e == yegVar.e && Intrinsics.f(this.f, yegVar.f);
    }

    public final int hashCode() {
        return this.f.b.hashCode() + d6e.a(this.e, d6e.a(this.d, jg3.b(d6e.a(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + ((Object) eih.a(this.b)) + ", autoCorrect=" + this.c + ", keyboardType=" + ((Object) gih.a(this.d)) + ", imeAction=" + ((Object) xeg.a(this.e)) + ", platformImeOptions=null, hintLocales=" + this.f + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
