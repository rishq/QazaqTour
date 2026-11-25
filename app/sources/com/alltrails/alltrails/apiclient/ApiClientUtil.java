package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.Error;
import com.alltrails.model.rpc.ErrorCollection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ApiClientUtil {
    private ApiClientUtil() {
    }

    public static Error getFirstError(ErrorCollection errorCollection) {
        if (errorCollection == null || errorCollection.getErrors() == null || errorCollection.getErrors().size() <= 0) {
            return null;
        }
        return errorCollection.getErrors().get(0);
    }
}
