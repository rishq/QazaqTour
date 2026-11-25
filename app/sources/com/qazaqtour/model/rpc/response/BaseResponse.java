package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.ErrorCollection;
import com.qazaqtour.model.rpc.Meta;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R/\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0002¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R/\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/qazaqtour/model/rpc/response/BaseResponse;", "", "meta", "Lcom/qazaqtour/model/rpc/Meta;", "<init>", "(Lcom/qazaqtour/model/rpc/Meta;)V", "getMeta", "()Lcom/qazaqtour/model/rpc/Meta;", "setMeta", "Lcom/google/gson/annotations/SerializedName;", "value", "errors", "Lcom/qazaqtour/model/rpc/ErrorCollection;", "getErrors", "()Lcom/qazaqtour/model/rpc/ErrorCollection;", "setErrors", "(Lcom/qazaqtour/model/rpc/ErrorCollection;)V", "Companion", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public class BaseResponse {
    public static final BaseResponse NONE = new BaseResponse(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);

    @SerializedName("errors")
    private ErrorCollection errors;

    @SerializedName("meta")
    private Meta meta;

    public /* synthetic */ BaseResponse(Meta meta, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : meta);
    }

    public final ErrorCollection getErrors() {
        return this.errors;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final void setErrors(ErrorCollection errorCollection) {
        this.errors = errorCollection;
    }

    public final void setMeta(Meta meta) {
        this.meta = meta;
    }

    public BaseResponse(Meta meta) {
        this.meta = meta;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
