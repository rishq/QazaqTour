package defpackage;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class fxr implements Supplier {
    @Override // java.util.function.Supplier
    public final Object get() {
        return ThreadLocalRandom.current();
    }
}
