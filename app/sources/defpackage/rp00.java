package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rp00 {
    public final k9c a;
    public final miw b;
    public final ah4 c;
    public final ytu d;
    public final boolean e;
    public final Map f;

    /* JADX WARN: Illegal instructions before constructor call */
    public rp00(k9c k9cVar, miw miwVar, ah4 ah4Var, ytu ytuVar, LinkedHashMap linkedHashMap, int i) {
        k9cVar = (i & 1) != 0 ? null : k9cVar;
        miwVar = (i & 2) != 0 ? null : miwVar;
        ah4Var = (i & 4) != 0 ? null : ah4Var;
        ytuVar = (i & 8) != 0 ? null : ytuVar;
        boolean z = (i & 32) == 0;
        Map map = linkedHashMap;
        if ((i & 64) != 0) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            map = aaaVar;
        }
        this(k9cVar, miwVar, ah4Var, ytuVar, z, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp00)) {
            return false;
        }
        rp00 rp00Var = (rp00) obj;
        return Intrinsics.f(this.a, rp00Var.a) && Intrinsics.f(this.b, rp00Var.b) && Intrinsics.f(this.c, rp00Var.c) && Intrinsics.f(this.d, rp00Var.d) && this.e == rp00Var.e && Intrinsics.f(this.f, rp00Var.f);
    }

    public final int hashCode() {
        k9c k9cVar = this.a;
        int iHashCode = (k9cVar == null ? 0 : k9cVar.hashCode()) * 31;
        miw miwVar = this.b;
        int iHashCode2 = (iHashCode + (miwVar == null ? 0 : miwVar.hashCode())) * 31;
        ah4 ah4Var = this.c;
        int iHashCode3 = (iHashCode2 + (ah4Var == null ? 0 : ah4Var.hashCode())) * 31;
        ytu ytuVar = this.d;
        return this.f.hashCode() + jg3.b((iHashCode3 + (ytuVar != null ? ytuVar.hashCode() : 0)) * 961, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionData(fade=");
        sb.append(this.a);
        sb.append(", slide=");
        sb.append(this.b);
        sb.append(", changeSize=");
        sb.append(this.c);
        sb.append(", scale=");
        sb.append(this.d);
        sb.append(", veil=null, hold=");
        sb.append(this.e);
        sb.append(", effectsMap=");
        return fbu.m(sb, this.f, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public rp00(k9c k9cVar, miw miwVar, ah4 ah4Var, ytu ytuVar, boolean z, Map map) {
        this.a = k9cVar;
        this.b = miwVar;
        this.c = ah4Var;
        this.d = ytuVar;
        this.e = z;
        this.f = map;
    }
}
