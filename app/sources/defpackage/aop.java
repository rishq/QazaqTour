package defpackage;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aop extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public Object i;
    public Object j;
    public Object k;
    public boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ long n;
    public Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aop(Object obj, long j, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = obj;
        this.n = j;
        this.m = obj2;
        this.o = obj3;
        this.j = obj4;
        this.k = obj5;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.m;
        switch (b) {
            case 0:
                return new aop((iop) obj, this.n, continuation, (byte) 0);
            case 1:
                return new aop((iop) obj, this.n, continuation, (byte) 1);
            case 2:
                return new aop((zxm) this.i, this.n, (String) obj, (List) this.o, (String) this.j, (String) this.k, continuation, (byte) 2);
            default:
                return new aop((cc00) this.i, this.n, (ZonedDateTime) obj, (nha) this.o, (vok) this.j, (r78) this.k, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((aop) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        iop iopVar;
        fb20 fb20Var;
        elv elvVar;
        Object obj2;
        fb20 fb20Var2;
        Object fctVar2;
        iop iopVar2;
        fb20 fb20Var3;
        gsv gsvVar;
        Object obj3;
        fb20 fb20Var4;
        String str;
        byte b = this.h;
        long j = this.n;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.l;
                try {
                    if (!z) {
                        hzg.W(obj);
                        iopVar = (iop) obj4;
                        ect ectVar = gct.c;
                        fb20 fb20Var5 = fb20.m;
                        elv elvVar2 = elv.g;
                        tuc tucVar = iopVar.b;
                        this.i = iopVar;
                        this.o = elvVar2;
                        this.j = fb20Var5;
                        this.k = fb20Var5;
                        this.l = true;
                        Object objE = tucVar.E(j, this);
                        if (objE == vo6Var) {
                            return vo6Var;
                        }
                        fb20Var = fb20Var5;
                        elvVar = elvVar2;
                        obj2 = objE;
                        fb20Var2 = fb20Var;
                    } else {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fb20Var = (fb20) this.k;
                        fb20Var2 = (fb20) this.j;
                        elvVar = (elv) this.o;
                        iopVar = (iop) this.i;
                        hzg.W(obj);
                        obj2 = ((gct) obj).b;
                    }
                    hzg.W(obj2);
                    elvVar.getClass();
                    Object objT = elv.T((List) obj2);
                    fb20Var2.getClass();
                    fjp fjpVarE = fb20.E(objT);
                    sr1 sr1Var = iopVar.c;
                    fb20Var.getClass();
                    fctVar = fb20.C(fjpVarE, sr1Var);
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                return new gct(fctVar);
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.l;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        iopVar2 = (iop) obj4;
                        ect ectVar4 = gct.c;
                        fb20 fb20Var6 = fb20.m;
                        gsv gsvVar2 = gsv.i;
                        tuc tucVar2 = iopVar2.b;
                        this.i = iopVar2;
                        this.o = gsvVar2;
                        this.j = fb20Var6;
                        this.k = fb20Var6;
                        this.l = true;
                        Object objG = tucVar2.G(j, this);
                        if (objG == vo6Var2) {
                            return vo6Var2;
                        }
                        fb20Var3 = fb20Var6;
                        gsvVar = gsvVar2;
                        obj3 = objG;
                        fb20Var4 = fb20Var3;
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fb20Var3 = (fb20) this.k;
                        fb20Var4 = (fb20) this.j;
                        gsvVar = (gsv) this.o;
                        iopVar2 = (iop) this.i;
                        hzg.W(obj);
                        obj3 = ((gct) obj).b;
                    }
                    hzg.W(obj3);
                    gsvVar.getClass();
                    Object objC = gsv.C((List) obj3);
                    fb20Var4.getClass();
                    fjp fjpVarE2 = fb20.E(objC);
                    sr1 sr1Var2 = iopVar2.c;
                    fb20Var3.getClass();
                    fctVar2 = fb20.F(fjpVarE2, sr1Var2);
                    ect ectVar5 = gct.c;
                    break;
                } catch (Throwable th2) {
                    ect ectVar6 = gct.c;
                    fctVar2 = new fct(th2);
                }
                return new gct(fctVar2);
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.l;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                p5t p5tVar = (p5t) ((zxm) this.i).c;
                zy9 zy9Var = new zy9(new r15((String) obj4, (List) this.o), (String) this.j, (String) this.k);
                this.l = true;
                Object objA = p5tVar.a(j, zy9Var, this);
                return objA == vo6Var3 ? vo6Var3 : objA;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.l;
                if (z4) {
                    if (z4) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vpv vpvVar = ((cc00) this.i).a;
                String str2 = ((ZonedDateTime) obj4).format(DateTimeFormatter.ISO_LOCAL_DATE);
                str2.getClass();
                ArrayList arrayList = cc00.e;
                String value = ((nha) this.o).getValue();
                int i = bc00.a[((vok) this.j).ordinal()];
                if (i == 1) {
                    str = IntegerTokenConverter.CONVERTER_KEY;
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    str = "m";
                }
                String str3 = str;
                Integer num = new Integer(((r78) this.k).getMinutes());
                this.l = true;
                Object objD = vpvVar.d(this.n, str2, arrayList, true, value, str3, num, this);
                return objD == vo6Var4 ? vo6Var4 : objD;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aop(iop iopVar, long j, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.m = iopVar;
        this.n = j;
    }
}
