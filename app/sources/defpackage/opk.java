package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class opk {
    public final String a;
    public final boolean b;
    public final boolean c;

    public opk(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == opk.class) {
            opk opkVar = (opk) obj;
            if (TextUtils.equals(this.a, opkVar.a) && this.b == opkVar.b && this.c == opkVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((fbu.a(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
