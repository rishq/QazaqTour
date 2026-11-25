package com.qazaqtour.qazaqtour.apiclient;

import defpackage.kbt;
import defpackage.m6t;
import defpackage.mvg;
import defpackage.nvg;
import defpackage.w1s;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f¨\u0006\r"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/RequestHeaderInterceptor;", "Lnvg;", "", "name", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lmvg;", "chain", "Lkbt;", "intercept", "(Lmvg;)Lkbt;", "Ljava/lang/String;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RequestHeaderInterceptor implements nvg {
    public static final int $stable = 0;
    private final String name;
    private final String value;

    public RequestHeaderInterceptor(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.name = str;
        this.value = str2;
    }

    @Override // defpackage.nvg
    public kbt intercept(mvg chain) {
        chain.getClass();
        w1s w1sVar = (w1s) chain;
        m6t m6tVarB = w1sVar.e.b();
        m6tVarB.e(this.name, this.value);
        return w1sVar.b(m6tVarB.b());
    }
}
