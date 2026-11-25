package defpackage;

import io.netty.handler.codec.http.HttpHeaders;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w70 implements x70 {
    public static final w70 a = new w70();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof w70);
    }

    public final int hashCode() {
        return 1999130887;
    }

    public final String toString() {
        return HttpHeaders.Names.WARNING;
    }
}
