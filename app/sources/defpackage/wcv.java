package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class wcv {
    public static final obv a = new obv(new byte[0], 0, 0, null);
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final AtomicReferenceArray f;
    public static final AtomicReferenceArray g;

    static {
        int iIntValue;
        int i = 0;
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        int i2 = iHighestOneBit / 2;
        int i3 = i2 >= 1 ? i2 : 1;
        c = i3;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", Intrinsics.f(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304");
        property.getClass();
        Integer intOrNull = StringsKt.toIntOrNull(property);
        if (intOrNull != null && (iIntValue = intOrNull.intValue()) >= 0) {
            i = iIntValue;
        }
        d = i;
        int i4 = i / i3;
        if (i4 < 8192) {
            i4 = 8192;
        }
        e = i4;
        f = new AtomicReferenceArray(iHighestOneBit);
        g = new AtomicReferenceArray(i3);
    }

    public static final void a(obv obvVar) {
        obv obvVar2 = a;
        obvVar.getClass();
        if (obvVar.f != null || obvVar.g != null) {
            k530.l("Failed requirement.");
            return;
        }
        fls flsVar = obvVar.d;
        if (flsVar != null && flsVar.a != 0) {
            int iDecrementAndGet = fls.b.decrementAndGet(flsVar);
            if (iDecrementAndGet >= 0) {
                return;
            }
            if (iDecrementAndGet != -1) {
                qfu.f(iDecrementAndGet + 1, "Shared copies count is negative: ");
                return;
            }
            flsVar.a = 0;
        }
        AtomicReferenceArray atomicReferenceArray = f;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        obvVar.b = 0;
        obvVar.e = true;
        while (true) {
            obv obvVar3 = (obv) atomicReferenceArray.get(id);
            if (obvVar3 != obvVar2) {
                int i = obvVar3 != null ? obvVar3.c : 0;
                if (i < 65536) {
                    obvVar.f = obvVar3;
                    obvVar.c = i + 8192;
                    while (!atomicReferenceArray.compareAndSet(id, obvVar3, obvVar)) {
                        if (atomicReferenceArray.get(id) != obvVar3) {
                        }
                    }
                    return;
                }
                if (d <= 0) {
                    return;
                }
                obvVar.b = 0;
                obvVar.e = true;
                int id2 = (int) ((((long) c) - 1) & Thread.currentThread().getId());
                AtomicReferenceArray atomicReferenceArray2 = g;
                int i2 = 0;
                while (true) {
                    obv obvVar4 = (obv) atomicReferenceArray2.get(id2);
                    if (obvVar4 != obvVar2) {
                        int i3 = (obvVar4 != null ? obvVar4.c : 0) + 8192;
                        if (i3 <= e) {
                            obvVar.f = obvVar4;
                            obvVar.c = i3;
                            while (!atomicReferenceArray2.compareAndSet(id2, obvVar4, obvVar)) {
                                if (atomicReferenceArray2.get(id2) != obvVar4) {
                                }
                            }
                            return;
                        }
                        int i4 = c;
                        if (i2 >= i4) {
                            return;
                        }
                        i2++;
                        id2 = (id2 + 1) & (i4 - 1);
                    }
                }
            }
        }
    }

    public static final obv b() {
        AtomicReferenceArray atomicReferenceArray;
        obv obvVar;
        obv obvVar2;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        do {
            atomicReferenceArray = f;
            obvVar = a;
            obvVar2 = (obv) atomicReferenceArray.getAndSet(id, obvVar);
        } while (Intrinsics.f(obvVar2, obvVar));
        if (obvVar2 != null) {
            atomicReferenceArray.set(id, obvVar2.f);
            obvVar2.f = null;
            obvVar2.c = 0;
            return obvVar2;
        }
        atomicReferenceArray.set(id, null);
        if (d <= 0) {
            return new obv();
        }
        int i = c;
        int id2 = (int) (Thread.currentThread().getId() & (((long) i) - 1));
        int i2 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = g;
            obv obvVar3 = (obv) atomicReferenceArray2.getAndSet(id2, obvVar);
            if (!Intrinsics.f(obvVar3, obvVar)) {
                if (obvVar3 != null) {
                    atomicReferenceArray2.set(id2, obvVar3.f);
                    obvVar3.f = null;
                    obvVar3.c = 0;
                    return obvVar3;
                }
                atomicReferenceArray2.set(id2, null);
                if (i2 >= i) {
                    return new obv();
                }
                id2 = (id2 + 1) & (i - 1);
                i2++;
            }
        }
    }
}
