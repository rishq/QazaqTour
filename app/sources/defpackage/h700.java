package defpackage;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h700 extends lwx implements Function1 {
    public wnv h;
    public String i;
    public String j;
    public long k;
    public byte l;
    public final /* synthetic */ l700 m;
    public final /* synthetic */ long n;
    public final /* synthetic */ String o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h700(l700 l700Var, long j, String str, Continuation continuation) {
        super(1, continuation);
        this.m = l700Var;
        this.n = j;
        this.o = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new h700(this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((h700) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String str;
        wnv wnvVar;
        String str2;
        long j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.l;
        if (b == 0) {
            hzg.W(obj);
            l700 l700Var = this.m;
            wnv wnvVar2 = l700Var.b;
            int i = f700.a[l700Var.c.k().ordinal()];
            if (i == 1) {
                str = IntegerTokenConverter.CONVERTER_KEY;
            } else {
                if (i != 2) {
                    k530.a();
                    return null;
                }
                str = "m";
            }
            qf4 qf4Var = l700Var.h;
            this.h = wnvVar2;
            String str3 = this.o;
            this.i = str3;
            this.j = str;
            long j2 = this.n;
            this.k = j2;
            this.l = (byte) 1;
            obj = qf4Var.a(this);
            if (obj != vo6Var) {
                wnvVar = wnvVar2;
                str2 = str3;
                j = j2;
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
        long j3 = this.k;
        str = this.j;
        String str4 = this.i;
        wnv wnvVar3 = this.h;
        hzg.W(obj);
        str2 = str4;
        j = j3;
        wnvVar = wnvVar3;
        String str5 = str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.h = null;
        this.i = null;
        this.j = null;
        this.l = (byte) 2;
        Object objA = wnvVar.a(j, str2, str5, zBooleanValue, this);
        return objA == vo6Var ? vo6Var : objA;
    }
}
