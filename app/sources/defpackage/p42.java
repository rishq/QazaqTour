package defpackage;

import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p42 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p42(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((lb1) obj3).n((iwg) obj, obj2);
                break;
            default:
                m1v m1vVar = (m1v) obj3;
                iwg iwgVar = (iwg) obj;
                qb2 qb2VarE = m1vVar.h;
                if (qb2VarE == null) {
                    qb2VarE = qb2.e(m1vVar.e.a);
                    m1vVar.h = qb2VarE;
                }
                qb2VarE.put(iwgVar, obj2);
                break;
        }
    }
}
