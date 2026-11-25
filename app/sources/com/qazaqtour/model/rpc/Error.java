package com.qazaqtour.model.rpc;

import defpackage.u;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class Error {
    private final String code;
    private final String message;
    private final String target;

    public Error(String str, String str2, String str3) {
        this.code = str;
        this.message = str2;
        this.target = str3;
    }

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTarget() {
        return this.target;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Errors [code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", target=");
        return u.p(sb, this.target, "]");
    }
}
