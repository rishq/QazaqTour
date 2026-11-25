package defpackage;

import android.content.Context;
import android.text.SpannableString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class of extends vb3 {
    public static final /* synthetic */ int t = 0;
    public final long e;
    public final ox50 f;
    public final v2y g;
    public final wg h;
    public final prj i;
    public final asj j;
    public final l8i k;
    public final Function1 l;
    public final ea4 m;
    public final pks n;
    public final boolean o;
    public final eyv p;
    public final e6x q;
    public final e6x r;
    public final g1s s;

    /* JADX WARN: Illegal instructions before constructor call */
    public of(wg wgVar, prj prjVar, asj asjVar, l8i l8iVar, Function1 function1, ea4 ea4Var, pks pksVar, boolean z, eyv eyvVar) {
        wgVar.getClass();
        prjVar.getClass();
        l8iVar.getClass();
        eyvVar.getClass();
        long j = wgVar.a;
        super(j);
        this.e = j;
        byte b = 3;
        this.f = new ox50(this, b);
        byte b2 = 2;
        this.g = myh.b(new u8(this, b2));
        this.h = wgVar;
        this.i = prjVar;
        this.j = asjVar;
        this.k = l8iVar;
        this.l = function1;
        this.m = ea4Var;
        this.n = pksVar;
        this.o = z;
        this.p = eyvVar;
        e6x e6xVarO = al6.O(null);
        this.q = e6xVarO;
        this.r = al6.O(Boolean.FALSE);
        byte b3 = 0;
        this.s = oo3.U(new nf(swi.D(new kf(ued.c(new w8b(e6xVarO, b), new v8((Continuation) null, this, b2)), b3), un9.a), b3), vbh.B(l8iVar.getLifecycle()), i5w.b, pm9.c);
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ek20 ek20Var = (ek20) dj20Var;
        ek20Var.getClass();
        Iterator it = this.h.e.iterator();
        while (it.hasNext()) {
            q(ek20Var, (rg) it.next());
        }
        Function1 function1 = this.l;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    @Override // defpackage.ub3
    public final void c(dj20 dj20Var, int i, List list) {
        ek20 ek20Var = (ek20) dj20Var;
        ek20Var.getClass();
        list.getClass();
        if (list.isEmpty()) {
            b(ek20Var, i);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof List) {
                arrayList.add(obj);
            }
        }
        for (hg hgVar : jz4.r(arrayList)) {
            if (hgVar != null) {
                if (hgVar instanceof gg) {
                    q(ek20Var, ((gg) hgVar).a);
                } else if (hgVar instanceof fg) {
                    ((fg) hgVar).a.getClass();
                }
            }
            k530.a();
            return;
        }
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        if (ub3Var instanceof of) {
            of ofVar = (of) ub3Var;
            if (ofVar.e == this.e) {
                wg wgVar = ofVar.h;
                wg wgVar2 = this.h;
                wgVar2.getClass();
                wgVar.getClass();
                List list = wgVar.e;
                List list2 = wgVar2.e;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    if (!Intrinsics.f((rg) obj, (rg) list2.get(i))) {
                        arrayList.add(obj);
                    }
                    i = i2;
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new gg((rg) it.next()));
                }
                y9a y9aVar = y9a.b;
                lvp lvpVar = wgVar.c.a;
                lvp lvpVar2 = wgVar2.c.a;
                List listW = p45.w(y9aVar, (lvpVar instanceof kvp) && (lvpVar2 instanceof kvp) && ((Number) ((kvp) lvpVar).a).intValue() != ((Number) ((kvp) lvpVar2).a).intValue(), af.a);
                ArrayList arrayList3 = new ArrayList(jz4.q(10, listW));
                Iterator it2 = listW.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new fg((af) it2.next()));
                }
                return jz4.r(iz4.j(arrayList2, arrayList3));
            }
        }
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        of ofVar = ub3Var instanceof of ? (of) ub3Var : null;
        return Intrinsics.f(ofVar != null ? ofVar.h : null, this.h);
    }

    @Override // defpackage.ub3
    public final void p(o8f o8fVar) {
        ((al5) this.g.getValue()).d();
        o8fVar.a = null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ad  */
    public final void q(ek20 ek20Var, rg rgVar) {
        Object ygVar;
        if (rgVar != null) {
            boolean z = false;
            final byte b = 1;
            if (rgVar instanceof og) {
                final og ogVar = (og) rgVar;
                cf cfVar = (cf) ek20Var;
                yrj yrjVar = ogVar.a;
                e6x e6xVar = this.q;
                e6xVar.getClass();
                e6xVar.m(null, yrjVar);
                final boolean z2 = z ? 1 : 0;
                Function0 function0 = new Function0(this) { // from class: ef
                    public final /* synthetic */ of c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b2 = z2;
                        og ogVar2 = ogVar;
                        of ofVar = this.c;
                        switch (b2) {
                            case 0:
                                prj.f(ofVar.i, ogVar2.a, false, 6);
                                break;
                            case 1:
                                ofVar.i.g(ogVar2.a);
                                break;
                            case 2:
                                ofVar.i.e(ogVar2.a, ogVar2.k);
                                break;
                            case 3:
                                ofVar.f.d(ogVar2.a.b());
                                break;
                            default:
                                ofVar.i.b(ogVar2.a.b(), "track");
                                break;
                        }
                        return Unit.a;
                    }
                };
                Function0 function1 = new Function0(this) { // from class: ef
                    public final /* synthetic */ of c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b2 = b;
                        og ogVar2 = ogVar;
                        of ofVar = this.c;
                        switch (b2) {
                            case 0:
                                prj.f(ofVar.i, ogVar2.a, false, 6);
                                break;
                            case 1:
                                ofVar.i.g(ogVar2.a);
                                break;
                            case 2:
                                ofVar.i.e(ogVar2.a, ogVar2.k);
                                break;
                            case 3:
                                ofVar.f.d(ogVar2.a.b());
                                break;
                            default:
                                ofVar.i.b(ogVar2.a.b(), "track");
                                break;
                        }
                        return Unit.a;
                    }
                };
                final byte b2 = 2;
                Function0 function2 = new Function0(this) { // from class: ef
                    public final /* synthetic */ of c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        og ogVar2 = ogVar;
                        of ofVar = this.c;
                        switch (b3) {
                            case 0:
                                prj.f(ofVar.i, ogVar2.a, false, 6);
                                break;
                            case 1:
                                ofVar.i.g(ogVar2.a);
                                break;
                            case 2:
                                ofVar.i.e(ogVar2.a, ogVar2.k);
                                break;
                            case 3:
                                ofVar.f.d(ogVar2.a.b());
                                break;
                            default:
                                ofVar.i.b(ogVar2.a.b(), "track");
                                break;
                        }
                        return Unit.a;
                    }
                };
                final byte b3 = 3;
                Function0 function3 = new Function0(this) { // from class: ef
                    public final /* synthetic */ of c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b3;
                        og ogVar2 = ogVar;
                        of ofVar = this.c;
                        switch (b4) {
                            case 0:
                                prj.f(ofVar.i, ogVar2.a, false, 6);
                                break;
                            case 1:
                                ofVar.i.g(ogVar2.a);
                                break;
                            case 2:
                                ofVar.i.e(ogVar2.a, ogVar2.k);
                                break;
                            case 3:
                                ofVar.f.d(ogVar2.a.b());
                                break;
                            default:
                                ofVar.i.b(ogVar2.a.b(), "track");
                                break;
                        }
                        return Unit.a;
                    }
                };
                final byte b4 = 4;
                Function0 function4 = new Function0(this) { // from class: ef
                    public final /* synthetic */ of c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b5 = b4;
                        og ogVar2 = ogVar;
                        of ofVar = this.c;
                        switch (b5) {
                            case 0:
                                prj.f(ofVar.i, ogVar2.a, false, 6);
                                break;
                            case 1:
                                ofVar.i.g(ogVar2.a);
                                break;
                            case 2:
                                ofVar.i.e(ogVar2.a, ogVar2.k);
                                break;
                            case 3:
                                ofVar.f.d(ogVar2.a.b());
                                break;
                            default:
                                ofVar.i.b(ogVar2.a.b(), "track");
                                break;
                        }
                        return Unit.a;
                    }
                };
                Context context = cfVar.d.getContext();
                context.getClass();
                w1 w1Var = new w1(this, b4);
                List list = ogVar.c;
                sf sfVar = ogVar.d;
                SpannableString spannableStringU = ofj.u(list, context, w1Var, new lox((Integer) null, 3), 8);
                SpannableString spannableString = !StringsKt.T(spannableStringU) ? spannableStringU : null;
                IntRange intRangeL = ixr.l(0, sfVar.c());
                ArrayList arrayList = new ArrayList();
                Iterator it = intRangeL.iterator();
                while (((oug) it).d) {
                    int iNextInt = ((hug) it).nextInt();
                    if (sfVar instanceof pf) {
                        ygVar = new xg((String) ((pf) sfVar).a.get(iNextInt));
                    } else if (sfVar instanceof qf) {
                        String strD = ((qf) sfVar).d(iNextInt, context);
                        if (strD != null) {
                            ygVar = new yg(strD, null);
                        } else {
                            ygVar = null;
                        }
                    } else {
                        if (!(sfVar instanceof rf)) {
                            k530.a();
                            return;
                        }
                        rf rfVar = (rf) sfVar;
                        String str = rfVar.a;
                        if (str != null) {
                            ygVar = new yg(str, rfVar.b);
                        } else {
                            ygVar = null;
                        }
                    }
                    if (ygVar != null) {
                        arrayList.add(ygVar);
                    }
                }
                tfg tfgVarC0 = isg.c0(arrayList);
                cfVar.s.setContent(new gh5(true, 2146733461, new ff(this, ogVar, function0, new ah(tfgVarC0, (sfVar.b() && tfgVarC0.b.size() == 1) ? sfVar.a() : null, new apy(ogVar.b), spannableString, new apy(ogVar.e), ogVar.f, new apy(ogVar.g), ogVar.h, new apy(ogVar.i), ogVar.j, ogVar.l, ogVar.m, ogVar.o), function1, function2, function3, function4, (byte) 0)));
                return;
            }
            if (rgVar instanceof pg) {
                return;
            } else if (rgVar instanceof qg) {
                Integer num = (Integer) yg8.i0(((qg) rgVar).a);
                Boolean boolValueOf = Boolean.valueOf((num != null ? num.intValue() : 0) > 0);
                e6x e6xVar2 = this.r;
                e6xVar2.getClass();
                e6xVar2.m(null, boolValueOf);
                return;
            }
        }
        k530.a();
    }
}
