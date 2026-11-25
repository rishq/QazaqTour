package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fjn extends ArrayList implements bjn {
    public volatile int b;

    @Override // defpackage.bjn
    public final void d(zin zinVar) {
        if (zinVar.getAndIncrement() != 0) {
            return;
        }
        mzn mznVar = zinVar.c;
        int iAddAndGet = 1;
        while (!zinVar.e) {
            int i = this.b;
            Integer num = (Integer) zinVar.d;
            int iIntValue = num != null ? num.intValue() : 0;
            while (iIntValue < i) {
                if (o9n.accept(get(iIntValue), mznVar) || zinVar.e) {
                    return;
                } else {
                    iIntValue++;
                }
            }
            zinVar.d = Integer.valueOf(iIntValue);
            iAddAndGet = zinVar.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // defpackage.bjn
    public final void error(Throwable th) {
        add(o9n.error(th));
        this.b++;
    }

    @Override // defpackage.bjn
    public final void f() {
        add(o9n.complete());
        this.b++;
    }

    @Override // defpackage.bjn
    public final void k(Object obj) {
        add(o9n.next(obj));
        this.b++;
    }
}
