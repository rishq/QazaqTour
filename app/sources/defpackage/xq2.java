package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xq2 {
    public final String a;
    public final Class b;
    public final gqv c;
    public final mq10 d;
    public final Size e;
    public final ev2 f;
    public final List g;

    public xq2(String str, Class cls, gqv gqvVar, mq10 mq10Var, Size size, ev2 ev2Var, ArrayList arrayList) {
        this.a = str;
        this.b = cls;
        if (gqvVar == null) {
            k530.j("Null sessionConfig");
            throw null;
        }
        this.c = gqvVar;
        if (mq10Var == null) {
            k530.j("Null useCaseConfig");
            throw null;
        }
        this.d = mq10Var;
        this.e = size;
        this.f = ev2Var;
        this.g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xq2)) {
            return false;
        }
        xq2 xq2Var = (xq2) obj;
        if (!this.a.equals(xq2Var.a) || !this.b.equals(xq2Var.b) || !this.c.equals(xq2Var.c) || !this.d.equals(xq2Var.d)) {
            return false;
        }
        Size size = xq2Var.e;
        Size size2 = this.e;
        if (size2 == null) {
            if (size != null) {
                return false;
            }
        } else if (!size2.equals(size)) {
            return false;
        }
        ev2 ev2Var = xq2Var.f;
        ev2 ev2Var2 = this.f;
        if (ev2Var2 == null) {
            if (ev2Var != null) {
                return false;
            }
        } else if (!ev2Var2.equals(ev2Var)) {
            return false;
        }
        List list = xq2Var.g;
        List list2 = this.g;
        if (list2 == null) {
            return list == null;
        }
        return list2.equals(list);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        Size size = this.e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        ev2 ev2Var = this.f;
        int iHashCode3 = (iHashCode2 ^ (ev2Var == null ? 0 : ev2Var.hashCode())) * 1000003;
        List list = this.g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UseCaseInfo{useCaseId=");
        sb.append(this.a);
        sb.append(", useCaseType=");
        sb.append(this.b);
        sb.append(", sessionConfig=");
        sb.append(this.c);
        sb.append(", useCaseConfig=");
        sb.append(this.d);
        sb.append(", surfaceResolution=");
        sb.append(this.e);
        sb.append(", streamSpec=");
        sb.append(this.f);
        sb.append(", captureTypes=");
        return u.l("}", sb, this.g);
    }
}
