package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class gva {
    public static final fva Companion = new fva();
    public static final egh[] d;
    public final List a;
    public final String b;
    public final Set c;

    static {
        gdx gdxVar = gdx.a;
        d = new egh[]{new a52(gdxVar, (byte) 0), null, new a52(gdxVar, (byte) 1)};
    }

    public /* synthetic */ gva(int i, List list, String str, Set set) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, eva.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = str;
        this.c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gva)) {
            return false;
        }
        gva gvaVar = (gva) obj;
        return Intrinsics.f(this.a, gvaVar.a) && Intrinsics.f(this.b, gvaVar.b) && Intrinsics.f(this.c, gvaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "EvaluationCondition(selector=" + this.a + ", op=" + this.b + ", values=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
