package io.embrace.android.embracesdk.internal.instrumentation.bytecode;

import defpackage.c3n;
import defpackage.n30;
import defpackage.nvg;
import defpackage.pvg;
import defpackage.t2o;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ'\u0010\u000e\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lio/embrace/android/embracesdk/internal/instrumentation/bytecode/OkHttpBytecodeEntrypoint;", "", "<init>", "()V", "Lt2o;", "thiz", "", "build", "(Lt2o;)V", "addEmbraceInterceptors", "", "Lnvg;", "interceptors", "interceptor", "addInterceptor", "(Ljava/util/List;Lnvg;)V", "embrace-android-instrumentation-okhttp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OkHttpBytecodeEntrypoint {
    public static final OkHttpBytecodeEntrypoint INSTANCE = new OkHttpBytecodeEntrypoint();

    private OkHttpBytecodeEntrypoint() {
    }

    private final void addEmbraceInterceptors(t2o thiz) {
        c3n c3nVar = new c3n((byte) 18);
        try {
            addInterceptor(thiz.c, new n30(pvg.APPLICATION, c3nVar));
            addInterceptor(thiz.d, new n30(pvg.NETWORK, c3nVar));
        } catch (Throwable unused) {
        }
    }

    private final void addInterceptor(List<nvg> interceptors, nvg interceptor) {
        if (interceptors != null) {
            List<nvg> list = interceptors;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (interceptor.getClass().isInstance((nvg) it.next())) {
                        return;
                    }
                }
            }
            interceptors.add(0, interceptor);
        }
    }

    public static final void build(t2o thiz) {
        thiz.getClass();
        INSTANCE.addEmbraceInterceptors(thiz);
    }
}
