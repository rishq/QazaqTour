package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yye extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ long j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yye(File file, jnn jnnVar, long j, Continuation continuation) {
        super(1, continuation);
        this.h = (byte) 5;
        this.k = file;
        this.l = jnnVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.l;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new yye((zye) obj2, this.j, (mb20) obj, continuation, (byte) 0);
            case 1:
                return new yye((gvi) obj2, this.j, (jri) obj, continuation, (byte) 1);
            case 2:
                return new yye((gvi) obj2, this.j, (lvi) obj, continuation, (byte) 2);
            case 3:
                return new yye((jkk) obj2, this.j, (List) obj, continuation, (byte) 3);
            case 4:
                return new yye((phm) obj2, this.j, (w9n) obj, continuation, (byte) 4);
            case 5:
                return new yye((File) obj2, (jnn) obj, this.j, continuation);
            case 6:
                return new yye((iop) obj2, this.j, (tmp) obj, continuation, (byte) 6);
            case 7:
                return new yye((ze00) obj2, this.j, (Integer) obj, continuation, (byte) 7);
            default:
                return new yye((ov9) obj2, this.j, (mb20) obj, continuation, (byte) 8);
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
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
        }
        return ((yye) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objN;
        byte b = this.h;
        Object obj2 = this.l;
        long j = this.j;
        Object obj3 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    objN = ((zye) obj3).d.N(j, (mb20) obj2, this);
                    if (objN == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objN = ((gct) obj).b;
                }
                Throwable thB = gct.b(objN);
                return thB == null ? new oyi((List) objN) : new lyi(thB);
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                jti jtiVar = ((gvi) obj3).a;
                jri jriVar = (jri) obj2;
                jriVar.getClass();
                dxi dxiVar = new dxi(jriVar.f(), jriVar.i(), jriVar.d(), jriVar.b());
                this.i = true;
                Object objD = jtiVar.d(j, dxiVar, this);
                return objD == vo6Var2 ? vo6Var2 : objD;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    Object objF = ((gvi) obj3).a.f(j, (lvi) obj2, this);
                    return objF == vo6Var3 ? vo6Var3 : objF;
                }
                if (z3) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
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
                ydn ydnVar = ((jkk) obj3).a;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((uzs) it.next()).a);
                }
                fan fanVar = new fan(arrayList);
                this.i = true;
                Object objB = ydnVar.b(j, fanVar, this);
                return objB == vo6Var4 ? vo6Var4 : objB;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (z5) {
                    if (z5) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ean eanVar = (ean) ((phm) obj3).c;
                w9n w9nVar = (w9n) obj2;
                w9nVar.getClass();
                List list2 = w9nVar.a;
                tb20.O(list2);
                List list3 = w9nVar.b;
                tb20.O(list3);
                List list4 = list2;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(uf30.z((mcn) it2.next()));
                }
                List list5 = list3;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list5));
                Iterator it3 = list5.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(uf30.z((mcn) it3.next()));
                }
                xi1 xi1Var = new xi1(arrayList2, arrayList3);
                this.i = true;
                Object objA = eanVar.a(j, xi1Var, this);
                return objA == vo6Var5 ? vo6Var5 : objA;
            case 5:
                File file = (File) obj3;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (z6) {
                    if (z6) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                String name = file.getName();
                s6t s6tVar = t6t.Companion;
                Pattern pattern = usk.e;
                usk uskVarS = eo1.s("image/jpeg");
                s6tVar.getClass();
                yfl yflVarZ = x9j.z(a8k.MAP_MARKER_TYPE, name, new p6t(uskVarS, file));
                kha khaVar = ((jnn) obj2).a;
                this.i = true;
                Object objB2 = khaVar.b(j, yflVarZ, this);
                return objB2 == vo6Var6 ? vo6Var6 : objB2;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    this.i = true;
                    Object objB3 = ((iop) obj3).e.b(j, (tmp) obj2, this);
                    return objB3 == vo6Var7 ? vo6Var7 : objB3;
                }
                if (z7) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    this.i = true;
                    Object objC = ((ze00) obj3).a.c(j, (Integer) obj2, this);
                    return objC == vo6Var8 ? vo6Var8 : objC;
                }
                if (z8) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    this.i = true;
                    Object objW = ((ov9) obj3).W(j, (mb20) obj2, this);
                    return objW == vo6Var9 ? vo6Var9 : objW;
                }
                if (z9) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yye(Object obj, long j, Object obj2, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.k = obj;
        this.j = j;
        this.l = obj2;
    }
}
