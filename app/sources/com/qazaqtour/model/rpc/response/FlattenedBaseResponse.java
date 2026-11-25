package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Error;
import com.qazaqtour.model.rpc.Meta;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\rB!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/qazaqtour/model/rpc/response/FlattenedBaseResponse;", "", "errors", "", "Lcom/qazaqtour/model/rpc/Error;", "meta", "Lcom/qazaqtour/model/rpc/Meta;", "<init>", "(Ljava/util/Collection;Lcom/qazaqtour/model/rpc/Meta;)V", "getErrors", "()Ljava/util/Collection;", "getMeta", "()Lcom/qazaqtour/model/rpc/Meta;", "Companion", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public class FlattenedBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final FlattenedBaseResponse NONE = new FlattenedBaseResponse(null, null);
    private final Collection<Error> errors;
    private final Meta meta;

    /* JADX WARN: Multi-variable type inference failed */
    public FlattenedBaseResponse(Collection<? extends Error> collection, Meta meta) {
        this.errors = collection;
        this.meta = meta;
    }

    public final Collection<Error> getErrors() {
        return this.errors;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/qazaqtour/model/rpc/response/FlattenedBaseResponse$Companion;", "", "<init>", "()V", "NONE", "Lcom/qazaqtour/model/rpc/response/FlattenedBaseResponse;", "getNONE", "()Lcom/qazaqtour/model/rpc/response/FlattenedBaseResponse;", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FlattenedBaseResponse getNONE() {
            return FlattenedBaseResponse.NONE;
        }

        private Companion() {
        }
    }
}
