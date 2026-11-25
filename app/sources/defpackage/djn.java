package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class djn implements njn {
    public final AtomicReference b;
    public final yin c;

    public djn(AtomicReference atomicReference, yin yinVar) {
        this.b = atomicReference;
        this.c = yinVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.njn
    public final void b(mzn mznVar) {
        cjn cjnVar;
        loop0: while (true) {
            cjnVar = (cjn) this.b.get();
            if (cjnVar != null) {
                break;
            }
            cjn cjnVar2 = new cjn(this.c.call());
            AtomicReference atomicReference = this.b;
            do {
                if (atomicReference.compareAndSet(null, cjnVar2)) {
                    cjnVar = cjnVar2;
                    break loop0;
                }
            } while (atomicReference.get() == null);
        }
        zin zinVar = new zin(cjnVar, mznVar);
        mznVar.c(zinVar);
        AtomicReference atomicReference2 = cjnVar.d;
        loop2: while (true) {
            zin[] zinVarArr = (zin[]) atomicReference2.get();
            if (zinVarArr == cjn.g) {
                break;
            }
            int length = zinVarArr.length;
            zin[] zinVarArr2 = new zin[length + 1];
            System.arraycopy(zinVarArr, 0, zinVarArr2, 0, length);
            zinVarArr2[length] = zinVar;
            do {
                if (atomicReference2.compareAndSet(zinVarArr, zinVarArr2)) {
                    break loop2;
                }
            } while (atomicReference2.get() == zinVarArr);
        }
        if (zinVar.e) {
            cjnVar.b(zinVar);
        } else {
            cjnVar.b.d(zinVar);
        }
    }
}
