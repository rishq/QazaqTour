package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class km60 {
    public final String a;
    public final r670 b;
    public final r670 c;
    public final int d;
    public final int e;

    public km60(String str, r670 r670Var, r670 r670Var2, int i, int i2) {
        boolean z = true;
        if (i != 0) {
            if (i2 == 0) {
                i2 = 0;
            } else {
                z = false;
            }
        }
        i150.d(z);
        if (TextUtils.isEmpty(str)) {
            qfu.e();
            throw null;
        }
        this.a = str;
        this.b = r670Var;
        r670Var2.getClass();
        this.c = r670Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && km60.class == obj.getClass()) {
            km60 km60Var = (km60) obj;
            if (this.d == km60Var.d && this.e == km60Var.e && this.a.equals(km60Var.a) && this.b.equals(km60Var.b) && this.c.equals(km60Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + ((((this.d + 527) * 31) + this.e) * 31)) * 31)) * 31);
    }
}
