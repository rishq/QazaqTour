package defpackage;

import android.content.Context;
import android.widget.ImageView;
import androidx.compose.foundation.b;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.hiketogether.HikeTogetherEventActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ydc implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ydc(cpy cpyVar, List list, int i) {
        this.b = (byte) 1;
        this.c = cpyVar;
        this.d = list;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        boolean z = false;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hj30.c((i1r) obj4, (cpy) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                sm30.h((cpy) obj3, (List) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                cb60.g((onx) obj4, (List) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                ImageView imageView = (ImageView) obj;
                int iIntValue = ((Integer) obj2).intValue();
                imageView.getClass();
                ri1 ri1Var = ri1.a;
                Context context = ((nkc) obj3).d.getContext();
                context.getClass();
                ri1Var.getClass();
                String strA = ri1.a(context);
                long j = ((idg) obj4).a.a;
                oy2.R(imageView, new String[]{new oeg(strA, "trails/" + j + "/photos/" + iIntValue, beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p}, null, null, null, null, null, null, null, null, null, 4094);
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                psg.h((apy) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                p2v p2vVar = (p2v) obj4;
                t0d t0dVar = (t0d) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    e0t.r.z(p2vVar, t0dVar.f.c, null, wceVar, 0, 4);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                ((otd) obj4).e((rtd) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                nh60.e((std) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                iym.l((b9e) obj4, (Function1) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                c5q.q((uoy) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                i60 i60Var = (i60) obj4;
                ekw ekwVar = (ekw) obj3;
                int iIntValue3 = ((Integer) obj).intValue();
                if (obj2 instanceof sj5) {
                    ((cil) i60Var.h).c((sj5) obj2);
                } else if (!(obj2 instanceof qdt)) {
                    if (obj2 instanceof uxs) {
                        c5q.I(ekwVar, iIntValue3, obj2);
                        i60Var.g((uxs) obj2);
                    } else if (obj2 instanceof f6s) {
                        c5q.I(ekwVar, iIntValue3, obj2);
                        ((f6s) obj2).c();
                    }
                }
                return Unit.a;
            case 11:
                z2f z2fVar = (z2f) obj4;
                Function0 function0 = (Function0) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    nw4.o(z2fVar, function0, null, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                keh.o((p5f) obj4, (q5f) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                ((k8f) obj4).s((ig6) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 14:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                ((Function1) obj4).invoke(new zaf(0L, new kaf(((wbf) obj3).b.toAnalyticsValue(), str, str2, 6)));
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                uf30.l((o7l) obj4, (o05) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                Function1 function1 = (Function1) obj4;
                e1i e1iVar = (e1i) obj3;
                j7i j7iVar = (j7i) obj2;
                ((l8i) obj).getClass();
                j7iVar.getClass();
                if (j7iVar == j7i.ON_PAUSE) {
                    function1.invoke(new sbf(e1iVar.e.d(), e1iVar.e.e()));
                }
                return Unit.a;
            case 17:
                dgf dgfVar = (dgf) obj4;
                c4e c4eVar = (c4e) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ta20.d(dgfVar.a, c4eVar, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, 48.0f, 7), wceVar3, 384);
                    nh60.i(null, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                ta20.l((nff) obj4, (Function0) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 19:
                lgl lglVar = (lgl) obj4;
                bkf bkfVar = (bkf) obj3;
                hkc hkcVar = bkfVar.e;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ja3 ja3Var = jy9.m;
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarG = phw.g(phw.e(l7lVar2, 1.0f), 48.0f);
                    mx8 mx8Var = zfx.a;
                    long jD = wy8.d.d(wceVar4);
                    zfx.b.getClass();
                    float f = y29.o;
                    o7l o7lVarI = hzg.i(yg8.n(o7lVarG, jD, pwt.b(f)), pwt.b(f));
                    sig sigVar = (sig) wceVar4.n(tig.a);
                    String string = new bpy(R.string.local_feed_button_change_location_text).b(wceVar4).toString();
                    put putVar = new put(0);
                    boolean zJ = wceVar4.j(bkfVar);
                    Object objO0 = wceVar4.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new s7c(bkfVar, (byte) 21);
                        wceVar4.R0(objO0);
                    }
                    o7l o7lVarA = b.a(o7lVarI, lglVar, sigVar, true, string, putVar, (Function0) objO0);
                    idu iduVarA = hdu.a(al6.b, ja3Var, wceVar4, 48);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, o7lVarA);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, iduVarA, ik5.g);
                    h7z.f(wceVar4, q2qVarP, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF, ik5.d);
                    ofj ofjVar = ofj.p;
                    mx8 mx8Var2 = mx8.a;
                    ofjVar.o(ex8.s, new bpy(R.string.local_feed_button_change_location_text).b(wceVar4).toString(), ut3.J0(l7lVar2, y29.E, 0.0f, 0.0f, 0.0f, 14), null, null, wceVar4, 0, 24);
                    vlf.u.I(!StringsKt.T(hkcVar.c) ? dpy.f(hkcVar.c) : new bpy(R.string.local_feed_button_change_location_text), ut3.J0(l7lVar2, y29.D, 0.0f, 0.0f, 0.0f, 14), null, j29.d, uiy.Size200, 0, 0, null, null, null, wceVar4, 24576, 0, 996);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                coj.k((ylt) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                HikeTogetherEventActivity hikeTogetherEventActivity = (HikeTogetherEventActivity) obj4;
                w5x w5xVar = (w5x) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int i = HikeTogetherEventActivity.t;
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode2 = Long.hashCode(wceVar5.T);
                    q2q q2qVarP2 = wceVar5.p();
                    o7l o7lVarF2 = e78.F(wceVar5, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar5.J0();
                    if (wceVar5.S) {
                        wceVar5.o(vuhVar2);
                    } else {
                        wceVar5.U0();
                    }
                    h7z.f(wceVar5, mokVarC, ik5.g);
                    h7z.f(wceVar5, q2qVarP2, ik5.f);
                    h7z.b(wceVar5, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar5, ik5.k);
                    h7z.f(wceVar5, o7lVarF2, ik5.d);
                    lsf lsfVar = (lsf) w5xVar.getValue();
                    hsf hsfVarH = hikeTogetherEventActivity.H();
                    boolean zJ2 = wceVar5.j(hsfVarH);
                    Object objO1 = wceVar5.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        xef xefVar = new xef(1, hsfVarH, hsf.class, "onEvent", "onEvent(Lcom/qazaqtour/shared/hike/together/ui/HikeTogetherEventDetailEvent;)V", 0, (byte) 3);
                        wceVar5.R0(xefVar);
                        objO1 = xefVar;
                    }
                    mwr.q(lsfVar, (Function1) ((dfh) objO1), null, wceVar5, 0);
                    ml6.k((fs6) hikeTogetherEventActivity.s.getValue(), null, wceVar5, 8);
                    wceVar5.w(true);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                mwr.o((drf) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                fhx fhxVar = (fhx) obj;
                fhxVar.getClass();
                jdq jdqVarS = ((znk) CollectionsKt.U(fhxVar.j("content", new gh5(true, -1124996373, new bng((gh5) obj3, fhxVar.p0(((znk) CollectionsKt.U(fhxVar.j("viewToMeasure", (gh5) obj4))).S(e96.b(0, 0, 0, 0, 15)).b), z ? (byte) 1 : (byte) 0))))).S(((b96) obj2).a);
                return ook.w0(fhxVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 14));
            case 24:
                ((Integer) obj2).getClass();
                p510.v((hqg) obj4, (o7l) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                tb20.m((iqg) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                e1i e1iVar2 = (e1i) obj4;
                kpf kpfVar = (kpf) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    tb20.l(e1iVar2, ((jpf) kpfVar).b, null, phw.d(l7lVar, 1.0f), wceVar6, 27648, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                exh exhVar = (exh) obj4;
                bpy bpyVar = (bpy) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    y8x y8xVar = y8x.a;
                    j8x j8xVar = j8x.Strong;
                    m8x m8xVar = m8x.Sm;
                    zfx.b.getClass();
                    y8xVar.a(bpyVar, s8x.a, exh.a(exhVar, ut3.H0(ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.D, 7), y29.G, 0.0f, 2), null, 7), j8xVar, m8xVar, null, false, wceVar7, 27696, 224);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                gn1.s((pl10) obj4, (nnx) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                doh dohVar = (doh) obj4;
                Function0 function2 = (Function0) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    keh.p(dohVar, function2, null, wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ ydc(Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    public /* synthetic */ ydc(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }
}
