package defpackage;

import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ep5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public boolean j;
    public Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep5(hb1 hb1Var, boolean z, j210 j210Var, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 6;
        this.k = hb1Var;
        this.j = z;
        this.l = j210Var;
        this.m = function0;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                ep5 ep5Var = new ep5((ip5) this.k, (hqw) this.l, (fbi) obj2, continuation);
                ep5Var.j = ((Boolean) obj).booleanValue();
                return ep5Var;
            case 1:
                ep5 ep5Var2 = new ep5(this.j, (CustomRouteEditorActivity) obj2, continuation);
                ep5Var2.l = obj;
                return ep5Var2;
            case 2:
                return new ep5((e1i) this.k, (pog) this.l, (prg) obj2, this.j, continuation);
            case 3:
                return new ep5(this.j, (g4k) this.k, (w23) this.l, (qlo) obj2, continuation, (byte) 3);
            case 4:
                return new ep5(this.j, (w5x) this.k, (ks) this.l, (aum) obj2, continuation, (byte) 4);
            case 5:
                ep5 ep5Var3 = new ep5((uku) obj2, continuation);
                ep5Var3.l = obj;
                return ep5Var3;
            case 6:
                return new ep5((hb1) this.k, this.j, (j210) this.l, (Function0) obj2, continuation);
            default:
                return new ep5((uhl) this.l, this.j, (lgl) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((ep5) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ep5) create((ybr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ep5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ep5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ep5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ep5) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ep5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ep5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x019a  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object m0vVar;
        boolean zBooleanValue;
        List list;
        byte b = this.h;
        Object obj2 = this.m;
        Continuation continuation = null;
        switch (b) {
            case 0:
                hqw hqwVar = (hqw) this.l;
                ip5 ip5Var = (ip5) this.k;
                boolean z = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    if (!z) {
                        hb1 hb1VarA = cn3.a(0.0f);
                        int size = ip5Var.a.size() - 1;
                        int iG = hqwVar.g();
                        if (iG < 0 || iG > size) {
                            Float f = ip5Var.g;
                            m0vVar = new m0v(f != null ? f.floatValue() : 0.0f);
                        } else {
                            m0vVar = new n0v(hqwVar.g());
                        }
                        Float f2 = new Float(1.0f);
                        j210 j210Var = xww.a;
                        nb4 nb4Var = new nb4((fbi) obj2, m0vVar, HttpConstants.CR);
                        this.j = z;
                        this.i = true;
                        if (hb1.b(hb1VarA, f2, j210Var, nb4Var, this, 4) == vo6Var) {
                            return vo6Var;
                        }
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                ybr ybrVar = (ybr) this.l;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    if (this.j) {
                        qac qacVar = ((CustomRouteEditorActivity) obj2).n;
                        if (qacVar == null) {
                            Intrinsics.l("fallFoliageStyleProvider");
                            throw null;
                        }
                        this.l = null;
                        this.k = ybrVar;
                        this.i = true;
                        obj = qacVar.a(this);
                        if (obj == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                    return Unit.a;
                }
                if (!z3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ybrVar = (ybr) this.k;
                hzg.W(obj);
                ybrVar.setValue(((nac) obj).a);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ycd ycdVarV = j740.v(ut3.N0(new sd1((e1i) this.k, (byte) 11)));
                    n65 n65Var = new n65((pog) this.l, (prg) obj2, this.j);
                    this.i = true;
                    if (ycdVarV.collect(n65Var, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                w23 w23Var = (w23) this.l;
                boolean z5 = this.j;
                g4k g4kVar = (g4k) this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    if (z5) {
                        h4k h4kVarU4 = g4kVar.U4();
                        h4kVarU4.getClass();
                        if (h4kVarU4.q == null || h4kVarU4.k(w23Var) || h4kVarU4.f().isEmpty()) {
                            Set set = g4k.K;
                            g4kVar.C6(w23Var, z5);
                        } else {
                            g830 g830Var = g4kVar.m;
                            cfe cfeVar = cfe.b;
                            f4k f4kVar = new f4k(g4kVar, w23Var, z5, (Continuation) null);
                            h6i h6iVar = new h6i(g4kVar, (qlo) obj2, continuation, (byte) 5);
                            this.i = true;
                            g830Var.getClass();
                            if (g830.i(g830Var, cfeVar, f4kVar, h6iVar, this) == vo6Var4) {
                                return vo6Var4;
                            }
                        }
                    } else {
                        Set set2 = g4k.K;
                        g4kVar.C6(w23Var, z5);
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    w5x w5xVar = (w5x) this.k;
                    ipa ipaVar = omm.a;
                    if (!((Boolean) w5xVar.getValue()).booleanValue() || !this.j) {
                        return Unit.a;
                    }
                    cgu cguVarN0 = ut3.N0(new gr((ks) this.l, (byte) 17));
                    scm scmVar = new scm((aum) obj2, (byte) 3);
                    this.i = true;
                    if (cguVarN0.collect(scmVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                uku ukuVar = (uku) obj2;
                Pair pair = (Pair) this.l;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.j;
                if (!z8) {
                    hzg.W(obj);
                    List list2 = (List) pair.b;
                    zBooleanValue = ((Boolean) pair.c).booleanValue();
                    ykg ykgVar = ukuVar.j;
                    this.l = null;
                    this.k = list2;
                    this.i = zBooleanValue;
                    this.j = true;
                    Object objI = ykgVar.I(this);
                    if (objI == vo6Var6) {
                        return vo6Var6;
                    }
                    list = list2;
                    obj = objI;
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zBooleanValue = this.i;
                    List list3 = (List) this.k;
                    hzg.W(obj);
                    list = list3;
                }
                ukuVar.c.I4(new u81((Object) ukuVar, zBooleanValue, obj, (Object) list, (byte) 8));
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    hb1 hb1Var = (hb1) this.k;
                    Float f3 = new Float(this.j ? 1.0f : 0.0f);
                    j210 j210Var2 = (j210) this.l;
                    this.i = true;
                    if (hb1.b(hb1Var, f3, j210Var2, null, this, 12) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((Function0) obj2).invoke();
                return Unit.a;
            default:
                uhl uhlVar = (uhl) this.l;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    c4r c4rVar = (c4r) uhlVar.getValue();
                    if (c4rVar != null) {
                        lgl lglVar = (lgl) obj2;
                        fvg d4rVar = this.j ? new d4r(c4rVar) : new b4r(c4rVar);
                        if (lglVar != null) {
                            this.k = uhlVar;
                            this.i = true;
                            if (lglVar.a(d4rVar, this) == vo6Var8) {
                                return vo6Var8;
                            }
                        }
                    }
                    return Unit.a;
                }
                if (!z10) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                uhlVar = (uhl) this.k;
                hzg.W(obj);
                uhlVar.setValue(null);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep5(ip5 ip5Var, hqw hqwVar, fbi fbiVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.k = ip5Var;
        this.l = hqwVar;
        this.m = fbiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep5(e1i e1iVar, pog pogVar, prg prgVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.k = e1iVar;
        this.l = pogVar;
        this.m = prgVar;
        this.j = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep5(uhl uhlVar, boolean z, lgl lglVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 7;
        this.l = uhlVar;
        this.j = z;
        this.m = lglVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep5(uku ukuVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 5;
        this.m = ukuVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep5(boolean z, CustomRouteEditorActivity customRouteEditorActivity, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.j = z;
        this.m = customRouteEditorActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ep5(boolean z, Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = z;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }
}
