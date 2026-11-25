package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bg20 implements quh {
    public final fly b;
    public final int c;
    public final uo00 d;
    public final Function0 e;

    public bg20(fly flyVar, int i, uo00 uo00Var, Function0 function0) {
        this.b = flyVar;
        this.c = i;
        this.d = uo00Var;
        this.e = function0;
    }

    @Override // defpackage.quh
    public final nok c(ook ookVar, znk znkVar, long j) {
        jdq jdqVarS = znkVar.S(b96.a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(jdqVarS.c, b96.g(j));
        return ook.w0(ookVar, jdqVarS.b, iMin, new mbf(this, jdqVarS, iMin, (byte) 9));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bg20) {
            bg20 bg20Var = (bg20) obj;
            if (this.b == bg20Var.b && this.c == bg20Var.c && this.d.equals(bg20Var.d) && Intrinsics.f(this.e, bg20Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + d6e.a(this.c, this.b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
