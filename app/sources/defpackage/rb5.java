package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class rb5 extends tb5 {
    public static final rb5 INSTANCE = new rb5();
    public static final /* synthetic */ xvh b = myh.a(f2i.PUBLICATION, new te4(HttpConstants.CR));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof rb5);
    }

    public final int hashCode() {
        return -219583488;
    }

    public final egh serializer() {
        return (egh) b.getValue();
    }

    public final String toString() {
        return "MyPosts";
    }
}
