package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ian {
    public final List a;
    public final boolean b;
    public final byte c;
    public final String d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public ian(List list, boolean z, int i, String str, String str2) {
        list.getClass();
        str.getClass();
        str2.getClass();
        this.a = list;
        this.b = z;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ian)) {
            return false;
        }
        ian ianVar = (ian) obj;
        return Intrinsics.f(this.a, ianVar.a) && this.b == ianVar.b && this.c == ianVar.c && Intrinsics.f(this.d, ianVar.d) && Intrinsics.f(this.e, ianVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(d6e.a(this.c, jg3.b(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotificationRowBindingModel(userProfileIds=");
        sb.append(this.a);
        sb.append(", plusVisibility=");
        sb.append(this.b);
        sb.append(", imageVisibility=");
        jwo.n(this.c, ", primaryText=", this.d, ", timestamp=", sb);
        return u.p(sb, this.e, ")");
    }
}
