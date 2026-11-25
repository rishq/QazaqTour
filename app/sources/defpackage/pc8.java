package defpackage;

import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pc8 implements uc8 {
    public final String a;
    public final zc8 b;
    public final String c;
    public final Map d;
    public final long e;

    public pc8(String str, zc8 zc8Var, String str2, bqj bqjVar, long j) {
        zc8Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = zc8Var;
        this.c = str2;
        this.d = bqjVar;
        this.e = j;
    }

    @Override // defpackage.uc8
    public final void a(ed8 ed8Var) {
        long j = this.e;
        cqa cqaVarA = cqa.a(ed8Var.g(j), j);
        ed8Var.k = cqaVarA;
        xd xdVar = (xd) ed8Var.m.get(this.a);
        String str = xdVar != null ? xdVar.a : null;
        String str2 = this.c;
        str2.getClass();
        zc8 zc8Var = this.b;
        zc8Var.getClass();
        xp30 xp30Var = ed8Var.g;
        long j2 = cqaVarA.a;
        int dbValue = zc8Var.getDbValue();
        ko40 ko40Var = xc8.a;
        xp30Var.getClass();
        ko40Var.getClass();
        zpa zpaVar = new zpa(0L, j2, str, this.e, str2, this.d, dbValue, (String) ko40Var.d, CollectionsKt.b0((ArrayList) ko40Var.e, ".", null, null, null, 62), (pe8) ko40Var.c);
        id8 id8Var = ed8Var.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc8)) {
            return false;
        }
        pc8 pc8Var = (pc8) obj;
        return this.a.equals(pc8Var.a) && this.b == pc8Var.b && Intrinsics.f(this.c, pc8Var.c) && Intrinsics.f(this.d, pc8Var.d) && this.e == pc8Var.e;
    }

    public final int hashCode() {
        int iA = fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        Map map = this.d;
        return Long.hashCode(this.e) + ((iA + (map == null ? 0 : map.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MarkSpanEvent(key=");
        sb.append(this.a);
        sb.append(", level=");
        sb.append(this.b);
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", metadata=");
        sb.append(this.d);
        sb.append(", timestamp=");
        return d6e.r(sb, ")", this.e);
    }
}
