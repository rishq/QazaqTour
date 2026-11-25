package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class caz implements eaz {
    public final String c;
    public final Set e;
    public final /* synthetic */ byte b = 1;
    public final int d = ((AtomicInteger) daz.b.c).incrementAndGet();

    public caz(String str, Set set) {
        this.c = str;
        this.e = CollectionsKt.Q0(set);
    }

    @Override // defpackage.eaz
    /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
    public final wu9 mo13getExpectedDurationFghU774() {
        switch (this.b) {
        }
        return null;
    }

    @Override // defpackage.eaz
    public final String getId() {
        byte b = this.b;
        return this.c;
    }

    @Override // defpackage.eaz
    public final int getInstance() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.d;
    }

    @Override // defpackage.eaz
    public final Set getTargets() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.e;
    }

    public caz(String str, nfy[] nfyVarArr) {
        this.c = str;
        this.e = w52.a0(nfyVarArr);
    }
}
