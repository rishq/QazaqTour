package defpackage;

import android.text.TextUtils;
import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ci8 {
    public final String a;
    public final a b;
    public final a c;
    public final int d;
    public final int e;

    public ci8(String str, a aVar, a aVar2, int i, int i2) {
        ln1.w(i == 0 || i2 == 0);
        ln1.w(true ^ TextUtils.isEmpty(str));
        this.a = str;
        aVar.getClass();
        this.b = aVar;
        aVar2.getClass();
        this.c = aVar2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ci8.class == obj.getClass()) {
            ci8 ci8Var = (ci8) obj;
            if (this.d == ci8Var.d && this.e == ci8Var.e && this.a.equals(ci8Var.a) && this.b.equals(ci8Var.b) && this.c.equals(ci8Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + fbu.a((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
