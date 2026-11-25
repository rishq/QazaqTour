package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wr4 extends yr4 {
    public static final wr4 a = new wr4();
    public static final apy b = new apy("Elevation");
    public static final gp6 c = new gp6((byte) 23);

    @Override // defpackage.yr4
    public final Comparator a() {
        return c;
    }

    @Override // defpackage.yr4
    public final apy b() {
        return b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof wr4);
    }

    public final int hashCode() {
        return -850725618;
    }

    public final String toString() {
        return "ElevationFilter";
    }
}
