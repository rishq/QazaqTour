package defpackage;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wle extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ zt9 i;
    public final /* synthetic */ List j;
    public final /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wle(zt9 zt9Var, List list, boolean z, Continuation continuation) {
        super(1, continuation);
        this.i = zt9Var;
        this.j = list;
        this.k = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new wle(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((wle) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String str;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        zt9 zt9Var = this.i;
        spv spvVar = (spv) zt9Var.d;
        List list = this.j;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            phd.g(((v30) it.next()).a, arrayList);
        }
        Long[] lArr = (Long[]) arrayList.toArray(new Long[0]);
        int i = vle.a[((n030) zt9Var.e).k().ordinal()];
        if (i == 1) {
            str = IntegerTokenConverter.CONVERTER_KEY;
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            str = "m";
        }
        this.h = true;
        Object objC = spvVar.c(lArr, str, this.k, this);
        return objC == vo6Var ? vo6Var : objC;
    }
}
