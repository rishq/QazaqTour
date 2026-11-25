package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dqh {
    public final Uri a;
    public final j3h b;
    public final hi6 c;

    public dqh(Uri uri, j3h j3hVar, hi6 hi6Var) {
        hi6Var.getClass();
        this.a = uri;
        this.b = j3hVar;
        this.c = hi6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dqh) {
            dqh dqhVar = (dqh) obj;
            if (this.a.equals(dqhVar.a) && this.b == dqhVar.b && this.c == dqhVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ShareUri(uri=" + this.a + ", shareIntentManager=" + this.b + ", contentType=" + this.c + ")";
    }
}
