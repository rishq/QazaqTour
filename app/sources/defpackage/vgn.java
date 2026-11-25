package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vgn extends AtomicInteger implements cj9 {
    public final mzn b;
    public final wgn c;
    public yna d;
    public int e;
    public long f;
    public volatile boolean g;

    public vgn(mzn mznVar, wgn wgnVar) {
        this.b = mznVar;
        this.c = wgnVar;
        this.d = wgnVar.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cj9
    public final void dispose() {
        vgn[] vgnVarArr;
        if (this.g) {
            return;
        }
        this.g = true;
        AtomicReference atomicReference = this.c.d;
        while (true) {
            vgn[] vgnVarArr2 = (vgn[]) atomicReference.get();
            int length = vgnVarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (vgnVarArr2[i] == this) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                vgnVarArr = wgn.k;
            } else {
                vgn[] vgnVarArr3 = new vgn[length - 1];
                System.arraycopy(vgnVarArr2, 0, vgnVarArr3, 0, i);
                System.arraycopy(vgnVarArr2, i + 1, vgnVarArr3, i, (length - i) - 1);
                vgnVarArr = vgnVarArr3;
            }
            while (!atomicReference.compareAndSet(vgnVarArr2, vgnVarArr)) {
                if (atomicReference.get() != vgnVarArr2) {
                }
            }
            return;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.g;
    }
}
