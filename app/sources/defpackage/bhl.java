package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bhl extends act implements Function2 {
    public chl h;
    public dhl i;
    public long[] j;
    public int k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ dhl n;
    public final /* synthetic */ chl o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhl(dhl dhlVar, chl chlVar, Continuation continuation) {
        super(2, continuation);
        this.n = dhlVar;
        this.o = chlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        bhl bhlVar = new bhl(this.n, this.o, continuation);
        bhlVar.m = obj;
        return bhlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((bhl) create((plv) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        dhl dhlVar;
        long[] jArr;
        int i;
        chl chlVar;
        plv plvVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.l;
        if (!z) {
            hzg.W(obj);
            plv plvVar2 = (plv) this.m;
            dhlVar = this.n;
            ahl ahlVar = dhlVar.c;
            jArr = ahlVar.c;
            i = ahlVar.e;
            chlVar = this.o;
            plvVar = plvVar2;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i2 = this.k;
            long[] jArr2 = this.j;
            dhl dhlVar2 = this.i;
            chlVar = this.h;
            plvVar = (plv) this.m;
            hzg.W(obj);
            i = i2;
            dhlVar = dhlVar2;
            jArr = jArr2;
        }
        while (i != Integer.MAX_VALUE) {
            int i3 = (int) ((jArr[i] >> 31) & 2147483647L);
            chlVar.c = i;
            Object obj2 = dhlVar.c.b[i];
            this.m = plvVar;
            this.h = chlVar;
            this.i = dhlVar;
            this.j = jArr;
            this.k = i3;
            this.l = true;
            if (plvVar.a(obj2, this) == vo6Var) {
                return vo6Var;
            }
            i = i3;
        }
        return Unit.a;
    }
}
