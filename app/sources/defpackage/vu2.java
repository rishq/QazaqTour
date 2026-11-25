package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vu2 {
    public final bt8 a;
    public final List b;
    public final int c;
    public final int d;
    public final cx9 e;

    public vu2(bt8 bt8Var, List list, int i, int i2, cx9 cx9Var) {
        this.a = bt8Var;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = cx9Var;
    }

    public static xs4 a(bt8 bt8Var) {
        xs4 xs4Var = new xs4((byte) 8, false);
        if (bt8Var == null) {
            k530.j("Null surface");
            return null;
        }
        xs4Var.d = bt8Var;
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            k530.j("Null sharedSurfaces");
            return null;
        }
        xs4Var.e = list;
        xs4Var.f = -1;
        xs4Var.g = -1;
        xs4Var.c = cx9.d;
        return xs4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vu2)) {
            return false;
        }
        vu2 vu2Var = (vu2) obj;
        return this.a.equals(vu2Var.a) && this.b.equals(vu2Var.b) && this.c == vu2Var.c && this.d == vu2Var.d && this.e.equals(vu2Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() ^ ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * (-721379959)) ^ this.c) * 1000003) ^ this.d) * 1000003);
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=null, mirrorMode=" + this.c + ", surfaceGroupId=" + this.d + ", dynamicRange=" + this.e + "}";
    }
}
