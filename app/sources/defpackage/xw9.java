package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xw9 {
    public final int a;
    public final yw9 b;

    public xw9(int i) {
        yw9 yw9Var = new yw9(Integer.valueOf(R.dimen.space_8), Integer.valueOf(R.dimen.space_24));
        this.a = i;
        this.b = yw9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xw9)) {
            return false;
        }
        xw9 xw9Var = (xw9) obj;
        return this.a == xw9Var.a && this.b.equals(xw9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ImageWithMargins(imageResId=" + this.a + ", margins=" + this.b + ")";
    }
}
