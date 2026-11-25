package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.alltrails.ui.parks.b;
import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;
import io.netty.handler.codec.http.HttpConstants;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qcm extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qcm(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    private final Object b(Object obj) throws Exception {
        Object objB;
        long j;
        long j2;
        long jA;
        long j3;
        long jE;
        boolean z;
        long j4;
        String str;
        long j5;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.i;
        if (!z2) {
            hzg.W(obj);
            g8o g8oVar = (g8o) this.j;
            this.i = true;
            objB = g8oVar.b(this);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = obj;
        }
        dt3 dt3VarB = ((ct3) objB).a();
        j98 j98Var = (j98) this.k;
        j23 j23Var = (j23) this.l;
        tbw tbwVar = dt3VarB.b;
        byte[] bArr = new byte[131072];
        String string = j98Var.h;
        if (string == null) {
            string = j98Var.a.toString();
        }
        String str2 = string;
        long j6 = j98Var.f;
        long j7 = j98Var.f;
        long j8 = j98Var.g;
        synchronized (tbwVar) {
            long j9 = -1;
            long j10 = j8 == -1 ? Long.MAX_VALUE : j8 + j7;
            long j11 = j10 < 0 ? Long.MAX_VALUE : j10;
            long j12 = 0;
            while (j7 < j11) {
                long j13 = j9;
                long j14 = j12;
                long jE2 = tbwVar.e(j7, j11 - j7, str2);
                if (jE2 > 0) {
                    j14 += jE2;
                } else {
                    jE2 = -jE2;
                }
                j7 += jE2;
                j12 = j14;
                j9 = j13;
            }
            j = j9;
            j2 = j12;
        }
        long j15 = j98Var.g;
        if (j15 != j) {
            j3 = j98Var.f + j15;
            jA = j3;
        } else {
            jA = wg6.a(tbwVar.f(str2));
            if (jA == j) {
                jA = j;
            }
            j3 = jA;
        }
        j23Var.a(j3 == j ? j : j3 - j98Var.f, j2);
        long j16 = jA;
        long j17 = j6;
        while (true) {
            if (j16 != j && j17 >= j16) {
                return Unit.a;
            }
            tbwVar = tbwVar;
            long jE3 = tbwVar.e(j17, j16 == j ? Long.MAX_VALUE : j16 - j17, str2);
            if (jE3 > 0) {
                j17 += jE3;
                j5 = j;
                tbwVar = tbwVar;
                str = str2;
            } else {
                long j18 = -jE3;
                if (j18 == Long.MAX_VALUE) {
                    j18 = j;
                }
                boolean z3 = j17 + j18 == j16 || j18 == j;
                if (j18 != j) {
                    i98 i98VarA = j98Var.a();
                    i98VarA.f = j17;
                    i98VarA.g = j18;
                    try {
                        jE = dt3VarB.e(i98VarA.a());
                        z = true;
                    } catch (Exception unused) {
                        k4q.C(dt3VarB);
                        jE = j;
                        z = false;
                    }
                } else {
                    jE = j;
                    z = false;
                }
                if (z) {
                    j4 = j;
                } else {
                    i98 i98VarA2 = j98Var.a();
                    i98VarA2.f = j17;
                    j4 = j;
                    i98VarA2.g = j4;
                    try {
                        jE = dt3VarB.e(i98VarA2.a());
                    } catch (Exception e) {
                        k4q.C(dt3VarB);
                        throw e;
                    }
                }
                if (z3 != 0 && jE != j4) {
                    long j19 = jE + j17;
                    if (j16 != j19) {
                        try {
                            j23Var.a(j19 == j4 ? -1L : j19 - j98Var.f, j2);
                            j16 = j19;
                        } catch (Exception e2) {
                            k4q.C(dt3VarB);
                            throw e2;
                        }
                    }
                }
                int i = 0;
                int i2 = 0;
                while (i != -1) {
                    i = dt3VarB.read(bArr, 0, bArr.length);
                    if (i != -1) {
                        String str3 = str2;
                        j2 += (long) i;
                        j23Var.a(j16 == -1 ? -1L : j16 - j98Var.f, j2);
                        i2 += i;
                        str2 = str3;
                    }
                }
                str = str2;
                if (z3) {
                    long j20 = ((long) i2) + j17;
                    if (j16 == j20) {
                        j5 = -1;
                    } else {
                        j5 = -1;
                        j23Var.a(j20 == -1 ? -1L : j20 - j98Var.f, j2);
                        j16 = j20;
                    }
                } else {
                    j5 = -1;
                }
                dt3VarB.close();
                j17 += (long) i2;
            }
            str2 = str;
            j = j5;
        }
    }

    private final Object e(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            to6 to6Var = (to6) this.j;
            eh4 eh4VarT = j740.t((sm3) this.k);
            ybk ybkVar = new ybk(this.l, (Object) to6Var, (byte) 23);
            this.i = true;
            if (eh4VarT.collect(ybkVar, this) == vo6Var) {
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
    }

    private final Object f(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        Continuation continuation = null;
        if (!z) {
            hzg.W(obj);
            ycd ycdVar = (ycd) this.j;
            n4l n4lVar = new n4l(continuation, this.k, this.l, (byte) 8);
            this.i = true;
            if (uq50.r(ycdVar, n4lVar, this) == vo6Var) {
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
    }

    private final Object g(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        Continuation continuation = null;
        if (!z) {
            hzg.W(obj);
            g1s g1sVar = (g1s) this.j;
            n4l n4lVar = new n4l(continuation, this.k, this.l, (byte) 9);
            this.i = true;
            if (uq50.r(g1sVar, n4lVar, this) == vo6Var) {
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
    }

    private final Object h(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        Continuation continuation = null;
        if (!z) {
            hzg.W(obj);
            o65 o65Var = (o65) this.j;
            n4l n4lVar = new n4l(continuation, this.k, this.l, (byte) 10);
            this.i = true;
            if (uq50.r(o65Var, n4lVar, this) == vo6Var) {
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
    }

    private final Object j(Object obj) {
        add addVar = (add) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            els elsVarC = d6e.c(obj);
            elsVarC.b = r6n.a;
            g1s g1sVar = (g1s) this.k;
            g2p g2pVar = new g2p(elsVarC, (gsn) this.l, addVar);
            this.j = null;
            this.i = true;
            if (g1sVar.b.collect(g2pVar, this) == vo6Var) {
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
    }

    private final Object k(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            sm3 sm3Var = ((b) this.j).x;
            qlp qlpVar = new qlp((String) this.k, (String) this.l);
            this.i = true;
            if (sm3Var.send(qlpVar, this) == vo6Var) {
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
    }

    private final Object l(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            sm3 sm3Var = ((b) this.j).x;
            mlp mlpVar = new mlp(new f7p(((b) this.k).C6(), ((n6z) this.l).e));
            this.i = true;
            if (sm3Var.send(mlpVar, this) == vo6Var) {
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
    }

    private final Object m(Object obj) {
        Object objB;
        dzp dzpVar = (dzp) this.j;
        long j = dzpVar.h;
        qd4 qd4Var = dzpVar.f;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            y1q y1qVar = dzpVar.c;
            j0q j0qVar = new j0q(((fd00) this.k).a, (LocalDate) this.l, dzpVar.h);
            this.i = true;
            objB = y1qVar.b(j0qVar, this);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        if (gct.b(objB) == null) {
            qd4Var.a.b(new ryz(1L, j));
        } else {
            pyz pyzVar = pyz.Other;
            qd4Var.getClass();
            pyzVar.getClass();
            qd4Var.a.b(new qyz(pyzVar, j));
        }
        return Unit.a;
    }

    private final Object o(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            ((uhl) this.l).setValue(Boolean.FALSE);
            this.i = true;
            if (cn1.I(100L, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        ((Function1) this.j).invoke((qt) this.k);
        return Unit.a;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 0);
            case 1:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 1);
            case 2:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 2);
            case 3:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 3);
            case 4:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 4);
            case 5:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 5);
            case 6:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 6);
            case 7:
                qcm qcmVar = new qcm((List) this.k, (qum) obj2, continuation, (byte) 7);
                qcmVar.j = obj;
                return qcmVar;
            case 8:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 8);
            case 9:
                qcm qcmVar2 = new qcm((dke) this.k, (zum) obj2, continuation, (byte) 9);
                qcmVar2.j = obj;
                return qcmVar2;
            case 10:
                return new qcm((zum) this.k, (dke) obj2, continuation, (byte) 10);
            case 11:
                qcm qcmVar3 = new qcm((hdn) this.k, (qig) obj2, continuation, (byte) 11);
                qcmVar3.j = obj;
                return qcmVar3;
            case 12:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 12);
            case 13:
                return new qcm((jnn) this.j, (nqa) this.k, (yfl) obj2, continuation, HttpConstants.CR);
            case 14:
                qcm qcmVar4 = new qcm((jnn) obj2, continuation, (byte) 14);
                qcmVar4.k = obj;
                return qcmVar4;
            case 15:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 15);
            case 16:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 16);
            case 17:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 17);
            case 18:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 18);
            case 19:
                qcm qcmVar5 = new qcm((swf) this.k, (eto) obj2, continuation, (byte) 19);
                qcmVar5.j = obj;
                return qcmVar5;
            case 20:
                qcm qcmVar6 = new qcm((sm3) this.k, (sto) obj2, continuation, (byte) 20);
                qcmVar6.j = obj;
                return qcmVar6;
            case 21:
                return new qcm(this.j, continuation, this.k, obj2, (byte) 21);
            case 22:
                return new qcm(this.j, continuation, this.k, obj2, (byte) 22);
            case 23:
                return new qcm(this.j, continuation, this.k, obj2, (byte) 23);
            case 24:
                qcm qcmVar7 = new qcm((g1s) this.k, (gsn) obj2, continuation, (byte) 24);
                qcmVar7.j = obj;
                return qcmVar7;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new qcm(this.j, continuation, this.k, obj2, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new qcm(this.j, continuation, this.k, obj2, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new qcm(this.j, this.k, obj2, continuation, (byte) 28);
            default:
                return new qcm((skq) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((qcm) create((lun) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((qcm) create((qcw) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((qcm) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((qcm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:290:0x0678  */
    /* JADX WARN: Code duplicated, block: B:433:0x0a12 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:434:0x0a14 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:436:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:437:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:438:0x0a21  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.util.ArrayList] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        int i;
        Object objB;
        Object fctVar;
        Object objK0;
        Object objE;
        zum zumVar;
        Object fctVar2;
        hr10 hr10VarI;
        Object objA;
        Long lValueOf;
        ?? C;
        mqa mqaVar;
        iqa iqaVar;
        iqa iqaVar2;
        iqa iqaVar3;
        int i2;
        szs szsVar;
        Iterator it;
        byte b = this.h;
        byte b2 = 2;
        byte b3 = 18;
        byte b4 = 23;
        char c = 16;
        byte b5 = 9;
        byte b6 = 21;
        byte b7 = 12;
        byte b8 = 10;
        int i3 = 0;
        byte b9 = 3;
        Object obj2 = this.l;
        byte b10 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    esm esmVar = (esm) this.j;
                    Context context = (Context) this.k;
                    m4m m4mVar = new m4m(b5);
                    pam pamVar = new pam((t6m) obj2, b10);
                    this.i = true;
                    dsm dsmVar = (dsm) esmVar;
                    Object objCollect = dsmVar.h.O1.collect(new zrm(dsmVar, context, m4mVar, pamVar), this);
                    if (objCollect != vo6Var) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var) {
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    m7i lifecycle = ((l8i) this.j).getLifecycle();
                    k7i k7iVar = k7i.STARTED;
                    w8l w8lVar = new w8l((aum) this.k, (Activity) obj2, (Continuation) null, b3);
                    this.i = true;
                    if (e78.P(lifecycle, k7iVar, w8lVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                Long l = (Long) this.j;
                a aVar = (a) this.k;
                ofy ofyVar = aVar.W;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        objS = obj;
                    } else {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                hzg.W(obj);
                if (l != null) {
                    r7s r7sVar = aVar.o;
                    long jLongValue = l.longValue();
                    sgm sgmVar = sgm.DEEPLINK;
                    this.i = true;
                    objS = r7sVar.s(jLongValue, sgmVar, this);
                    if (objS == vo6Var3) {
                        return vo6Var3;
                    }
                }
                eez eezVarG = aVar.k.g();
                tfj.b(ofyVar.a(), "NavigatorFragmentViewModel", "ensureRecordingOnLanding: trailId: " + l + ", trackRecorderStatus: " + eezVarG, null, 12);
                i = mdm.a[eezVarG.ordinal()];
                if (i != 1) {
                    aVar.B6(new myl((cm0) obj2));
                } else if (i != 2) {
                    aVar.B6(pyl.b);
                } else if (i != 3) {
                    k530.a();
                    return null;
                }
                aVar.J6();
                return Unit.a;
                if (!((Boolean) objS).booleanValue()) {
                    tfj.h(ofyVar.a(), "NavigatorFragmentViewModel", coi.f(l, "ensureRecordingOnLanding: could not load trail ", " to follow"), null, null, null, 28);
                }
                eez eezVarG2 = aVar.k.g();
                tfj.b(ofyVar.a(), "NavigatorFragmentViewModel", "ensureRecordingOnLanding: trailId: " + l + ", trackRecorderStatus: " + eezVarG2, null, 12);
                i = mdm.a[eezVarG2.ordinal()];
                if (i != 1) {
                    aVar.B6(new myl((cm0) obj2));
                } else if (i != 2) {
                    aVar.B6(pyl.b);
                } else if (i != 3) {
                    k530.a();
                    return null;
                }
                aVar.J6();
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ubk ubkVar = new ubk(j740.v(ut3.N0(new hgm((dpm) this.j, b10))), b4);
                    ybk ybkVar = new ybk((w5x) this.k, (boq) obj2, b7);
                    this.i = true;
                    if (ubkVar.collect(ybkVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    tr trVar = new tr(ut3.N0(new nam((thm) this.j, (ks) this.k, b8)), (byte) 11);
                    scm scmVar = new scm((aum) obj2, b10);
                    this.i = true;
                    if (trVar.collect(scmVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    s4j s4jVar = new s4j(j740.v(ut3.N0(new gr((ks) this.j, c))), (w5x) this.k, (byte) 20);
                    scm scmVar2 = new scm((aum) obj2, b2);
                    this.i = true;
                    if (s4jVar.collect(scmVar2, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    s4j s4jVar2 = new s4j(new ubk(j740.v(ut3.N0(new gr((ks) this.j, b3))), (byte) 26), (thm) this.k, b6);
                    vkm vkmVar = new vkm((ipo) obj2, b10);
                    this.i = true;
                    if (s4jVar2.collect(vkmVar, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                to6 to6Var = (to6) this.j;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    List list = (List) this.k;
                    qum qumVar = (qum) obj2;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(ln1.i(to6Var, null, new tim((Object) qumVar, it2.next(), (Continuation) null, (byte) 6), 3));
                    }
                    this.j = null;
                    this.i = true;
                    objB = gn1.B(arrayList, this);
                    if (objB == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                return CollectionsKt.S((Iterable) objB);
            case 8:
                zum zumVar2 = (zum) this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    zks zksVar = new zks();
                    zksVar.b = true;
                    ycd ycdVarR = p45.r(ued.c(zumVar2.r, new jz(null, zksVar, (ycd) this.k, b7)), -1);
                    pm pmVar = new pm(obj2, (Object) zksVar, (Object) zumVar2, (byte) 27);
                    this.i = true;
                    if (ycdVarR.collect(pmVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                zum zumVar3 = (zum) obj2;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                try {
                    if (z10) {
                        if (z10) {
                            hzg.W(obj);
                            objK0 = obj;
                        } else {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    hzg.W(obj);
                    dke dkeVar = (dke) this.k;
                    ect ectVar = gct.c;
                    List listA = dkeVar.c.a();
                    Iterator it3 = listA.iterator();
                    if (!it3.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    double dMin = ((vie) it3.next()).b;
                    while (it3.hasNext()) {
                        dMin = Math.min(dMin, ((vie) it3.next()).b);
                    }
                    Iterator it4 = listA.iterator();
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    double dMax = ((vie) it4.next()).b;
                    while (it4.hasNext()) {
                        dMax = Math.max(dMax, ((vie) it4.next()).b);
                    }
                    Iterator it5 = listA.iterator();
                    if (!it5.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    double dMin2 = ((vie) it5.next()).c;
                    while (it5.hasNext()) {
                        dMin2 = Math.min(dMin2, ((vie) it5.next()).c);
                    }
                    Iterator it6 = listA.iterator();
                    if (!it6.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    double dMax2 = ((vie) it6.next()).c;
                    while (it6.hasNext()) {
                        dMax2 = Math.max(dMax2, ((vie) it6.next()).c);
                    }
                    this.j = null;
                    this.i = true;
                    s9 s9Var = zumVar3.k;
                    s9Var.getClass();
                    ws10 ws10Var = s9Var.a.k;
                    ws10Var.getClass();
                    long jN = ws10Var.n();
                    if (jN <= 0) {
                        objK0 = y9a.b;
                    } else {
                        vge vgeVar = zumVar3.d;
                        objK0 = ln1.K0((io6) vgeVar.e, new une(vgeVar, jN, dMin, dMax, dMin2, dMax2, null), this);
                    }
                    if (objK0 == vo6Var10) {
                        return vo6Var10;
                    }
                    fctVar = (List) objK0;
                    ect ectVar2 = gct.c;
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null && (thB instanceof CancellationException)) {
                    throw thB;
                }
                Throwable thB2 = gct.b(fctVar);
                if (thB2 == null) {
                    return fctVar;
                }
                tfj.h(zumVar3.n.a(), "NearbyTrailsViewModel", "Failed to fetch custom route maps", thB2, null, null, 24);
                return null;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (z11) {
                    if (z11) {
                        zumVar = (zum) this.j;
                        hzg.W(obj);
                        objE = obj;
                    } else {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                hzg.W(obj);
                zum zumVar4 = (zum) this.k;
                rt60 rt60Var = zumVar4.c;
                rie rieVar = ((dke) obj2).c;
                psb psbVar = psb.MostPopular;
                vie vieVar = rieVar.b;
                pqb pqbVar = new pqb(vieVar.b, vieVar.c);
                vie vieVar2 = rieVar.a;
                pqb pqbVar2 = new pqb(vieVar2.b, vieVar2.c);
                vie vieVar3 = rieVar.c;
                pqb pqbVar3 = new pqb(vieVar3.b, vieVar3.c);
                vie vieVar4 = rieVar.d;
                arb arbVar = new arb(psbVar, new kqb(pqbVar, pqbVar2, pqbVar3, new pqb(vieVar4.b, vieVar4.c), new qt8(0.0d), false, false), new uob(jaa.b), 150, luv.b(vqb.Trail), null, null, null, false, null, null, 16352);
                this.j = zumVar4;
                this.i = true;
                objE = rt60Var.E(arbVar, null, this);
                if (objE == vo6Var11) {
                    return vo6Var11;
                }
                zumVar = zumVar4;
                fqb fqbVar = (fqb) objE;
                ofy ofyVar2 = zumVar.n;
                if (fqbVar == null) {
                    k530.a();
                } else {
                    if (fqbVar instanceof eqb) {
                        return ((eqb) fqbVar).a.a();
                    }
                    if (fqbVar instanceof cqb) {
                        tfj.k(ofyVar2.a(), "NearbyTrailsViewModel", "Error searching trails", ((cqb) fqbVar).a, null, null, 24);
                    } else if (fqbVar instanceof dqb) {
                        tfj.h(ofyVar2.a(), "NearbyTrailsViewModel", "Offline, cannot search trails", null, null, null, 28);
                    } else {
                        k530.a();
                    }
                }
                return null;
            case 11:
                qig qigVarA = (qig) obj2;
                hdn hdnVar = (hdn) this.k;
                to6 to6Var2 = (to6) this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                try {
                    if (!z12) {
                        hzg.W(obj);
                        fdn fdnVar = hdnVar.k;
                        fdnVar.getClass();
                        qigVarA.getClass();
                        t7n t7nVar = qigVarA.b;
                        if (t7nVar instanceof l7n) {
                            qigVarA = qig.a(qigVarA, null, false, 23);
                        }
                        r7n r7nVarR = iym.r(qigVarA.b);
                        if (r7nVarR != null) {
                            fdnVar.c.put(new uzs(r7nVarR.e()), qigVarA);
                            fdnVar.d.a(Unit.a);
                        }
                        l7n l7nVar = t7nVar instanceof l7n ? (l7n) t7nVar : null;
                        if (l7nVar == null || (hr10VarI = l7nVar.i()) == null) {
                            y.h("NotificationsViewModel", "Dismiss link could not be found. Not dismissing notification at API level.");
                        } else {
                            ect ectVar4 = gct.c;
                            uhg uhgVar = hdnVar.g;
                            long jP = hdnVar.c.k.p();
                            this.j = to6Var2;
                            this.i = true;
                            uhgVar.getClass();
                            bgu bguVar = new bgu(ozg.b(this));
                            uhgVar.a(jP, hr10VarI, new shg(bguVar, false ? 1 : 0), new thg(bguVar, false ? 1 : 0));
                            objA = bguVar.a();
                            if (objA == vo6Var12) {
                                return vo6Var12;
                            }
                        }
                        return Unit.a;
                    }
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = obj;
                    fctVar2 = (g36) objA;
                    ect ectVar5 = gct.c;
                    break;
                } catch (Throwable th2) {
                    ect ectVar6 = gct.c;
                    fctVar2 = new fct(th2);
                }
                Throwable thB3 = gct.b(fctVar2);
                if (thB3 == null) {
                } else {
                    y.i("NotificationsViewModel", "Problem dismissing notification", thB3);
                }
                return Unit.a;
            case 12:
                hdn hdnVar2 = (hdn) this.j;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    fdn fdnVar2 = hdnVar2.k;
                    qig qigVarA2 = (qig) this.k;
                    fdnVar2.getClass();
                    qigVarA2.getClass();
                    t7n t7nVar2 = qigVarA2.b;
                    r7n r7nVarR2 = iym.r(t7nVar2);
                    if (r7nVarR2 != null) {
                        String strE = r7nVarR2.e();
                        LinkedHashMap linkedHashMap = fdnVar2.c;
                        uzs uzsVar = new uzs(strE);
                        if ((t7nVar2 instanceof g7n) || (t7nVar2 instanceof h7n) || (t7nVar2 instanceof k7n) || (t7nVar2 instanceof l7n) || (t7nVar2 instanceof n7n) || (t7nVar2 instanceof o7n)) {
                            qigVarA2 = qig.a(qigVarA2, null, false, 15);
                        }
                        linkedHashMap.put(uzsVar, qigVarA2);
                        fdnVar2.d.a(Unit.a);
                    }
                    jkk jkkVar = hdnVar2.f;
                    long jP2 = hdnVar2.c.k.p();
                    List listC = kotlin.collections.a.c(new uzs(((r7n) obj2).e()));
                    this.i = true;
                    if (jkkVar.a(jP2, listC, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (z14) {
                    if (z14) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                kha khaVar = ((jnn) this.j).a;
                jqa jqaVar = ((nqa) this.k).f;
                Double dValueOf = (jqaVar == null || (iqaVar3 = jqaVar.b) == null) ? null : Double.valueOf(iqaVar3.a);
                Double dValueOf2 = (jqaVar == null || (iqaVar2 = jqaVar.b) == null) ? null : Double.valueOf(iqaVar2.b);
                Double d = (jqaVar == null || (iqaVar = jqaVar.b) == null) ? null : iqaVar.c;
                if (jqaVar != null) {
                    long j = jqaVar.c;
                    vu9 vu9Var = wu9.c;
                    lValueOf = Long.valueOf(wu9.q(bb20.H0(j, cv9.MILLISECONDS), cv9.SECONDS));
                } else {
                    lValueOf = null;
                }
                jkn jknVar = new jkn(dValueOf, dValueOf2, d, lValueOf, (jqaVar == null || (mqaVar = jqaVar.a) == null) ? null : Long.valueOf(mqaVar.a), 1);
                t8h t8hVar = u8h.d;
                t8hVar.getClass();
                egh eghVarSerializer = jkn.Companion.serializer();
                eghVarSerializer.getClass();
                k9h k9hVarU = e9j.U(t8hVar, jknVar, eghVarSerializer);
                bah bahVar = k9hVarU instanceof bah ? (bah) k9hVarU : null;
                if (bahVar != null) {
                    Set<Map.Entry> setEntrySet = bahVar.b.entrySet();
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    for (Map.Entry entry : setEntrySet) {
                        String str = (String) entry.getKey();
                        k9h k9hVar = (k9h) entry.getValue();
                        if (k9hVar != null) {
                            if (k9hVar instanceof bah) {
                                Set<Map.Entry> setEntrySet2 = ((bah) k9hVar).b.entrySet();
                                C = new ArrayList(jz4.q(10, setEntrySet2));
                                for (Map.Entry entry2 : setEntrySet2) {
                                    String str2 = (String) entry2.getKey();
                                    k9h k9hVar2 = (k9h) entry2.getValue();
                                    if (k9hVar2 != null) {
                                        if (k9hVar2 instanceof bah) {
                                            k530.f("Nested PartMap objects cannot exceed one level");
                                        } else if ((k9hVar2 instanceof w8h) || (k9hVar2 instanceof hah)) {
                                            t8h t8hVar2 = u8h.d;
                                            t8hVar2.getClass();
                                            C.add(new Pair(fbu.j(str, "[", str2, "]"), t8hVar2.c(k9h.Companion.serializer(), k9hVar2)));
                                        }
                                    }
                                    k530.a();
                                }
                            } else if ((k9hVar instanceof w8h) || (k9hVar instanceof hah)) {
                                t8h t8hVar3 = u8h.d;
                                t8hVar3.getClass();
                                C = kotlin.collections.a.c(new Pair(str, t8hVar3.c(k9h.Companion.serializer(), k9hVar)));
                            }
                            oz4.w(arrayList2, (Iterable) C);
                        }
                        k530.a();
                    }
                    int iA = rjk.a(jz4.q(10, arrayList2));
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA >= 16 ? iA : 16);
                    for (Pair pair : arrayList2) {
                        String str3 = (String) pair.b;
                        String str4 = (String) pair.c;
                        s6t s6tVar = t6t.Companion;
                        usk uskVar = zfl.f;
                        s6tVar.getClass();
                        linkedHashMap2.put(str3, s6t.b(str4, uskVar));
                    }
                    this.i = true;
                    Object objE2 = khaVar.e(linkedHashMap2, (yfl) obj2, this);
                    return objE2 == vo6Var14 ? vo6Var14 : objE2;
                }
                lr6.i(jknVar, "Expected non-primitive type: ");
                return null;
            case 14:
                lun lunVar = (lun) this.k;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (z15) {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iun iunVar = (iun) this.j;
                    hzg.W(obj);
                    return iunVar;
                }
                hzg.W(obj);
                lunVar.getClass();
                oun ounVar = lunVar.a;
                int i4 = ounVar.a;
                Integer numValueOf = Integer.valueOf(i4);
                int i5 = ounVar.b;
                iun iunVar2 = new iun(numValueOf, Integer.valueOf(i5));
                dc8 dc8Var = ((jnn) obj2).c;
                oqa oqaVar = new oqa(1, i4, i5);
                this.k = null;
                this.j = iunVar2;
                this.i = true;
                Object objZ0 = khg.z0(dc8Var.a, false, true, new yb8(dc8Var, oqaVar, b9), this);
                Object obj3 = objZ0;
                if (objZ0 != vo6Var15) {
                    obj3 = Unit.a;
                }
                return obj3 == vo6Var15 ? vo6Var15 : iunVar2;
            case 15:
                htn htnVar = (htn) obj2;
                xwn xwnVar = (xwn) this.k;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    ((emn) this.j).E6();
                    Long l2 = xwnVar.b;
                    if (l2 != null) {
                        long jLongValue2 = l2.longValue();
                        Long l3 = (Long) htnVar.C.getValue();
                        if (l3 != null && l3.longValue() == jLongValue2) {
                            return Unit.a;
                        }
                        String str5 = xwnVar.d;
                        if (str5 != null) {
                            htnVar.G6(jLongValue2, str5, xwnVar.e);
                        }
                        ResultEntryPoint resultEntryPoint = xwnVar.c;
                        boolean zIsNewObservation = resultEntryPoint.isNewObservation();
                        this.i = true;
                        if (htnVar.B6(jLongValue2, resultEntryPoint, zIsNewObservation, this) == vo6Var16) {
                            return vo6Var16;
                        }
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                String str6 = xwnVar.f;
                if (str6 != null) {
                    ResultEntryPoint resultEntryPoint2 = xwnVar.c;
                    resultEntryPoint2.getClass();
                    Object value = htnVar.x.b.getValue();
                    ytn ytnVar = value instanceof ytn ? (ytn) value : null;
                    if (ytnVar == null || !Intrinsics.f(ytnVar.i, str6)) {
                        Uri uri = Uri.parse(str6);
                        uri.getClass();
                        ln1.f0(a930.G(htnVar), null, null, new ov4(htnVar, uri, resultEntryPoint2, str6, (Continuation) null), 3);
                    }
                }
                return Unit.a;
            case 16:
                return b(obj);
            case 17:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    pdo pdoVar = (pdo) obj2;
                    Iterator it7 = ((wra) this.j).iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            i2 = -1;
                        } else if (Intrinsics.f(((qdo) it7.next()).getDestination(), pdoVar)) {
                            i2 = i3;
                        } else {
                            i3++;
                        }
                    }
                    if (i2 >= 0) {
                        e1i e1iVar = (e1i) this.k;
                        this.i = true;
                        if (z7j.u(e1iVar, i2, this) == vo6Var17) {
                            return vo6Var17;
                        }
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    nfd nfdVar = new nfd((c6x) this.j, (ycd) this.k, tno.b);
                    a47 a47Var = new a47((ipo) obj2, continuation, b5);
                    this.i = true;
                    if (uq50.r(nfdVar, a47Var, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                eto etoVar = (eto) obj2;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    qcw qcwVar = (qcw) this.j;
                    swf swfVar = (swf) this.k;
                    if (swfVar != null) {
                        qcwVar.getClass();
                        szsVar = new szs(qcwVar, swfVar);
                    } else {
                        szsVar = null;
                    }
                    ycd ycdVarR2 = pgj.R(new gdd(j740.v(new w8b(new cgu(new yz0(new ced((ku5) etoVar.c.d, new ibd(szsVar, continuation, b6)), new yso(szsVar, etoVar, null), continuation, b9)), (byte) 3)), new jz(continuation, etoVar, szsVar, (byte) 14), continuation, b10));
                    gx1 gx1Var = new gx1(qcwVar, (byte) 4);
                    this.i = true;
                    if (ycdVarR2.collect(gx1Var, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                return e(obj);
            case 21:
                return f(obj);
            case 22:
                return g(obj);
            case 23:
                return h(obj);
            case 24:
                return j(obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return k(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return l(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return m(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return o(obj);
            default:
                skq skqVar = (skq) obj2;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    it = skqVar.i.values().iterator();
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = (Iterator) this.k;
                    skq skqVar2 = (skq) this.j;
                    hzg.W(obj);
                    skqVar = skqVar2;
                }
                while (it.hasNext()) {
                    String str7 = (String) it.next();
                    g8o g8oVar = skqVar.c;
                    this.j = skqVar;
                    this.k = it;
                    this.i = true;
                    if (g8oVar.a(str7, this) == vo6Var20) {
                        return vo6Var20;
                    }
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qcm(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qcm(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qcm(Object obj, Continuation continuation, Object obj2, Object obj3, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }
}
