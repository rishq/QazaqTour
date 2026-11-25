package io.ktor.server.http.content;

import defpackage.ceh;
import defpackage.fgh;
import defpackage.tos;
import defpackage.v39;
import io.ktor.server.application.ApplicationCall;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\"&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n\" \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u001b\u0010\u000f\u001a\u00020\u0006*\u00020\u00008F¢\u0006\f\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0012\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lio/ktor/server/application/ApplicationCall;", "", "suppressCompression", "(Lio/ktor/server/application/ApplicationCall;)V", "suppressDecompression", "Lio/ktor/util/AttributeKey;", "", "SuppressionAttribute", "Lio/ktor/util/AttributeKey;", "getSuppressionAttribute", "()Lio/ktor/util/AttributeKey;", "getSuppressionAttribute$annotations", "()V", "DecompressionSuppressionAttribute", "getDecompressionSuppressionAttribute", "isCompressionSuppressed", "(Lio/ktor/server/application/ApplicationCall;)Z", "isCompressionSuppressed$annotations", "isDecompressionSuppressed", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SuppressionAttributeKt {
    private static final AttributeKey<Boolean> DecompressionSuppressionAttribute;
    private static final AttributeKey<Boolean> SuppressionAttribute;

    static {
        fgh fghVarB;
        Class cls = Boolean.TYPE;
        ceh cehVarB = tos.a.b(Boolean.class);
        fgh fghVarB2 = null;
        try {
            fghVarB = tos.b(cls);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        SuppressionAttribute = new AttributeKey<>("preventCompression", new TypeInfo(cehVarB, fghVarB));
        ceh cehVarB2 = tos.a.b(Boolean.class);
        try {
            fghVarB2 = tos.b(cls);
        } catch (Throwable unused2) {
        }
        DecompressionSuppressionAttribute = new AttributeKey<>("preventDecompression", new TypeInfo(cehVarB2, fghVarB2));
    }

    public static final AttributeKey<Boolean> getDecompressionSuppressionAttribute() {
        return DecompressionSuppressionAttribute;
    }

    public static final AttributeKey<Boolean> getSuppressionAttribute() {
        return SuppressionAttribute;
    }

    public static final boolean isCompressionSuppressed(ApplicationCall applicationCall) {
        applicationCall.getClass();
        return applicationCall.getAttributes().contains(SuppressionAttribute);
    }

    public static final boolean isDecompressionSuppressed(ApplicationCall applicationCall) {
        applicationCall.getClass();
        return applicationCall.getAttributes().contains(DecompressionSuppressionAttribute);
    }

    public static final void suppressCompression(ApplicationCall applicationCall) {
        applicationCall.getClass();
        applicationCall.getAttributes().put(SuppressionAttribute, Boolean.TRUE);
    }

    public static final void suppressDecompression(ApplicationCall applicationCall) {
        applicationCall.getClass();
        applicationCall.getAttributes().put(DecompressionSuppressionAttribute, Boolean.TRUE);
    }

    @v39
    public static /* synthetic */ void getSuppressionAttribute$annotations() {
    }

    public static /* synthetic */ void isCompressionSuppressed$annotations(ApplicationCall applicationCall) {
    }
}
