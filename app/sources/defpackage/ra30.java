package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ra30 implements emv {
    public final String a;
    public final emv b;

    public ra30(String str, emv emvVar) {
        emvVar.getClass();
        this.a = str;
        this.b = emvVar;
    }

    @Override // defpackage.emv
    public final al6 b() {
        return this.b.b();
    }

    @Override // defpackage.emv
    public final boolean c() {
        return this.b.c();
    }

    @Override // defpackage.emv
    public final int d(String str) {
        str.getClass();
        return this.b.d(str);
    }

    @Override // defpackage.emv
    public final int e() {
        return this.b.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra30)) {
            return false;
        }
        ra30 ra30Var = (ra30) obj;
        return this.a.equals(ra30Var.a) && Intrinsics.f(this.b, ra30Var.b);
    }

    @Override // defpackage.emv
    public final String f(int i) {
        return this.b.f(i);
    }

    @Override // defpackage.emv
    public final List g(int i) {
        return this.b.g(i);
    }

    @Override // defpackage.emv
    public final List getAnnotations() {
        return this.b.getAnnotations();
    }

    @Override // defpackage.emv
    public final emv h(int i) {
        return this.b.h(i);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.emv
    public final String i() {
        return this.a;
    }

    @Override // defpackage.emv
    public final boolean isInline() {
        return this.b.isInline();
    }

    @Override // defpackage.emv
    public final boolean j(int i) {
        return this.b.j(i);
    }

    public final String toString() {
        return bb20.L0(this);
    }
}
