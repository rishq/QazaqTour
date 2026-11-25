package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jos {
    public final Class a;
    public final k3g b;

    public jos(Class cls, k3g k3gVar) {
        this.a = cls;
        this.b = k3gVar;
    }

    public final String a() {
        String strReplace = this.a.getName().replace(CoreConstants.DOT, '/');
        strReplace.getClass();
        return strReplace.concat(".class");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jos) {
            return Intrinsics.f(this.a, ((jos) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jos.class.getName() + ": " + this.a;
    }
}
