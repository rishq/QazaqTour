package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class cym {
    public static final bym Companion = new bym();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new m4m(27))};
    public final Integer a;
    public final Map b;

    public /* synthetic */ cym(int i, Integer num, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cym)) {
            return false;
        }
        cym cymVar = (cym) obj;
        return Intrinsics.f(this.a, cymVar.a) && Intrinsics.f(this.b, cymVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map map = this.b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkRemoteConfig(defaultCaptureLimit=" + this.a + ", domainLimits=" + this.b + ")";
    }
}
