package defpackage;

import android.graphics.Bitmap;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g71 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ g71(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0555  */
    /* JADX WARN: Code duplicated, block: B:184:0x06b4  */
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
        float fMin;
        float fMin2;
        String string;
        byte b = this.b;
        float fMin3 = 0.0f;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                qug qugVar = (qug) obj;
                qug qugVar2 = (qug) obj2;
                int i = qugVar2.a;
                int i2 = qugVar2.d;
                int i3 = qugVar2.c;
                int i4 = qugVar2.b;
                int i5 = qugVar.c;
                int i6 = qugVar.b;
                int i7 = qugVar.d;
                int i8 = qugVar.a;
                if (i >= i5) {
                    fMin = 0.0f;
                } else if (i3 <= i8) {
                    fMin = 1.0f;
                } else if (qugVar2.g() == 0) {
                    fMin = 0.0f;
                } else {
                    fMin = (((Math.min(qugVar.c, i3) + Math.max(i8, i)) / 2) - i) / qugVar2.g();
                }
                if (i4 < i7) {
                    if (i2 <= i6) {
                        fMin3 = 1.0f;
                    } else if (qugVar2.b() != 0) {
                        fMin3 = (((Math.min(i7, i2) + Math.max(i6, i4)) / 2) - i4) / qugVar2.b();
                    }
                }
                uhlVar.setValue(new fo00(go00.a(fMin, fMin3)));
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    apy apyVar = new apy("Cancel");
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new k9(uhlVar, (byte) 15);
                        wceVar.R0(objO0);
                    }
                    jy9Var.E(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 432, 4088);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    zfx.b.getClass();
                    vlfVar.I(dpy.f(uq50.d0(wceVar2, ((Boolean) uhlVar.getValue()).booleanValue() ? R.string.explore_filter_chip_less : R.string.explore_filter_chip_more)), ut3.G0(l7lVar, y29.E, y29.D), new uhy(3), null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1016);
                } else {
                    wceVar2.w0();
                }
                break;
            case 3:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    w6d w6dVar = (w6d) uhlVar.getValue();
                    int i9 = w6d.e;
                    gn1.n(w6dVar, wceVar3, 8);
                } else {
                    wceVar3.w0();
                }
                break;
            case 4:
                qug qugVar3 = (qug) obj;
                qug qugVar4 = (qug) obj2;
                qugVar3.getClass();
                qugVar4.getClass();
                int i10 = qugVar4.a;
                int i11 = qugVar4.d;
                int i12 = qugVar4.c;
                int i13 = qugVar4.b;
                int i14 = qugVar3.c;
                int i15 = qugVar3.b;
                int i16 = qugVar3.d;
                int i17 = qugVar3.a;
                if (i10 >= i14) {
                    fMin2 = 0.0f;
                } else if (i12 <= i17) {
                    fMin2 = 1.0f;
                } else if (qugVar4.g() == 0) {
                    fMin2 = 0.0f;
                } else {
                    fMin2 = (((Math.min(i14, i12) + Math.max(i17, i10)) / 2) - i10) / qugVar4.g();
                }
                if (i13 < i16) {
                    if (i11 <= i15) {
                        fMin3 = 1.0f;
                    } else if (qugVar4.b() != 0) {
                        fMin3 = (((Math.min(i16, i11) + Math.max(i15, i13)) / 2) - i13) / qugVar4.b();
                    }
                }
                uhlVar.setValue(new fo00(go00.a(fMin2, fMin3)));
                break;
            case 5:
                Bitmap bitmap = (Bitmap) obj;
                Integer num = (Integer) obj2;
                num.getClass();
                bitmap.getClass();
                LinkedHashMap linkedHashMapN = sjk.n((Map) uhlVar.getValue());
                linkedHashMapN.put(num, bitmap);
                uhlVar.setValue(linkedHashMapN);
                break;
            case 6:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    o7l o7lVarF0 = ut3.F0(l7lVar, 16.0f);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar4, mokVarC, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar4, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar4, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar4, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar4, o7lVarF, wa1Var4);
                    o7l o7lVarF1 = ut3.F0(phw.e(l7lVar, 1.0f), 16.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.p, wceVar4, 48);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, o7lVarF1);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA, wa1Var);
                    h7z.f(wceVar4, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar4, wa1Var3, wceVar4, qa0Var);
                    h7z.f(wceVar4, o7lVarF2, wa1Var4);
                    vlf vlfVar2 = vlf.u;
                    vlfVar2.y(new apy("License"), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar4, 24576, 0, 1006);
                    e78.d(wceVar4, phw.g(l7lVar, 16.0f));
                    String str = "";
                    String str2 = ((ufn) uhlVar.getValue()) != null ? "MIT" : "";
                    ufn ufnVar = (ufn) uhlVar.getValue();
                    if (ufnVar != null && (string = ufnVar.a.toString()) != null) {
                        str = string;
                    }
                    vlfVar2.C(new apy(str2), tiy.Size300, null, null, null, null, 0, 0, null, wceVar4, 48, 0, 1020);
                    e78.d(wceVar4, phw.g(l7lVar, 16.0f));
                    ea1 ea1Var = (ea1) wceVar4.n(lm5.s);
                    jy9 jy9Var2 = jy9.r;
                    apy apyVar2 = new apy("View License");
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    boolean zJ = wceVar4.j(ea1Var) | wceVar4.h(str);
                    Object objO1 = wceVar4.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new nam(ea1Var, str, (byte) 18);
                        wceVar4.R0(objO1);
                    }
                    jy9Var2.E(apyVar2, null, (Function0) objO1, o7lVarE, null, false, false, null, null, 0, 0, wceVar4, 3120, 4080);
                    e78.d(wceVar4, phw.g(l7lVar, 8.0f));
                    apy apyVar3 = new apy("Dismiss");
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    boolean zH = wceVar4.h(uhlVar);
                    Object objO2 = wceVar4.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = new dmf(uhlVar, (byte) 27);
                        wceVar4.R0(objO2);
                    }
                    jy9Var2.y(apyVar3, null, (Function0) objO2, o7lVarE2, null, false, false, null, null, 0, 0, wceVar4, 3120, 4080);
                    wceVar4.w(true);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                break;
            case 7:
                j7i j7iVar = (j7i) obj2;
                ((l8i) obj).getClass();
                j7iVar.getClass();
                uhlVar.setValue(Boolean.valueOf(j7iVar == j7i.ON_RESUME));
                break;
            case 8:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    vlf vlfVar3 = vlf.j;
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    fx8 fx8Var = fx8.G;
                    String strD0 = uq50.d0(wceVar5, R.string.overflow_menu_button_content_description);
                    String strD1 = uq50.d0(wceVar5, R.string.overflow_menu_button_on_click_label);
                    a8g a8gVar = a8g.SMALL;
                    y7g y7gVar = y7g.b;
                    Object objO3 = wceVar5.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new vyp(uhlVar, (byte) 5);
                        wceVar5.R0(objO3);
                    }
                    vlfVar3.x(fx8Var, strD0, strD1, null, false, a8gVar, null, y7gVar, (Function0) objO3, wceVar5, 113442816, 88);
                } else {
                    wceVar5.w0();
                }
                break;
            case 9:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                cv5 cv5Var = RecordingDetailFragment.P;
                vlf vlfVar4 = vlf.u;
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar6, 0);
                    int iHashCode3 = Long.hashCode(wceVar6.T);
                    q2q q2qVarP3 = wceVar6.p();
                    o7l o7lVarF3 = e78.F(wceVar6, o7lVarE3);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar2);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, x05VarA2, ik5.g);
                    h7z.f(wceVar6, q2qVarP3, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF3, ik5.d);
                    wceVar6.F0(2077711663);
                    for (tu tuVar : ((ecs) uhlVar.getValue()).A) {
                        o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                        idu iduVarA = hdu.a(al6.b, jy9.l, wceVar6, 0);
                        int iHashCode4 = Long.hashCode(wceVar6.T);
                        q2q q2qVarP4 = wceVar6.p();
                        o7l o7lVarF4 = e78.F(wceVar6, o7lVarE4);
                        jk5.j0.getClass();
                        vuh vuhVar3 = ik5.b;
                        wceVar6.J0();
                        if (wceVar6.S) {
                            wceVar6.o(vuhVar3);
                        } else {
                            wceVar6.U0();
                        }
                        h7z.f(wceVar6, iduVarA, ik5.g);
                        h7z.f(wceVar6, q2qVarP4, ik5.f);
                        h7z.b(wceVar6, Integer.valueOf(iHashCode4), ik5.j);
                        h7z.e(wceVar6, ik5.k);
                        h7z.f(wceVar6, o7lVarF4, ik5.d);
                        wceVar6.F0(-557791914);
                        tf1 tf1Var = new tf1();
                        tf1Var.h(vlf.T(viy.Size200, wceVar6));
                        tf1Var.e(tuVar.a.c(wceVar6, 0) + ServerSentEventKt.SPACE);
                        tf1Var.h(vlf.T(uiy.Size200, wceVar6));
                        wceVar6.F0(-557779568);
                        tfg tfgVar = tuVar.b;
                        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                        Iterator it = tfgVar.b.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((cpy) it.next()).c(wceVar6, 0));
                        }
                        wceVar6.w(false);
                        tf1Var.e(CollectionsKt.b0(arrayList, ", ", null, null, null, 62));
                        vf1 vf1VarI = tf1Var.i();
                        wceVar6.w(false);
                        vlfVar4.I(new toy(vf1VarI), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                        wceVar6.w(true);
                    }
                    wceVar6.w(false);
                    wceVar6.w(true);
                } else {
                    wceVar6.w0();
                }
                break;
            case 10:
                Integer num2 = (Integer) obj;
                num2.getClass();
                Integer num3 = (Integer) obj2;
                num3.getClass();
                ((Function2) uhlVar.getValue()).invoke(num2, num3);
                break;
            case 11:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    vlf vlfVar5 = vlf.j;
                    o7l o7lVarF5 = ut3.F0(l7lVar, 4.0f);
                    String strResolve = l8.TextFieldPasswordToggle.resolve(wceVar7, 6);
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    ex8 ex8Var = ex8.H;
                    e9g e9gVar = ((Boolean) uhlVar.getValue()).booleanValue() ? a9g.b : c9g.b;
                    String strResolve2 = l8.TextFieldPasswordToggleAction.resolve(wceVar7, 6);
                    boolean zH2 = wceVar7.h(uhlVar);
                    Object objO4 = wceVar7.o0();
                    if (zH2 || objO4 == pk5Var) {
                        objO4 = new kmt(uhlVar, (byte) 20);
                        wceVar7.R0(objO4);
                    }
                    vlfVar5.x(ex8Var, strResolve, strResolve2, o7lVarF5, false, null, e9gVar, null, (Function0) objO4, wceVar7, 3072, SyslogConstants.LOG_LOCAL6);
                } else {
                    wceVar7.w0();
                }
                break;
            case 12:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    vlf vlfVar6 = vlf.j;
                    w8g w8gVar = new w8g(R.drawable.ic_share);
                    a8g a8gVar2 = a8g.SMALL;
                    String strD2 = uq50.d0(wceVar8, R.string.button_share_click_label);
                    String strD3 = uq50.d0(wceVar8, R.string.button_share_content_description);
                    Object objO5 = wceVar8.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new b000(uhlVar, (byte) 14);
                        wceVar8.R0(objO5);
                    }
                    vlfVar6.x(w8gVar, strD3, strD2, l7l.b, false, a8gVar2, null, null, (Function0) objO5, wceVar8, 100859904, 208);
                } else {
                    wceVar8.w0();
                }
                break;
            default:
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    vlf vlfVar7 = vlf.j;
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    fx8 fx8Var2 = fx8.F;
                    a8g a8gVar3 = a8g.SMALL;
                    String strD4 = uq50.d0(wceVar9, R.string.overflow_menu_button_on_click_label);
                    String strD5 = uq50.d0(wceVar9, R.string.overflow_menu_button_content_description);
                    Object objO6 = wceVar9.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new b000(uhlVar, HttpConstants.CR);
                        wceVar9.R0(objO6);
                    }
                    vlfVar7.x(fx8Var2, strD5, strD4, l7l.b, false, a8gVar3, null, null, (Function0) objO6, wceVar9, 100859904, 208);
                } else {
                    wceVar9.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ g71(uhl uhlVar, byte b, boolean z) {
        this.b = b;
        this.c = uhlVar;
    }
}
