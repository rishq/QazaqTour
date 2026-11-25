package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e7x implements ec20 {
    public final Object a;

    public e7x(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.ec20
    public final Object a(q2q q2qVar) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e7x) && Intrinsics.f(this.a, ((e7x) obj).a);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return coi.k(new StringBuilder("StaticValueHolder(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
