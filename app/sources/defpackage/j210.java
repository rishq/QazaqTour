package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j210 implements yu9 {
    public final int a;
    public final int b;
    public final ux9 c;

    public j210(int i, ux9 ux9Var, int i2) {
        this((i2 & 1) != 0 ? 300 : i, 0, (i2 & 4) != 0 ? wx9.a : ux9Var);
    }

    @Override // defpackage.te1
    public final wd20 a(o210 o210Var) {
        return new cb3(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j210) {
            j210 j210Var = (j210) obj;
            if (j210Var.a == this.a && j210Var.b == this.b && Intrinsics.f(j210Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }

    @Override // defpackage.yu9, defpackage.te1
    public final yd20 a(o210 o210Var) {
        return new cb3(this.a, this.b, this.c);
    }

    public j210(int i, int i2, ux9 ux9Var) {
        this.a = i;
        this.b = i2;
        this.c = ux9Var;
    }
}
