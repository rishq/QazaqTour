package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yi6 implements emv {
    public final gmv a;
    public final ceh b;
    public final String c;

    public yi6(gmv gmvVar, ceh cehVar) {
        cehVar.getClass();
        this.a = gmvVar;
        this.b = cehVar;
        this.c = gmvVar.a + '<' + cehVar.A() + '>';
    }

    @Override // defpackage.emv
    public final al6 b() {
        return this.a.b;
    }

    @Override // defpackage.emv
    public final boolean c() {
        return false;
    }

    @Override // defpackage.emv
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // defpackage.emv
    public final int e() {
        return this.a.c;
    }

    public final boolean equals(Object obj) {
        yi6 yi6Var = obj instanceof yi6 ? (yi6) obj : null;
        return yi6Var != null && this.a.equals(yi6Var.a) && Intrinsics.f(yi6Var.b, this.b);
    }

    @Override // defpackage.emv
    public final String f(int i) {
        return this.a.f[i];
    }

    @Override // defpackage.emv
    public final List g(int i) {
        return this.a.h[i];
    }

    @Override // defpackage.emv
    public final List getAnnotations() {
        return this.a.d;
    }

    @Override // defpackage.emv
    public final emv h(int i) {
        return this.a.g[i];
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // defpackage.emv
    public final String i() {
        return this.c;
    }

    @Override // defpackage.emv
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.emv
    public final boolean j(int i) {
        return this.a.i[i];
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
