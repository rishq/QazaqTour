package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xdf implements a4e {
    public final /* synthetic */ c4e b;
    public final /* synthetic */ int c;

    public xdf(c4e c4eVar, int i) {
        this.b = c4eVar;
        this.c = i;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        u9f u9fVar = (u9f) obj;
        long j = u9fVar.a;
        String str = (String) obj2;
        hff hffVar = (hff) obj3;
        str.getClass();
        hffVar.getClass();
        Integer numValueOf = Integer.valueOf(this.c);
        this.b.invoke(u9fVar, str, hffVar, (Integer) obj4, numValueOf);
        return Unit.a;
    }
}
