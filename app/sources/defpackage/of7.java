package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class of7 {
    public static final of7 INSTANCE = new of7();
    public static final /* synthetic */ xvh a = myh.a(f2i.PUBLICATION, new b97(HttpConstants.CR));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof of7);
    }

    public final int hashCode() {
        return 202723644;
    }

    public final egh serializer() {
        return (egh) a.getValue();
    }

    public final String toString() {
        return "FullScreenPoiImage";
    }
}
