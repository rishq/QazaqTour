package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f2s implements ek3 {
    public final ek3 a;
    public final n72 b;
    public final String c;
    public final zy d;
    public final zh6 e;

    public f2s(ek3 ek3Var, n72 n72Var, String str, zy zyVar, zh6 zh6Var) {
        this.a = ek3Var;
        this.b = n72Var;
        this.c = str;
        this.d = zyVar;
        this.e = zh6Var;
    }

    @Override // defpackage.ek3
    public final o7l a(o7l o7lVar, zy zyVar) {
        return this.a.a(o7lVar, zyVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f2s) {
            f2s f2sVar = (f2s) obj;
            if (this.a.equals(f2sVar.a) && this.b == f2sVar.b && Intrinsics.f(this.c, f2sVar.c) && Intrinsics.f(this.d, f2sVar.d) && Intrinsics.f(this.e, f2sVar.e) && Float.compare(1.0f, 1.0f) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return Boolean.hashCode(true) + h18.b((this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 1.0f, 961);
    }

    public final String toString() {
        return "RealSubcomposeAsyncImageScope(parentScope=" + this.a + ", painter=" + this.b + ", contentDescription=" + this.c + ", alignment=" + this.d + ", contentScale=" + this.e + ", alpha=1.0, colorFilter=null, clipToBounds=true)";
    }
}
