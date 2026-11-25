package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nnl {
    public final Object a;
    public final Object b;
    public final Map c;
    public final gh5 d;

    /* JADX WARN: Illegal instructions before constructor call */
    public nnl(kol kolVar, gh5 gh5Var) {
        String string = kolVar.toString();
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this(kolVar, string, aaaVar, gh5Var);
    }

    public final void a(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(295512821);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            this.d.invoke(this.a, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(this, i, (byte) 19);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nnl.class != obj.getClass()) {
            return false;
        }
        nnl nnlVar = (nnl) obj;
        return Intrinsics.f(this.a, nnlVar.a) && Intrinsics.f(this.b, nnlVar.b) && Intrinsics.f(this.c, nnlVar.c) && this.d == nnlVar.d;
    }

    public final int hashCode() {
        return (this.d.hashCode() * 31) + (this.c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NavEntry(key=" + this.a + ", contentKey=" + this.b + ", metadata=" + this.c + ", content=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public nnl(nnl nnlVar, gh5 gh5Var) {
        this(nnlVar.a, nnlVar.b, nnlVar.c, gh5Var);
    }

    public nnl(Object obj, Object obj2, Map map, gh5 gh5Var) {
        this.a = obj;
        this.b = obj2;
        this.c = map;
        this.d = gh5Var;
    }
}
