package defpackage;

import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class vsf {
    public static final tsf a = new tsf(y9a.b, null, false);

    public static final Instant a(hrf hrfVar) {
        Instant instant = hrfVar.e.atTime(hrfVar.f).atZone(hrfVar.g).toInstant();
        instant.getClass();
        return instant;
    }
}
