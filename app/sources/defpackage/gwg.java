package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gwg extends gz4 {
    public final tol r;

    public gwg(Class cls) {
        super(true);
        this.r = new tol(cls);
    }

    @Override // defpackage.yol
    public final String b() {
        return "List<" + this.r.s.getName() + "}>";
    }

    @Override // defpackage.yol
    public final Object e(Object obj, String str) {
        List list = (List) obj;
        tol tolVar = this.r;
        return list != null ? CollectionsKt.s0(list, a.c(tolVar.f(str))) : a.c(tolVar.f(str));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gwg)) {
            return false;
        }
        return this.r.equals(((gwg) obj).r);
    }

    @Override // defpackage.yol
    public final Object f(String str) {
        str.getClass();
        return a.c(this.r.f(str));
    }

    @Override // defpackage.yol
    public final void g(Bundle bundle, String str, Object obj) {
        List list = (List) obj;
        str.getClass();
        bundle.putSerializable(str, list != null ? new ArrayList(list) : null);
    }

    public final int hashCode() {
        return this.r.r.hashCode();
    }

    @Override // defpackage.yol
    public final boolean i(Object obj, Object obj2) {
        List list = (List) obj;
        List list2 = (List) obj2;
        return Intrinsics.f(list != null ? new ArrayList(list) : null, list2 != null ? new ArrayList(list2) : null);
    }
}
