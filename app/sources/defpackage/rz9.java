package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rz9 {
    public final cpy a;
    public final cpy b;
    public final String c;
    public final cpy d;

    public rz9(cpy cpyVar, cpy cpyVar2, String str, cpy cpyVar3) {
        str.getClass();
        this.a = cpyVar;
        this.b = cpyVar2;
        this.c = str;
        this.d = cpyVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rz9)) {
            return false;
        }
        rz9 rz9Var = (rz9) obj;
        return this.a.equals(rz9Var.a) && this.b.equals(rz9Var.b) && Intrinsics.f(this.c, rz9Var.c) && this.d.equals(rz9Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(rr4.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "StatsValues(lengthValue=" + this.a + ", elevationValue=" + this.b + ", estimatedTime=" + this.c + ", estimatedTimeUnit=" + this.d + ")";
    }
}
