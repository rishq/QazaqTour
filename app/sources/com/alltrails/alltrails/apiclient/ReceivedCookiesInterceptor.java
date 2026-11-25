package com.alltrails.alltrails.apiclient;

import defpackage.d6e;
import defpackage.far;
import defpackage.kbt;
import defpackage.mvg;
import defpackage.nvg;
import defpackage.vkf;
import defpackage.w1s;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/alltrails/alltrails/apiclient/ReceivedCookiesInterceptor;", "Lnvg;", "Lfar;", "proceedHandlingIOException", "<init>", "(Lfar;)V", "Lmvg;", "chain", "Lkbt;", "intercept", "(Lmvg;)Lkbt;", "Lfar;", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ReceivedCookiesInterceptor implements nvg {
    private static final String TAG = "ReceivedCookiesInterceptor";
    private final far proceedHandlingIOException;
    public static final int $stable = 8;

    public ReceivedCookiesInterceptor(far farVar) {
        farVar.getClass();
        this.proceedHandlingIOException = farVar;
    }

    @Override // defpackage.nvg
    public kbt intercept(mvg chain) throws IOException {
        chain.getClass();
        kbt kbtVarA = far.a(this.proceedHandlingIOException, chain, ((w1s) chain).e);
        vkf vkfVar = kbtVarA.g;
        if (!vkfVar.q(HttpHeaders.Names.SET_COOKIE).isEmpty()) {
            Iterator it = vkfVar.q(HttpHeaders.Names.SET_COOKIE).iterator();
            while (it.hasNext()) {
                d6e.C("Received cookie: ", (String) it.next(), TAG);
            }
        }
        return kbtVarA;
    }
}
