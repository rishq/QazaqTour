package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.alltrails.feature.trip.assistant.ui.TripAssistantActivity;
import com.alltrails.review.flow.ui.ReviewFlowConfig;
import com.alltrails.ui.alerts.compose.UiAlertDialogFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kjy implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kjy(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x01a5 A[LOOP:1: B:46:0x019f->B:48:0x01a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x01bd A[LOOP:2: B:50:0x01b7->B:52:0x01bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x022e A[LOOP:3: B:62:0x0228->B:64:0x022e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x024f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0252  */
    /* JADX WARN: Code duplicated, block: B:70:0x0264  */
    /* JADX WARN: Code duplicated, block: B:71:0x0268  */
    /* JADX WARN: Code duplicated, block: B:75:0x02a5 A[LOOP:4: B:73:0x029f->B:75:0x02a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x0305  */
    /* JADX WARN: Code duplicated, block: B:85:0x0309  */
    /* JADX WARN: Code duplicated, block: B:89:0x0339 A[LOOP:5: B:87:0x0333->B:89:0x0339, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x037a  */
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
        tny tnyVar;
        Object value;
        w820 w820VarU4;
        c720 c720Var;
        Object obj3;
        int i;
        ArrayList arrayListB;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        double d;
        int i2;
        Pair pair;
        Iterator it3;
        double d2;
        v820 v820Var;
        int i3;
        Pair pair2;
        Iterator it4;
        int i4;
        apy apyVar;
        apy apyVarF;
        ArrayList arrayList2;
        Iterator it5;
        hb hbVar;
        e6x e6xVar;
        Object value2;
        w820 w820VarU5;
        byte b = this.b;
        byte b2 = 23;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((elv) obj5).B((Drawable) obj4, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 1:
                lly llyVar = (lly) obj5;
                to6 to6Var = (to6) obj4;
                bjy bjyVar = (bjy) obj;
                Context context = (Context) obj2;
                boolean zH = llyVar.h();
                vf1 vf1VarK = llyVar.k();
                String str = vf1VarK != null ? vf1VarK.c : null;
                tny tnyVar2 = llyVar.w;
                if (tnyVar2 != null) {
                    long j = tnyVar2.a;
                    e2o e2oVar = llyVar.b;
                    tnyVar = new tny(uny.a(e2oVar.e((int) (j >> 32)), e2oVar.e((int) (j & 4294967295L))));
                } else {
                    tnyVar = null;
                }
                qfq.a(bjyVar, context, zH, str, tnyVar, llyVar.j, new qks(llyVar, to6Var, context, (byte) 27));
                return Unit.a;
            case 2:
                List<j3z> list = (List) obj5;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarF0 = ut3.F0(l7lVar, 16.0f);
                    x05 x05VarA = v05.a(new j42(8.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
                    vlf.u.I(new apy("Select which actions this button should perform:"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                    wceVar.F0(292702154);
                    for (j3z j3zVar : list) {
                        boolean zContains = ((List) uhlVar.getValue()).contains(j3zVar);
                        apy apyVarF2 = dpy.f(j3zVar.getName());
                        boolean zH2 = wceVar.h(uhlVar) | wceVar.j(j3zVar);
                        Object objO0 = wceVar.o0();
                        if (zH2 || objO0 == pk5Var) {
                            objO0 = new mdw((Object) j3zVar, (Object) uhlVar, (byte) 21);
                            wceVar.R0(objO0);
                        }
                        syi.p(apyVarF2, zContains, (Function1) objO0, null, wceVar, 0, 8);
                    }
                    wceVar.w(false);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 3:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                str3.getClass();
                ClipData clipDataNewPlainText = ClipData.newPlainText(str2, str3);
                clipDataNewPlainText.getClass();
                ((i31) ((uq4) obj5)).a().setPrimaryClip(clipDataNewPlainText);
                Toast.makeText((Context) obj4, "Copied", 0).show();
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                ((a5z) obj5).e((h5z) obj4, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                iaj.I((viz) obj5, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                shz.k((xiz) obj5, (o7l) obj4, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 7:
                w5x w5xVar = (w5x) obj5;
                TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wtz wtzVar = TrailDetailsFragment.A2;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    rwm.a((lxm) w5xVar.getValue(), szr.K(1262764739, wceVar2, new utz(trailDetailsFragment, (byte) 0)), wceVar2, 48);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 8:
                TrailDetailsFragment trailDetailsFragment2 = (TrailDetailsFragment) obj5;
                ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) obj4;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wtz wtzVar2 = TrailDetailsFragment.A2;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(457686870, wceVar3, new zgy(trailDetailsFragment2, hvo.u((e6x) ((p9b) trailDetailsFragment2.s0()).d, wceVar3, 0), reviewFlowConfig, HttpConstants.CR)), wceVar3, 3072, 6);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                ((tzz) obj5).a((o7l) obj4, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 10:
                ia00 ia00Var = (ia00) obj5;
                Function0 function0 = (Function0) obj4;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    jy9.r.E(new bpy(ia00Var.c), null, function0, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar4, 3120, 4080);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 11:
                ((mgl) ((u8k) obj5).c.e).k(((ViewGroup) obj4).getContext().getResources().getString(R.string.photo_exhibit_position, Integer.valueOf(((Integer) obj2).intValue() + 1), (Integer) obj));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                bti.E((rk00) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                TripAssistantActivity tripAssistantActivity = (TripAssistantActivity) obj5;
                w5x w5xVar2 = (w5x) obj4;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                int i5 = TripAssistantActivity.k;
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    xgw xgwVar = tripAssistantActivity.h;
                    if (xgwVar == null) {
                        Intrinsics.l("entryProviderInstallers");
                        throw null;
                    }
                    boolean zBooleanValue = ((Boolean) w5xVar2.getValue()).booleanValue();
                    boolean zJ = wceVar5.j(tripAssistantActivity);
                    Object objO1 = wceVar5.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new h0x(tripAssistantActivity, (byte) 23);
                        wceVar5.R0(objO1);
                    }
                    Function0 function1 = (Function0) objO1;
                    uw00 uw00VarS = tripAssistantActivity.s();
                    boolean zJ2 = wceVar5.j(uw00VarS);
                    Object objO2 = wceVar5.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        zwz zwzVar = new zwz(0, uw00VarS, uw00.class, "onHistoryClick", "onHistoryClick()V", 0, (byte) 27);
                        wceVar5.R0(zwzVar);
                        objO2 = zwzVar;
                    }
                    Function0 function2 = (Function0) ((dfh) objO2);
                    uw00 uw00VarS2 = tripAssistantActivity.s();
                    boolean zJ3 = wceVar5.j(uw00VarS2);
                    Object objO3 = wceVar5.o0();
                    if (zJ3 || objO3 == pk5Var) {
                        zwz zwzVar2 = new zwz(0, uw00VarS2, uw00.class, "onResultCancelClick", "onResultCancelClick()V", 0, (byte) 28);
                        wceVar5.R0(zwzVar2);
                        objO3 = zwzVar2;
                    }
                    Function0 function3 = (Function0) ((dfh) objO3);
                    uw00 uw00VarS3 = tripAssistantActivity.s();
                    boolean zJ4 = wceVar5.j(uw00VarS3);
                    Object objO4 = wceVar5.o0();
                    if (zJ4 || objO4 == pk5Var) {
                        zwz zwzVar3 = new zwz(0, uw00VarS3, uw00.class, "onIntakeShown", "onIntakeShown()V", 0, (byte) 29);
                        wceVar5.R0(zwzVar3);
                        objO4 = zwzVar3;
                    }
                    Function0 function4 = (Function0) ((dfh) objO4);
                    uwl uwlVar = tripAssistantActivity.e;
                    if (uwlVar == null) {
                        Intrinsics.l("navigator");
                        throw null;
                    }
                    thj.y(xgwVar, zBooleanValue, function1, function2, null, function3, function4, uwlVar, wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 14:
                uwl uwlVar2 = (uwl) obj5;
                Set set = (Set) obj4;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    gfj.Q(uwlVar2, set, phw.d(l7lVar, 1.0f), wceVar6, 384);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 15:
                z710 z710Var = (z710) obj5;
                UiAlertDialogFragment uiAlertDialogFragment = (UiAlertDialogFragment) obj4;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    apy apyVarF3 = dpy.f(z710Var.d);
                    boolean zJ5 = wceVar7.j(uiAlertDialogFragment) | wceVar7.j(z710Var);
                    Object objO5 = wceVar7.o0();
                    if (zJ5 || objO5 == pk5Var) {
                        objO5 = new hny(uiAlertDialogFragment, z710Var, b2);
                        wceVar7.R0(objO5);
                    }
                    jy9Var.E(apyVarF3, null, (Function0) objO5, null, null, false, false, null, null, 0, 0, wceVar7, 48, 4088);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                waj.l((ycp) obj5, (Function0) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                tsi.x((v030) obj5, (Function0) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                szi.v((np10) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                szi.x((xm10) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                szi.w((tp10) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                uhl uhlVar2 = (uhl) obj5;
                uhl uhlVar3 = (uhl) obj4;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    boolean zBooleanValue2 = ((Boolean) uhlVar2.getValue()).booleanValue();
                    Object objO6 = wceVar8.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new b000(uhlVar2, (byte) 12);
                        wceVar8.R0(objO6);
                    }
                    k71.a(zBooleanValue2, (Function0) objO6, phw.i(phw.e(l7lVar, 1.0f), 0.0f, 750.0f, 1), 0L, null, null, szr.K(-1844594944, wceVar8, new x9w(uhlVar3, uhlVar2, (byte) 17)), wceVar8, 1573296, 56);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                mcj.l((hb) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                v820 v820Var2 = (v820) obj5;
                th3 th3Var = (th3) obj4;
                Integer num = (Integer) obj;
                num.getClass();
                e13 e13Var = (e13) obj2;
                e13Var.getClass();
                v820Var2.getClass();
                kmu kmuVar = v820Var2.e;
                b6x b6xVar = v820Var2.c;
                b6xVar.getClass();
                e6x e6xVar2 = b6xVar.c;
                do {
                    value = e6xVar2.getValue();
                    ((w820) b6xVar.U4()).getClass();
                    w820VarU4 = v820Var2.U4();
                    kmuVar.getClass();
                    w820VarU4.getClass();
                } while (!e6xVar2.k(value, w820.c(w820VarU4, null, null, null, null, false, 0, num, null, null, null, 959)));
                pyi pyiVar = (pyi) CollectionsKt.firstOrNull(v820Var2.v.b.b());
                if (pyiVar != null && (c720Var = (c720) pyiVar.b()) != null) {
                    vok vokVarK = v820Var2.i.k();
                    pdg pdgVar = v820Var2.j;
                    vokVarK.getClass();
                    pdgVar.getClass();
                    boolean z = e13Var instanceof d13;
                    if (!z) {
                        if (e13Var instanceof c13) {
                            c13 c13Var = (c13) e13Var;
                            arrayListB = c720Var.b(c13Var.a, c13Var.b);
                        } else if (e13Var instanceof b13) {
                            b13 b13Var = (b13) e13Var;
                            int i6 = b13Var.a;
                            int i7 = b13Var.b;
                            int i8 = b13Var.c;
                            ArrayList arrayList3 = c720Var.a;
                            obj3 = null;
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj6 : arrayList3) {
                                a720 a720Var = (a720) obj6;
                                if (i6 == a720Var.b && i7 == a720Var.c && i8 == a720Var.d) {
                                    arrayList4.add(obj6);
                                }
                            }
                            i = 0;
                            arrayListB = arrayList4;
                            List listV0 = CollectionsKt.v0(CollectionsKt.A0(arrayListB));
                            arrayList = new ArrayList();
                            it = listV0.iterator();
                            while (it.hasNext()) {
                                oz4.w(arrayList, ((a720) it.next()).e);
                            }
                            it2 = arrayList.iterator();
                            d = 0.0d;
                            while (it2.hasNext()) {
                                d += ((n720) it2.next()).f.b;
                            }
                            i2 = dfr.a[vokVarK.ordinal()];
                            if (i2 == 1) {
                                pair = new Pair(new w3l(n3l.j(d)), Integer.valueOf(R.string.distance_miles_label));
                            } else if (i2 == 2) {
                                pair = new Pair(new xih(n3l.i(d)), Integer.valueOf(R.string.distance_kilometers_label));
                            } else {
                                k530.a();
                            }
                            e5x e5xVar = new e5x(Integer.valueOf(((Number) pair.c).intValue()), e8x.a((lb10) pair.b));
                            d2 = 0.0d;
                            for (it3 = arrayList.iterator(); it3.hasNext(); it3 = it3) {
                                d2 += ((n720) it3.next()).f.d;
                                v820Var2 = v820Var2;
                            }
                            v820Var = v820Var2;
                            i3 = dfr.a[vokVarK.ordinal()];
                            if (i3 == 1) {
                                pair2 = new Pair(new lqc(n3l.h(d2)), Integer.valueOf(R.string.elevation_feet_label));
                            } else if (i3 == 2) {
                                pair2 = new Pair(new n3l(d2), Integer.valueOf(R.string.elevation_meters_label));
                            } else {
                                k530.a();
                            }
                            e5x e5xVar2 = new e5x(Integer.valueOf(((Number) pair2.c).intValue()), e8x.b((lb10) pair2.b));
                            vu9 vu9Var = wu9.c;
                            it4 = arrayList.iterator();
                            i4 = i;
                            while (it4.hasNext()) {
                                i4 += ((n720) it4.next()).f.h;
                            }
                            o1g o1gVarC = e8x.c(bb20.G0(i4, cv9.SECONDS));
                            g5x g5xVar = new g5x(o1gVarC.a, o1gVarC.b);
                            k5x[] k5xVarArr = new k5x[3];
                            k5xVarArr[i] = e5xVar;
                            k5xVarArr[1] = e5xVar2;
                            k5xVarArr[2] = g5xVar;
                            tfg tfgVarH = isg.H(k5xVarArr);
                            DateTimeFormatter dateTimeFormatter = ggr.a;
                            if (z) {
                                apyVarF = dpy.f(String.valueOf(((d13) e13Var).a));
                            } else {
                                if (e13Var instanceof c13) {
                                    c13 c13Var2 = (c13) e13Var;
                                    String str4 = ggr.a.format(LocalDate.of(c13Var2.a, c13Var2.b, 1));
                                    str4.getClass();
                                    apyVar = new apy(str4);
                                } else if (!(e13Var instanceof b13)) {
                                    b13 b13Var2 = (b13) e13Var;
                                    String str5 = ggr.b.format(LocalDate.of(b13Var2.a, b13Var2.b, b13Var2.c));
                                    str5.getClass();
                                    apyVar = new apy(str5);
                                } else {
                                    k530.a();
                                }
                                apyVarF = apyVar;
                            }
                            arrayList2 = new ArrayList(jz4.q(10, arrayList));
                            it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                arrayList2.add(mwr.P((n720) it5.next(), vokVarK, pdgVar));
                            }
                            hbVar = new hb(isg.c0(arrayList2), tfgVarH, apyVarF);
                            b6xVar.getClass();
                            e6xVar = b6xVar.c;
                            do {
                                value2 = e6xVar.getValue();
                                ((w820) b6xVar.U4()).getClass();
                                w820VarU5 = v820Var.U4();
                                kmuVar.getClass();
                            } while (!e6xVar.k(value2, kmu.k(w820VarU5, hbVar)));
                            th3Var.c();
                        } else {
                            obj3 = null;
                            k530.a();
                        }
                        return obj3;
                    }
                    arrayListB = c720Var.a(((d13) e13Var).a);
                    obj3 = null;
                    i = 0;
                    List listV1 = CollectionsKt.v0(CollectionsKt.A0(arrayListB));
                    arrayList = new ArrayList();
                    it = listV1.iterator();
                    while (it.hasNext()) {
                        oz4.w(arrayList, ((a720) it.next()).e);
                    }
                    it2 = arrayList.iterator();
                    d = 0.0d;
                    while (it2.hasNext()) {
                        d += ((n720) it2.next()).f.b;
                    }
                    i2 = dfr.a[vokVarK.ordinal()];
                    if (i2 == 1) {
                        if (i2 == 2) {
                            pair = new Pair(new xih(n3l.i(d)), Integer.valueOf(R.string.distance_kilometers_label));
                        } else {
                            k530.a();
                        }
                        return obj3;
                    }
                    pair = new Pair(new w3l(n3l.j(d)), Integer.valueOf(R.string.distance_miles_label));
                    e5x e5xVar3 = new e5x(Integer.valueOf(((Number) pair.c).intValue()), e8x.a((lb10) pair.b));
                    d2 = 0.0d;
                    while (it3.hasNext()) {
                        d2 += ((n720) it3.next()).f.d;
                        v820Var2 = v820Var2;
                    }
                    v820Var = v820Var2;
                    i3 = dfr.a[vokVarK.ordinal()];
                    if (i3 == 1) {
                        if (i3 == 2) {
                            pair2 = new Pair(new n3l(d2), Integer.valueOf(R.string.elevation_meters_label));
                        } else {
                            k530.a();
                        }
                        return obj3;
                    }
                    pair2 = new Pair(new lqc(n3l.h(d2)), Integer.valueOf(R.string.elevation_feet_label));
                    e5x e5xVar4 = new e5x(Integer.valueOf(((Number) pair2.c).intValue()), e8x.b((lb10) pair2.b));
                    vu9 vu9Var2 = wu9.c;
                    it4 = arrayList.iterator();
                    i4 = i;
                    while (it4.hasNext()) {
                        i4 += ((n720) it4.next()).f.h;
                    }
                    o1g o1gVarC2 = e8x.c(bb20.G0(i4, cv9.SECONDS));
                    g5x g5xVar2 = new g5x(o1gVarC2.a, o1gVarC2.b);
                    k5x[] k5xVarArr2 = new k5x[3];
                    k5xVarArr2[i] = e5xVar3;
                    k5xVarArr2[1] = e5xVar4;
                    k5xVarArr2[2] = g5xVar2;
                    tfg tfgVarH2 = isg.H(k5xVarArr2);
                    DateTimeFormatter dateTimeFormatter2 = ggr.a;
                    if (z) {
                        apyVarF = dpy.f(String.valueOf(((d13) e13Var).a));
                    } else {
                        if (e13Var instanceof c13) {
                            c13 c13Var3 = (c13) e13Var;
                            String str6 = ggr.a.format(LocalDate.of(c13Var3.a, c13Var3.b, 1));
                            str6.getClass();
                            apyVar = new apy(str6);
                        } else {
                            if (!(e13Var instanceof b13)) {
                                k530.a();
                                return obj3;
                            }
                            b13 b13Var3 = (b13) e13Var;
                            String str7 = ggr.b.format(LocalDate.of(b13Var3.a, b13Var3.b, b13Var3.c));
                            str7.getClass();
                            apyVar = new apy(str7);
                        }
                        apyVarF = apyVar;
                    }
                    arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        arrayList2.add(mwr.P((n720) it5.next(), vokVarK, pdgVar));
                    }
                    hbVar = new hb(isg.c0(arrayList2), tfgVarH2, apyVarF);
                    b6xVar.getClass();
                    e6xVar = b6xVar.c;
                    do {
                        value2 = e6xVar.getValue();
                        ((w820) b6xVar.U4()).getClass();
                        w820VarU5 = v820Var.U4();
                        kmuVar.getClass();
                    } while (!e6xVar.k(value2, kmu.k(w820VarU5, hbVar)));
                    th3Var.c();
                }
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                ((pe20) obj5).e((xe20) obj4, (rk5) obj, p45.i0(57));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                d3j.u((Float) obj5, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                ghj.F((fdi) obj5, (Function0) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                thj.z((String) obj5, (ArrayList) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                t2j.N((lz20) obj5, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                t2j.o((xxq) obj5, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ kjy(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
