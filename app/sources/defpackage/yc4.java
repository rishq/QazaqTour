package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yc4 {
    public static final yc4 c = new yc4(CollectionsKt.Q0(new ArrayList()), null);
    public final Set a;
    public final wc4 b;

    public yc4(Set set, wc4 wc4Var) {
        set.getClass();
        this.a = set;
        this.b = wc4Var;
    }

    public final void a(String str, Function0 function0) {
        str.getClass();
        Set set = this.a;
        y9a y9aVar = y9a.b;
        Iterator it = set.iterator();
        if (it.hasNext()) {
            throw u.e(it);
        }
        y9aVar.getClass();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yc4)) {
            return false;
        }
        yc4 yc4Var = (yc4) obj;
        return Intrinsics.f(yc4Var.a, this.a) && Intrinsics.f(yc4Var.b, this.b);
    }

    public final int hashCode() {
        int iC = fbu.c(this.a, 1517, 41);
        wc4 wc4Var = this.b;
        return iC + (wc4Var != null ? wc4Var.hashCode() : 0);
    }
}
