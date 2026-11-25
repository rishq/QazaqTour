package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class vva {
    public static final uva Companion = new uva();
    public static final egh[] e = {null, new a52(new a52(eva.a, (byte) 0), (byte) 0), null, new ydi(gdx.a, cn3.V(eh1.a))};
    public final dva a;
    public final List b;
    public final String c;
    public final Map d;

    public /* synthetic */ vva(int i, dva dvaVar, List list, String str, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = dvaVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vva)) {
            return false;
        }
        vva vvaVar = (vva) obj;
        return Intrinsics.f(this.a, vvaVar.a) && Intrinsics.f(this.b, vvaVar.b) && Intrinsics.f(this.c, vvaVar.c) && Intrinsics.f(this.d, vvaVar.d);
    }

    public final int hashCode() {
        dva dvaVar = this.a;
        int iHashCode = (dvaVar == null ? 0 : dvaVar.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.d;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EvaluationSegment(bucket=");
        sb.append(this.a);
        sb.append(", conditions=");
        sb.append(this.b);
        sb.append(", variant=");
        sb.append(this.c);
        sb.append(", metadata=");
        return fbu.m(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
