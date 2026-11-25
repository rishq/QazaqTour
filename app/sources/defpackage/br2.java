package defpackage;

import android.util.Size;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class br2 {
    public p14 b;
    public ffg c;
    public ffg d;
    public final Size f;
    public final int g;
    public final ArrayList h;
    public final boolean i;
    public final xx9 j;
    public final xx9 k;
    public p14 a = new h84((byte) 0);
    public final ffg e = null;

    public br2(Size size, int i, ArrayList arrayList, boolean z, xx9 xx9Var, xx9 xx9Var2) {
        if (size == null) {
            k530.j("Null size");
            throw null;
        }
        this.f = size;
        this.g = i;
        this.h = arrayList;
        this.i = z;
        this.j = xx9Var;
        this.k = xx9Var2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof br2) {
            br2 br2Var = (br2) obj;
            return this.f.equals(br2Var.f) && this.g == br2Var.g && this.h.equals(br2Var.h) && this.i == br2Var.i && this.j == br2Var.j && this.k == br2Var.k;
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode() ^ ((((((((((this.f.hashCode() ^ 1000003) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ (this.i ? 1231 : 1237)) * 583896283) ^ this.j.hashCode()) * 1000003);
    }

    public final String toString() {
        return "In{size=" + this.f + ", inputFormat=" + this.g + ", outputFormats=" + this.h + ", virtualCamera=" + this.i + ", imageReaderProxyProvider=null, postviewSettings=null, requestEdge=" + this.j + ", errorEdge=" + this.k + "}";
    }
}
