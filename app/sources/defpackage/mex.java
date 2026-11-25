package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mex {
    public static final mex c = new mex(false, null);
    public static final mex d = new mex(true, null);
    public final boolean a;
    public final lex b;

    static {
        isg.H(new z4x[0]);
        isg.H(new ua4[0]);
        isg.H(new ua4[0]);
        isg.H(new ua4[0]);
        isg.H(new ua4[0]);
        isg.H(new String[0]);
        isg.H(new String[0]);
        isg.H(new String[0]);
        isg.H(new String[0]);
        isg.H(new String[0]);
        isg.H(new String[0]);
        isg.H(new String[0]);
        isg.H(new String[0]);
    }

    public mex(boolean z, lex lexVar) {
        this.a = z;
        this.b = lexVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mex)) {
            return false;
        }
        mex mexVar = (mex) obj;
        return this.a == mexVar.a && Intrinsics.f(this.b, mexVar.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        lex lexVar = this.b;
        return iHashCode + (lexVar == null ? 0 : lexVar.hashCode());
    }

    public final String toString() {
        return "StyleCompositionViewState(isLoading=" + this.a + ", snapshot=" + this.b + ")";
    }
}
