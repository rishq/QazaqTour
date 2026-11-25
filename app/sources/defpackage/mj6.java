package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mj6 implements to6 {
    public final CoroutineContext b;

    public mj6(CoroutineContext coroutineContext) {
        this.b = coroutineContext;
    }

    @Override // defpackage.to6
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
