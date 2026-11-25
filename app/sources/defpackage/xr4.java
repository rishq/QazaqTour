package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xr4 extends yr4 {
    public static final xr4 a = new xr4();
    public static final apy b = new apy("Popularity");
    public static final gp6 c = new gp6((byte) 24);

    @Override // defpackage.yr4
    public final Comparator a() {
        return c;
    }

    @Override // defpackage.yr4
    public final apy b() {
        return b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof xr4);
    }

    public final int hashCode() {
        return -2100307628;
    }

    public final String toString() {
        return "PopularityFilter";
    }
}
