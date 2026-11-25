package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ciy {
    public final vf1 a;
    public vf1 b;
    public boolean c = false;
    public vel d = null;

    public ciy(vf1 vf1Var, vf1 vf1Var2) {
        this.a = vf1Var;
        this.b = vf1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ciy)) {
            return false;
        }
        ciy ciyVar = (ciy) obj;
        return Intrinsics.f(this.a, ciyVar.a) && Intrinsics.f(this.b, ciyVar.b) && this.c == ciyVar.c && Intrinsics.f(this.d, ciyVar.d);
    }

    public final int hashCode() {
        int iB = jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        vel velVar = this.d;
        return iB + (velVar == null ? 0 : velVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) this.b) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
