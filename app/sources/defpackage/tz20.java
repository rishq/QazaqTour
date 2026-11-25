package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tz20 {
    public final String a;
    public final ub10 b;
    public final ub10 c;
    public final ArrayList d;

    public tz20(String str, ub10 ub10Var, ub10 ub10Var2, ArrayList arrayList) {
        str.getClass();
        this.a = str;
        this.b = ub10Var;
        this.c = ub10Var2;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tz20)) {
            return false;
        }
        tz20 tz20Var = (tz20) obj;
        return Intrinsics.f(this.a, tz20Var.a) && this.b.equals(tz20Var.b) && this.c.equals(tz20Var.c) && this.d.equals(tz20Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Temperature(day=" + this.a + ", high=" + this.b + ", low=" + this.c + ", gradient=" + this.d + ")";
    }
}
