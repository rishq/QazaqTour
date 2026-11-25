package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mh30 implements f8i {
    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        AtomicBoolean atomicBoolean = qi30.a;
        int i = rh30.a[j7iVar.ordinal()];
        if (i == 1) {
            atomicBoolean.set(true);
        } else {
            if (i != 2) {
                return;
            }
            atomicBoolean.set(false);
        }
    }
}
