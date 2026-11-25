package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v510 implements Comparable {
    public static final u510 c = new u510(null);
    public final byte b;

    public /* synthetic */ v510(byte b) {
        this.b = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.g(this.b & 255, ((v510) obj).b & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v510) {
            return this.b == ((v510) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.b);
    }

    public final String toString() {
        return String.valueOf(this.b & 255);
    }
}
