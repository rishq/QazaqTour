package defpackage;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fmv implements emv, wu3 {
    public final emv a;
    public final String b;
    public final Set c;

    public fmv(emv emvVar) {
        emvVar.getClass();
        this.a = emvVar;
        this.b = emvVar.i() + '?';
        this.c = yg8.o(emvVar);
    }

    @Override // defpackage.wu3
    public final Set a() {
        return this.c;
    }

    @Override // defpackage.emv
    public final al6 b() {
        return this.a.b();
    }

    @Override // defpackage.emv
    public final boolean c() {
        return true;
    }

    @Override // defpackage.emv
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // defpackage.emv
    public final int e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fmv) {
            return Intrinsics.f(this.a, ((fmv) obj).a);
        }
        return false;
    }

    @Override // defpackage.emv
    public final String f(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.emv
    public final List g(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.emv
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.emv
    public final emv h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.emv
    public final String i() {
        return this.b;
    }

    @Override // defpackage.emv
    public final boolean isInline() {
        return this.a.isInline();
    }

    @Override // defpackage.emv
    public final boolean j(int i) {
        return this.a.j(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
