package io.ktor.util;

import com.mapbox.maps.MapboxMap;
import defpackage.jo6;
import defpackage.m7h;
import defpackage.yrx;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lm7h;", "", MapboxMap.QFE_OFFSET, "", "printDebugTree", "(Lm7h;I)V", "parent", "Lkotlin/coroutines/CoroutineContext;", "SilentSupervisor", "(Lm7h;)Lkotlin/coroutines/CoroutineContext;", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CoroutinesUtilsKt {
    public static final CoroutineContext SilentSupervisor(m7h m7hVar) {
        return f.d(new yrx(m7hVar), new CoroutinesUtilsKt$SilentSupervisor$$inlined$CoroutineExceptionHandler$1(jo6.b));
    }

    public static /* synthetic */ CoroutineContext SilentSupervisor$default(m7h m7hVar, int i, Object obj) {
        if ((i & 1) != 0) {
            m7hVar = null;
        }
        return SilentSupervisor(m7hVar);
    }

    public static final void printDebugTree(m7h m7hVar, int i) {
        m7hVar.getClass();
        System.out.println((Object) (c.p(i, ServerSentEventKt.SPACE) + m7hVar));
        Iterator it = m7hVar.c().iterator();
        while (it.hasNext()) {
            printDebugTree((m7h) it.next(), i + 2);
        }
        if (i == 0) {
            System.out.println();
        }
    }

    public static /* synthetic */ void printDebugTree$default(m7h m7hVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        printDebugTree(m7hVar, i);
    }
}
