package io.ktor.http;

import defpackage.e5r;
import defpackage.egh;
import defpackage.emv;
import defpackage.taa;
import defpackage.ut3;
import defpackage.xh8;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lio/ktor/http/UrlSerializer;", "Legh;", "Lio/ktor/http/Url;", "<init>", "()V", "Lxh8;", "decoder", "deserialize", "(Lxh8;)Lio/ktor/http/Url;", "Ltaa;", "encoder", "value", "", "serialize", "(Ltaa;Lio/ktor/http/Url;)V", "Lemv;", "descriptor", "Lemv;", "getDescriptor", "()Lemv;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UrlSerializer implements egh {
    public static final UrlSerializer INSTANCE = new UrlSerializer();
    private static final emv descriptor = ut3.P("io.ktor.http.Url", e5r.C);

    private UrlSerializer() {
    }

    @Override // defpackage.egh
    public Url deserialize(xh8 decoder) {
        decoder.getClass();
        return URLUtilsKt.Url(decoder.B());
    }

    @Override // defpackage.egh
    public emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public void serialize(taa encoder, Url value) {
        encoder.getClass();
        value.getClass();
        encoder.G(value.getUrlString());
    }
}
