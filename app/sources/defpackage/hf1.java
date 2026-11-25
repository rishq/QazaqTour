package defpackage;

import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hf1 implements qf1 {
    public final String a;
    public final gf1 b;
    public final List c;

    public hf1(String str, gf1 gf1Var) {
        str.getClass();
        this.a = str;
        this.b = gf1Var;
        this.c = a.c(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf1)) {
            return false;
        }
        hf1 hf1Var = (hf1) obj;
        return Intrinsics.f(this.a, hf1Var.a) && Intrinsics.f(this.b, hf1Var.b);
    }

    @Override // defpackage.qf1
    public final List getArguments() {
        return this.c;
    }

    @Override // defpackage.qf1
    public final gf1 getLabel() {
        return this.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AverageTime(value=" + this.a + ", label=" + this.b + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hf1(String str, String str2) {
        this(str, new ff1(str2));
        str.getClass();
    }
}
