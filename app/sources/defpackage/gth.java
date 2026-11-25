package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gth extends o7 {
    public final ufx c;
    public final ufx d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gth(ufx ufxVar, ufx ufxVar2) {
        super(ufxVar, ufxVar2);
        ufxVar.getClass();
        ufxVar2.getClass();
        this.c = ufxVar;
        this.d = ufxVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gth)) {
            return false;
        }
        gth gthVar = (gth) obj;
        return Intrinsics.f(this.c, gthVar.c) && Intrinsics.f(this.d, gthVar.d);
    }

    @Override // defpackage.o7
    public final ufx f() {
        return this.c;
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    @Override // defpackage.o7
    public final ufx n() {
        return this.d;
    }

    public final String toString() {
        return "Custom(headingTextColor=" + this.c + ", subheadingTextColor=" + this.d + ")";
    }
}
