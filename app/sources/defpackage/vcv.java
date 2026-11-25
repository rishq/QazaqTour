package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vcv {
    public static final pbv a = new pbv(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(pbv pbvVar) {
        pbvVar.getClass();
        if (pbvVar.f != null || pbvVar.g != null) {
            k530.l("Failed requirement.");
            return;
        }
        if (pbvVar.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        pbv pbvVar2 = a;
        pbv pbvVar3 = (pbv) atomicReference.getAndSet(pbvVar2);
        if (pbvVar3 == pbvVar2) {
            return;
        }
        int i = pbvVar3 != null ? pbvVar3.c : 0;
        if (i >= 65536) {
            atomicReference.set(pbvVar3);
            return;
        }
        pbvVar.f = pbvVar3;
        pbvVar.b = 0;
        pbvVar.c = i + 8192;
        atomicReference.set(pbvVar);
    }

    public static final pbv b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        pbv pbvVar = a;
        pbv pbvVar2 = (pbv) atomicReference.getAndSet(pbvVar);
        if (pbvVar2 == pbvVar) {
            return new pbv();
        }
        if (pbvVar2 == null) {
            atomicReference.set(null);
            return new pbv();
        }
        atomicReference.set(pbvVar2.f);
        pbvVar2.f = null;
        pbvVar2.c = 0;
        return pbvVar2;
    }
}
