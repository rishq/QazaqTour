package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bin extends AtomicReference implements oe5, cj9, hfw {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AtomicInteger c;

    public /* synthetic */ bin(AtomicInteger atomicInteger, byte b) {
        this.b = b;
        this.c = atomicInteger;
    }

    @Override // defpackage.oe5, defpackage.hnk
    public void a() {
        byte b = this.b;
        AtomicInteger atomicInteger = this.c;
        switch (b) {
            case 0:
                cin cinVar = (cin) atomicInteger;
                cinVar.e.c(this);
                cinVar.a();
                break;
            default:
                ein einVar = (ein) atomicInteger;
                einVar.e.c(this);
                einVar.a();
                break;
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        switch (this.b) {
            case 0:
                jj9.setOnce(this, cj9Var);
                break;
            case 1:
                jj9.setOnce(this, cj9Var);
                break;
            default:
                jj9.setOnce(this, cj9Var);
                break;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        switch (this.b) {
            case 0:
                jj9.dispose(this);
                break;
            case 1:
                jj9.dispose(this);
                break;
            default:
                jj9.dispose(this);
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return jj9.isDisposed((cj9) get());
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        byte b = this.b;
        AtomicInteger atomicInteger = this.c;
        switch (b) {
            case 0:
                cin cinVar = (cin) atomicInteger;
                cinVar.e.c(this);
                cinVar.onError(th);
                break;
            case 1:
                ein einVar = (ein) atomicInteger;
                einVar.e.c(this);
                einVar.onError(th);
                break;
            default:
                gin ginVar = (gin) atomicInteger;
                al5 al5Var = ginVar.c;
                al5Var.c(this);
                if (!jza.a(ginVar.e, th)) {
                    eo1.E(th);
                } else {
                    ginVar.h.dispose();
                    al5Var.dispose();
                    ginVar.d.decrementAndGet();
                    if (ginVar.getAndIncrement() == 0) {
                        ginVar.b();
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x007b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x005a A[EDGE_INSN: B:47:0x005a->B:26:0x005a BREAK  A[LOOP:0: B:24:0x0052->B:49:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x005a A[EDGE_INSN: B:48:0x005a->B:26:0x005a BREAK  A[LOOP:0: B:24:0x0052->B:49:?, LOOP_LABEL: LOOP:0: B:24:0x0052->B:49:?], SYNTHETIC] */
    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        AtomicReference atomicReference;
        tzw tzwVar;
        tzw tzwVar2;
        gin ginVar = (gin) this.c;
        ginVar.c.c(this);
        if (ginVar.get() == 0) {
            if (ginVar.compareAndSet(0, 1)) {
                ginVar.b.g(obj);
                boolean z = ginVar.d.decrementAndGet() == 0;
                tzw tzwVar3 = (tzw) ginVar.g.get();
                if (z && (tzwVar3 == null || tzwVar3.isEmpty())) {
                    Throwable thB = jza.b(ginVar.e);
                    mzn mznVar = ginVar.b;
                    if (thB != null) {
                        mznVar.onError(thB);
                        return;
                    } else {
                        mznVar.a();
                        return;
                    }
                }
                if (ginVar.decrementAndGet() == 0) {
                    return;
                }
            } else {
                atomicReference = ginVar.g;
                loop0: while (true) {
                    tzwVar = (tzw) atomicReference.get();
                    if (tzwVar != null) {
                        break;
                    }
                    tzwVar = new tzw(egd.b);
                    do {
                        if (atomicReference.compareAndSet(null, tzwVar)) {
                            break loop0;
                        }
                    } while (atomicReference.get() == null);
                }
                tzwVar2 = tzwVar;
                synchronized (tzwVar2) {
                    tzwVar2.offer(obj);
                }
                ginVar.d.decrementAndGet();
                if (ginVar.getAndIncrement() != 0) {
                    return;
                }
            }
        } else {
            atomicReference = ginVar.g;
            loop0: while (true) {
                tzwVar = (tzw) atomicReference.get();
                if (tzwVar != null) {
                    break;
                    break;
                }
                tzwVar = new tzw(egd.b);
                do {
                    if (atomicReference.compareAndSet(null, tzwVar)) {
                        break loop0;
                        break loop0;
                    }
                } while (atomicReference.get() == null);
            }
            tzwVar2 = tzwVar;
            synchronized (tzwVar2) {
                tzwVar2.offer(obj);
                ginVar.d.decrementAndGet();
                if (ginVar.getAndIncrement() != 0) {
                    return;
                }
            }
        }
        ginVar.b();
    }
}
