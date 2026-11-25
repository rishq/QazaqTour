package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class sva {
    public static final rva Companion = new rva();
    public static final egh[] f;
    public final String a;
    public final Map b;
    public final List c;
    public final Set d;
    public final Map e;

    static {
        gdx gdxVar = gdx.a;
        f = new egh[]{null, new ydi(gdxVar, xva.a), new a52(tva.a, (byte) 0), new a52(gdxVar, (byte) 1), new ydi(gdxVar, cn3.V(eh1.a))};
    }

    public /* synthetic */ sva(int i, String str, Map map, List list, Set set, Map map2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, qva.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = map;
        this.c = list;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = set;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = map2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sva)) {
            return false;
        }
        sva svaVar = (sva) obj;
        return Intrinsics.f(this.a, svaVar.a) && Intrinsics.f(this.b, svaVar.b) && Intrinsics.f(this.c, svaVar.c) && Intrinsics.f(this.d, svaVar.d) && Intrinsics.f(this.e, svaVar.e);
    }

    public final int hashCode() {
        int iB = fbu.b(yjx.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Set set = this.d;
        int iHashCode = (iB + (set == null ? 0 : set.hashCode())) * 31;
        Map map = this.e;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EvaluationFlag(key=");
        sb.append(this.a);
        sb.append(", variants=");
        sb.append(this.b);
        sb.append(", segments=");
        sb.append(this.c);
        sb.append(", dependencies=");
        sb.append(this.d);
        sb.append(", metadata=");
        return fbu.m(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
