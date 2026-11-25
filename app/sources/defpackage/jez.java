package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jez extends kez {
    public final boolean a;
    public final d7s b;
    public final boolean c;

    static {
        d7s d7sVar = d7s.h;
    }

    public jez(boolean z, d7s d7sVar, boolean z2) {
        this.a = z;
        this.b = d7sVar;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jez)) {
            return false;
        }
        jez jezVar = (jez) obj;
        return this.a == jezVar.a && Intrinsics.f(this.b, jezVar.b) && this.c == jezVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Update(newMap=");
        sb.append(this.a);
        sb.append(", recorderContent=");
        sb.append(this.b);
        sb.append(", isInitialContentLoad=");
        return u.m(")", sb, this.c);
    }
}
