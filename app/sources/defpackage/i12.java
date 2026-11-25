package defpackage;

import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i12 implements p12 {
    public static final a0t b = new a0t();
    public final n12 a;

    public i12(n12 n12Var) {
        this.a = n12Var;
    }

    @Override // defpackage.p12
    public final List a() {
        return this.a.b;
    }

    @Override // defpackage.p12
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.p12
    public final UUID c() {
        return this.a.c();
    }

    @Override // defpackage.p12
    public final m22 d() {
        return this.a.c;
    }

    @Override // defpackage.p12
    public final int e() {
        return this.a.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i12) && this.a.equals(((i12) obj).a);
    }

    @Override // defpackage.p12
    public final String f() {
        return this.a.f();
    }

    @Override // defpackage.p12
    public final long getId() {
        return this.a.d().a;
    }

    @Override // defpackage.p12
    public final String getName() {
        return this.a.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Params(areaParameters=" + this.a + ")";
    }
}
