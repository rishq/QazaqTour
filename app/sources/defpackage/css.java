package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class css implements dss {
    public static final css INSTANCE = new css();
    public static final /* synthetic */ xvh a = myh.a(f2i.PUBLICATION, new kzr(HttpConstants.CR));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof css);
    }

    public final int hashCode() {
        return -1928645525;
    }

    public final egh serializer() {
        return (egh) a.getValue();
    }

    public final String toString() {
        return "MembershipStatus";
    }
}
