package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ss2 extends dw6 {
    public final Context a;
    public final qyx b;
    public final qyx c;
    public final String d;

    public ss2(Context context, qyx qyxVar, qyx qyxVar2, String str) {
        if (context == null) {
            k530.j("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (qyxVar == null) {
            k530.j("Null wallClock");
            throw null;
        }
        this.b = qyxVar;
        if (qyxVar2 == null) {
            k530.j("Null monotonicClock");
            throw null;
        }
        this.c = qyxVar2;
        if (str != null) {
            this.d = str;
        } else {
            k530.j("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dw6) {
            ss2 ss2Var = (ss2) ((dw6) obj);
            if (this.a.equals(ss2Var.a) && this.b.equals(ss2Var.b) && this.c.equals(ss2Var.c) && this.d.equals(ss2Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return u.p(sb, this.d, "}");
    }
}
