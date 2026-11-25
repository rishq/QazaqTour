package defpackage;

import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j2b implements IntConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j2b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m2b m2bVar = ((l2b) obj).c;
                if (!m2bVar.h0) {
                    m2bVar.I(1, 19, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                ((StringBuilder) obj).appendCodePoint(i);
                break;
        }
    }
}
