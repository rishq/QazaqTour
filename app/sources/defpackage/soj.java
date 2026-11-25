package defpackage;

import android.animation.TimeInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class soj {
    public final String a;
    public final Long b;
    public final Long c;
    public final TimeInterpolator d;

    public soj(String str, Long l, Long l2, TimeInterpolator timeInterpolator) {
        this.a = str;
        this.b = l;
        this.c = l2;
        this.d = timeInterpolator;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!soj.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        soj sojVar = (soj) obj;
        return Intrinsics.f(this.a, sojVar.a) && Intrinsics.f(this.b, sojVar.b) && Intrinsics.f(this.c, sojVar.c) && Intrinsics.f(this.d, sojVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l != null ? l.hashCode() : 0)) * 31;
        Long l2 = this.c;
        int iHashCode3 = (iHashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31;
        TimeInterpolator timeInterpolator = this.d;
        return iHashCode3 + (timeInterpolator != null ? timeInterpolator.hashCode() : 0);
    }
}
