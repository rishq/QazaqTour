package defpackage;

import android.os.Bundle;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wol extends yol {
    public final Class r;

    public wol(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            cjd.g(cls, " does not implement Serializable.");
            throw null;
        }
        try {
            this.r = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e) {
            i1f.q(e);
            throw null;
        }
    }

    @Override // defpackage.yol
    public final Object a(Bundle bundle, String str) {
        bundle.getClass();
        str.getClass();
        return (Serializable[]) bundle.get(str);
    }

    @Override // defpackage.yol
    public final String b() {
        return this.r.getName();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !wol.class.equals(obj.getClass())) {
            return false;
        }
        return Intrinsics.f(this.r, ((wol) obj).r);
    }

    @Override // defpackage.yol
    public final Object f(String str) {
        str.getClass();
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, java.io.Serializable[], java.lang.Object] */
    @Override // defpackage.yol
    public final void g(Bundle bundle, String str, Object obj) {
        ?? r3 = (Serializable[]) obj;
        str.getClass();
        this.r.cast(r3);
        bundle.putSerializable(str, r3);
    }

    public final int hashCode() {
        return this.r.hashCode();
    }

    @Override // defpackage.yol
    public final boolean i(Object obj, Object obj2) {
        return r52.b((Serializable[]) obj, (Serializable[]) obj2);
    }
}
