package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zh7 implements di7 {
    public final String a;
    public final cpy b;
    public final jt7 c;
    public final int d;

    public zh7(String str, cpy cpyVar, jt7 jt7Var, int i) {
        str.getClass();
        jt7Var.getClass();
        this.a = str;
        this.b = cpyVar;
        this.c = jt7Var;
        this.d = i;
    }

    @Override // defpackage.di7
    public final jt7 a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zh7)) {
            return false;
        }
        zh7 zh7Var = (zh7) obj;
        return Intrinsics.f(this.a, zh7Var.a) && this.b.equals(zh7Var.b) && this.c == zh7Var.c && this.d == zh7Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((this.c.hashCode() + rr4.b(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "CardData(imageUrl=" + this.a + ", label=" + this.b + ", staticImageType=" + this.c + ", photoCount=" + this.d + ")";
    }
}
