package defpackage;

import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mk30 extends lwx implements Function2 {
    public final /* synthetic */ File h;
    public final /* synthetic */ qk30 i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk30(File file, qk30 qk30Var, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.h = file;
        this.i = qk30Var;
        this.j = i;
        this.k = i2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new mk30(this.h, this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((mk30) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        File file = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        try {
            return this.i.u(new JSONObject(zxc.c(file)), this.j, this.k);
        } catch (Exception e) {
            si30 si30Var = si30.a;
            si30.c(u.j("[WireframeRenderer] Failed to parse JSON file ", file.getName(), ": ", e.getMessage()), ezw.ERROR, 0, 4);
            return null;
        }
    }
}
