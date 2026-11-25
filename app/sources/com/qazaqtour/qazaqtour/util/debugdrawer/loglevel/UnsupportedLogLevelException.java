package com.qazaqtour.qazaqtour.util.debugdrawer.loglevel;

import defpackage.r4g;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/qazaqtour/qazaqtour/util/debugdrawer/loglevel/UnsupportedLogLevelException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class UnsupportedLogLevelException extends Exception {
    public final r4g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnsupportedLogLevelException(r4g r4gVar) {
        super("Log level " + r4gVar + " is not supported.");
        r4gVar.getClass();
        this.b = r4gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UnsupportedLogLevelException) && this.b == ((UnsupportedLogLevelException) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "UnsupportedLogLevelException(logLevel=" + this.b + ")";
    }
}
