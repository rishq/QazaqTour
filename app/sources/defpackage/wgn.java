package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wgn extends z4 implements mzn {
    public static final vgn[] k = new vgn[0];
    public static final vgn[] l = new vgn[0];
    public final AtomicBoolean c;
    public final AtomicReference d;
    public volatile long e;
    public final yna f;
    public yna g;
    public int h;
    public Throwable i;
    public volatile boolean j;

    public wgn(vf3 vf3Var) {
        super(vf3Var);
        this.c = new AtomicBoolean();
        yna ynaVar = new yna(16);
        this.f = ynaVar;
        this.g = ynaVar;
        this.d = new AtomicReference(k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        vgn vgnVar = new vgn(mznVar, this);
        mznVar.c(vgnVar);
        loop0: while (true) {
            AtomicReference atomicReference = this.d;
            vgn[] vgnVarArr = (vgn[]) atomicReference.get();
            if (vgnVarArr == l) {
                break;
            }
            int length = vgnVarArr.length;
            vgn[] vgnVarArr2 = new vgn[length + 1];
            System.arraycopy(vgnVarArr, 0, vgnVarArr2, 0, length);
            vgnVarArr2[length] = vgnVar;
            do {
                if (atomicReference.compareAndSet(vgnVarArr, vgnVarArr2)) {
                    break loop0;
                }
            } while (atomicReference.get() == vgnVarArr);
        }
        AtomicBoolean atomicBoolean = this.c;
        if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
            J(vgnVar);
        } else {
            this.b.b(this);
        }
    }

    public final void J(vgn vgnVar) {
        if (vgnVar.getAndIncrement() != 0) {
            return;
        }
        long j = vgnVar.f;
        int i = vgnVar.e;
        yna ynaVar = vgnVar.d;
        mzn mznVar = vgnVar.b;
        int iAddAndGet = 1;
        while (!vgnVar.g) {
            boolean z = this.j;
            boolean z2 = this.e == j;
            if (z && z2) {
                vgnVar.d = null;
                Throwable th = this.i;
                if (th != null) {
                    mznVar.onError(th);
                    return;
                } else {
                    mznVar.a();
                    return;
                }
            }
            if (z2) {
                vgnVar.f = j;
                vgnVar.e = i;
                vgnVar.d = ynaVar;
                iAddAndGet = vgnVar.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                if (i == 16) {
                    ynaVar = (yna) ynaVar.c;
                    i = 0;
                }
                mznVar.g(((Object[]) ynaVar.d)[i]);
                i++;
                j++;
            }
        }
        vgnVar.d = null;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        this.j = true;
        for (vgn vgnVar : (vgn[]) this.d.getAndSet(l)) {
            J(vgnVar);
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        int i = this.h;
        if (i == 16) {
            yna ynaVar = new yna(i);
            ((Object[]) ynaVar.d)[0] = obj;
            this.h = 1;
            this.g.c = ynaVar;
            this.g = ynaVar;
        } else {
            ((Object[]) this.g.d)[i] = obj;
            this.h = i + 1;
        }
        this.e++;
        for (vgn vgnVar : (vgn[]) this.d.get()) {
            J(vgnVar);
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.i = th;
        this.j = true;
        for (vgn vgnVar : (vgn[]) this.d.getAndSet(l)) {
            J(vgnVar);
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
    }
}
