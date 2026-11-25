package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g8z extends i8z {
    public final g800 a;
    public final q8z b;
    public final boolean c;

    public g8z(g800 g800Var, q8z q8zVar, boolean z) {
        q8zVar.getClass();
        this.a = g800Var;
        this.b = q8zVar;
        this.c = z;
    }

    @Override // defpackage.j8z
    public final boolean a() {
        return this.c;
    }

    @Override // defpackage.i8z
    public final g800 b() {
        return this.a;
    }

    @Override // defpackage.i8z
    public final q8z c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g8z)) {
            return false;
        }
        g8z g8zVar = (g8z) obj;
        return this.a.equals(g8zVar.a) && Intrinsics.f(this.b, g8zVar.b) && this.c == g8zVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stats(elevationGraph=");
        sb.append(this.a);
        sb.append(", playback=");
        sb.append(this.b);
        sb.append(", visible=");
        return u.m(")", sb, this.c);
    }
}
