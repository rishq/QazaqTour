package defpackage;

import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hwg extends yol {
    public final Class r;
    public final Class s;

    public hwg(Class cls) {
        super(true);
        this.r = cls;
        if (!Serializable.class.isAssignableFrom(cls)) {
            cjd.g(cls, " does not implement Serializable.");
            throw null;
        }
        if (cls.isEnum()) {
            this.s = cls;
        } else {
            cjd.g(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // defpackage.yol
    public final Object a(Bundle bundle, String str) {
        bundle.getClass();
        str.getClass();
        Object obj = bundle.get(str);
        if (obj instanceof Serializable) {
            return (Serializable) obj;
        }
        return null;
    }

    @Override // defpackage.yol
    public final String b() {
        return this.s.getName();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hwg)) {
            return false;
        }
        return this.r.equals(((hwg) obj).r);
    }

    @Override // defpackage.yol
    public final Object f(String str) {
        str.getClass();
        Object obj = null;
        if (str.equals("null")) {
            return null;
        }
        Class cls = this.s;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        for (Object obj2 : enumConstants) {
            Enum r5 = (Enum) obj2;
            r5.getClass();
            if (c.n(r5.name(), str, true)) {
                obj = obj2;
                break;
            }
        }
        Enum r1 = (Enum) obj;
        if (r1 != null) {
            return r1;
        }
        StringBuilder sbU = u.u("Enum value ", str, " not found for type ");
        sbU.append(cls.getName());
        sbU.append(CoreConstants.DOT);
        throw new IllegalArgumentException(sbU.toString());
    }

    @Override // defpackage.yol
    public final void g(Bundle bundle, String str, Object obj) {
        str.getClass();
        bundle.putSerializable(str, (Serializable) this.r.cast((Serializable) obj));
    }

    public final int hashCode() {
        return this.r.hashCode();
    }
}
