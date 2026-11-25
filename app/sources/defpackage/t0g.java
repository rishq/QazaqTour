package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t0g implements quh {
    public final fly b;
    public final int c;
    public final uo00 d;
    public final Function0 e;

    public t0g(fly flyVar, int i, uo00 uo00Var, Function0 function0) {
        this.b = flyVar;
        this.c = i;
        this.d = uo00Var;
        this.e = function0;
    }

    @Override // defpackage.quh
    public final nok c(ook ookVar, znk znkVar, long j) {
        long j2;
        if (znkVar.M(b96.g(j)) < b96.h(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = b96.a(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        jdq jdqVarS = znkVar.S(j);
        int iMin = Math.min(jdqVarS.b, b96.h(j2));
        return ook.w0(ookVar, iMin, jdqVarS.c, new i49(this, ookVar, jdqVarS, iMin, (byte) 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t0g) {
            t0g t0gVar = (t0g) obj;
            if (this.b == t0gVar.b && this.c == t0gVar.c && this.d.equals(t0gVar.d) && Intrinsics.f(this.e, t0gVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + d6e.a(this.c, this.b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
