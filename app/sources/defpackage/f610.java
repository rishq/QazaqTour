package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f610 implements Comparable {
    public static final e610 c = new e610(null);
    public final int b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.g(this.b ^ Level.ALL_INT, ((f610) obj).b ^ Level.ALL_INT);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f610) {
            return this.b == ((f610) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return String.valueOf(((long) this.b) & 4294967295L);
    }
}
