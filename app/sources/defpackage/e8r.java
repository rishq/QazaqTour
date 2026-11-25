package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e8r extends lwx implements Function2 {
    public final /* synthetic */ boolean h;
    public final /* synthetic */ k8r i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8r(boolean z, k8r k8rVar, long j, Continuation continuation) {
        super(2, continuation);
        this.h = z;
        this.i = k8rVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new e8r(this.h, this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e8r) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        StringBuilder sb = new StringBuilder("getMapOrRecordingLevelFromType: isRecording (");
        boolean z = this.h;
        sb.append(z);
        sb.append(")");
        y.e("PrivacyPreferenceWorker", sb.toString());
        k8r k8rVar = this.i;
        sfk sfkVar = k8rVar.c;
        sfkVar.getClass();
        long j = this.j;
        byte b = 1;
        byte b2 = 2;
        ank ankVar = new ank(new vmk(new bnk(new yek(sfkVar, j, b)), new zek(sfkVar, j, b2), b2), new api(new bfk(sfkVar, b), (byte) 24), (byte) 1);
        a.d dVar = a.d.INSTANCE;
        cn1.d0(dVar, "defaultValue is null");
        return new bfw(new zmk(ankVar, dVar, b).l(tvu.a), new wco(new le2(z, (Object) k8rVar, (byte) 8), (byte) 9), (byte) 0).d();
    }
}
