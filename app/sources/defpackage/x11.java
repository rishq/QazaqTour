package defpackage;

import io.ktor.http.ContentType;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x11 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x11(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.l = obj;
        this.j = obj2;
        this.k = obj3;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.j;
        Object obj2 = this.k;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                return new x11((d21) obj3, this.j, (a4e) obj2, continuation, (byte) 0);
            case 1:
                return new x11((e21) obj3, this.j, (a4e) obj2, continuation, (byte) 1);
            case 2:
                return new x11((i550) obj3, (List) obj, (String) obj2, continuation, (byte) 2);
            case 3:
                return new x11((yq7) obj3, (n5u) obj, (bfl) obj2, continuation, (byte) 3);
            case 4:
                return new x11((cuq) obj3, (pau) obj, (jv7) obj2, continuation, (byte) 4);
            case 5:
                return new x11((q3y) obj3, (rt60) obj, (arb) obj2, continuation, (byte) 5);
            case 6:
                return new x11((anc) obj3, (String) obj, (String) obj2, continuation, (byte) 6);
            case 7:
                return new x11((auf) obj3, (String) obj, (qsf) obj2, continuation, (byte) 7);
            case 8:
                return new x11((m0h) obj3, (String) obj, (String) obj2, continuation, (byte) 8);
            case 9:
                return new x11((File) obj3, (jnn) obj, (nqa) obj2, continuation, (byte) 9);
            case 10:
                return new x11((hqp) obj3, (tn00) obj, (Function2) obj2, continuation, (byte) 10);
            case 11:
                return new x11((sb60) obj3, (Function0) obj, (String) obj2, continuation, (byte) 11);
            case 12:
                return new x11((zxm) obj3, (String) obj, (String) obj2, continuation, (byte) 12);
            default:
                return new x11((r6y) obj3, (String) obj, (String) obj2, continuation, HttpConstants.CR);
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
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
        }
        return ((x11) create(continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        o5u o5uVar;
        Object objA;
        byte b = this.h;
        byte b2 = 2;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.l;
        byte b3 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (b) {
            case 0:
                d21 d21Var = (d21) obj4;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ((nqw) d21Var.k).setValue(obj3);
                    u11 u11Var = new u11(d21Var, b3);
                    p1 p1Var = new p1((a4e) obj2, d21Var, objArr == true ? 1 : 0, (byte) 3);
                    this.i = true;
                    if (p45.Z(this, u11Var, p1Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                e21 e21Var = (e21) obj4;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ((nqw) e21Var.l).setValue(obj3);
                    s11 s11Var = new s11(e21Var, b2);
                    p1 p1Var2 = new p1((a4e) obj2, e21Var, objArr2 == true ? 1 : 0, (byte) 4);
                    this.i = true;
                    if (j62.Q(this, s11Var, p1Var2) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (((Boolean) e21Var.a.invoke(obj3)).booleanValue()) {
                    e21Var.n.a(e21Var.d().e(obj3), e21Var.k.g());
                    ((nqw) e21Var.h).setValue(obj3);
                    ((nqw) e21Var.g).setValue(obj3);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                eha ehaVar = (eha) ((i550) obj4).c;
                List list = (List) obj3;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    phd.g(((b120) it.next()).a, arrayList);
                }
                cdl cdlVar = new cdl((String) obj2, arrayList);
                this.i = true;
                Object objA2 = ehaVar.a(cdlVar, this);
                return objA2 == vo6Var3 ? vo6Var3 : objA2;
            case 3:
                bfl bflVar = (bfl) obj2;
                yq7 yq7Var = (yq7) obj4;
                xe7 xe7Var = yq7Var.d;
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
                n5u n5uVar = (n5u) obj3;
                pau pauVarI = xe7Var.i();
                tfg tfgVar = bflVar.c;
                tfg tfgVar2 = bflVar.a;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj5 : tfgVar2.b) {
                    if (((r0u) obj5).f) {
                        arrayList2.add(obj5);
                    }
                }
                j5u j5uVar = new j5u(tfgVar, arrayList2, bflVar.b, (List) yq7Var.N.j.b.getValue(), yq7Var.Z6(), xe7Var.g().a);
                this.i = true;
                o38 o38Var = yq7Var.n;
                o38Var.o = j5uVar;
                int iD = ixr.d(j5uVar.a.size(), 2, 50);
                e6x e6xVar = (e6x) o38Var.g;
                do {
                    value = e6xVar.getValue();
                    o5uVar = (o5u) value;
                    o5uVar.getClass();
                } while (!e6xVar.k(value, o5u.a(o5uVar, n5uVar, 0, true, "", 6)));
                Object objF = o38Var.f(n5uVar, j5uVar.a, pauVarI, iD, this);
                return objF == vo6Var4 ? vo6Var4 : objF;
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
                h9u h9uVar = new h9u(a.c(new g9u(vzd.m((cuq) obj4))), chj.V((pau) obj3));
                bov bovVar = ((jv7) obj2).b;
                this.i = true;
                Object objB = bovVar.b(h9uVar, this);
                return objB == vo6Var5 ? vo6Var5 : objB;
            case 5:
                q3y q3yVar = (q3y) obj4;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    if (q3yVar != null) {
                        rt60 rt60Var = (rt60) q3yVar.c;
                        ((duy) ((g4y) q3yVar.b)).getClass();
                        rt60Var.c = Long.valueOf(System.currentTimeMillis());
                    }
                    lda ldaVar = (lda) ((rt60) obj3).b;
                    crb crbVarA = nrb.a((arb) obj2);
                    this.i = true;
                    objA = ldaVar.a(crbVarA, this);
                    if (objA == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = obj;
                }
                lbt lbtVar = (lbt) objA;
                if (q3yVar == null) {
                    return lbtVar;
                }
                rt60 rt60Var2 = (rt60) q3yVar.c;
                ((duy) ((g4y) q3yVar.b)).getClass();
                rt60Var2.d = Long.valueOf(System.currentTimeMillis());
                return lbtVar;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (z7) {
                    if (z7) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                zd3 zd3Var = new zd3((String) obj2);
                this.i = true;
                Object objSubmitNewCommentByUrl = ((coc) ((anc) obj4).c).submitNewCommentByUrl((String) obj3, zd3Var, this);
                return objSubmitNewCommentByUrl == vo6Var7 ? vo6Var7 : objSubmitNewCommentByUrl;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (z8) {
                    if (z8) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                khu khuVarG = auf.g((qsf) obj2);
                this.i = true;
                Object objF2 = ((auf) obj4).a.f((String) obj3, khuVarG, this);
                return objF2 == vo6Var8 ? vo6Var8 : objF2;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    this.i = true;
                    Object objB2 = ((m0h) obj4).a.b((String) obj3, (String) obj2, this);
                    return objB2 == vo6Var9 ? vo6Var9 : objB2;
                }
                if (z9) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                File file = (File) obj4;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (z10) {
                    if (z10) {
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
                qcm qcmVar = new qcm((jnn) obj3, (nqa) obj2, x9j.z(a8k.MAP_MARKER_TYPE, name, new p6t(uskVarS, file)), (Continuation) null, HttpConstants.CR);
                this.i = true;
                Object objY = isi.Y(7000L, qcmVar, this);
                return objY == vo6Var10 ? vo6Var10 : objY;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    this.i = true;
                    Object objE = ((hqp) obj4).e((tn00) obj3, (Function2) obj2, this);
                    return objE == vo6Var11 ? vo6Var11 : objE;
                }
                if (z11) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                sb60 sb60Var = (sb60) obj4;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (z12) {
                    if (z12) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                sca scaVar = (sca) sb60Var.d;
                bqj bqjVar = new bqj();
                s6t s6tVar2 = t6t.Companion;
                Pattern pattern2 = usk.e;
                usk uskVarS2 = eo1.s(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                s6tVar2.getClass();
                bqjVar.put("name", s6t.b((String) obj2, uskVarS2));
                bqj bqjVarB = bqjVar.b();
                Function0 function0 = (Function0) obj3;
                yfl yflVarZ = function0 != null ? x9j.z(ContentType.Image.TYPE, "pet.jpg", new p6t(eo1.s("image/jpeg"), function0)) : null;
                this.i = true;
                Object objA3 = scaVar.a(bqjVarB, yflVarZ, this);
                return objA3 == vo6Var12 ? vo6Var12 : objA3;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (z13) {
                    if (z13) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                p5t p5tVar = (p5t) ((zxm) obj4).c;
                vy9 vy9Var = new vy9((String) obj3, (String) obj2);
                this.i = true;
                Object objB3 = p5tVar.b(vy9Var, this);
                return objB3 == vo6Var13 ? vo6Var13 : objB3;
            default:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    this.i = true;
                    Object objA4 = ((r6y) obj4).b.a((String) obj3, (String) obj2, this);
                    return objA4 == vo6Var14 ? vo6Var14 : objA4;
                }
                if (z14) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
