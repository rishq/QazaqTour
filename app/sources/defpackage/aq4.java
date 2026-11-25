package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aq4 {
    public final short a = 300;
    public long b;

    public final void a(Function0 function0) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.b >= this.a) {
            this.b = jCurrentTimeMillis;
            function0.invoke();
        }
    }
}
