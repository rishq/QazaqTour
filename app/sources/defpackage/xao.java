package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xao {
    public static final pv5 e = new pv5();
    public final Object a;
    public final wao b;
    public final String c;
    public volatile byte[] d;

    public xao(String str, Object obj, wao waoVar) {
        if (TextUtils.isEmpty(str)) {
            k530.l("Must not be null or empty");
            throw null;
        }
        this.c = str;
        this.a = obj;
        this.b = waoVar;
    }

    public static xao a(Object obj, String str) {
        return new xao(str, obj, e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xao) {
            return this.c.equals(((xao) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return u.p(new StringBuilder("Option{key='"), this.c, "'}");
    }
}
