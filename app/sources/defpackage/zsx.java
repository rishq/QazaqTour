package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.core.CameraUnavailableException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zsx {
    public final wgw B;
    public final ypf C;
    public final ufc D;
    public final String k;
    public final yx3 l;
    public final g24 m;
    public final xp30 n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public lv2 w;
    public final vi9 y;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap g = new HashMap();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ypu z = new ypu((byte) 4);
    public final yuf A = new yuf((byte) 16);

    public zsx(Context context, String str, r34 r34Var, yx3 yx3Var, ufc ufcVar) throws CameraUnavailableException {
        List listSingletonList;
        int[] iArr;
        boolean z;
        this.p = false;
        this.q = false;
        this.t = false;
        this.u = false;
        str.getClass();
        this.k = str;
        yx3Var.getClass();
        this.l = yx3Var;
        this.n = new xp30((byte) 24);
        this.y = vi9.b(context);
        try {
            g24 g24VarB = r34Var.b(str);
            this.m = g24VarB;
            Integer num = (Integer) g24VarB.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.o = num != null ? num.intValue() : 2;
            int[] iArr2 = (int[]) g24VarB.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr2 != null) {
                for (int i : iArr2) {
                    if (i == 3) {
                        this.p = true;
                    } else if (i == 6) {
                        this.q = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i == 16) {
                        this.t = true;
                    } else if (i == 1) {
                        this.u = true;
                    }
                }
            }
            wgw wgwVar = new wgw(this.m);
            this.B = wgwVar;
            this.C = new ypf(this.m);
            ArrayList arrayList = this.a;
            int i2 = this.o;
            boolean z2 = this.p;
            boolean z3 = this.q;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            dtx dtxVar = new dtx();
            gtx gtxVar = gtx.PRIV;
            etx etxVar = etx.MAXIMUM;
            dtx dtxVarE = yjx.e(gtxVar, etxVar, dtxVar, arrayList3, dtxVar);
            gtx gtxVar2 = gtx.JPEG;
            dtx dtxVarE2 = yjx.e(gtxVar2, etxVar, dtxVarE, arrayList3, dtxVarE);
            gtx gtxVar3 = gtx.YUV;
            dtx dtxVarE3 = yjx.e(gtxVar3, etxVar, dtxVarE2, arrayList3, dtxVarE2);
            etx etxVar2 = etx.PREVIEW;
            yjx.t(gtxVar, etxVar2, dtxVarE3, gtxVar2, etxVar);
            dtx dtxVarF = yjx.f(arrayList3, dtxVarE3);
            yjx.t(gtxVar3, etxVar2, dtxVarF, gtxVar2, etxVar);
            dtx dtxVarF2 = yjx.f(arrayList3, dtxVarF);
            yjx.t(gtxVar, etxVar2, dtxVarF2, gtxVar, etxVar2);
            dtx dtxVarF3 = yjx.f(arrayList3, dtxVarF2);
            yjx.t(gtxVar, etxVar2, dtxVarF3, gtxVar3, etxVar2);
            dtx dtxVarF4 = yjx.f(arrayList3, dtxVarF3);
            yjx.t(gtxVar, etxVar2, dtxVarF4, gtxVar3, etxVar2);
            dtxVarF4.a(itx.a(gtxVar2, etxVar));
            arrayList3.add(dtxVarF4);
            arrayList2.addAll(arrayList3);
            if (i2 == 0 || i2 == 4 || i2 == 1 || i2 == 3) {
                ArrayList arrayList4 = new ArrayList();
                dtx dtxVar2 = new dtx();
                dtxVar2.a(itx.a(gtxVar, etxVar2));
                etx etxVar3 = etx.RECORD;
                dtx dtxVarE4 = yjx.e(gtxVar, etxVar3, dtxVar2, arrayList4, dtxVar2);
                yjx.t(gtxVar, etxVar2, dtxVarE4, gtxVar3, etxVar3);
                dtx dtxVarF5 = yjx.f(arrayList4, dtxVarE4);
                yjx.t(gtxVar3, etxVar2, dtxVarF5, gtxVar3, etxVar3);
                dtx dtxVarF6 = yjx.f(arrayList4, dtxVarF5);
                yjx.t(gtxVar, etxVar2, dtxVarF6, gtxVar, etxVar3);
                dtx dtxVarE5 = yjx.e(gtxVar2, etxVar3, dtxVarF6, arrayList4, dtxVarF6);
                yjx.t(gtxVar, etxVar2, dtxVarE5, gtxVar3, etxVar3);
                dtx dtxVarE6 = yjx.e(gtxVar2, etxVar3, dtxVarE5, arrayList4, dtxVarE5);
                yjx.t(gtxVar3, etxVar2, dtxVarE6, gtxVar3, etxVar2);
                dtxVarE6.a(itx.a(gtxVar2, etxVar));
                arrayList4.add(dtxVarE6);
                arrayList2.addAll(arrayList4);
            }
            if (i2 == 1 || i2 == 3) {
                ArrayList arrayList5 = new ArrayList();
                dtx dtxVar3 = new dtx();
                yjx.t(gtxVar, etxVar2, dtxVar3, gtxVar, etxVar);
                dtx dtxVarF7 = yjx.f(arrayList5, dtxVar3);
                yjx.t(gtxVar, etxVar2, dtxVarF7, gtxVar3, etxVar);
                dtx dtxVarF8 = yjx.f(arrayList5, dtxVarF7);
                yjx.t(gtxVar3, etxVar2, dtxVarF8, gtxVar3, etxVar);
                dtx dtxVarF9 = yjx.f(arrayList5, dtxVarF8);
                yjx.t(gtxVar, etxVar2, dtxVarF9, gtxVar, etxVar2);
                dtx dtxVarE7 = yjx.e(gtxVar2, etxVar, dtxVarF9, arrayList5, dtxVarF9);
                etx etxVar4 = etx.VGA;
                yjx.t(gtxVar3, etxVar4, dtxVarE7, gtxVar, etxVar2);
                dtx dtxVarE8 = yjx.e(gtxVar3, etxVar, dtxVarE7, arrayList5, dtxVarE7);
                yjx.t(gtxVar3, etxVar4, dtxVarE8, gtxVar3, etxVar2);
                dtxVarE8.a(itx.a(gtxVar3, etxVar));
                arrayList5.add(dtxVarE8);
                arrayList2.addAll(arrayList5);
            }
            if (z2) {
                ArrayList arrayList6 = new ArrayList();
                dtx dtxVar4 = new dtx();
                gtx gtxVar4 = gtx.RAW;
                dtx dtxVarE9 = yjx.e(gtxVar4, etxVar, dtxVar4, arrayList6, dtxVar4);
                yjx.t(gtxVar, etxVar2, dtxVarE9, gtxVar4, etxVar);
                dtx dtxVarF10 = yjx.f(arrayList6, dtxVarE9);
                yjx.t(gtxVar3, etxVar2, dtxVarF10, gtxVar4, etxVar);
                dtx dtxVarF11 = yjx.f(arrayList6, dtxVarF10);
                yjx.t(gtxVar, etxVar2, dtxVarF11, gtxVar, etxVar2);
                dtx dtxVarE10 = yjx.e(gtxVar4, etxVar, dtxVarF11, arrayList6, dtxVarF11);
                yjx.t(gtxVar, etxVar2, dtxVarE10, gtxVar3, etxVar2);
                dtx dtxVarE11 = yjx.e(gtxVar4, etxVar, dtxVarE10, arrayList6, dtxVarE10);
                yjx.t(gtxVar3, etxVar2, dtxVarE11, gtxVar3, etxVar2);
                dtx dtxVarE12 = yjx.e(gtxVar4, etxVar, dtxVarE11, arrayList6, dtxVarE11);
                yjx.t(gtxVar, etxVar2, dtxVarE12, gtxVar2, etxVar);
                dtx dtxVarE13 = yjx.e(gtxVar4, etxVar, dtxVarE12, arrayList6, dtxVarE12);
                yjx.t(gtxVar3, etxVar2, dtxVarE13, gtxVar2, etxVar);
                dtxVarE13.a(itx.a(gtxVar4, etxVar));
                arrayList6.add(dtxVarE13);
                arrayList2.addAll(arrayList6);
            }
            if (z3 && i2 == 0) {
                ArrayList arrayList7 = new ArrayList();
                dtx dtxVar5 = new dtx();
                yjx.t(gtxVar, etxVar2, dtxVar5, gtxVar, etxVar);
                dtx dtxVarF12 = yjx.f(arrayList7, dtxVar5);
                yjx.t(gtxVar, etxVar2, dtxVarF12, gtxVar3, etxVar);
                dtx dtxVarF13 = yjx.f(arrayList7, dtxVarF12);
                yjx.t(gtxVar3, etxVar2, dtxVarF13, gtxVar3, etxVar);
                arrayList7.add(dtxVarF13);
                arrayList2.addAll(arrayList7);
            }
            if (i2 == 3) {
                ArrayList arrayList8 = new ArrayList();
                dtx dtxVar6 = new dtx();
                dtxVar6.a(itx.a(gtxVar, etxVar2));
                etx etxVar5 = etx.VGA;
                yjx.t(gtxVar, etxVar5, dtxVar6, gtxVar3, etxVar);
                gtx gtxVar5 = gtx.RAW;
                dtx dtxVarE14 = yjx.e(gtxVar5, etxVar, dtxVar6, arrayList8, dtxVar6);
                yjx.t(gtxVar, etxVar2, dtxVarE14, gtxVar, etxVar5);
                yjx.t(gtxVar2, etxVar, dtxVarE14, gtxVar5, etxVar);
                arrayList8.add(dtxVarE14);
                arrayList2.addAll(arrayList8);
            }
            arrayList.addAll(arrayList2);
            xp30 xp30Var = this.n;
            String str2 = this.k;
            if (((ExtraSupportedSurfaceCombinationsQuirk) xp30Var.b) == null) {
                listSingletonList = new ArrayList();
            } else {
                dtx dtxVar7 = ExtraSupportedSurfaceCombinationsQuirk.a;
                String str3 = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(str3) || "heroqltetmo".equalsIgnoreCase(str3)) {
                    ArrayList arrayList9 = new ArrayList();
                    listSingletonList = arrayList9;
                    if (str2.equals("1")) {
                        arrayList9.add(ExtraSupportedSurfaceCombinationsQuirk.a);
                        listSingletonList = arrayList9;
                    }
                } else {
                    listSingletonList = ((!cix.PROVIDER_GOOGLE.equalsIgnoreCase(Build.BRAND) ? false : ExtraSupportedSurfaceCombinationsQuirk.c.contains(Build.MODEL.toUpperCase(Locale.US))) || ExtraSupportedSurfaceCombinationsQuirk.b()) ? Collections.singletonList(ExtraSupportedSurfaceCombinationsQuirk.b) : Collections.EMPTY_LIST;
                }
            }
            arrayList.addAll(listSingletonList);
            if (this.t) {
                ArrayList arrayList10 = this.b;
                ArrayList arrayList11 = new ArrayList();
                dtx dtxVar8 = new dtx();
                etx etxVar6 = etx.ULTRA_MAXIMUM;
                yjx.t(gtxVar3, etxVar6, dtxVar8, gtxVar, etxVar2);
                etx etxVar7 = etx.RECORD;
                dtx dtxVarE15 = yjx.e(gtxVar, etxVar7, dtxVar8, arrayList11, dtxVar8);
                yjx.t(gtxVar2, etxVar6, dtxVarE15, gtxVar, etxVar2);
                dtx dtxVarE16 = yjx.e(gtxVar, etxVar7, dtxVarE15, arrayList11, dtxVarE15);
                gtx gtxVar6 = gtx.RAW;
                yjx.t(gtxVar6, etxVar6, dtxVarE16, gtxVar, etxVar2);
                dtx dtxVarE17 = yjx.e(gtxVar, etxVar7, dtxVarE16, arrayList11, dtxVarE16);
                yjx.t(gtxVar3, etxVar6, dtxVarE17, gtxVar, etxVar2);
                dtx dtxVarE18 = yjx.e(gtxVar2, etxVar, dtxVarE17, arrayList11, dtxVarE17);
                yjx.t(gtxVar2, etxVar6, dtxVarE18, gtxVar, etxVar2);
                dtx dtxVarE19 = yjx.e(gtxVar2, etxVar, dtxVarE18, arrayList11, dtxVarE18);
                yjx.t(gtxVar6, etxVar6, dtxVarE19, gtxVar, etxVar2);
                dtx dtxVarE20 = yjx.e(gtxVar2, etxVar, dtxVarE19, arrayList11, dtxVarE19);
                yjx.t(gtxVar3, etxVar6, dtxVarE20, gtxVar, etxVar2);
                dtx dtxVarE21 = yjx.e(gtxVar3, etxVar, dtxVarE20, arrayList11, dtxVarE20);
                yjx.t(gtxVar2, etxVar6, dtxVarE21, gtxVar, etxVar2);
                dtx dtxVarE22 = yjx.e(gtxVar3, etxVar, dtxVarE21, arrayList11, dtxVarE21);
                yjx.t(gtxVar6, etxVar6, dtxVarE22, gtxVar, etxVar2);
                dtx dtxVarE23 = yjx.e(gtxVar3, etxVar, dtxVarE22, arrayList11, dtxVarE22);
                yjx.t(gtxVar3, etxVar6, dtxVarE23, gtxVar, etxVar2);
                dtx dtxVarE24 = yjx.e(gtxVar6, etxVar, dtxVarE23, arrayList11, dtxVarE23);
                yjx.t(gtxVar2, etxVar6, dtxVarE24, gtxVar, etxVar2);
                dtx dtxVarE25 = yjx.e(gtxVar6, etxVar, dtxVarE24, arrayList11, dtxVarE24);
                yjx.t(gtxVar6, etxVar6, dtxVarE25, gtxVar, etxVar2);
                dtxVarE25.a(itx.a(gtxVar6, etxVar));
                arrayList11.add(dtxVarE25);
                arrayList10.addAll(arrayList11);
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.r = zHasSystemFeature;
            if (zHasSystemFeature) {
                ArrayList arrayList12 = this.c;
                ArrayList arrayList13 = new ArrayList();
                dtx dtxVar9 = new dtx();
                etx etxVar8 = etx.S1440P_4_3;
                dtx dtxVarE26 = yjx.e(gtxVar3, etxVar8, dtxVar9, arrayList13, dtxVar9);
                dtx dtxVarE27 = yjx.e(gtxVar, etxVar8, dtxVarE26, arrayList13, dtxVarE26);
                dtx dtxVarE28 = yjx.e(gtxVar2, etxVar8, dtxVarE27, arrayList13, dtxVarE27);
                etx etxVar9 = etx.S720P_16_9;
                yjx.t(gtxVar3, etxVar9, dtxVarE28, gtxVar2, etxVar8);
                dtx dtxVarF14 = yjx.f(arrayList13, dtxVarE28);
                yjx.t(gtxVar, etxVar9, dtxVarF14, gtxVar2, etxVar8);
                dtx dtxVarF15 = yjx.f(arrayList13, dtxVarF14);
                yjx.t(gtxVar3, etxVar9, dtxVarF15, gtxVar3, etxVar8);
                dtx dtxVarF16 = yjx.f(arrayList13, dtxVarF15);
                yjx.t(gtxVar3, etxVar9, dtxVarF16, gtxVar, etxVar8);
                dtx dtxVarF17 = yjx.f(arrayList13, dtxVarF16);
                yjx.t(gtxVar, etxVar9, dtxVarF17, gtxVar3, etxVar8);
                dtx dtxVarF18 = yjx.f(arrayList13, dtxVarF17);
                yjx.t(gtxVar, etxVar9, dtxVarF18, gtxVar, etxVar8);
                arrayList13.add(dtxVarF18);
                arrayList12.addAll(arrayList13);
            }
            if (wgwVar.c) {
                ArrayList arrayList14 = this.h;
                ArrayList arrayList15 = new ArrayList();
                dtx dtxVar10 = new dtx();
                dtx dtxVarE29 = yjx.e(gtxVar, etxVar, dtxVar10, arrayList15, dtxVar10);
                dtx dtxVarE30 = yjx.e(gtxVar3, etxVar, dtxVarE29, arrayList15, dtxVarE29);
                yjx.t(gtxVar, etxVar2, dtxVarE30, gtxVar2, etxVar);
                dtx dtxVarF19 = yjx.f(arrayList15, dtxVarE30);
                yjx.t(gtxVar, etxVar2, dtxVarF19, gtxVar3, etxVar);
                dtx dtxVarF20 = yjx.f(arrayList15, dtxVarF19);
                yjx.t(gtxVar3, etxVar2, dtxVarF20, gtxVar3, etxVar);
                dtx dtxVarF21 = yjx.f(arrayList15, dtxVarF20);
                dtxVarF21.a(itx.a(gtxVar, etxVar2));
                etx etxVar10 = etx.RECORD;
                dtx dtxVarE31 = yjx.e(gtxVar, etxVar10, dtxVarF21, arrayList15, dtxVarF21);
                yjx.t(gtxVar, etxVar2, dtxVarE31, gtxVar, etxVar10);
                dtx dtxVarE32 = yjx.e(gtxVar3, etxVar10, dtxVarE31, arrayList15, dtxVarE31);
                yjx.t(gtxVar, etxVar2, dtxVarE32, gtxVar, etxVar10);
                dtxVarE32.a(itx.a(gtxVar2, etxVar10));
                arrayList15.add(dtxVarE32);
                arrayList14.addAll(arrayList15);
            }
            boolean zD = lcx.d(this.m);
            this.s = zD;
            if (zD && Build.VERSION.SDK_INT >= 33) {
                ArrayList arrayList16 = this.j;
                ArrayList arrayList17 = new ArrayList();
                dtx dtxVar11 = new dtx();
                etx etxVar11 = etx.S1440P_4_3;
                kcx kcxVar = kcx.PREVIEW_VIDEO_STILL;
                dtxVar11.a(x2j.N(gtxVar, etxVar11, kcxVar));
                arrayList17.add(dtxVar11);
                dtx dtxVar12 = new dtx();
                dtxVar12.a(x2j.N(gtxVar3, etxVar11, kcxVar));
                arrayList17.add(dtxVar12);
                dtx dtxVar13 = new dtx();
                etx etxVar12 = etx.RECORD;
                kcx kcxVar2 = kcx.VIDEO_RECORD;
                dtxVar13.a(x2j.N(gtxVar, etxVar12, kcxVar2));
                arrayList17.add(dtxVar13);
                dtx dtxVar14 = new dtx();
                dtxVar14.a(x2j.N(gtxVar3, etxVar12, kcxVar2));
                arrayList17.add(dtxVar14);
                dtx dtxVar15 = new dtx();
                kcx kcxVar3 = kcx.STILL_CAPTURE;
                dtxVar15.a(x2j.N(gtxVar2, etxVar, kcxVar3));
                arrayList17.add(dtxVar15);
                dtx dtxVar16 = new dtx();
                dtxVar16.a(x2j.N(gtxVar3, etxVar, kcxVar3));
                arrayList17.add(dtxVar16);
                dtx dtxVar17 = new dtx();
                kcx kcxVar4 = kcx.PREVIEW;
                dtxVar17.a(x2j.N(gtxVar, etxVar2, kcxVar4));
                dtxVar17.a(x2j.N(gtxVar2, etxVar, kcxVar3));
                dtx dtxVarF22 = yjx.f(arrayList17, dtxVar17);
                dtxVarF22.a(x2j.N(gtxVar, etxVar2, kcxVar4));
                dtxVarF22.a(x2j.N(gtxVar3, etxVar, kcxVar3));
                dtx dtxVarF23 = yjx.f(arrayList17, dtxVarF22);
                dtxVarF23.a(x2j.N(gtxVar, etxVar2, kcxVar4));
                dtxVarF23.a(x2j.N(gtxVar, etxVar12, kcxVar2));
                dtx dtxVarF24 = yjx.f(arrayList17, dtxVarF23);
                dtxVarF24.a(x2j.N(gtxVar, etxVar2, kcxVar4));
                dtxVarF24.a(x2j.N(gtxVar3, etxVar12, kcxVar2));
                dtx dtxVarF25 = yjx.f(arrayList17, dtxVarF24);
                dtxVarF25.a(x2j.N(gtxVar, etxVar2, kcxVar4));
                dtxVarF25.a(x2j.N(gtxVar3, etxVar2, kcxVar4));
                dtx dtxVarF26 = yjx.f(arrayList17, dtxVarF25);
                dtxVarF26.a(x2j.N(gtxVar, etxVar2, kcxVar4));
                dtxVarF26.a(x2j.N(gtxVar, etxVar12, kcxVar2));
                dtxVarF26.a(x2j.N(gtxVar2, etxVar12, kcxVar3));
                arrayList17.add(dtxVarF26);
                dtx dtxVar18 = new dtx();
                dtxVar18.a(x2j.N(gtxVar, etxVar2, kcxVar4));
                dtxVar18.a(x2j.N(gtxVar3, etxVar12, kcxVar2));
                dtxVar18.a(x2j.N(gtxVar2, etxVar12, kcxVar3));
                arrayList17.add(dtxVar18);
                dtx dtxVar19 = new dtx();
                dtxVar19.a(x2j.N(gtxVar, etxVar2, kcxVar4));
                dtxVar19.a(x2j.N(gtxVar3, etxVar2, kcxVar4));
                dtxVar19.a(x2j.N(gtxVar2, etxVar, kcxVar3));
                arrayList17.add(dtxVar19);
                arrayList16.addAll(arrayList17);
            }
            g24 g24Var = this.m;
            if (Build.VERSION.SDK_INT < 33 || (iArr = (int[]) g24Var.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) == null || iArr.length == 0) {
                z = false;
                break;
            }
            int length = iArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z = false;
                    break;
                } else {
                    if (iArr[i3] == 2) {
                        z = true;
                        break;
                    }
                    i3++;
                }
            }
            this.v = z;
            if (z && Build.VERSION.SDK_INT >= 33) {
                ArrayList arrayList18 = this.d;
                ArrayList arrayList19 = new ArrayList();
                dtx dtxVar20 = new dtx();
                gtx gtxVar7 = gtx.PRIV;
                etx etxVar13 = etx.S1440P_4_3;
                dtx dtxVarE33 = yjx.e(gtxVar7, etxVar13, dtxVar20, arrayList19, dtxVar20);
                gtx gtxVar8 = gtx.YUV;
                dtx dtxVarE34 = yjx.e(gtxVar8, etxVar13, dtxVarE33, arrayList19, dtxVarE33);
                dtxVarE34.a(itx.a(gtxVar7, etxVar13));
                gtx gtxVar9 = gtx.JPEG;
                etx etxVar14 = etx.MAXIMUM;
                dtx dtxVarE35 = yjx.e(gtxVar9, etxVar14, dtxVarE34, arrayList19, dtxVarE34);
                yjx.t(gtxVar8, etxVar13, dtxVarE35, gtxVar9, etxVar14);
                dtx dtxVarF27 = yjx.f(arrayList19, dtxVarE35);
                yjx.t(gtxVar7, etxVar13, dtxVarF27, gtxVar8, etxVar14);
                dtx dtxVarF28 = yjx.f(arrayList19, dtxVarF27);
                yjx.t(gtxVar8, etxVar13, dtxVarF28, gtxVar8, etxVar14);
                dtx dtxVarF29 = yjx.f(arrayList19, dtxVarF28);
                etx etxVar15 = etx.PREVIEW;
                yjx.t(gtxVar7, etxVar15, dtxVarF29, gtxVar7, etxVar13);
                dtx dtxVarF30 = yjx.f(arrayList19, dtxVarF29);
                yjx.t(gtxVar8, etxVar15, dtxVarF30, gtxVar7, etxVar13);
                dtx dtxVarF31 = yjx.f(arrayList19, dtxVarF30);
                yjx.t(gtxVar7, etxVar15, dtxVarF31, gtxVar8, etxVar13);
                dtx dtxVarF32 = yjx.f(arrayList19, dtxVarF31);
                yjx.t(gtxVar8, etxVar15, dtxVarF32, gtxVar8, etxVar13);
                arrayList19.add(dtxVarF32);
                arrayList18.addAll(arrayList19);
            }
            c();
            this.D = ufcVar;
        } catch (CameraAccessExceptionCompat e) {
            throw new CameraUnavailableException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    public static Range d(Range range, int i, Range[] rangeArr) {
        Range range2 = ev2.h;
        if (range2.equals(range) || rangeArr == null) {
            return range2;
        }
        Range range3 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i)));
        int i2 = 0;
        for (Range range4 : rangeArr) {
            Objects.requireNonNull(range4);
            if (i >= ((Integer) range4.getLower()).intValue()) {
                if (range2.equals(ev2.h)) {
                    range2 = range4;
                }
                if (range4.equals(range3)) {
                    return range4;
                }
                try {
                    int i3 = i(range4.intersect(range3));
                    if (i2 == 0) {
                        i2 = i3;
                    } else {
                        if (i3 >= i2) {
                            double dI = i(range2.intersect(range3));
                            double dI2 = i(range4.intersect(range3));
                            double dI3 = dI2 / ((double) i(range4));
                            double dI4 = dI / ((double) i(range2));
                            if (dI2 > dI) {
                                if (dI3 >= 0.5d || dI3 >= dI4) {
                                    range2 = range4;
                                }
                            } else if (dI2 == dI) {
                                if (dI3 > dI4 || (dI3 == dI4 && ((Integer) range4.getLower()).intValue() > ((Integer) range2.getLower()).intValue())) {
                                    range2 = range4;
                                }
                            } else if (dI4 < 0.5d && dI3 > dI4) {
                                range2 = range4;
                            }
                            i2 = i(range3.intersect(range2));
                        }
                        range4 = range2;
                    }
                } catch (IllegalArgumentException unused) {
                    if (i2 != 0 || (h(range4, range3) >= h(range2, range3) && (h(range4, range3) != h(range2, range3) || (((Integer) range4.getLower()).intValue() <= ((Integer) range2.getUpper()).intValue() && i(range4) >= i(range2))))) {
                    }
                }
                range2 = range4;
            }
        }
        return range2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    public static Size f(StreamConfigurationMap streamConfigurationMap, int i, boolean z, Rational rational) {
        Size[] outputSizes;
        Size[] highResolutionOutputSizes;
        try {
            outputSizes = i == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null || outputSizes.length == 0) {
            outputSizes = null;
        } else if (rational != null) {
            ArrayList arrayList = new ArrayList();
            for (Size size : outputSizes) {
                if (p62.a(rational, size)) {
                    arrayList.add(size);
                }
            }
            if (arrayList.isEmpty()) {
                outputSizes = null;
            } else {
                outputSizes = (Size[]) arrayList.toArray(new Size[0]);
            }
        }
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        zc5 zc5Var = new zc5(false);
        Size size2 = (Size) Collections.max(Arrays.asList(outputSizes), zc5Var);
        Size size3 = uhw.a;
        if (z && (highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i)) != null && highResolutionOutputSizes.length > 0) {
            size3 = (Size) Collections.max(Arrays.asList(highResolutionOutputSizes), zc5Var);
        }
        return (Size) Collections.max(Arrays.asList(size2, size3), zc5Var);
    }

    public static int h(Range range, Range range2) {
        oo3.D("Ranges must not intersect", (range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true);
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int i(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public static Range m(Range range, Range range2, boolean z) {
        Range range3 = ev2.h;
        if (range3.equals(range2) && range3.equals(range)) {
            return range3;
        }
        if (range3.equals(range2)) {
            return range;
        }
        if (range3.equals(range)) {
            return range2;
        }
        if (z) {
            oo3.D("All targetFrameRate should be the same if strict fps is required", range == range2);
            return range;
        }
        try {
            return range2.intersect(range);
        } catch (IllegalArgumentException unused) {
            return range2;
        }
    }

    public final boolean a(gv2 gv2Var, List list, Map map, List list2, List list3) {
        boolean z;
        List list4;
        Size relatedFixedSize;
        boolean z2 = gv2Var.d;
        boolean z3 = gv2Var.h;
        HashMap map2 = this.g;
        if (map2.containsKey(gv2Var)) {
            list4 = (List) map2.get(gv2Var);
            z = true;
        } else {
            ArrayList arrayList = new ArrayList();
            int i = gv2Var.a;
            if (z3) {
                ArrayList arrayList2 = this.f;
                if (arrayList2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    gtx gtxVar = gtx.PRIV;
                    etx etxVar = etx.S1080P_16_9;
                    arrayList3.add(new dtx(itx.a(gtxVar, etxVar)));
                    etx etxVar2 = etx.S720P_16_9;
                    arrayList3.add(new dtx(itx.a(gtxVar, etxVar2)));
                    etx etxVar3 = etx.MAXIMUM_16_9;
                    arrayList3.addAll(mwr.G(etxVar, etxVar3));
                    etx etxVar4 = etx.UHD;
                    arrayList3.addAll(mwr.G(etxVar, etxVar4));
                    arrayList3.addAll(mwr.G(etxVar, etx.S1440P_16_9));
                    arrayList3.addAll(mwr.G(etxVar, etxVar));
                    arrayList3.addAll(mwr.G(etxVar2, etxVar3));
                    arrayList3.addAll(mwr.G(etxVar2, etxVar4));
                    arrayList3.addAll(mwr.G(etxVar2, etxVar));
                    etx etxVar5 = etx.X_VGA;
                    etx etxVar6 = etx.MAXIMUM_4_3;
                    arrayList3.addAll(mwr.G(etxVar5, etxVar6));
                    arrayList3.addAll(mwr.G(etx.S1080P_4_3, etxVar6));
                    arrayList2.addAll(arrayList3);
                }
                arrayList.addAll(arrayList2);
            } else if (gv2Var.e) {
                ArrayList arrayList4 = this.i;
                if (arrayList4.isEmpty()) {
                    ArrayList arrayList5 = new ArrayList();
                    dtx dtxVar = new dtx();
                    gtx gtxVar2 = gtx.JPEG_R;
                    etx etxVar7 = etx.MAXIMUM;
                    dtx dtxVarE = yjx.e(gtxVar2, etxVar7, dtxVar, arrayList5, dtxVar);
                    yjx.t(gtx.PRIV, etx.PREVIEW, dtxVarE, gtxVar2, etxVar7);
                    arrayList5.add(dtxVarE);
                    arrayList4.addAll(arrayList5);
                }
                if (i == 0) {
                    arrayList.addAll(arrayList4);
                }
            } else {
                if (gv2Var.f) {
                    ArrayList arrayList6 = this.e;
                    if (arrayList6.isEmpty()) {
                        ypf ypfVar = this.C;
                        if (((Boolean) ypfVar.b.getValue()).booleanValue()) {
                            arrayList6.clear();
                            Size size = (Size) ypfVar.c.getValue();
                            if (size != null) {
                                lv2 lv2VarL = l(34);
                                ArrayList arrayList7 = new ArrayList();
                                kcx kcxVar = itx.e;
                                lv2VarL.getClass();
                                itx itxVarQ0 = x2j.q0(34, size, lv2VarL, 0, ftx.CAPTURE_SESSION_TABLES, itx.e);
                                dtx dtxVar2 = new dtx();
                                dtxVar2.a(itxVarQ0);
                                arrayList7.add(dtxVar2);
                                dtx dtxVar3 = new dtx();
                                dtxVar3.a(itxVarQ0);
                                dtxVar3.a(itxVarQ0);
                                arrayList7.add(dtxVar3);
                                arrayList6.addAll(arrayList7);
                            }
                        }
                    }
                    arrayList.addAll(arrayList6);
                } else {
                    int i2 = gv2Var.c;
                    if (i2 == 8) {
                        z = true;
                        if (i != 1) {
                            ArrayList arrayList8 = this.a;
                            if (i != 2) {
                                if (z2) {
                                    arrayList8 = this.d;
                                }
                                arrayList.addAll(arrayList8);
                            } else {
                                arrayList.addAll(this.b);
                                arrayList.addAll(arrayList8);
                            }
                        } else {
                            arrayList = this.c;
                        }
                    } else {
                        z = true;
                        if (i2 == 10 && i == 0) {
                            arrayList.addAll(this.h);
                        }
                    }
                }
                map2.put(gv2Var, arrayList);
                list4 = arrayList;
            }
            z = true;
            map2.put(gv2Var, arrayList);
            list4 = arrayList;
        }
        Iterator it = list4.iterator();
        boolean z4 = false;
        boolean z5 = false;
        while (it.hasNext()) {
            z5 = ((dtx) it.next()).c(list) != null ? z : false;
            if (z5) {
                break;
            }
        }
        if (!z5 || !z3) {
            return z5;
        }
        Range range = gv2Var.i;
        eqv eqvVar = new eqv();
        int i3 = 0;
        while (i3 < list.size()) {
            itx itxVar = (itx) list.get(i3);
            lv2 lv2VarL2 = l(itxVar.d);
            int i4 = itxVar.d;
            lv2VarL2.getClass();
            HashMap map3 = lv2VarL2.f;
            etx etxVar8 = itxVar.b;
            switch (htx.a[etxVar8.ordinal()]) {
                case 1:
                    relatedFixedSize = lv2VarL2.c;
                    break;
                case 2:
                    relatedFixedSize = lv2VarL2.e;
                    break;
                case 3:
                    relatedFixedSize = (Size) map3.get(Integer.valueOf(i4));
                    break;
                case 4:
                    relatedFixedSize = (Size) map3.get(Integer.valueOf(i4));
                    break;
                case 5:
                    relatedFixedSize = (Size) map3.get(Integer.valueOf(i4));
                    break;
                case 6:
                    relatedFixedSize = (Size) lv2VarL2.i.get(Integer.valueOf(i4));
                    break;
                case 7:
                    k530.f("Not supported config size");
                    return z4;
                default:
                    relatedFixedSize = etxVar8.getRelatedFixedSize();
                    break;
            }
            relatedFixedSize.getClass();
            mq10 mq10Var = (mq10) list2.get(((Integer) list3.get(i3)).intValue());
            cx9 cx9Var = (cx9) map.get(itxVar);
            Objects.requireNonNull(cx9Var);
            mq10Var.getClass();
            tfc tfcVar = new tfc(relatedFixedSize, mq10Var.m());
            uq10.Companion.getClass();
            Class<?> surfaceClass = sq10.b(mq10Var).getSurfaceClass();
            if (surfaceClass != null) {
                tfcVar.j = surfaceClass;
            }
            aqv aqvVarD = aqv.d(mq10Var, relatedFixedSize);
            vz3 vz3Var = aqvVarD.b;
            boolean z6 = z2;
            aqvVarD.b(tfcVar, cx9Var, -1);
            ((zgl) vz3Var.e).n(y74.k, ev2.h.equals(range) ? dvd.d : range);
            if (z6) {
                ((zgl) vz3Var.e).n(mq10.h1, 2);
            }
            eqvVar.a(aqvVarD.c());
            boolean zC = eqvVar.c();
            StringBuilder sb = new StringBuilder("Cannot create a combined SessionConfig for feature combo after adding ");
            sb.append(mq10Var);
            sb.append(" with ");
            sb.append(itxVar);
            sb.append(" due to [");
            yjx.w(sb, !eqvVar.m ? "Template is not set" : eqvVar.l.toString(), "]; surfaceConfigList = ", list, ", featureSettings = ");
            sb.append(gv2Var);
            sb.append(", newUseCaseConfigs = ");
            sb.append(list2);
            oo3.D(sb.toString(), zC);
            i3++;
            z2 = z6;
            z4 = false;
        }
        gqv gqvVarB = eqvVar.b();
        boolean zB = this.D.b(gqvVarB);
        Iterator it2 = gqvVarB.b().iterator();
        while (it2.hasNext()) {
            ((bt8) it2.next()).a();
        }
        return zB;
    }

    public final gv2 b(int i, boolean z, HashMap map, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Range range, boolean z7) {
        int i2;
        Range range2;
        Range range3;
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                i2 = 8;
                break;
            }
            if (((cx9) it.next()).b == 10) {
                i2 = 10;
                break;
            }
        }
        String str = "CONCURRENT_CAMERA";
        String str2 = this.k;
        if (i != 0 && z3) {
            if (i != 1) {
                str = i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            throw new IllegalArgumentException(u.k("Camera device id is ", str2, ". Ultra HDR is not currently supported in ", str, " camera mode."));
        }
        if (i != 0 && i2 == 10) {
            if (i != 1) {
                str = i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            throw new IllegalArgumentException(u.k("Camera device id is ", str2, ". 10 bit dynamic range is not currently supported in ", str, " camera mode."));
        }
        if (i != 0 && z5) {
            if (i != 1) {
                str = i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            throw new IllegalArgumentException(u.k("Camera device id is ", str2, ". Feature combination query is not currently supported in ", str, " camera mode."));
        }
        if (z4 && z5) {
            k530.l("High-speed session is not supported with feature combination");
            return null;
        }
        if (z4 && !((Boolean) this.C.b.getValue()).booleanValue()) {
            k530.l("High-speed session is not supported on this device.");
            return null;
        }
        if (z5) {
            range2 = range;
            if (range2 == ev2.h && z6) {
                range3 = dvd.d;
            }
            return new gv2(i, z, i2, z2, z3, z4, z5, z6, range3, z7);
        }
        range2 = range;
        range3 = range2;
        return new gv2(i, z, i2, z2, z3, z4, z5, z6, range3, z7);
    }

    public final void c() {
        Size[] outputSizes;
        Size size;
        Size size2;
        CamcorderProfile camcorderProfileC;
        Size sizeE = this.y.e();
        Size size3 = null;
        try {
            int i = Integer.parseInt(this.k);
            yx3 yx3Var = this.l;
            int[] iArr = {1, 13, 10, 8, 12, 6, 5, 4};
            int i2 = 0;
            while (true) {
                if (i2 >= 8) {
                    size = null;
                    break;
                }
                int i3 = iArr[i2];
                if (yx3Var.p0(i, i3) && (camcorderProfileC = yx3Var.c(i, i3)) != null) {
                    size = new Size(camcorderProfileC.videoFrameWidth, camcorderProfileC.videoFrameHeight);
                    break;
                }
                i2++;
            }
            if (size != null) {
                size2 = size;
            } else {
                try {
                    outputSizes = ((StreamConfigurationMap) ((yuf) this.m.c().c).c).getOutputSizes(MediaRecorder.class);
                } catch (Throwable unused) {
                    outputSizes = null;
                }
                if (outputSizes != null) {
                    Arrays.sort(outputSizes, new zc5(true));
                    for (Size size4 : outputSizes) {
                        int width = size4.getWidth();
                        Size size5 = uhw.e;
                        if (width <= size5.getWidth() && size4.getHeight() <= size5.getHeight()) {
                            size3 = size4;
                            break;
                        }
                    }
                }
                if (size3 != null) {
                    size2 = size3;
                } else {
                    size = uhw.c;
                    size2 = size;
                }
            }
        } catch (NumberFormatException unused2) {
        }
        this.w = new lv2(uhw.b, new HashMap(), sizeE, new HashMap(), size2, new HashMap(), new HashMap(), new HashMap(), new HashMap());
    }

    public final int e(int i, Size size, boolean z) {
        long outputMinFrameDuration;
        oo3.D(null, !z || i == 34);
        if (!z) {
            try {
                outputMinFrameDuration = ((StreamConfigurationMap) ((yuf) this.m.c().c).c).getOutputMinFrameDuration(i, size);
            } catch (RuntimeException e) {
                chj.d0("StreamConfigurationMapCompat", "Failed to get min frame duration for format = " + i + " and size = " + size, e);
                outputMinFrameDuration = 0L;
            }
            if (outputMinFrameDuration > 0) {
                return (int) (1.0E9d / outputMinFrameDuration);
            }
            if (!this.u) {
                return Integer.MAX_VALUE;
            }
            StringBuilder sbN = yjx.n(outputMinFrameDuration, "minFrameDuration: ", " is invalid for imageFormat = ", i);
            sbN.append(", size = ");
            sbN.append(size);
            chj.c0("SupportedSurfaceCombination", sbN.toString());
            return 0;
        }
        ypf ypfVar = this.C;
        ypfVar.getClass();
        size.getClass();
        List listC = ypfVar.c(size);
        List list = listC.isEmpty() ? null : listC;
        if (list == null) {
            chj.c0("HighSpeedResolver", "No supported high speed  fps for " + size);
            return 0;
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            ea20.f();
            return 0;
        }
        Integer num = (Integer) ((Range) it.next()).getUpper();
        while (it.hasNext()) {
            Integer num2 = (Integer) ((Range) it.next()).getUpper();
            if (num.compareTo(num2) < 0) {
                num = num2;
            }
        }
        num.getClass();
        return num.intValue();
    }

    public final List g(gv2 gv2Var, List list, HashMap map, HashMap map2) {
        List list2;
        er2 er2Var = lcx.a;
        if (gv2Var.a == 0 && gv2Var.c == 8 && !gv2Var.f) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                List listC = ((dtx) it.next()).c(list);
                if (listC != null) {
                    er2 er2Var2 = lcx.a;
                    int size = listC.size();
                    boolean z = false;
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            z = true;
                            break;
                        }
                        long value = ((itx) listC.get(i)).c.getValue();
                        if (map.containsKey(Integer.valueOf(i))) {
                            uq2 uq2Var = (uq2) map.get(Integer.valueOf(i));
                            uq2Var.getClass();
                            List list3 = uq2Var.e;
                            oq10 oq10Var = list3.size() == 1 ? (oq10) list3.get(0) : oq10.STREAM_SHARING;
                            oq10Var.getClass();
                            if (!lcx.c(oq10Var, value, list3)) {
                                break;
                            }
                            i++;
                        } else {
                            if (!map2.containsKey(Integer.valueOf(i))) {
                                k530.h("SurfaceConfig does not map to any use case");
                                return null;
                            }
                            Object obj = map2.get(Integer.valueOf(i));
                            obj.getClass();
                            mq10 mq10Var = (mq10) obj;
                            oq10 oq10VarS = mq10Var.S();
                            oq10VarS.getClass();
                            if (mq10Var.S() == oq10.STREAM_SHARING) {
                                list2 = (List) ((icx) mq10Var).g(icx.c);
                                list2.getClass();
                            } else {
                                list2 = y9a.b;
                            }
                            if (!lcx.c(oq10VarS, value, list2)) {
                                break;
                            }
                            i++;
                        }
                    }
                    if (z && Boolean.valueOf(lcx.a(this.m, listC)).booleanValue()) {
                        return listC;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:145:0x0407  */
    /* JADX WARN: Code duplicated, block: B:279:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v62, types: [cx9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v49, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [zsx] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.LinkedHashSet] */
    public final dux j(int i, ArrayList arrayList, HashMap map, boolean z, boolean z2, boolean z3) {
        boolean z4;
        dux duxVar;
        HashMap map2;
        boolean z5;
        ysx ysxVar;
        Iterator it;
        ArrayList arrayList2;
        ?? r26;
        Iterator it2;
        cx9 cx9Var;
        ?? r0;
        Object objO;
        ?? r27;
        cx9 cx9Var2;
        cx9 cx9Var3 = cx9.c;
        cx9 cx9Var4 = cx9.e;
        vi9 vi9Var = this.y;
        vi9Var.b = vi9Var.a();
        if (this.w == null) {
            c();
        } else {
            Size sizeE = this.y.e();
            lv2 lv2Var = this.w;
            this.w = new lv2(lv2Var.a, lv2Var.b, sizeE, lv2Var.d, lv2Var.e, lv2Var.f, lv2Var.g, lv2Var.h, lv2Var.i);
        }
        Set setKeySet = map.keySet();
        Range range = ypf.e;
        setKeySet.getClass();
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Integer.valueOf(((uq2) it3.next()).g));
        }
        Set set = setKeySet;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, set));
        Iterator it4 = set.iterator();
        while (it4.hasNext()) {
            Integer num = (Integer) ((mq10) it4.next()).b(mq10.b1, 0);
            num.intValue();
            arrayList4.add(num);
        }
        ArrayList arrayListS0 = CollectionsKt.s0(arrayList3, arrayList4);
        if (arrayListS0.isEmpty()) {
            z4 = false;
            break;
        }
        Iterator it5 = arrayListS0.iterator();
        while (true) {
            if (!it5.hasNext()) {
                z4 = false;
                break;
            }
            if (((Number) it5.next()).intValue() == 1) {
                z4 = true;
                break;
            }
        }
        dux duxVar2 = null;
        if (z4 && !arrayListS0.isEmpty()) {
            Iterator it6 = arrayListS0.iterator();
            while (it6.hasNext()) {
                if (((Number) it6.next()).intValue() != 1) {
                    k530.l("All sessionTypes should be high-speed when any of them is high-speed");
                    return null;
                }
            }
        }
        if (z4) {
            ypf ypfVar = this.C;
            ypfVar.getClass();
            List listA = ypf.a(CollectionsKt.M0(map.values()));
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : listA) {
                dux duxVar3 = duxVar2;
                if (((List) ypfVar.d.getValue()).contains((Size) obj)) {
                    arrayList5.add(obj);
                }
                duxVar2 = duxVar3;
            }
            duxVar = duxVar2;
            LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                List list = (List) entry.getValue();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : list) {
                    if (arrayList5.contains((Size) obj2)) {
                        arrayList6.add(obj2);
                    }
                }
                linkedHashMap.put(key, arrayList6);
            }
            map2 = linkedHashMap;
        } else {
            duxVar = null;
            map2 = map;
        }
        ArrayList<mq10> arrayList7 = new ArrayList(map2.keySet());
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        Iterator it7 = arrayList7.iterator();
        while (it7.hasNext()) {
            Integer num2 = (Integer) ((mq10) it7.next()).b(mq10.a1, 0);
            num2.intValue();
            if (!arrayList9.contains(num2)) {
                arrayList9.add(num2);
            }
        }
        Collections.sort(arrayList9);
        Collections.reverse(arrayList9);
        Iterator it8 = arrayList9.iterator();
        while (it8.hasNext()) {
            int iIntValue = ((Integer) it8.next()).intValue();
            for (mq10 mq10Var : arrayList7) {
                if (iIntValue == ((Integer) mq10Var.b(mq10.a1, 0)).intValue()) {
                    arrayList8.add(Integer.valueOf(arrayList7.indexOf(mq10Var)));
                }
            }
        }
        wgw wgwVar = this.B;
        hx9 hx9Var = (hx9) wgwVar.e;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it9 = arrayList.iterator();
        while (it9.hasNext()) {
            linkedHashSet.add(((uq2) it9.next()).d);
        }
        Set setA = ((gx9) hx9Var.a).a();
        HashSet hashSet = new HashSet(setA);
        Iterator it10 = linkedHashSet.iterator();
        while (it10.hasNext()) {
            wgw.v(hashSet, (cx9) it10.next(), hx9Var);
            arrayList8 = arrayList8;
        }
        ArrayList arrayList10 = arrayList8;
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        boolean z6 = z4;
        ArrayList arrayList13 = new ArrayList();
        Iterator it11 = arrayList10.iterator();
        while (it11.hasNext()) {
            mq10 mq10Var2 = (mq10) arrayList7.get(((Integer) it11.next()).intValue());
            HashMap map3 = map2;
            cx9 cx9Var5 = (cx9) mq10Var2.b(tbg.A0, cx9Var3);
            cx9Var5.getClass();
            if (cx9Var5.equals(cx9Var3)) {
                arrayList13.add(mq10Var2);
            } else {
                int i2 = cx9Var5.a;
                int i3 = cx9Var5.b;
                if (i2 == 2 || ((i2 != 0 && i3 == 0) || (i2 == 0 && i3 != 0))) {
                    arrayList12.add(mq10Var2);
                } else {
                    arrayList11.add(mq10Var2);
                }
            }
            map2 = map3;
        }
        HashMap map4 = map2;
        HashMap map5 = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList14 = new ArrayList();
        arrayList14.addAll(arrayList11);
        arrayList14.addAll(arrayList12);
        arrayList14.addAll(arrayList13);
        Iterator it12 = arrayList14.iterator();
        ?? r7 = linkedHashSet;
        while (it12.hasNext()) {
            mq10 mq10Var3 = (mq10) it12.next();
            cx9 cx9Var6 = (cx9) mq10Var3.b(tbg.A0, cx9Var3);
            cx9Var6.getClass();
            String str = (String) mq10Var3.g(bey.T0);
            cx9 cx9Var7 = cx9Var3;
            cx9 cx9Var8 = cx9.d;
            if (!cx9Var6.b()) {
                it = it12;
                int i4 = cx9Var6.a;
                int i5 = cx9Var6.b;
                if (i4 == 1 && i5 == 0) {
                    if (hashSet.contains(cx9Var8)) {
                        cx9Var2 = cx9Var8;
                        arrayList2 = arrayList7;
                        r0 = cx9Var2;
                        r27 = r7;
                    }
                    r26 = r7;
                    setA = setA;
                    arrayList2 = arrayList7;
                    r0 = duxVar;
                    r27 = r26;
                    break;
                }
                cx9 cx9VarN = wgw.n(cx9Var6, r7, hashSet);
                arrayList2 = arrayList7;
                setA = setA;
                r26 = r7;
                if (cx9VarN == null) {
                    cx9VarN = wgw.n(cx9Var6, linkedHashSet2, hashSet);
                    if (cx9VarN != null) {
                        chj.D("DynamicRangeResolver", "Resolved dynamic range for use case " + str + " from concurrently bound use case.\n" + cx9Var6 + "\n->\n" + cx9VarN);
                    } else if (wgw.i(cx9Var6, cx9Var8, hashSet)) {
                        chj.D("DynamicRangeResolver", "Resolved dynamic range for use case " + str + " to no compatible HDR dynamic ranges.\n" + cx9Var6 + "\n->\n" + cx9Var8);
                        r0 = cx9Var8;
                        r27 = r26;
                    } else if (i4 == 2 && (i5 == 10 || i5 == 0)) {
                        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                        if (Build.VERSION.SDK_INT >= 33) {
                            objO = w7.o((g24) wgwVar.d);
                            if (objO != null) {
                                linkedHashSet3.add(objO);
                            }
                        } else {
                            objO = duxVar;
                        }
                        linkedHashSet3.add(cx9Var4);
                        cx9 cx9VarN2 = wgw.n(cx9Var6, linkedHashSet3, hashSet);
                        if (cx9VarN2 == null) {
                            it2 = hashSet.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    r0 = duxVar;
                                    r27 = r26;
                                    break;
                                }
                                cx9Var = (cx9) it2.next();
                                Iterator it13 = it2;
                                oo3.D("Candidate dynamic range must be fully specified.", cx9Var.b());
                                if (!cx9Var.equals(cx9Var8)) {
                                    chj.D("DynamicRangeResolver", "Resolved dynamic range for use case " + str + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + cx9Var6 + "\n->\n" + cx9Var);
                                    r0 = cx9Var;
                                    r27 = r26;
                                    break;
                                }
                                it2 = it13;
                            }
                        } else {
                            StringBuilder sbW = rr4.w("Resolved dynamic range for use case ", str, " from ", cx9VarN2.equals(objO) ? "recommended" : "required", " 10-bit supported dynamic range.\n");
                            sbW.append(cx9Var6);
                            sbW.append("\n->\n");
                            sbW.append(cx9VarN2);
                            chj.D("DynamicRangeResolver", sbW.toString());
                            r0 = cx9VarN2;
                            r27 = r26;
                        }
                    } else {
                        it2 = hashSet.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                r0 = duxVar;
                                r27 = r26;
                                break;
                            }
                            cx9Var = (cx9) it2.next();
                            Iterator it14 = it2;
                            oo3.D("Candidate dynamic range must be fully specified.", cx9Var.b());
                            if (!cx9Var.equals(cx9Var8) && wgw.b(cx9Var6, cx9Var)) {
                                chj.D("DynamicRangeResolver", "Resolved dynamic range for use case " + str + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + cx9Var6 + "\n->\n" + cx9Var);
                                r0 = cx9Var;
                                r27 = r26;
                                break;
                            }
                            it2 = it14;
                        }
                    }
                } else {
                    chj.D("DynamicRangeResolver", "Resolved dynamic range for use case " + str + " from existing attached surface.\n" + cx9Var6 + "\n->\n" + cx9VarN);
                }
                r0 = cx9VarN;
                r27 = r26;
            } else {
                if (!hashSet.contains(cx9Var6)) {
                    it = it12;
                    r26 = r7;
                    setA = setA;
                    arrayList2 = arrayList7;
                    r0 = duxVar;
                    r27 = r26;
                    break;
                }
                it = it12;
                cx9Var2 = cx9Var6;
                arrayList2 = arrayList7;
                r0 = cx9Var2;
                r27 = r7;
            }
            if (r0 == 0) {
                String str2 = (String) mq10Var3.g(bey.T0);
                String strJoin = TextUtils.join("\n  ", setA);
                String strJoin2 = TextUtils.join("\n  ", hashSet);
                StringBuilder sb = new StringBuilder("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  ");
                sb.append(str2);
                sb.append("\nRequested dynamic range:\n  ");
                sb.append(cx9Var6);
                sb.append("\nSupported dynamic ranges:\n  ");
                k530.l(u.q(sb, strJoin, "\nConstrained set of concurrent dynamic ranges:\n  ", strJoin2));
                return duxVar;
            }
            wgw.v(hashSet, r0, hx9Var);
            map5.put(mq10Var3, r0);
            ?? r1 = r27;
            if (!r1.contains(r0)) {
                linkedHashSet2.add(r0);
            }
            r7 = r1;
            cx9Var3 = cx9Var7;
            it12 = it;
            arrayList7 = arrayList2;
            setA = setA;
        }
        ArrayList arrayList15 = arrayList7;
        chj.D("SupportedSurfaceCombination", "resolvedDynamicRanges = " + map5);
        Iterator it15 = arrayList.iterator();
        while (true) {
            if (!it15.hasNext()) {
                Iterator it16 = map4.keySet().iterator();
                while (true) {
                    if (!it16.hasNext()) {
                        z5 = false;
                        break;
                    }
                    if (((mq10) it16.next()).m() == 4101) {
                    }
                }
            } else if (((uq2) it15.next()).b == 4101) {
            }
            z5 = true;
            break;
        }
        Iterator it17 = arrayList.iterator();
        ?? ValueOf = duxVar;
        while (it17.hasNext()) {
            boolean z7 = ((uq2) it17.next()).i;
            if (ValueOf != 0 && ValueOf.booleanValue() != z7) {
                k530.f("All isStrictFpsRequired should be the same");
                return duxVar;
            }
            ValueOf = Boolean.valueOf(z7);
        }
        Iterator it18 = arrayList15.iterator();
        ?? r2 = ValueOf;
        while (it18.hasNext()) {
            Boolean bool = (Boolean) ((mq10) it18.next()).b(mq10.d1, Boolean.FALSE);
            Objects.requireNonNull(bool);
            boolean zBooleanValue = bool.booleanValue();
            if (r2 != 0 && r2.booleanValue() != zBooleanValue) {
                k530.f("All isStrictFpsRequired should be the same");
                return duxVar;
            }
            r2 = bool;
        }
        boolean zBooleanValue2 = r2 != 0 ? r2.booleanValue() : false;
        Range rangeM = ev2.h;
        Iterator it19 = arrayList.iterator();
        while (it19.hasNext()) {
            rangeM = m(((uq2) it19.next()).h, rangeM, zBooleanValue2);
        }
        Iterator it20 = arrayList10.iterator();
        Range rangeM2 = rangeM;
        while (it20.hasNext()) {
            Range range2 = (Range) ((mq10) arrayList15.get(((Integer) it20.next()).intValue())).b(mq10.c1, ev2.h);
            Objects.requireNonNull(range2);
            rangeM2 = m(range2, rangeM2, zBooleanValue2);
        }
        chj.D("SupportedSurfaceCombination", "getSuggestedStreamSpecifications: isPreviewStabilizationOn = " + z + ", mIsPreviewStabilizationSupported = " + this.v + ", isFeatureComboInvocation = " + z3);
        if (z && !this.v && z3) {
            k530.l("Preview stabilization is not supported by the camera.");
            return duxVar;
        }
        gv2 gv2VarB = b(i, z2, map5, z, z5, z6, z3, false, rangeM2, zBooleanValue2);
        Collection collectionValues = map5.values();
        if (z3) {
            ?? Contains = collectionValues.contains(cx9Var4);
            ?? r3 = Contains;
            if (rangeM2 != null) {
                r3 = Contains;
                if (((Integer) rangeM2.getUpper()).intValue() == 60) {
                    r3 = Contains + 1;
                }
            }
            if (z) {
                r3++;
            }
            if (z5) {
                r3++;
            }
            ysxVar = r3 > 1 ? ysx.WITH_FEATURE_COMBO : r3 == 1 ? ysx.WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT : ysx.WITHOUT_FEATURE_COMBO;
        } else {
            ysxVar = ysx.WITHOUT_FEATURE_COMBO;
        }
        chj.D("SupportedSurfaceCombination", "resolveSpecsByCheckingMethod: checkingMethod = " + ysxVar);
        int iOrdinal = ysxVar.ordinal();
        if (iOrdinal == 1) {
            return n(b(gv2VarB.a, gv2VarB.b, map5, gv2VarB.d, gv2VarB.e, gv2VarB.f, gv2VarB.g, true, gv2VarB.i, gv2VarB.j), arrayList, map4, arrayList15, arrayList10, map5);
        }
        if (iOrdinal != 2) {
            return n(gv2VarB, arrayList, map4, arrayList15, arrayList10, map5);
        }
        try {
            return n(gv2VarB, arrayList, map4, arrayList15, arrayList10, map5);
        } catch (IllegalArgumentException e) {
            chj.E("SupportedSurfaceCombination", "Failed to find a supported combination without feature combo, trying again with feature combo", e);
            return n(b(gv2VarB.a, gv2VarB.b, map5, gv2VarB.d, gv2VarB.e, gv2VarB.f, gv2VarB.g, true, gv2VarB.i, gv2VarB.j), arrayList, map4, arrayList15, arrayList10, map5);
        }
    }

    public final Pair k(gv2 gv2Var, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, int i, HashMap map, HashMap map2) {
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            uq2 uq2Var = (uq2) it.next();
            arrayList4.add(uq2Var.a);
            map.put(Integer.valueOf(arrayList4.size() - 1), uq2Var);
        }
        int iMin = i;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Size size = (Size) list.get(i2);
            mq10 mq10Var = (mq10) arrayList2.get(((Integer) arrayList3.get(i2)).intValue());
            int iM = mq10Var.m();
            kcx kcxVarQ = mq10Var.Q();
            ftx ftxVar = gv2Var.h ? ftx.FEATURE_COMBINATION_TABLE : ftx.CAPTURE_SESSION_TABLES;
            lv2 lv2VarL = l(iM);
            int i3 = gv2Var.a;
            kcx kcxVar = itx.e;
            arrayList4.add(x2j.q0(iM, size, lv2VarL, i3, ftxVar, kcxVarQ));
            map2.put(Integer.valueOf(arrayList4.size() - 1), mq10Var);
            iMin = Math.min(iMin, e(mq10Var.m(), size, gv2Var.f));
        }
        return new Pair(arrayList4, Integer.valueOf(iMin));
    }

    public final lv2 l(int i) {
        StreamConfigurationMap streamConfigurationMap;
        Integer numValueOf = Integer.valueOf(i);
        ArrayList arrayList = this.x;
        if (!arrayList.contains(numValueOf)) {
            p(this.w.b, uhw.d, i);
            p(this.w.d, uhw.f, i);
            o(this.w.f, i, null);
            o(this.w.g, i, p62.a);
            o(this.w.h, i, p62.c);
            HashMap map = this.w.i;
            if (Build.VERSION.SDK_INT >= 31 && this.t && (streamConfigurationMap = (StreamConfigurationMap) this.m.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) != null) {
                map.put(Integer.valueOf(i), f(streamConfigurationMap, i, true, null));
            }
            arrayList.add(Integer.valueOf(i));
        }
        return this.w;
    }

    /* JADX WARN: Code duplicated, block: B:219:0x05ab  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v61, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r44v4, types: [dux] */
    public final dux n(gv2 gv2Var, ArrayList arrayList, Map map, ArrayList arrayList2, ArrayList arrayList3, HashMap map2) {
        int i;
        ?? arrayList4;
        int i2;
        HashMap map3;
        HashMap map4;
        ?? r15;
        ArrayList arrayList5;
        HashMap map5;
        HashMap map6;
        String str;
        HashMap map7;
        ?? r22;
        ArrayList arrayList6;
        Range range;
        int i3;
        ?? r30;
        ?? r31;
        zsx zsxVar;
        HashMap map8;
        HashMap map9;
        int i4;
        List list;
        HashMap map10;
        List list2;
        zsx zsxVar2;
        HashMap map11;
        cx9 cx9Var;
        Size sizeB;
        zsx zsxVar3 = this;
        gv2 gv2Var2 = gv2Var;
        Map map12 = map;
        HashMap map13 = map2;
        chj.D("SupportedSurfaceCombination", "resolveSpecsBySettings: featureSettings = " + gv2Var2);
        String str2 = "No supported surface combination is found for camera device - Id : ";
        boolean z = false;
        if (gv2Var2.h) {
            i = 1;
        } else {
            ArrayList arrayList7 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList7.add(((uq2) it.next()).a);
            }
            zc5 zc5Var = new zc5(false);
            for (mq10 mq10Var : map12.keySet()) {
                List list3 = (List) map12.get(mq10Var);
                oo3.w("No available output size is found for " + mq10Var + ".", (list3 == null || list3.isEmpty()) ? z : true);
                Size size = (Size) Collections.min(list3, zc5Var);
                int iM = mq10Var.m();
                lv2 lv2VarL = zsxVar3.l(iM);
                int i5 = gv2Var2.a;
                ftx ftxVar = ftx.CAPTURE_SESSION_TABLES;
                kcx kcxVarQ = mq10Var.Q();
                kcx kcxVar = itx.e;
                arrayList7.add(x2j.q0(iM, size, lv2VarL, i5, ftxVar, kcxVarQ));
                z = false;
            }
            i = 1;
            Map map14 = Collections.EMPTY_MAP;
            List list4 = Collections.EMPTY_LIST;
            if (!zsxVar3.a(gv2Var2, arrayList7, map14, list4, list4)) {
                throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + zsxVar3.k + ".  May be attempting to bind too many use cases. Existing surfaces: " + arrayList + ". New configs: " + arrayList2 + ". GroupableFeature settings: " + gv2Var2);
            }
        }
        HashMap map15 = new HashMap();
        Iterator it2 = map12.keySet().iterator();
        Map map16 = map12;
        while (it2.hasNext()) {
            mq10 mq10Var2 = (mq10) it2.next();
            ArrayList arrayList8 = new ArrayList();
            HashMap map17 = new HashMap();
            List list5 = (List) map16.get(mq10Var2);
            Objects.requireNonNull(list5);
            Iterator it3 = list5.iterator();
            while (it3.hasNext()) {
                Size size2 = (Size) it3.next();
                int iM2 = mq10Var2.m();
                kcx kcxVarQ2 = mq10Var2.Q();
                Range range2 = gv2Var2.i;
                lv2 lv2VarL2 = zsxVar3.l(iM2);
                Iterator it4 = it2;
                int i6 = gv2Var2.a;
                ftx ftxVar2 = gv2Var2.h ? ftx.FEATURE_COMBINATION_TABLE : ftx.CAPTURE_SESSION_TABLES;
                kcx kcxVar2 = itx.e;
                etx etxVar = x2j.q0(iM2, size2, lv2VarL2, i6, ftxVar2, kcxVarQ2).b;
                Range range3 = ev2.h;
                int iE = range3.equals(range2) ? Integer.MAX_VALUE : zsxVar3.e(iM2, size2, gv2Var2.f);
                if (!gv2Var2.g || (etxVar != etx.NOT_SUPPORT && (range3.equals(range2) || iE >= ((Integer) range2.getUpper()).intValue()))) {
                    Set hashSet = (Set) map17.get(etxVar);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map17.put(etxVar, hashSet);
                    }
                    if (!hashSet.contains(Integer.valueOf(iE))) {
                        arrayList8.add(size2);
                        hashSet.add(Integer.valueOf(iE));
                    }
                }
                it3 = it3;
                it2 = it4;
            }
            map15.put(mq10Var2, arrayList8);
            map16 = map;
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it5 = arrayList3.iterator();
        while (true) {
            Rational rational = null;
            if (!it5.hasNext()) {
                if (gv2Var2.f) {
                    zsxVar3.C.getClass();
                    if (arrayList9.isEmpty()) {
                        arrayList4 = y9a.b;
                    } else {
                        List<Size> listA = ypf.a(arrayList9);
                        ArrayList arrayList10 = new ArrayList(jz4.q(10, listA));
                        for (Size size3 : listA) {
                            int size4 = arrayList9.size();
                            ArrayList arrayList11 = new ArrayList(size4);
                            for (int i7 = 0; i7 < size4; i7++) {
                                arrayList11.add(size3);
                            }
                            arrayList10.add(arrayList11);
                        }
                        arrayList4 = arrayList10;
                    }
                } else {
                    Iterator it6 = arrayList9.iterator();
                    int size5 = i;
                    while (it6.hasNext()) {
                        size5 *= ((List) it6.next()).size();
                    }
                    if (size5 == 0) {
                        k530.l("Failed to find supported resolutions.");
                        return null;
                    }
                    arrayList4 = new ArrayList();
                    for (int i8 = 0; i8 < size5; i8++) {
                        arrayList4.add(new ArrayList());
                    }
                    int size6 = size5 / ((List) arrayList9.get(0)).size();
                    int i9 = size5;
                    int i10 = 0;
                    while (i10 < arrayList9.size()) {
                        List list6 = (List) arrayList9.get(i10);
                        int i11 = 0;
                        while (i11 < size5) {
                            ((List) arrayList4.get(i11)).add((Size) list6.get((i11 % i9) / size6));
                            i11++;
                            rational = rational;
                        }
                        Rational rational2 = rational;
                        if (i10 < arrayList9.size() - 1) {
                            i9 = size6;
                            size6 /= ((List) arrayList9.get(i10 + 1)).size();
                        }
                        i10++;
                        rational = rational2;
                    }
                }
                ?? r44 = rational;
                ?? r12 = arrayList4;
                HashMap map18 = new HashMap();
                HashMap map19 = new HashMap();
                HashMap map20 = new HashMap();
                HashMap map21 = new HashMap();
                er2 er2Var = lcx.a;
                Iterator it7 = arrayList.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        Iterator it8 = arrayList2.iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                i2 = 0;
                                break;
                            }
                            mq10 mq10Var3 = (mq10) it8.next();
                            oq10 oq10VarS = mq10Var3.S();
                            oq10VarS.getClass();
                            if (lcx.e(mq10Var3, oq10VarS)) {
                            }
                        }
                    } else {
                        uq2 uq2Var = (uq2) it7.next();
                        List list7 = uq2Var.e;
                        list7.getClass();
                        oq10 oq10Var = (oq10) list7.get(0);
                        lq5 lq5Var = uq2Var.f;
                        lq5Var.getClass();
                        oq10Var.getClass();
                        if (lcx.e(lq5Var, oq10Var)) {
                        }
                    }
                    i2 = i;
                    break;
                }
                boolean z2 = gv2Var2.f;
                Iterator it9 = arrayList.iterator();
                int iMin = Integer.MAX_VALUE;
                while (it9.hasNext()) {
                    uq2 uq2Var2 = (uq2) it9.next();
                    iMin = Math.min(iMin, zsxVar3.e(uq2Var2.b, uq2Var2.c, z2));
                }
                if (zsxVar3.s && i2 == 0) {
                    Iterator it10 = r12.iterator();
                    ?? G = r44;
                    while (true) {
                        if (!it10.hasNext()) {
                            map3 = map20;
                            map4 = map21;
                            break;
                        }
                        map3 = map20;
                        map4 = map21;
                        G = zsxVar3.g(gv2Var2, (List) zsxVar3.k(gv2Var2, arrayList, (List) it10.next(), arrayList2, arrayList3, iMin, map20, map21).first, map3, map4);
                        if (G != 0) {
                            break;
                        }
                        map3.clear();
                        map4.clear();
                        map20 = map3;
                        map21 = map4;
                        G = G;
                    }
                    chj.D("SupportedSurfaceCombination", "orderedSurfaceConfigListForStreamUseCase = " + G);
                    r15 = G;
                } else {
                    map3 = map20;
                    map4 = map21;
                    r15 = r44;
                }
                Range range4 = gv2Var2.i;
                Iterator it11 = r12.iterator();
                ?? r19 = r44;
                ?? r20 = r19;
                int i12 = Integer.MAX_VALUE;
                int i13 = Integer.MAX_VALUE;
                int i14 = 0;
                int i15 = 0;
                zsx zsxVar4 = zsxVar3;
                ?? r16 = r15;
                ?? r110 = r19;
                while (true) {
                    if (!it11.hasNext()) {
                        arrayList5 = arrayList;
                        map5 = map3;
                        map6 = map4;
                        str = str2;
                        map7 = map18;
                        r22 = r16;
                        arrayList6 = arrayList2;
                        range = range4;
                        i3 = i13;
                        r30 = r110;
                        r31 = r20;
                        zsxVar = zsxVar4;
                        break;
                    }
                    List list8 = (List) it11.next();
                    int i16 = i13;
                    HashMap map22 = new HashMap();
                    int i17 = i12;
                    HashMap map23 = new HashMap();
                    str = str2;
                    map5 = map3;
                    map6 = map4;
                    Iterator it12 = it11;
                    map7 = map18;
                    ?? r23 = r16;
                    range = range4;
                    Pair pairK = zsxVar4.k(gv2Var2, arrayList, list8, arrayList2, arrayList3, iMin, map22, map23);
                    int i18 = iMin;
                    arrayList5 = arrayList;
                    List list9 = (List) pairK.first;
                    int iIntValue = ((Integer) pairK.second).intValue();
                    int i19 = (ev2.h.equals(range) || iIntValue >= i18 || iIntValue >= ((Integer) range.getUpper()).intValue()) ? i : 0;
                    HashMap map24 = new HashMap();
                    int i20 = 0;
                    while (i20 < list9.size()) {
                        itx itxVar = (itx) list9.get(i20);
                        cx9 cx9Var2 = cx9.c;
                        List list10 = list9;
                        if (map22.containsKey(Integer.valueOf(i20))) {
                            uq2 uq2Var3 = (uq2) map22.get(Integer.valueOf(i20));
                            Objects.requireNonNull(uq2Var3);
                            cx9Var = uq2Var3.d;
                        } else {
                            if (map23.containsKey(Integer.valueOf(i20))) {
                                mq10 mq10Var4 = (mq10) map23.get(Integer.valueOf(i20));
                                Objects.requireNonNull(mq10Var4);
                                cx9Var2 = (cx9) map13.get(mq10Var4);
                            }
                            cx9Var = cx9Var2;
                        }
                        map24.put(itxVar, cx9Var);
                        i20++;
                        list9 = list10;
                    }
                    List list11 = list9;
                    arrayList6 = arrayList2;
                    if (i14 == 0) {
                        i4 = i18;
                        list = list11;
                        map10 = map22;
                        list2 = list8;
                        zsxVar2 = this;
                        map11 = map23;
                        gv2Var2 = gv2Var;
                        boolean zA = zsxVar2.a(gv2Var2, list, map24, arrayList6, arrayList3);
                        zsxVar2 = zsxVar2;
                        if (zA) {
                            if (i17 != Integer.MAX_VALUE && i17 >= iIntValue) {
                                i12 = i17;
                                r110 = r110;
                            } else {
                                i12 = iIntValue;
                                r110 = list2;
                            }
                            if (i19 != 0) {
                                if (i15 != 0) {
                                    i3 = i16;
                                    i12 = iIntValue;
                                    r31 = r20;
                                    r30 = list2;
                                    zsxVar = zsxVar2;
                                    r22 = r23;
                                    break;
                                }
                                i12 = iIntValue;
                                i14 = i;
                                r110 = list2;
                            }
                        }
                        if (r23 == 0 && i15 == 0 && zsxVar2.g(gv2Var2, list, map10, map11) != null) {
                            if (i16 != Integer.MAX_VALUE && i16 >= iIntValue) {
                                i13 = i16;
                                r20 = r20;
                            } else {
                                i13 = iIntValue;
                                r20 = list2;
                            }
                            if (i19 == 0) {
                                continue;
                            } else {
                                if (i14 != 0) {
                                    i3 = iIntValue;
                                    r30 = r110;
                                    r31 = list2;
                                    zsxVar = zsxVar2;
                                    r22 = r23;
                                    break;
                                }
                                i13 = iIntValue;
                                i15 = i;
                                r20 = list2;
                            }
                        } else {
                            i13 = i16;
                        }
                        range4 = range;
                        str2 = str;
                        r16 = r23;
                        it11 = it12;
                        map3 = map5;
                        map4 = map6;
                        map18 = map7;
                        iMin = i4;
                        zsxVar4 = zsxVar2;
                        r110 = r110;
                        r20 = r20;
                    } else {
                        i4 = i18;
                        list = list11;
                        map10 = map22;
                        list2 = list8;
                        zsxVar2 = this;
                        map11 = map23;
                        gv2Var2 = gv2Var;
                    }
                    i12 = i17;
                    if (r23 == 0) {
                        i13 = i16;
                    } else {
                        i13 = i16;
                    }
                    range4 = range;
                    str2 = str;
                    r16 = r23;
                    it11 = it12;
                    map3 = map5;
                    map4 = map6;
                    map18 = map7;
                    iMin = i4;
                    zsxVar4 = zsxVar2;
                    r110 = r110;
                    r20 = r20;
                }
                fv2 fv2Var = (!gv2Var2.g || ev2.h.equals(range) || (i12 != Integer.MAX_VALUE && i12 >= ((Integer) range.getUpper()).intValue())) ? new fv2(r30, r31, i12, i3, Integer.MAX_VALUE) : new fv2(null, null, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
                chj.D("SupportedSurfaceCombination", "resolveSpecsBySettings: bestSizesAndFps = " + fv2Var);
                List list12 = fv2Var.a;
                int i21 = fv2Var.c;
                List list13 = fv2Var.b;
                int i22 = fv2Var.d;
                int i23 = fv2Var.e;
                if (list12 == null) {
                    throw new IllegalArgumentException(str + zsxVar.k + " and Hardware level: " + zsxVar.o + ". May be the specified resolution is too large and not supported. Existing surfaces: " + arrayList5 + " New configs: " + arrayList6);
                }
                Range rangeD = ev2.h;
                boolean zEquals = rangeD.equals(gv2Var2.i);
                boolean z3 = gv2Var2.f;
                if (!zEquals) {
                    Range[] rangeArrB = z3 ? zsxVar.C.b(list12) : (Range[]) zsxVar.m.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                    Range rangeD2 = d(gv2Var2.i, i21, rangeArrB);
                    if (gv2Var2.g || gv2Var2.j) {
                        oo3.w("Target FPS range " + gv2Var2.i + " is not supported. Max FPS supported by the calculated best combination: " + i21 + ". Calculated best FPS range for device: " + rangeD2 + ". Device supported FPS ranges: " + Arrays.toString(rangeArrB), rangeD2.equals(gv2Var2.i));
                    }
                    rangeD = rangeD2;
                } else if (z3) {
                    rangeD = d(ypf.e, i21, zsxVar.C.b(list12));
                }
                Iterator it13 = arrayList6.iterator();
                while (it13.hasNext()) {
                    mq10 mq10Var5 = (mq10) it13.next();
                    ov9 ov9VarA = ev2.a((Size) list12.get(arrayList3.indexOf(Integer.valueOf(arrayList6.indexOf(mq10Var5)))));
                    Iterator it14 = it13;
                    ov9VarA.f = Integer.valueOf(gv2Var2.f ? 1 : 0);
                    cx9 cx9Var3 = (cx9) map13.get(mq10Var5);
                    cx9Var3.getClass();
                    ov9VarA.d = cx9Var3;
                    mq10Var5.getClass();
                    zgl zglVarJ = zgl.j();
                    er2 er2Var2 = d04.f;
                    if (mq10Var5.e(er2Var2)) {
                        zglVarJ.n(er2Var2, mq10Var5.g(er2Var2));
                    }
                    er2 er2Var3 = mq10.e1;
                    if (mq10Var5.e(er2Var3)) {
                        zglVarJ.n(er2Var3, mq10Var5.g(er2Var3));
                    }
                    er2 er2Var4 = ebg.c;
                    if (mq10Var5.e(er2Var4)) {
                        zglVarJ.n(er2Var4, mq10Var5.g(er2Var4));
                    }
                    er2 er2Var5 = tbg.y0;
                    if (mq10Var5.e(er2Var5)) {
                        zglVarJ.n(er2Var5, mq10Var5.g(er2Var5));
                    }
                    ov9VarA.h = new d04(zglVarJ, (byte) 11);
                    ov9VarA.e = Boolean.valueOf(gv2Var2.b);
                    if (!ev2.h.equals(rangeD)) {
                        ov9VarA.g = rangeD;
                    }
                    map19.put(mq10Var5, ov9VarA.c());
                    map13 = map2;
                    it13 = it14;
                }
                if (r22 == 0 || i21 != i22 || list12.size() != list13.size()) {
                    map8 = map7;
                    break;
                }
                int i24 = 0;
                while (true) {
                    if (i24 >= list12.size()) {
                        map8 = map7;
                        if (!lcx.f(zsxVar.m, arrayList5, map19, map8)) {
                            int size7 = ((Collection) r22).size();
                            int i25 = 0;
                            ?? r24 = r22;
                            while (i25 < size7) {
                                ?? r3 = r24;
                                long value = ((itx) r3.get(i25)).c.getValue();
                                HashMap map25 = map5;
                                if (map25.containsKey(Integer.valueOf(i25))) {
                                    uq2 uq2Var4 = (uq2) map25.get(Integer.valueOf(i25));
                                    uq2Var4.getClass();
                                    lq5 lq5Var2 = uq2Var4.f;
                                    lq5Var2.getClass();
                                    d04 d04VarB = lcx.b(lq5Var2, Long.valueOf(value));
                                    if (d04VarB != null) {
                                        ov9 ov9VarA2 = ev2.a(uq2Var4.c);
                                        ov9VarA2.f = Integer.valueOf(uq2Var4.g);
                                        Range range5 = uq2Var4.h;
                                        if (range5 == null) {
                                            k530.j("Null expectedFrameRateRange");
                                            return r44;
                                        }
                                        ov9VarA2.g = range5;
                                        cx9 cx9Var4 = uq2Var4.d;
                                        if (cx9Var4 == null) {
                                            k530.j("Null dynamicRange");
                                            return r44;
                                        }
                                        ov9VarA2.d = cx9Var4;
                                        ov9VarA2.h = d04VarB;
                                        map8.put(uq2Var4, ov9VarA2.c());
                                    }
                                    map9 = map6;
                                } else {
                                    map9 = map6;
                                    if (!map9.containsKey(Integer.valueOf(i25))) {
                                        k530.h("SurfaceConfig does not map to any use case");
                                        return r44;
                                    }
                                    Object obj = map9.get(Integer.valueOf(i25));
                                    obj.getClass();
                                    mq10 mq10Var6 = (mq10) obj;
                                    ev2 ev2Var = (ev2) map19.get(mq10Var6);
                                    ev2Var.getClass();
                                    lq5 lq5Var3 = ev2Var.f;
                                    lq5Var3.getClass();
                                    d04 d04VarB2 = lcx.b(lq5Var3, Long.valueOf(value));
                                    if (d04VarB2 != null) {
                                        ov9 ov9VarB = ev2Var.b();
                                        ov9VarB.h = d04VarB2;
                                        map19.put(mq10Var6, ov9VarB.c());
                                    }
                                }
                                i25++;
                                r24 = r3;
                                map5 = map25;
                                map6 = map9;
                            }
                            break;
                        }
                        break;
                    }
                    if (!((Size) list12.get(i24)).equals(list13.get(i24))) {
                        map8 = map7;
                        break;
                    }
                    i24++;
                }
                return new dux(map19, map8, i23);
            }
            mq10 mq10Var7 = (mq10) arrayList2.get(((Integer) it5.next()).intValue());
            List<Size> list14 = (List) map15.get(mq10Var7);
            if (list14 == null) {
                list14 = Collections.EMPTY_LIST;
            }
            int iM3 = mq10Var7.m();
            ypu ypuVar = zsxVar3.z;
            g24 g24Var = zsxVar3.m;
            ypuVar.getClass();
            int i26 = (((Nexus4AndroidLTargetAspectRatioQuirk) lb9.a.d(Nexus4AndroidLTargetAspectRatioQuirk.class)) == null && ((AspectRatioLegacyApi21Quirk) yqk.u(g24Var).d(AspectRatioLegacyApi21Quirk.class)) == null) ? 3 : 2;
            if (i26 == 2) {
                Size size8 = (Size) zsxVar3.l(256).f.get(256);
                if (size8 != null) {
                    rational = new Rational(size8.getWidth(), size8.getHeight());
                }
            } else if (i26 != 3) {
                k530.h(fbu.f(i26, "Undefined targetAspectRatio: "));
                return null;
            }
            if (rational != null) {
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                for (Size size9 : list14) {
                    if (p62.a(rational, size9)) {
                        arrayList12.add(size9);
                    } else {
                        arrayList13.add(size9);
                    }
                }
                arrayList13.addAll(0, arrayList12);
                list14 = arrayList13;
            }
            yuf yufVar = zsxVar3.A;
            gtx gtxVar = (gtx) itx.h.get(Integer.valueOf(iM3));
            if (gtxVar == null) {
                gtxVar = gtx.PRIV;
            }
            if (((ExtraCroppingQuirk) yufVar.c) != null && (sizeB = ExtraCroppingQuirk.b(gtxVar)) != null) {
                ArrayList arrayList14 = new ArrayList();
                arrayList14.add(sizeB);
                for (Size size10 : list14) {
                    if (!size10.equals(sizeB)) {
                        arrayList14.add(size10);
                    }
                }
                list14 = arrayList14;
            }
            arrayList9.add(list14);
        }
    }

    public final void o(HashMap map, int i, Rational rational) {
        Size sizeF = f((StreamConfigurationMap) ((yuf) this.m.c().c).c, i, true, rational);
        if (sizeF != null) {
            map.put(Integer.valueOf(i), sizeF);
        }
    }

    public final void p(HashMap map, Size size, int i) {
        if (this.r) {
            Size sizeF = f((StreamConfigurationMap) ((yuf) this.m.c().c).c, i, false, null);
            Integer numValueOf = Integer.valueOf(i);
            if (sizeF != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeF), new zc5(false));
            }
            map.put(numValueOf, size);
        }
    }
}
