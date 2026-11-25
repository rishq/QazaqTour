package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rjh extends ojh {
    public final String a;

    public rjh(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.ojh
    public final Object a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rjh) && Intrinsics.f(this.a, ((rjh) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
