package defpackage;

import android.os.Parcelable;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.review.flow.ui.ReviewFlowConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xun implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xun(lj7 lj7Var, lf7 lf7Var) {
        this.b = (byte) 18;
        this.c = lj7Var;
        this.d = lf7Var;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        jxt jxtVar = (jxt) this.c;
        lf7 lf7Var = (lf7) this.d;
        ((Boolean) obj).getClass();
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f = y29.H;
            float f2 = y29.G;
            o7l o7lVarG0 = ut3.G0(o7lVarE, f2, f);
            x05 x05VarA = v05.a(new j42(f2, true, new b31((byte) 25)), jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            c8j.k(jxtVar, phw.e(l7lVar, 1.0f), wceVar, 48);
            zfx.b.getClass();
            e78.d(wceVar, phw.g(l7lVar, f2));
            c8j.i(jxtVar, lf7Var, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        lj7 lj7Var = (lj7) this.c;
        lf7 lf7Var = (lf7) this.d;
        ((Boolean) obj).getClass();
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            f9j.i(lj7Var, lf7Var, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        Map map = (Map) this.c;
        zdk zdkVar = (zdk) this.d;
        int iIntValue = ((Integer) obj).intValue();
        String str = (String) obj2;
        yol yolVar = (yol) obj3;
        str.getClass();
        yolVar.getClass();
        Object obj4 = map.get(str);
        obj4.getClass();
        List list = (List) obj4;
        int i = jyt.a[(((yolVar instanceof gz4) || ((egh) zdkVar.b).getDescriptor().j(iIntValue)) ? iyt.QUERY : iyt.PATH).ordinal()];
        if (i != 1) {
            if (i != 2) {
                k530.a();
                return null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zdkVar.b(str, (String) it.next());
            }
        } else {
            if (list.size() != 1) {
                StringBuilder sbU = u.u("Expected one value for argument ", str, ", found ");
                sbU.append(list.size());
                sbU.append("values instead.");
                throw new IllegalArgumentException(sbU.toString().toString());
            }
            zdkVar.d = ((String) zdkVar.d) + '/' + ((String) CollectionsKt.U(list));
        }
        return Unit.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        giu giuVar = (giu) this.c;
        Function1 function1 = (Function1) this.d;
        hiu hiuVar = (hiu) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        hiuVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(hiuVar) : ((wce) rk5Var).j(hiuVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i = iIntValue & 14;
            boolean z = i == 4 || ((iIntValue & 8) != 0 && wceVar.j(hiuVar));
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new kiu(hiuVar, (byte) 0);
                wceVar.R0(objO0);
            }
            o7l o7lVarB = phd.b(1.0f, yhv.c(l7lVar, false, (Function1) objO0), false);
            boolean zJ = (i == 4 || ((iIntValue & 8) != 0 && wceVar.j(hiuVar))) | wceVar.j(giuVar) | wceVar.h(function1);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new qks(hiuVar, giuVar, function1, (byte) 7);
                wceVar.R0(objO1);
            }
            mri.e(0, 0, wceVar, o7lVarB, (Function1) objO1);
            jy9.t.D(phw.e(l7lVar, 1.0f), null, 0.0f, wceVar, 6, 6);
            boolean zJ2 = wceVar.j(giuVar);
            Object objO2 = wceVar.o0();
            if (zJ2 || objO2 == pk5Var) {
                vau vauVar = new vau(0, giuVar, giu.class, "onSaveClicked", "onSaveClicked()V", 0, (byte) 3);
                wceVar.R0(vauVar);
                objO2 = vauVar;
            }
            dl5.u((Function0) ((dfh) objO2), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        ssu ssuVar = (ssu) this.c;
        pqu pquVar = (pqu) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            oru oruVar = ((qsu) ssuVar).a;
            boolean zJ = wceVar.j(pquVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new kiu(pquVar, (byte) 5);
                wceVar.R0(objO0);
            }
            scj.j(oruVar, (Function1) objO0, null, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        Function0 function0 = (Function0) this.c;
        uhl uhlVar = (uhl) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((y05) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            bpy bpyVar = new bpy(R.string.custom_route_segment_disconnect);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.s;
            String strD0 = uq50.d0(wceVar, R.string.custom_route_segment_disconnect);
            boolean zH = wceVar.h(function0);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new kw1(function0, uhlVar, (byte) 17);
                wceVar.R0(objO0);
            }
            mbj.C(bpyVar, fx8Var, strD0, (Function0) objO0, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        nz5 nz5Var = (nz5) this.c;
        vjv vjvVar = (vjv) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((s6w) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zJ = wceVar.j(nz5Var) | wceVar.j(vjvVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new cjv(nz5Var, vjvVar, (byte) 1);
                wceVar.R0(objO0);
            }
            sao.d(nz5Var, (Function0) objO0, wceVar, 8);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        tfg tfgVar = (tfg) this.c;
        cpy cpyVar = (cpy) this.d;
        int iIntValue = ((Integer) obj).intValue();
        rk5 rk5Var = (rk5) obj2;
        int iIntValue2 = ((Integer) obj3).intValue();
        if ((iIntValue2 & 6) == 0) {
            iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
            de30 de30Var = (de30) tfgVar.b.get(iIntValue);
            ce30 ce30VarB = de30Var.b();
            final long j = gd30.a;
            t2j.w(ce30VarB, cpyVar, vbh.S(l7l.b, new y3e() { // from class: iuu
                @Override // defpackage.y3e
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    ook ookVar = (ook) obj4;
                    znk znkVar = (znk) obj5;
                    ookVar.getClass();
                    znkVar.getClass();
                    long j2 = j;
                    long jN = (((long) ookVar.N(ip9.b(j2))) << 32) | (((long) ookVar.N(ip9.a(j2))) & 4294967295L);
                    long j3 = ((b96) obj6).a;
                    int i = (int) (jN >> 32);
                    int i2 = (int) (jN & 4294967295L);
                    if (!((i2 >= 0) & (i >= 0))) {
                        img.a("width and height must be >= 0");
                    }
                    jdq jdqVarS = znkVar.S(e96.h(i, i, i2, i2));
                    float f = i;
                    float f2 = i2;
                    float fMin = Math.min(b96.h(j3) / f, b96.g(j3) / f2);
                    return ook.w0(ookVar, gmk.b(f * fMin), gmk.b(f2 * fMin), new uyc(jdqVarS, fMin, (byte) 2));
                }
            }), szr.K(-641274414, wceVar, new sau(de30Var, (byte) 15)), wceVar, 3072);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object j(Object obj, Object obj2, Object obj3) {
        q3w q3wVar = (q3w) this.c;
        gh5 gh5Var = (gh5) this.d;
        ek3 ek3Var = (ek3) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ek3Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(ek3Var) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            f9j.m(q3wVar.b, false, phw.e(ut3.H0(ek3Var.a(l7l.b, jy9.g), y29.E, 0.0f, 2), 1.0f), null, szr.K(1456454852, wceVar, new y3s(gh5Var, q3wVar, (byte) 29)), wceVar, 24624, 8);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        r3w r3wVar = (r3w) this.c;
        gh5 gh5Var = (gh5) this.d;
        ek3 ek3Var = (ek3) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ek3Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(ek3Var) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            baj.B(r3wVar, gh5Var, phw.e(ut3.H0(ek3Var.a(l7l.b, jy9.g), y29.E, 0.0f, 2), 1.0f), null, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        s3w s3wVar = (s3w) this.c;
        gh5 gh5Var = (gh5) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ek3) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            float f = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarD, f, y29.I, f, 0.0f, 8);
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            baj.z(s3wVar, gh5Var, null, null, wceVar, 0, 12);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        fqw fqwVar = (fqw) this.c;
        fqw fqwVar2 = (fqw) this.d;
        ook ookVar = (ook) obj;
        znk znkVar = (znk) obj2;
        ookVar.getClass();
        znkVar.getClass();
        jdq jdqVarS = znkVar.S(((b96) obj3).a);
        fqwVar.h(jdqVarS.c);
        int i = jdqVarS.b;
        return ook.w0(ookVar, i, i, new qks(jdqVarS, fqwVar2, fqwVar, (byte) 17));
    }

    /* JADX WARN: Code duplicated, block: B:346:0x0867  */
    /* JADX WARN: Code duplicated, block: B:347:0x0869  */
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
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float f;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        byte b2 = 25;
        x8g w8gVar = null;
        pk5 pk5Var = qk5.a;
        byte b3 = 16;
        byte b4 = 2;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                o7l o7lVar = (o7l) obj5;
                wun wunVar = (wun) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    zfx.b.getClass();
                    o7l o7lVarH0 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new s2n((byte) 20);
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarC = yhv.c(o7lVarH0, true, (Function1) objO0);
                    x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    String str = wunVar.a;
                    if (str == null) {
                        wceVar.F0(455795929);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(455795930);
                        ghj.z(R.string.observation_family_label, str, null, wceVar, 0, 4);
                        wceVar.w(false);
                    }
                    String str2 = wunVar.b;
                    if (str2 == null) {
                        wceVar.F0(455997212);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(455997213);
                        ghj.z(R.string.observation_genus_label, str2, null, wceVar, 0, 4);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                hyn hynVar = (hyn) obj5;
                Function1 function1 = (Function1) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                jy9 jy9Var = jy9.r;
                ((y05) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    jy9 jy9Var2 = jy9.t;
                    jy9Var2.D(null, null, 0.0f, wceVar2, 0, 7);
                    syi.x(hynVar.c, wceVar2, 0);
                    jy9Var2.D(null, null, 0.0f, wceVar2, 0, 7);
                    vlf vlfVar = vlf.u;
                    apy apyVar = new apy("Experiments");
                    riy riyVar = riy.Size300;
                    vlfVar.y(apyVar, ut3.H0(l7lVar, 16.0f, 0.0f, 2), null, null, riyVar, null, null, 0, 0, null, wceVar2, 24624, 0, 1004);
                    vlfVar.y(new apy("Scans"), ut3.H0(l7lVar, 16.0f, 0.0f, 2), null, null, riyVar, null, null, 0, 0, null, wceVar2, 24624, 0, 1004);
                    o7l o7lVarH1 = ut3.H0(l7lVar, 16.0f, 0.0f, 2);
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarH1);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar2, x05VarA2, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar2, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar2, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar2, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar2, o7lVarF2, wa1Var4);
                    vlfVar.I(new apy(fbu.f(hynVar.f, "Total scans: ")), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                    idu iduVarA = hdu.a(new j42(4.0f, true, new b31((byte) 25)), jy9.l, wceVar2, 6);
                    int iHashCode3 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP3 = wceVar2.p();
                    o7l o7lVarF3 = e78.F(wceVar2, l7lVar);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA, wa1Var);
                    h7z.f(wceVar2, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF3, wa1Var4);
                    apy apyVar2 = new apy(fbu.f(hynVar.d, "Local: "));
                    uiy uiyVar = uiy.Size50;
                    vlfVar.I(apyVar2, null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                    vlfVar.I(new apy("|"), null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                    vlfVar.I(new apy(fbu.f(hynVar.e, "Remote: ")), null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                    wceVar2.w(true);
                    wceVar2.w(true);
                    o7l o7lVarH2 = ut3.H0(phw.e(l7lVar, 1.0f), 16.0f, 0.0f, 2);
                    apy apyVar3 = new apy("Delete all scans");
                    boolean zH = wceVar2.h(function1);
                    Object objO1 = wceVar2.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new hxn(function1, (byte) 1);
                        wceVar2.R0(objO1);
                    }
                    jy9Var.E(apyVar3, null, (Function0) objO1, o7lVarH2, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
                    jy9Var2.D(null, null, 0.0f, wceVar2, 0, 7);
                    vlfVar.y(new apy("Cool Offs & Caches"), ut3.H0(l7lVar, 16.0f, 0.0f, 2), null, null, riyVar, null, null, 0, 0, null, wceVar2, 24624, 0, 1004);
                    for (gyn gynVar : hynVar.g) {
                        o7l o7lVarH3 = ut3.H0(phw.e(l7lVar, 1.0f), 16.0f, 0.0f, 2);
                        apy apyVarF = dpy.f(gynVar.getText());
                        boolean zH2 = wceVar2.h(function1) | wceVar2.f(gynVar.ordinal());
                        Object objO2 = wceVar2.o0();
                        if (zH2 || objO2 == pk5Var) {
                            objO2 = new nam(function1, gynVar, (byte) 28);
                            wceVar2.R0(objO2);
                        }
                        jy9Var.E(apyVarF, null, (Function0) objO2, o7lVarH3, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                h0p h0pVar = (h0p) obj5;
                huh huhVar = (huh) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                float fFloatValue3 = ((Float) obj3).floatValue();
                boolean zR = qri.R(h0pVar, fFloatValue);
                if (h0pVar.k().e != lbo.Vertical && huhVar != huh.Ltr) {
                    zR = !zR;
                }
                int i = h0pVar.k().b;
                float fJ = i == 0 ? 0.0f : qri.J(h0pVar) / i;
                float f2 = fJ - ((int) fJ);
                char c = Math.abs(fFloatValue) >= h0pVar.n.x0(400.0f) ? fFloatValue > 0.0f ? (char) 1 : (char) 2 : (char) 0;
                if (c == 0) {
                    if (Math.abs(f2) <= 0.5f) {
                        float fAbs = Math.abs(fJ);
                        j39 j39Var = h0pVar.n;
                        j0p j0pVar = k0p.a;
                        if (fAbs < Math.abs(Math.min(j39Var.x0(56.0f), h0pVar.n() / 2.0f) / h0pVar.n()) ? Math.abs(fFloatValue2) >= Math.abs(fFloatValue3) : !zR) {
                            f = fFloatValue3;
                        } else {
                            f = fFloatValue2;
                        }
                    } else if (zR) {
                        f = fFloatValue3;
                    } else {
                        f = fFloatValue2;
                    }
                } else if (c == 1) {
                    f = fFloatValue3;
                } else if (c == 2) {
                    f = fFloatValue2;
                } else {
                    f = 0.0f;
                }
                return Float.valueOf(f);
            case 3:
                b9p b9pVar = (b9p) obj5;
                Function0 function0 = (Function0) obj4;
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? ((wce) rk5Var3).h(s6wVar) : ((wce) rk5Var3).j(s6wVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    afp.d(b9pVar, function0, null, wceVar3, 0);
                    boolean z = (iIntValue3 & 14) == 4 || ((iIntValue3 & 8) != 0 && wceVar3.j(s6wVar));
                    Object objO3 = wceVar3.o0();
                    if (z || objO3 == pk5Var) {
                        objO3 = new fc4(s6wVar, (byte) 7);
                        wceVar3.R0(objO3);
                    }
                    yg8.b(0, 1, wceVar3, (Function0) objO3, false);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 4:
                List list = (List) obj5;
                Function1 function2 = (Function1) obj4;
                aso asoVar = (aso) obj;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                asoVar.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((wce) rk5Var4).h(asoVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    boolean zH3 = wceVar4.h(function2);
                    Object objO4 = wceVar4.o0();
                    if (zH3 || objO4 == pk5Var) {
                        objO4 = new dep(function2, (byte) 5);
                        wceVar4.R0(objO4);
                    }
                    egj.u(asoVar, list, (Function1) objO4, wceVar4, iIntValue4 & 14);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 5:
                vfr vfrVar = (vfr) obj5;
                Function1 function3 = (Function1) obj4;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (!wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    wceVar5.w0();
                } else if (vfrVar.a instanceof sfr) {
                    wceVar5.F0(-752135307);
                    a3j.m(ut3.M(2, 24.0f, 0.0f), null, 0, null, szr.K(-90251627, wceVar5, new clo(vfrVar, function3, b2)), wceVar5, 196662, 28);
                    wceVar5.w(false);
                } else {
                    wceVar5.F0(-751816255);
                    wceVar5.w(false);
                }
                return Unit.a;
            case 6:
                ufr ufrVar = ((vfr) obj5).a;
                Function0 function4 = (Function0) obj4;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar6 = (wce) rk5Var6;
                if (!wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    wceVar6.w0();
                } else if (ufrVar instanceof tfr) {
                    wceVar6.F0(270165949);
                    rgr.c((tfr) ufrVar, function4, wceVar6, 0);
                    wceVar6.w(false);
                } else {
                    wceVar6.F0(270376408);
                    wceVar6.w(false);
                }
                return Unit.a;
            case 7:
                krr krrVar = (krr) obj5;
                w5x w5xVar = (w5x) obj4;
                y05 y05Var = (y05) obj;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                y05Var.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((wce) rk5Var7).h(y05Var) ? (byte) 4 : (byte) 2;
                }
                int i2 = iIntValue7;
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(i2 & 1, (i2 & 19) != 18)) {
                    lrr lrrVar = (lrr) w5xVar.getValue();
                    boolean zJ = wceVar7.j(krrVar);
                    Object objO5 = wceVar7.o0();
                    if (zJ || objO5 == pk5Var) {
                        wyp wypVar = new wyp(1, krrVar, krr.class, "onAction", "onAction$feature_debugdrawer(Lcom/alltrails/debug/drawer/toolboxes/upsell/PurchaseSandboxAction;)V", 0, (byte) 16);
                        wceVar7.R0(wypVar);
                        objO5 = wypVar;
                    }
                    baj.o(y05Var, lrrVar, (Function1) ((dfh) objO5), wceVar7, i2 & 14);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 8:
                List list2 = (List) obj5;
                Function2 function5 = (Function2) obj4;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    int i3 = 0;
                    for (Object obj6 : list2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            iz4.p();
                            throw null;
                        }
                        j7v j7vVar = (j7v) obj6;
                        String name = j7vVar.a.getName();
                        boolean zH4 = wceVar8.h(function5) | wceVar8.j(j7vVar) | wceVar8.f(i3);
                        Object objO6 = wceVar8.o0();
                        if (zH4 || objO6 == pk5Var) {
                            objO6 = new ura((Object) function5, (Object) j7vVar, i3, (byte) 3);
                            wceVar8.R0(objO6);
                        }
                        str.a(0, wceVar8, null, name, (Function0) objO6);
                        i3 = i4;
                    }
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 9:
                vh7 vh7Var = (vh7) obj5;
                Function0 function6 = (Function0) obj4;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                vlf vlfVar2 = vlf.r;
                ((od1) obj).getClass();
                wce wceVar9 = (wce) rk5Var9;
                if (!wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    wceVar9.w0();
                } else if (Intrinsics.f(vh7Var, uh7.a)) {
                    wceVar9.F0(-1748365988);
                    vlfVar2.P(0, 2, wceVar9, null, function6);
                    wceVar9.w(false);
                } else if (vh7Var instanceof th7) {
                    wceVar9.F0(-1748361131);
                    vlfVar2.H(0, wceVar9, null, function6);
                    wceVar9.w(false);
                } else {
                    if (!Intrinsics.f(vh7Var, sh7.a)) {
                        throw yjx.p(wceVar9, -1748370173, false);
                    }
                    wceVar9.F0(-1748358403);
                    wceVar9.w(false);
                }
                return Unit.a;
            case 10:
                RecordingDetailActivity recordingDetailActivity = (RecordingDetailActivity) obj5;
                ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) obj4;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                int i5 = RecordingDetailActivity.B1;
                ((od1) obj).getClass();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    aqu aquVar = recordingDetailActivity.E;
                    if (aquVar == null) {
                        Intrinsics.l("savedStateViewModelFactory");
                        throw null;
                    }
                    boolean zJ2 = wceVar10.j(recordingDetailActivity);
                    Object objO7 = wceVar10.o0();
                    if (zJ2 || objO7 == pk5Var) {
                        objO7 = new d9s(recordingDetailActivity, b3);
                        wceVar10.R0(objO7);
                    }
                    Function0 function7 = (Function0) objO7;
                    boolean zJ3 = wceVar10.j(recordingDetailActivity);
                    Object objO8 = wceVar10.o0();
                    if (zJ3 || objO8 == pk5Var) {
                        objO8 = new d9s(recordingDetailActivity, (byte) 17);
                        wceVar10.R0(objO8);
                    }
                    Parcelable.Creator<ReviewFlowConfig> creator = ReviewFlowConfig.CREATOR;
                    iaj.B(reviewFlowConfig, aquVar, function7, (Function0) objO8, null, null, null, null, wceVar10, 0);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 11:
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) obj5;
                w5x w5xVar2 = (w5x) obj4;
                jdu jduVar = (jdu) obj;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                cv5 cv5Var = RecordingDetailFragment.P;
                jduVar.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ((wce) rk5Var11).h(jduVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    boolean z2 = !((b7y) w5xVar2.getValue()).c;
                    g5q g5qVarC0 = recordingDetailFragment.c0();
                    boolean zJ4 = wceVar11.j(g5qVarC0);
                    Object objO9 = wceVar11.o0();
                    if (zJ4 || objO9 == pk5Var) {
                        objO9 = new xyp(0, g5qVarC0, g5q.class, "openPetSheet", "openPetSheet()V", 0, (byte) 28);
                        wceVar11.R0(objO9);
                    }
                    aij.n(0, wceVar11, jduVar.a(1.0f, l7lVar, true), (Function0) ((dfh) objO9), z2);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 12:
                uhl uhlVar = (uhl) obj5;
                RecordingDetailFragment recordingDetailFragment2 = (RecordingDetailFragment) obj4;
                how howVar = (how) obj;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                cv5 cv5Var2 = RecordingDetailFragment.P;
                howVar.getClass();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= (iIntValue12 & 8) == 0 ? ((wce) rk5Var12).h(howVar) : ((wce) rk5Var12).j(howVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    jbs jbsVar = (jbs) uhlVar.getValue();
                    if (jbsVar == null) {
                        wceVar12.F0(1100315191);
                        wceVar12.w(false);
                    } else {
                        wceVar12.F0(1100315192);
                        if (jbsVar instanceof gbs) {
                            w8gVar = gx8.y;
                        } else if (jbsVar instanceof hbs) {
                            w8gVar = new w8g(((hbs) jbsVar).b);
                        }
                        x8g x8gVar = w8gVar;
                        e3o e3oVar = e3o.u;
                        apy apyVarF2 = dpy.f(((now) howVar).a);
                        c39 c39Var = c39.SHORT;
                        boolean zJ5 = wceVar12.j(recordingDetailFragment2);
                        Object objO10 = wceVar12.o0();
                        if (zJ5 || objO10 == pk5Var) {
                            objO10 = new bbs(recordingDetailFragment2, (byte) 12);
                            wceVar12.R0(objO10);
                        }
                        e3oVar.g(apyVarF2, (Function0) objO10, null, c39Var, x8gVar, null, null, null, null, null, null, false, wceVar12, 3072, 0, 4068);
                        wceVar12.w(false);
                    }
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 13:
                vws vwsVar = (vws) obj5;
                Function0 function8 = (Function0) obj4;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    gfj.x((pws) vwsVar.d, function8, wceVar13, 0);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 14:
                y4t y4tVar = (y4t) obj5;
                Function1 function9 = (Function1) obj4;
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    jy9 jy9Var3 = jy9.r;
                    bpy bpyVar = new bpy(R.string.button_save);
                    boolean z3 = !y4tVar.e;
                    o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, y29.D, 0.0f, 0.0f, 13);
                    boolean zH5 = wceVar14.h(function9);
                    Object objO11 = wceVar14.o0();
                    if (zH5 || objO11 == pk5Var) {
                        objO11 = new jrr(function9, (byte) 10);
                        wceVar14.R0(objO11);
                    }
                    jy9Var3.E(bpyVar, null, (Function0) objO11, o7lVarJ0, null, z3, false, null, null, 0, 0, wceVar14, 48, 4048);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            case 15:
                tjt tjtVar = (tjt) obj5;
                Function0 function10 = (Function0) obj4;
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar15 = (wce) rk5Var15;
                if (wceVar15.t0(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    zfx.b.getClass();
                    x05 x05VarA3 = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar15, 0);
                    int iHashCode4 = Long.hashCode(wceVar15.T);
                    q2q q2qVarP4 = wceVar15.p();
                    o7l o7lVarF4 = e78.F(wceVar15, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar15.J0();
                    if (wceVar15.S) {
                        wceVar15.o(vuhVar3);
                    } else {
                        wceVar15.U0();
                    }
                    h7z.f(wceVar15, x05VarA3, ik5.g);
                    h7z.f(wceVar15, q2qVarP4, ik5.f);
                    h7z.b(wceVar15, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar15, ik5.k);
                    h7z.f(wceVar15, o7lVarF4, ik5.d);
                    rjt rjtVar = tjtVar.b;
                    rjt rjtVar2 = rjtVar.b.b.isEmpty() ? null : rjtVar;
                    if (rjtVar2 == null) {
                        wceVar15.F0(-447425318);
                        wceVar15.w(false);
                    } else {
                        wceVar15.F0(-447425317);
                        e3o e3oVar2 = e3o.c;
                        boolean zH6 = wceVar15.h(rjtVar2);
                        Object objO12 = wceVar15.o0();
                        Object obj7 = objO12;
                        if (zH6 || objO12 == pk5Var) {
                            tfg tfgVar = rjtVar2.a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                            Iterator it = tfgVar.b.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new uw2("", false, new rw2(((Number) it.next()).intValue())));
                            }
                            wceVar15.R0(arrayList);
                            obj7 = arrayList;
                        }
                        e3oVar2.k((List) obj7, null, null, qw2.XSmall, wceVar15, 27648, 6);
                        wceVar15.w(false);
                    }
                    gfj.d(tjtVar, wceVar15, 0);
                    egc.p.u(new bpy(R.string.see_all_reviews_button), null, null, null, function10, 0, 0, wceVar15, 0, 110);
                    wceVar15.w(true);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 16:
                o7l o7lVar2 = (o7l) obj5;
                bpy bpyVar2 = (bpy) obj4;
                exh exhVar = (exh) obj;
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                exhVar.getClass();
                if ((iIntValue16 & 6) == 0) {
                    iIntValue16 |= ((wce) rk5Var16).h(exhVar) ? 4 : 2;
                }
                wce wceVar16 = (wce) rk5Var16;
                if (wceVar16.t0(iIntValue16 & 1, (iIntValue16 & 19) != 18)) {
                    o7l o7lVarA = exh.a(exhVar, o7lVar2, null, 7);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode5 = Long.hashCode(wceVar16.T);
                    q2q q2qVarP5 = wceVar16.p();
                    o7l o7lVarF5 = e78.F(wceVar16, o7lVarA);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar16.J0();
                    if (wceVar16.S) {
                        wceVar16.o(vuhVar4);
                    } else {
                        wceVar16.U0();
                    }
                    h7z.f(wceVar16, mokVarC, ik5.g);
                    h7z.f(wceVar16, q2qVarP5, ik5.f);
                    h7z.b(wceVar16, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar16, ik5.k);
                    h7z.f(wceVar16, o7lVarF5, ik5.d);
                    vlf.u.y(bpyVar2, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar16, 24576, 0, 1006);
                    wceVar16.w(true);
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 17:
                return a(obj, obj2, obj3);
            case 18:
                return b(obj, obj2, obj3);
            case 19:
                return c(obj, obj2, obj3);
            case 20:
                return e(obj, obj2, obj3);
            case 21:
                return f(obj, obj2, obj3);
            case 22:
                return g(obj, obj2, obj3);
            case 23:
                return h(obj, obj2, obj3);
            case 24:
                return i(obj, obj2, obj3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return j(obj, obj2, obj3);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return k(obj, obj2, obj3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return l(obj, obj2, obj3);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return m(obj, obj2, obj3);
            default:
                o7l o7lVar3 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar3.getClass();
                wce wceVar17 = (wce) ((rk5) obj2);
                wceVar17.F0(2043106149);
                o7l o7lVarN = yg8.n(e78.p(o7lVar3, new hz6(zfj.R(p7w.f, wceVar17), b4)), ((ufx) obj5).a(wceVar17, 0).a, ((r7w) obj4).getCompose());
                wceVar17.w(false);
                return o7lVarN;
        }
    }

    public /* synthetic */ xun(jxt jxtVar, lf7 lf7Var) {
        this.b = (byte) 17;
        this.c = jxtVar;
        this.d = lf7Var;
    }

    public /* synthetic */ xun(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
