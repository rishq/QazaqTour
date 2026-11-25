package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class st2 {
    public int a;
    public final String b;
    public final String c;
    public final String d;
    public final ltg e;
    public final mtg f;
    public final rq2 g;

    public st2(String str, String str2, String str3, ltg ltgVar, mtg mtgVar, rq2 rq2Var) {
        if (ue8.a) {
            Thread.currentThread().getStackTrace();
        }
        this.b = str;
        this.c = str2;
        this.d = str3;
        if (ltgVar == null) {
            k530.j("Null type");
            throw null;
        }
        this.e = ltgVar;
        if (mtgVar == null) {
            k530.j("Null valueType");
            throw null;
        }
        this.f = mtgVar;
        this.g = rq2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof st2)) {
            return false;
        }
        st2 st2Var = (st2) obj;
        return this.b.equalsIgnoreCase(st2Var.b) && this.c.equals(st2Var.c) && this.d.equals(st2Var.d) && this.e.equals(st2Var.e) && this.f.equals(st2Var.f);
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((((((this.b.toLowerCase(Locale.ROOT).hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
        this.a = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return "InstrumentDescriptor{name=" + this.b + ", description=" + this.c + ", unit=" + this.d + ", type=" + this.e + ", valueType=" + this.f + ", advice=" + this.g + "}";
    }
}
