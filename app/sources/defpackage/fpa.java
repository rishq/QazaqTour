package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fpa extends unh implements Function1 {
    public final /* synthetic */ hpa h;
    public final /* synthetic */ long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpa(hpa hpaVar, long j) {
        super(1);
        this.h = hpaVar;
        this.i = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        roa roaVar = (roa) obj;
        hpa hpaVar = this.h;
        miw miwVar = hpaVar.u.a.b;
        long j = this.i;
        long j2 = 0;
        long j3 = miwVar != null ? ((mug) miwVar.a.invoke(new uug(j))).a : 0L;
        miw miwVar2 = hpaVar.v.a.b;
        long j4 = miwVar2 != null ? ((mug) miwVar2.a.invoke(new uug(j))).a : 0L;
        int i = cpa.a[roaVar.ordinal()];
        if (i != 1) {
            if (i == 2) {
                j2 = j3;
            } else {
                if (i != 3) {
                    k530.a();
                    return null;
                }
                j2 = j4;
            }
        }
        return new mug(j2);
    }
}
