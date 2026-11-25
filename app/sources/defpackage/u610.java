package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u610 implements Comparable {
    public static final t610 c = new t610(null);
    public final short b;

    public /* synthetic */ u610(short s) {
        this.b = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.g(this.b & 65535, ((u610) obj).b & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u610) {
            return this.b == ((u610) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.b);
    }

    public final String toString() {
        return String.valueOf(this.b & 65535);
    }
}
