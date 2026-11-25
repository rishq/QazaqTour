package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class by10 implements ey10 {
    public final String b;
    public final a c;

    public by10(String str, a aVar) {
        aVar.getClass();
        this.b = str;
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof by10)) {
            return false;
        }
        by10 by10Var = (by10) obj;
        return this.b.equals(by10Var.b) && Intrinsics.f(this.c, by10Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Activity(name=" + this.b + ", level=" + this.c + ")";
    }
}
