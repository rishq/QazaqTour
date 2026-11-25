package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ejn extends AtomicReference implements bjn {
    public ajn b;
    public int c;
    public final boolean d;

    public ejn() {
        ajn ajnVar = new ajn(null);
        this.b = ajnVar;
        set(ajnVar);
        this.d = true;
    }

    @Override // defpackage.bjn
    public final void d(zin zinVar) {
        if (zinVar.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        do {
            ajn ajnVar = (ajn) zinVar.d;
            if (ajnVar == null) {
                ajnVar = (ajn) get();
                zinVar.d = ajnVar;
            }
            while (true) {
                if (zinVar.e) {
                    zinVar.d = null;
                    return;
                }
                ajn ajnVar2 = (ajn) ajnVar.get();
                if (ajnVar2 != null) {
                    if (o9n.accept(ajnVar2.b, zinVar.c)) {
                        zinVar.d = null;
                        return;
                    }
                    ajnVar = ajnVar2;
                }
            }
            zinVar.d = ajnVar;
            iAddAndGet = zinVar.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // defpackage.bjn
    public final void error(Throwable th) {
        ajn ajnVar = new ajn(o9n.error(th));
        this.b.set(ajnVar);
        this.b = ajnVar;
        this.c++;
        ajn ajnVar2 = (ajn) get();
        if (ajnVar2.b != null) {
            ajn ajnVar3 = new ajn(null);
            ajnVar3.lazySet(ajnVar2.get());
            set(ajnVar3);
        }
    }

    @Override // defpackage.bjn
    public final void f() {
        ajn ajnVar = new ajn(o9n.complete());
        this.b.set(ajnVar);
        this.b = ajnVar;
        this.c++;
        ajn ajnVar2 = (ajn) get();
        if (ajnVar2.b != null) {
            ajn ajnVar3 = new ajn(null);
            ajnVar3.lazySet(ajnVar2.get());
            set(ajnVar3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    @Override // defpackage.bjn
    public final void k(Object obj) {
        ajn ajnVar = new ajn(o9n.next(obj));
        this.b.set(ajnVar);
        this.b = ajnVar;
        int i = this.c + 1;
        this.c = i;
        if (i > this.d) {
            ajn ajnVar2 = (ajn) ((ajn) get()).get();
            this.c--;
            set(ajnVar2);
        }
    }
}
