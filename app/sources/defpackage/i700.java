package defpackage;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i700 extends lwx implements Function1 {
    public uov h;
    public List i;
    public String j;
    public byte k;
    public final /* synthetic */ m700 l;
    public final /* synthetic */ List m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i700(m700 m700Var, List list, int i, Continuation continuation) {
        super(1, continuation);
        this.l = m700Var;
        this.m = list;
        this.n = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new i700(this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((i700) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        uov uovVar;
        String str;
        List<Long> list;
        String str2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.k;
        if (b == 0) {
            hzg.W(obj);
            m700 m700Var = this.l;
            uovVar = m700Var.b;
            List<Long> list2 = (List) this.m.get(this.n);
            int i = g700.a[m700Var.c.k().ordinal()];
            if (i == 1) {
                str = IntegerTokenConverter.CONVERTER_KEY;
            } else {
                if (i != 2) {
                    k530.a();
                    return null;
                }
                str = "m";
            }
            qf4 qf4Var = m700Var.i;
            this.h = uovVar;
            this.i = list2;
            this.j = str;
            this.k = (byte) 1;
            obj = qf4Var.a(this);
            if (obj != vo6Var) {
                list = list2;
                str2 = str;
            }
        }
        if (b != 1) {
            if (b == 2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str2 = this.j;
        list = this.i;
        uovVar = this.h;
        hzg.W(obj);
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = (byte) 2;
        Object objB = uovVar.b(list, str2, zBooleanValue, this);
        return objB == vo6Var ? vo6Var : objB;
    }
}
