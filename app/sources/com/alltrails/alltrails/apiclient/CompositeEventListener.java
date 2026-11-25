package com.alltrails.alltrails.apiclient;

import defpackage.kbt;
import defpackage.n6t;
import defpackage.pxa;
import defpackage.xv3;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/alltrails/alltrails/apiclient/CompositeEventListener;", "Lpxa;", "", "delegates", "<init>", "(Ljava/util/List;)V", "Lxv3;", "call", "Ln6t;", "request", "", "requestHeadersEnd", "(Lxv3;Ln6t;)V", "", "byteCount", "requestBodyEnd", "(Lxv3;J)V", "Lkbt;", "response", "responseHeadersEnd", "(Lxv3;Lkbt;)V", "responseBodyStart", "(Lxv3;)V", "responseBodyEnd", "callEnd", "Ljava/io/IOException;", "ioe", "callFailed", "(Lxv3;Ljava/io/IOException;)V", "Ljava/util/List;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CompositeEventListener extends pxa {
    public static final int $stable = 8;
    private final List<pxa> delegates;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeEventListener(List<? extends pxa> list) {
        list.getClass();
        this.delegates = list;
    }

    @Override // defpackage.pxa
    public void callEnd(xv3 call) {
        call.getClass();
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((pxa) it.next()).callEnd(call);
        }
    }

    @Override // defpackage.pxa
    public void callFailed(xv3 call, IOException ioe) {
        call.getClass();
        ioe.getClass();
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((pxa) it.next()).callFailed(call, ioe);
        }
    }

    @Override // defpackage.pxa
    public void requestBodyEnd(xv3 call, long byteCount) {
        call.getClass();
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((pxa) it.next()).requestBodyEnd(call, byteCount);
        }
    }

    @Override // defpackage.pxa
    public void requestHeadersEnd(xv3 call, n6t request) {
        call.getClass();
        request.getClass();
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((pxa) it.next()).requestHeadersEnd(call, request);
        }
    }

    @Override // defpackage.pxa
    public void responseBodyEnd(xv3 call, long byteCount) {
        call.getClass();
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((pxa) it.next()).responseBodyEnd(call, byteCount);
        }
    }

    @Override // defpackage.pxa
    public void responseBodyStart(xv3 call) {
        call.getClass();
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((pxa) it.next()).responseBodyStart(call);
        }
    }

    @Override // defpackage.pxa
    public void responseHeadersEnd(xv3 call, kbt response) {
        call.getClass();
        response.getClass();
        Iterator<T> it = this.delegates.iterator();
        while (it.hasNext()) {
            ((pxa) it.next()).responseHeadersEnd(call, response);
        }
    }
}
