package defpackage;

import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface wej {
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    wej o(iwg iwgVar, Object obj);

    wej h(long j);

    default void i(o42 o42Var) {
        if (o42Var.isEmpty()) {
            return;
        }
        o42Var.forEach(new BiConsumer() { // from class: vej
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.a.o((iwg) obj, obj2);
            }
        });
    }

    wej j(String str);

    void k();

    wej l(String str);

    wej p(long j);

    wej q(wvv wvvVar);
}
