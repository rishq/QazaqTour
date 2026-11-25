package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gx30 implements b140 {
    public final b140 b;
    public final String c;

    public gx30(String str) {
        this.b = b140.p1;
        this.c = str;
    }

    @Override // defpackage.b140
    public final Double c() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // defpackage.b140
    public final String d() {
        throw new IllegalStateException("Control is not a String");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gx30)) {
            return false;
        }
        gx30 gx30Var = (gx30) obj;
        return this.c.equals(gx30Var.c) && this.b.equals(gx30Var.b);
    }

    @Override // defpackage.b140
    public final b140 f(String str, gi40 gi40Var, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    @Override // defpackage.b140
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.c.hashCode() * 31);
    }

    @Override // defpackage.b140
    public final b140 i() {
        return new gx30(this.c, this.b.i());
    }

    @Override // defpackage.b140
    public final Boolean k() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public gx30(String str, b140 b140Var) {
        this.b = b140Var;
        this.c = str;
    }
}
