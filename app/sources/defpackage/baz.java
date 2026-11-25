package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class baz implements eaz {
    public final int b = ((AtomicInteger) daz.b.c).incrementAndGet();
    public final Set c;

    public baz(Set set) {
        this.c = set;
    }

    @Override // defpackage.eaz
    /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
    public final wu9 mo13getExpectedDurationFghU774() {
        return null;
    }

    @Override // defpackage.eaz
    public final String getId() {
        return "NavigatorActivity";
    }

    @Override // defpackage.eaz
    public final int getInstance() {
        return this.b;
    }

    @Override // defpackage.eaz
    public final Set getTargets() {
        return this.c;
    }
}
