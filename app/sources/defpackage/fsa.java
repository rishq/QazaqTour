package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fsa extends z66 {
    public final jn4 b;
    public final ckl c;

    public fsa(jn4 jn4Var, ckl cklVar) {
        super(new Pair(jn4Var, cklVar));
        this.b = jn4Var;
        this.c = cklVar;
    }

    @Override // defpackage.z66
    public final vmh a(z9l z9lVar) {
        vcw vcwVarH;
        z9lVar.getClass();
        jn4 jn4Var = this.b;
        x9l x9lVarT = vbh.t(z9lVar, jn4Var);
        if (x9lVarT != null) {
            int i = w69.a;
            if (!w69.m(x9lVarT, ln4.ENUM_CLASS)) {
                x9lVarT = null;
            }
            if (x9lVarT != null && (vcwVarH = x9lVarT.H()) != null) {
                return vcwVarH;
            }
        }
        mua muaVar = mua.ERROR_ENUM_TYPE;
        String string = jn4Var.toString();
        String str = this.c.b;
        str.getClass();
        return oua.c(muaVar, string, str);
    }

    public final ckl c() {
        return this.c;
    }

    @Override // defpackage.z66
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.f());
        sb.append(CoreConstants.DOT);
        sb.append(this.c);
        return sb.toString();
    }
}
