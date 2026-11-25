package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i5r implements emv {
    public final String a;
    public final e5r b;

    public i5r(String str, e5r e5rVar) {
        e5rVar.getClass();
        this.a = str;
        this.b = e5rVar;
    }

    public final void a() {
        throw new IllegalStateException(u.p(new StringBuilder("Primitive descriptor "), this.a, " does not have elements"));
    }

    @Override // defpackage.emv
    public final al6 b() {
        return this.b;
    }

    @Override // defpackage.emv
    public final int d(String str) {
        str.getClass();
        a();
        throw null;
    }

    @Override // defpackage.emv
    public final int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i5r)) {
            return false;
        }
        i5r i5rVar = (i5r) obj;
        return this.a.equals(i5rVar.a) && Intrinsics.f(this.b, i5rVar.b);
    }

    @Override // defpackage.emv
    public final String f(int i) {
        a();
        throw null;
    }

    @Override // defpackage.emv
    public final List g(int i) {
        a();
        throw null;
    }

    @Override // defpackage.emv
    public final emv h(int i) {
        a();
        throw null;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // defpackage.emv
    public final String i() {
        return this.a;
    }

    @Override // defpackage.emv
    public final boolean j(int i) {
        a();
        throw null;
    }

    public final String toString() {
        return u.o(new StringBuilder("PrimitiveDescriptor("), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
