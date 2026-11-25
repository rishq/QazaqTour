package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xwk extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xwk(els elsVar, byte[] bArr, int i, Continuation continuation) {
        super(2, continuation);
        this.j = elsVar;
        this.k = bArr;
        this.i = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        int i = this.i;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                return new xwk((r1w) obj3, i, (uhl) obj2, continuation);
            default:
                return new xwk((els) obj3, (byte[]) obj2, i, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((xwk) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        tfg tfgVarC0;
        byte b = this.h;
        int i = this.i;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                r1w r1wVar = (r1w) obj3;
                uhl uhlVar = (uhl) obj2;
                if (((gb4) r1wVar.a.b.get(i)) instanceof za4) {
                    tfg tfgVar = r1wVar.c;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : tfgVar) {
                        if (!zwk.a.contains((vyv) obj4)) {
                            arrayList.add(obj4);
                        }
                    }
                    tfgVarC0 = isg.c0(arrayList);
                } else {
                    tfgVarC0 = r1wVar.c;
                }
                Set set = zwk.a;
                uhlVar.setValue(tfgVarC0);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Integer(((InputStream) ((els) obj3).b).read((byte[]) obj2, 0, i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xwk(r1w r1wVar, int i, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.j = r1wVar;
        this.i = i;
        this.k = uhlVar;
    }
}
