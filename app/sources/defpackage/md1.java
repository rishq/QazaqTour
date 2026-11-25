package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class md1 extends unh implements y3e {
    public final /* synthetic */ Function1 h;
    public final /* synthetic */ pp00 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md1(Function1 function1, pp00 pp00Var) {
        super(3);
        this.h = function1;
        this.i = pp00Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0034  */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j;
        ook ookVar = (ook) obj;
        jdq jdqVarS = ((znk) obj2).S(((b96) obj3).a);
        if (ookVar.H()) {
            if (((Boolean) this.h.invoke(((nqw) this.i.d).getValue())).booleanValue()) {
                j = (((long) jdqVarS.b) << 32) | (((long) jdqVarS.c) & 4294967295L);
            } else {
                j = 0;
            }
        } else {
            j = (((long) jdqVarS.b) << 32) | (((long) jdqVarS.c) & 4294967295L);
        }
        return ook.w0(ookVar, (int) (j >> 32), (int) (4294967295L & j), new ld1(jdqVarS, (byte) 0));
    }
}
