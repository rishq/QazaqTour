package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uol extends yol {
    public final Class r;

    public uol(Class cls) {
        super(true);
        if (!Parcelable.class.isAssignableFrom(cls)) {
            cjd.g(cls, " does not implement Parcelable.");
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
        return (Parcelable[]) bundle.get(str);
    }

    @Override // defpackage.yol
    public final String b() {
        return this.r.getName();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !uol.class.equals(obj.getClass())) {
            return false;
        }
        return Intrinsics.f(this.r, ((uol) obj).r);
    }

    @Override // defpackage.yol
    public final void g(Bundle bundle, String str, Object obj) {
        Parcelable[] parcelableArr = (Parcelable[]) obj;
        str.getClass();
        this.r.cast(parcelableArr);
        bundle.putParcelableArray(str, parcelableArr);
    }

    public final int hashCode() {
        return this.r.hashCode();
    }

    @Override // defpackage.yol
    public final boolean i(Object obj, Object obj2) {
        return r52.b((Parcelable[]) obj, (Parcelable[]) obj2);
    }
}
