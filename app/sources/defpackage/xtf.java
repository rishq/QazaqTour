package defpackage;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import io.ktor.http.ContentType;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xtf extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ long j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xtf(sb60 sb60Var, long j, Function0 function0, String str, Continuation continuation) {
        super(1, continuation);
        this.h = (byte) 3;
        this.k = sb60Var;
        this.j = j;
        this.m = function0;
        this.l = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.m;
        switch (b) {
            case 0:
                return new xtf((byte) 0, this.j, (auf) this.k, (String) this.l, (Integer) obj, continuation);
            case 1:
                return new xtf((iop) obj, this.j, continuation, (byte) 1);
            case 2:
                return new xtf((iop) obj, this.j, continuation, (byte) 2);
            case 3:
                String str = (String) this.l;
                return new xtf((sb60) this.k, this.j, (Function0) obj, str, continuation);
            default:
                return new xtf((byte) 4, this.j, (euw) this.k, (ZonedDateTime) this.l, (vok) obj, continuation);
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
            case 3:
                break;
        }
        return ((xtf) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        c5p c5pVar;
        fb20 fb20Var;
        Object obj2;
        Object fctVar2;
        pfp pfpVar;
        fb20 fb20Var2;
        Object obj3;
        String str;
        byte b = this.h;
        long j = this.j;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    Object objD = ((auf) this.k).a.d(this.j, (String) this.l, (Integer) obj4, this);
                    return objD == vo6Var ? vo6Var : objD;
                }
                if (z) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        iop iopVar = (iop) obj4;
                        ect ectVar = gct.c;
                        fb20 fb20Var3 = fb20.m;
                        c5pVar = c5p.a;
                        tuc tucVar = iopVar.b;
                        this.k = c5pVar;
                        this.l = fb20Var3;
                        this.i = true;
                        Object objD2 = tucVar.D(j, this);
                        if (objD2 == vo6Var2) {
                            return vo6Var2;
                        }
                        fb20Var = fb20Var3;
                        obj2 = objD2;
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fb20Var = (fb20) this.l;
                        c5pVar = (c5p) this.k;
                        hzg.W(obj);
                        obj2 = ((gct) obj).b;
                    }
                    hzg.W(obj2);
                    c5pVar.getClass();
                    Object objF = c5p.f((a5p) obj2);
                    fb20Var.getClass();
                    Throwable thB = gct.b(objF);
                    if (thB == null) {
                        fctVar = new n5p((i5p) objF);
                    } else {
                        fctVar = thB instanceof NetworkDisconnectedException ? l5p.a : k5p.a;
                    }
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                return new gct(fctVar);
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                try {
                    if (!z3) {
                        hzg.W(obj);
                        iop iopVar2 = (iop) obj4;
                        ect ectVar3 = gct.c;
                        fb20 fb20Var4 = fb20.m;
                        pfpVar = pfp.a;
                        tuc tucVar2 = iopVar2.b;
                        this.k = pfpVar;
                        this.l = fb20Var4;
                        this.i = true;
                        Object objF2 = tucVar2.F(j, this);
                        if (objF2 == vo6Var3) {
                            return vo6Var3;
                        }
                        fb20Var2 = fb20Var4;
                        obj3 = objF2;
                    } else {
                        if (!z3) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fb20Var2 = (fb20) this.l;
                        pfpVar = (pfp) this.k;
                        hzg.W(obj);
                        obj3 = ((gct) obj).b;
                    }
                    hzg.W(obj3);
                    pfpVar.getClass();
                    Object objJ = pfp.j((nfp) obj3);
                    fb20Var2.getClass();
                    fctVar2 = fb20.D(objJ);
                    ect ectVar4 = gct.c;
                    break;
                } catch (Throwable th2) {
                    ect ectVar5 = gct.c;
                    fctVar2 = new fct(th2);
                }
                return new gct(fctVar2);
            case 3:
                sb60 sb60Var = (sb60) this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (z4) {
                    if (z4) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                lna lnaVar = (lna) sb60Var.f;
                String str2 = (String) this.l;
                bqj bqjVar = new bqj();
                s6t s6tVar = t6t.Companion;
                Pattern pattern = usk.e;
                usk uskVarS = eo1.s(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                s6tVar.getClass();
                bqjVar.put("name", s6t.b(str2, uskVarS));
                Unit unit = Unit.a;
                bqj bqjVarB = bqjVar.b();
                Function0 function0 = (Function0) obj4;
                yfl yflVarZ = function0 != null ? x9j.z(ContentType.Image.TYPE, "pet.jpg", new p6t(eo1.s("image/jpeg"), function0)) : null;
                this.i = true;
                Object objA = lnaVar.a(this.j, bqjVarB, yflVarZ, this);
                return objA == vo6Var4 ? vo6Var4 : objA;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    vpv vpvVar = (vpv) ((euw) this.k).c;
                    String str3 = ((ZonedDateTime) this.l).format(DateTimeFormatter.ISO_LOCAL_DATE);
                    str3.getClass();
                    int i = il00.a[((vok) obj4).ordinal()];
                    if (i == 1) {
                        str = IntegerTokenConverter.CONVERTER_KEY;
                    } else if (i == 2) {
                        str = "m";
                    } else {
                        k530.a();
                    }
                    String str4 = str;
                    this.i = true;
                    Object objC = vpvVar.c(this.j, str3, str4, this);
                    return objC == vo6Var5 ? vo6Var5 : objC;
                }
                if (z5) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xtf(iop iopVar, long j, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.m = iopVar;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xtf(byte b, long j, Object obj, Object obj2, Object obj3, Continuation continuation) {
        super(1, continuation);
        this.h = b;
        this.k = obj;
        this.j = j;
        this.l = obj2;
        this.m = obj3;
    }
}
