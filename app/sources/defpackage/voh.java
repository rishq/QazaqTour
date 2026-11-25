package defpackage;

import android.app.DatePickerDialog;
import android.net.Uri;
import android.text.format.DateFormat;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.foundation.b;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.record.liveshare.LiveShareSettingsFragment;
import com.alltrails.shared.premium.upsell.ui.embedded.e;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.a;
import com.mapbox.geojson.Point;
import io.netty.handler.codec.http.HttpConstants;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class voh implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ voh(gh5 gh5Var, r7w r7wVar) {
        this.b = HttpConstants.CR;
        this.d = gh5Var;
        this.c = r7wVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b;
        byte b2 = this.b;
        byte b3 = 20;
        pk5 pk5Var = qk5.a;
        byte b4 = 9;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                Point point = (Point) obj;
                ((Boolean) obj2).getClass();
                point.getClass();
                ((uhl) obj3).setValue(point);
                ((xfy) obj4).c(tsi.Q(point));
                return Unit.a;
            case 1:
                uhl uhlVar = (uhl) obj3;
                pph pphVar = (pph) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    mok mokVarC = rj3.c(jy9.j, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    j740.g(((Boolean) uhlVar.getValue()).booleanValue(), l7lVar, bpa.f(null, 3), bpa.g(uq50.o0(0, 200, null, 5), 2), null, szr.K(-1947165065, wceVar, new ay2(uhlVar, (byte) 1)), wceVar, 200112, 16);
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    j210 j210VarO0 = uq50.o0(0, 200, null, 5);
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        b = 6;
                        objO0 = new z9((byte) 6);
                        wceVar.R0(objO0);
                    } else {
                        b = 6;
                    }
                    ipa ipaVarO = bpa.o(j210VarO0, (Function1) objO0);
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new z9(b);
                        wceVar.R0(objO1);
                    }
                    w1b w1bVarT = bpa.t(1, (Function1) objO1);
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new alg((byte) 16);
                        wceVar.R0(objO2);
                    }
                    j740.g(zBooleanValue, b.c(l7lVar, false, null, null, (Function0) objO2, 14), ipaVarO, w1bVarT, null, szr.K(-628137888, wceVar, new sbe(pphVar, uhlVar, b4)), wceVar, 199680, 16);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                z0v.r((Uri) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                ith ithVar = (ith) obj4;
                Function0 function0 = (Function0) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (!wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wceVar2.w0();
                } else if (ithVar.g()) {
                    wceVar2.F0(-604458909);
                    hj30.r(ithVar, null, function0, wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(-604359926);
                    wceVar2.w(false);
                }
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                ((fb20) obj4).l((Function0) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 5:
                b5f b5fVar = (b5f) obj4;
                i42 i42Var = (i42) obj3;
                j39 j39Var = (j39) obj;
                b96 b96Var = (b96) obj2;
                if (b96.h(b96Var.a) == Integer.MAX_VALUE) {
                    jmg.a("LazyVerticalGrid's width should be bound by parent.");
                }
                int iH = b96.h(b96Var.a);
                int iN = j39Var.N(i42Var.c());
                int i = b5fVar.a;
                int i2 = iH - ((i - 1) * iN);
                int i3 = i2 / i;
                int i4 = i2 % i;
                ArrayList arrayList = new ArrayList(i);
                int i5 = 0;
                while (i5 < i) {
                    arrayList.add(Integer.valueOf((i5 < i4 ? 1 : 0) + i3));
                    i5++;
                }
                int[] iArrL0 = CollectionsKt.L0(arrayList);
                int[] iArr = new int[iArrL0.length];
                i42Var.f(j39Var, iH, iArrL0, huh.Ltr, iArr);
                return new anc(iArrL0, iArr, b3);
            case 6:
                return ((lzh) obj3).a(new mzh((izh) obj4, (fhx) obj), ((b96) obj2).a);
            case 7:
                ((Integer) obj2).getClass();
                coj.n((w5x) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                p9q.m((s320) obj4, (String) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                ((evg) obj4).x((o7l) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                tqi.a((z110) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                gti gtiVar = (gti) obj4;
                Function0 function1 = (Function0) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    wq60.l(gtiVar.a, function1, null, null, wceVar3, 0, 12);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 12:
                final LiveShareSettingsFragment liveShareSettingsFragment = (LiveShareSettingsFragment) obj4;
                final w5x w5xVar = (w5x) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    mwi mwiVar = (mwi) w5xVar.getValue();
                    boolean zJ = wceVar4.j(liveShareSettingsFragment) | wceVar4.h(w5xVar);
                    Object objO3 = wceVar4.o0();
                    if (zJ || objO3 == pk5Var) {
                        final byte b5 = 0;
                        objO3 = new Function0() { // from class: jwi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b6 = b5;
                                w5x w5xVar2 = w5xVar;
                                LiveShareSettingsFragment liveShareSettingsFragment2 = liveShareSettingsFragment;
                                switch (b6) {
                                    case 0:
                                        ZonedDateTime zonedDateTime = ((mwi) w5xVar2.getValue()).n;
                                        DatePickerDialog datePickerDialog = new DatePickerDialog(liveShareSettingsFragment2.requireContext(), new as6(liveShareSettingsFragment2, (byte) 2), zonedDateTime.getYear(), zonedDateTime.getMonthValue() - 1, zonedDateTime.getDayOfMonth());
                                        datePickerDialog.getDatePicker().setMinDate(new Date().getTime());
                                        datePickerDialog.show();
                                        break;
                                    default:
                                        int i6 = ((mwi) w5xVar2.getValue()).k;
                                        int i7 = ((mwi) w5xVar2.getValue()).l;
                                        boolean zIs24HourFormat = DateFormat.is24HourFormat(liveShareSettingsFragment2.getContext());
                                        a aVar = new a();
                                        aVar.c(zIs24HourFormat ? 1 : 0);
                                        aVar.a(i6);
                                        aVar.b(i7);
                                        MaterialTimePicker materialTimePickerE0 = MaterialTimePicker.e0(aVar);
                                        materialTimePickerE0.r.add(new eu(liveShareSettingsFragment2, materialTimePickerE0, (byte) 9));
                                        materialTimePickerE0.b0(liveShareSettingsFragment2.requireActivity().getSupportFragmentManager(), "TimePicker");
                                        ln1.f0(vbh.B(materialTimePickerE0.getLifecycle()), null, null, new h2f(materialTimePickerE0, null, (byte) 26), 3);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar4.R0(objO3);
                    }
                    Function0 function2 = (Function0) objO3;
                    boolean zJ2 = wceVar4.j(liveShareSettingsFragment) | wceVar4.h(w5xVar);
                    Object objO4 = wceVar4.o0();
                    if (zJ2 || objO4 == pk5Var) {
                        final byte b6 = 1;
                        objO4 = new Function0() { // from class: jwi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b7 = b6;
                                w5x w5xVar2 = w5xVar;
                                LiveShareSettingsFragment liveShareSettingsFragment2 = liveShareSettingsFragment;
                                switch (b7) {
                                    case 0:
                                        ZonedDateTime zonedDateTime = ((mwi) w5xVar2.getValue()).n;
                                        DatePickerDialog datePickerDialog = new DatePickerDialog(liveShareSettingsFragment2.requireContext(), new as6(liveShareSettingsFragment2, (byte) 2), zonedDateTime.getYear(), zonedDateTime.getMonthValue() - 1, zonedDateTime.getDayOfMonth());
                                        datePickerDialog.getDatePicker().setMinDate(new Date().getTime());
                                        datePickerDialog.show();
                                        break;
                                    default:
                                        int i6 = ((mwi) w5xVar2.getValue()).k;
                                        int i7 = ((mwi) w5xVar2.getValue()).l;
                                        boolean zIs24HourFormat = DateFormat.is24HourFormat(liveShareSettingsFragment2.getContext());
                                        a aVar = new a();
                                        aVar.c(zIs24HourFormat ? 1 : 0);
                                        aVar.a(i6);
                                        aVar.b(i7);
                                        MaterialTimePicker materialTimePickerE0 = MaterialTimePicker.e0(aVar);
                                        materialTimePickerE0.r.add(new eu(liveShareSettingsFragment2, materialTimePickerE0, (byte) 9));
                                        materialTimePickerE0.b0(liveShareSettingsFragment2.requireActivity().getSupportFragmentManager(), "TimePicker");
                                        ln1.f0(vbh.B(materialTimePickerE0.getLifecycle()), null, null, new h2f(materialTimePickerE0, null, (byte) 26), 3);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar4.R0(objO4);
                    }
                    Function0 function3 = (Function0) objO4;
                    rwi rwiVarT = liveShareSettingsFragment.T();
                    boolean zJ3 = wceVar4.j(rwiVarT);
                    Object objO5 = wceVar4.o0();
                    if (zJ3 || objO5 == pk5Var) {
                        xef xefVar = new xef(1, rwiVarT, rwi.class, "dispatch", "dispatch(Lcom/alltrails/infra/mvi/redux/BaseAction;)V", 0, (byte) 27);
                        wceVar4.R0(xefVar);
                        objO5 = xefVar;
                    }
                    lwi.i(mwiVar, function2, function3, (Function1) ((dfh) objO5), wceVar4, 0, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 13:
                fhx fhxVar = (fhx) obj;
                b96 b96Var2 = (b96) obj2;
                fhxVar.getClass();
                jdq jdqVarS = ((znk) fhxVar.j(hhx.Placement, new gh5(true, -501963201, new c51(ln1.i0(fhxVar, b96Var2.a, (gh5) obj4), (r7w) obj3))).get(0)).S(b96Var2.a);
                return ook.w0(fhxVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 17));
            case 14:
                ((Integer) obj2).getClass();
                egj.j((fgj) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 15:
                xrj xrjVar = (xrj) obj4;
                bsj bsjVar = (bsj) obj3;
                ImageView imageView = (ImageView) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                imageView.getClass();
                ksj ksjVar = xrjVar.e;
                jsj jsjVar = (jsj) CollectionsKt.W(iIntValue5, ksjVar.h);
                if (jsjVar != null) {
                    if (!xrjVar.l || (ksjVar.h.size() <= 1 && ksjVar.u == isj.Failure)) {
                        jsjVar = ksjVar.i;
                    }
                    oy2.R(imageView, new String[]{jsjVar.a}, null, null, null, new xfi(xrjVar, bsjVar, b4), new eej(0, xrjVar, xrj.class, "onPhotoLoadFailure", "onPhotoLoadFailure()V", 0, (byte) 4), null, jsjVar.b, null, ksjVar.b, 1438);
                }
                return Unit.a;
            case 16:
                ((mgl) ((u8k) obj4).c.e).k(((ViewGroup) obj3).getContext().getResources().getString(R.string.photo_exhibit_position, Integer.valueOf(((Integer) obj2).intValue() + 1), (Integer) obj));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                ((ldk) obj4).e((wdk) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 18:
                a1o a1oVar = (a1o) obj4;
                Function1 function4 = (Function1) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    boolean zH = wceVar5.h(function4);
                    Object objO6 = wceVar5.o0();
                    if (zH || objO6 == pk5Var) {
                        objO6 = new fsf(function4, (byte) 25);
                        wceVar5.R0(objO6);
                    }
                    a1o a1oVar2 = a1o.c;
                    swi.d(a1oVar, (Function0) objO6, wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 19:
                mex mexVar = (mex) obj4;
                Function1 function5 = (Function1) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    boolean zH2 = wceVar6.h(function5);
                    Object objO7 = wceVar6.o0();
                    if (zH2 || objO7 == pk5Var) {
                        objO7 = new fsf(function5, (byte) 26);
                        wceVar6.R0(objO7);
                    }
                    Function0 function6 = (Function0) objO7;
                    boolean zH3 = wceVar6.h(function5);
                    Object objO8 = wceVar6.o0();
                    if (zH3 || objO8 == pk5Var) {
                        objO8 = new fsf(function5, (byte) 27);
                        wceVar6.R0(objO8);
                    }
                    mex mexVar2 = mex.c;
                    zfj.r(mexVar, function6, (Function0) objO8, wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 20:
                q510 q510Var = (q510) obj4;
                gh5 gh5Var = (gh5) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    wmy.a(q510Var.i, szr.K(905505767, wceVar7, new ux(gh5Var, b3)), wceVar7, 48);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                ((isk) obj4).e((tsk) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                x9j.b((lsk) obj4, (Function1) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                qej.d((zvs) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                tfg tfgVar = (tfg) obj4;
                dlo dloVar = (dlo) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    tsi.g(tfgVar, dloVar, jy9.p, null, wceVar8, 384, 8);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                x8g x8gVar = (x8g) obj4;
                e9g e9gVar = (e9g) obj3;
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (!wceVar9.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    wceVar9.w0();
                } else if (x8gVar == null) {
                    wceVar9.F0(-1684841995);
                    wceVar9.w(false);
                } else {
                    wceVar9.F0(-1684841994);
                    ofj.p.a(x8gVar, e9gVar, null, null, m8g.Medium, null, wceVar9, 24960, 40);
                    wceVar9.w(false);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                xsq xsqVar = (xsq) obj3;
                ssq ssqVar = (ssq) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                ssqVar.getClass();
                ssqVar.a();
                ((fbi) obj4).d.m(null, Boolean.TRUE);
                Float f = (Float) xsqVar.b.getValue();
                if (f != null) {
                    xsqVar.b.setValue(Float.valueOf(f.floatValue() + fFloatValue));
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                zti.i((g1m) obj4, (o7l) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                rci rciVar = (rci) obj4;
                gh5 gh5Var2 = (gh5) obj3;
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar2, 1.0f);
                    ka3 ka3Var = jy9.c;
                    mok mokVarC2 = rj3.c(ka3Var, false);
                    int iHashCode2 = Long.hashCode(wceVar10.T);
                    q2q q2qVarP2 = wceVar10.p();
                    o7l o7lVarF2 = e78.F(wceVar10, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar10.J0();
                    if (wceVar10.S) {
                        wceVar10.o(vuhVar2);
                    } else {
                        wceVar10.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar10, mokVarC2, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar10, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar10, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar10, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar10, o7lVarF2, wa1Var4);
                    o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar2, 1.0f), 0.0f, 50.0f, 0.0f, 0.0f, 13);
                    zfx.b.getClass();
                    o7l o7lVarF0 = ut3.F0(o7lVarJ0, y29.G);
                    mok mokVarC3 = rj3.c(ka3Var, false);
                    int iHashCode3 = Long.hashCode(wceVar10.T);
                    q2q q2qVarP3 = wceVar10.p();
                    o7l o7lVarF3 = e78.F(wceVar10, o7lVarF0);
                    wceVar10.J0();
                    if (wceVar10.S) {
                        wceVar10.o(vuhVar2);
                    } else {
                        wceVar10.U0();
                    }
                    h7z.f(wceVar10, mokVarC3, wa1Var);
                    h7z.f(wceVar10, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar10, wa1Var3, wceVar10, qa0Var);
                    h7z.f(wceVar10, o7lVarF3, wa1Var4);
                    hza.i(0, gh5Var2, wceVar10, true);
                    rj3.a(yg8.m(fk3.a.b(l7lVar2), rciVar, null, 0.0f, 6), wceVar10, 0);
                    wceVar10.w(true);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                ((e) obj4).b((gh5) obj3, (rk5) obj, p45.i0(55));
                return Unit.a;
        }
    }

    public /* synthetic */ voh(uhl uhlVar, pph pphVar) {
        this.b = (byte) 1;
        this.c = uhlVar;
        this.d = pphVar;
    }

    public /* synthetic */ voh(Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    public /* synthetic */ voh(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }
}
