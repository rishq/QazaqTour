package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mre extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ jri i;
    public /* synthetic */ eez j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mre(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        jri jriVar = (jri) obj;
        eez eezVar = (eez) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                mre mreVar = new mre(i, continuation, (byte) 0);
                mreVar.i = jriVar;
                mreVar.j = eezVar;
                return mreVar.invokeSuspend(Unit.a);
            default:
                mre mreVar2 = new mre(i, continuation, (byte) 1);
                mreVar2.i = jriVar;
                mreVar2.j = eezVar;
                return mreVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                jri jriVar = this.i;
                eez eezVar = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (jriVar == null || jriVar.j() != null) {
                    sfm sfmVar = new sfm(eezVar.isRecording());
                    return sfmVar;
                }
                if (eezVar.isRecording() && wq60.J(jriVar)) {
                    return tfm.b;
                }
                return (!eezVar.isRecording() || wq60.J(jriVar)) ? ufm.b : rfm.b;
            default:
                jri jriVar2 = this.i;
                eez eezVar2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(jriVar2, eezVar2);
        }
    }
}
