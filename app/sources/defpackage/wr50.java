package defpackage;

import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wr50 {
    public static final f660 d = f660.c;
    public final pp40 a;
    public final ScheduledExecutorService b;
    public final vr50 c;

    public wr50(pp40 pp40Var, ScheduledExecutorService scheduledExecutorService, vr50 vr50Var) {
        this.a = pp40Var;
        this.b = scheduledExecutorService;
        this.c = vr50Var;
    }

    public final sb60 a(lpi lpiVar, Object obj) {
        return new sb60(this, obj, (String) null, lpiVar, Collections.singletonList(lpiVar), lpiVar);
    }
}
