package com.alltrails.alltrails.worker.exception;

import com.alltrails.model.rpc.ErrorCollection;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/alltrails/alltrails/worker/exception/ApiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public class ApiException extends Exception {
    public final ErrorCollection b;

    public ApiException(ErrorCollection errorCollection) {
        this.b = errorCollection;
    }
}
