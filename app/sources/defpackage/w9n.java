package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w9n {
    public static final w9n c;
    public final List a;
    public final List b;

    static {
        y9a y9aVar = y9a.b;
        c = new w9n(y9aVar, y9aVar);
    }

    public w9n(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w9n)) {
            return false;
        }
        w9n w9nVar = (w9n) obj;
        return Intrinsics.f(this.a, w9nVar.a) && Intrinsics.f(this.b, w9nVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.i("NotificationPreferences(email=", ", mobile=", ")", this.a, this.b);
    }
}
