package defpackage;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class xol extends yol {
    public final Class r;

    public xol(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            cjd.g(cls, " does not implement Serializable.");
            throw null;
        }
        if (cls.isEnum()) {
            cjd.g(cls, " is an Enum. You should use EnumType instead.");
            throw null;
        }
        this.r = cls;
    }

    @Override // defpackage.yol
    public final Object a(Bundle bundle, String str) {
        bundle.getClass();
        str.getClass();
        return (Serializable) bundle.get(str);
    }

    @Override // defpackage.yol
    public String b() {
        return this.r.getName();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xol)) {
            return false;
        }
        return this.r.equals(((xol) obj).r);
    }

    @Override // defpackage.yol
    public final void g(Bundle bundle, String str, Object obj) {
        Serializable serializable = (Serializable) obj;
        str.getClass();
        serializable.getClass();
        this.r.cast(serializable);
        bundle.putSerializable(str, serializable);
    }

    public final int hashCode() {
        return this.r.hashCode();
    }

    @Override // defpackage.yol
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Serializable f(String str) {
        str.getClass();
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public xol(Class cls, int i) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.r = cls;
        } else {
            cjd.g(cls, " does not implement Serializable.");
            throw null;
        }
    }
}
