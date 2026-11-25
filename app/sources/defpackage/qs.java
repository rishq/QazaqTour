package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.connections.integrations.suggestions.ConnectSuggestionsFragment;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.canhub.cropper.CropImageActivity;
import com.canhub.cropper.CropImageOptions;
import com.canhub.cropper.CropImageView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qs extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    private final Object b(Object obj) {
        Object fctVar;
        vrb vrbVar;
        wrb wrbVar;
        wpb wpbVar;
        String strB;
        orb orbVar = (orb) this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        q3y q3yVar = (q3y) this.j;
        if (q3yVar != null) {
            rt60 rt60Var = (rt60) q3yVar.d;
            ((duy) ((g4y) q3yVar.b)).getClass();
            rt60Var.c = Long.valueOf(System.currentTimeMillis());
        }
        ofy ofyVar = (ofy) ((rt60) this.k).d;
        orbVar.getClass();
        ofyVar.getClass();
        try {
            ect ectVar = gct.c;
            String strD = orbVar.getQueryId();
            String str = strD != null ? strD : null;
            orb.a aVarA = orbVar.getBoundingBox();
            msb msbVarA = aVarA != null ? qrb.a(aVarA) : lsb.a;
            String strC = orbVar.getPlaceGeometry();
            String str2 = strC != null ? strC : null;
            orb.c cVarB = orbVar.getPlace();
            orb.c.g gVarM = cVarB != null ? cVarB.getType() : null;
            orb.c.g gVar = orb.c.g.Area;
            if (gVarM != gVar) {
                cVarB = null;
            }
            if (cVarB != null) {
                Object objF = qrb.f(cVarB);
                hzg.W(objF);
                vrbVar = (vrb) objF;
            } else {
                vrbVar = null;
            }
            orb.c cVarB2 = orbVar.getPlace();
            orb.c.g gVarM2 = cVarB2 != null ? cVarB2.getType() : null;
            orb.c.g gVar2 = orb.c.g.Poi;
            if (gVarM2 != gVar2) {
                cVarB2 = null;
            }
            if (cVarB2 != null) {
                Object objH = qrb.h(cVarB2);
                hzg.W(objH);
                wrbVar = (wrb) objH;
            } else {
                wrbVar = null;
            }
            orb.c cVarB3 = orbVar.getPlace();
            if (cVarB3 == null || cVarB3.getType() == gVar || cVarB3.getType() == gVar2) {
                cVarB3 = null;
            }
            if (cVarB3 != null) {
                Object objG = qrb.g(cVarB3);
                if (objG instanceof fct) {
                    objG = null;
                }
                wpbVar = (wpb) objG;
            } else {
                wpbVar = null;
            }
            orb.d dVarG = orbVar.getSummary();
            boolean zF = dVarG != null ? Intrinsics.f(dVarG.getIsExpandable(), Boolean.TRUE) : false;
            orb.d dVarG2 = orbVar.getSummary();
            boolean zF2 = dVarG2 != null ? Intrinsics.f(dVarG2.getIsPlaceInBounds(), Boolean.TRUE) : false;
            orb.d dVarG3 = orbVar.getSummary();
            if (dVarG3 == null || (strB = dVarG3.getDisplayText()) == null) {
                strB = "";
            }
            nsb nsbVar = new nsb(dVarG3 != null ? dVarG3.getCount() : null, strB);
            List listI = qrb.i(orbVar, ofyVar);
            orb.b bVarE = orbVar.getSearchConfig();
            fctVar = new osb(str, msbVarA, str2, vrbVar, wrbVar, zF, zF2, nsbVar, listI, bVarE != null ? qrb.d(bVarE) : null, wpbVar);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        hzg.W(fctVar);
        osb osbVar = (osb) fctVar;
        if (q3yVar != null) {
            rt60 rt60Var2 = (rt60) q3yVar.d;
            ((duy) ((g4y) q3yVar.b)).getClass();
            rt60Var2.d = Long.valueOf(System.currentTimeMillis());
        }
        return osbVar;
    }

    private final Object e(Object obj) {
        Object fctVar;
        Object next;
        ghl ghlVar = (ghl) this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        x3b x3bVar = (x3b) this.k;
        Continuation continuation = null;
        try {
            ect ectVar = gct.c;
            String str = (String) ghlVar.c(new d0r(x3bVar.a()));
            Iterator it = x3bVar.b().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((cd20) next).getKey(), str));
            fctVar = (cd20) next;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        thc thcVar = (thc) this.j;
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return (cd20) fctVar;
        }
        tfj.h(thcVar.b.a(), "FeatureToggleOverrideWorkerImpl", "Problem getting experiment override for ".concat(x3bVar.a()), thB, null, null, 24);
        ln1.f0(thcVar.c, null, null, new qhc(thcVar, x3bVar, continuation, (byte) 0), 3);
        return null;
    }

    private final Object f(Object obj) {
        Object fctVar;
        Object objC;
        ghl ghlVar = (ghl) this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        isp ispVar = (isp) this.k;
        Continuation continuation = null;
        try {
            ect ectVar = gct.c;
            String str = (String) ghlVar.c(new d0r(ispVar.a()));
            if (str != null) {
                t8h t8hVar = u8h.d;
                ahh ahhVar = (ahh) t8hVar.b(ahh.Companion.serializer(), str);
                bah bahVar = ahhVar.b;
                String str2 = ahhVar.a;
                if (bahVar != null) {
                    objC = ispVar.c(str2, (fsp) t8hVar.a(ispVar.e(), ahhVar.b));
                } else {
                    fctVar = ispVar.f(str2);
                    if (fctVar == null) {
                        throw new IllegalStateException("No payload found for key ".concat(str2));
                    }
                    objC = fctVar;
                }
            } else {
                objC = null;
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        thc thcVar = (thc) this.j;
        Throwable thB = gct.b(objC);
        if (thB == null) {
            return (ptp) objC;
        }
        tfj.h(thcVar.b.a(), "FeatureToggleOverrideWorkerImpl", "Problem getting experiment override for ".concat(ispVar.a()), thB, null, null, 24);
        ln1.f0(thcVar.c, null, null, new shc(thcVar, ispVar, continuation, (byte) 1), 3);
        return null;
    }

    private final Object g(Object obj) {
        ghl ghlVar = (ghl) this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        d0r d0rVar = new d0r(((x3b) this.j).a());
        String key = ((cd20) this.k).getKey();
        ghlVar.getClass();
        ghlVar.f(d0rVar, key);
        return Unit.a;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                return new qs((ts) this.i, (SaveToListItem) obj3, (j020) obj2, continuation, (byte) 0);
            case 1:
                return new qs((wxs) this.i, (w5x) obj3, (w5x) obj2, continuation, (byte) 1);
            case 2:
                return new qs((yuu) this.i, (yy1) obj3, (uhl) obj2, continuation, (byte) 2);
            case 3:
                qs qsVar = new qs(obj3, obj2, continuation, (byte) 3);
                qsVar.i = obj;
                return qsVar;
            case 4:
                qs qsVar2 = new qs(obj3, obj2, continuation, (byte) 4);
                qsVar2.i = obj;
                return qsVar2;
            case 5:
                qs qsVar3 = new qs(continuation, obj3, obj2, (byte) 5);
                qsVar3.i = obj;
                return qsVar3;
            case 6:
                qs qsVar4 = new qs(obj3, obj2, continuation, (byte) 6);
                qsVar4.i = obj;
                return qsVar4;
            case 7:
                qs qsVar5 = new qs(obj3, obj2, continuation, (byte) 7);
                qsVar5.i = obj;
                return qsVar5;
            case 8:
                qs qsVar6 = new qs(obj3, obj2, continuation, (byte) 8);
                qsVar6.i = obj;
                return qsVar6;
            case 9:
                qs qsVar7 = new qs(obj3, obj2, continuation, (byte) 9);
                qsVar7.i = obj;
                return qsVar7;
            case 10:
                qs qsVar8 = new qs(continuation, obj3, obj2, (byte) 10);
                qsVar8.i = obj;
                return qsVar8;
            case 11:
                qs qsVar9 = new qs(continuation, obj3, obj2, (byte) 11);
                qsVar9.i = obj;
                return qsVar9;
            case 12:
                qs qsVar10 = new qs(continuation, obj3, obj2, (byte) 12);
                qsVar10.i = obj;
                return qsVar10;
            case 13:
                qs qsVar11 = new qs((x930) obj3, (zks) obj2, continuation, HttpConstants.CR);
                qsVar11.i = obj;
                return qsVar11;
            case 14:
                return new qs((va7) this.i, (String) obj3, (ua7) obj2, continuation, (byte) 14);
            case 15:
                qs qsVar12 = new qs(obj3, obj2, continuation, (byte) 15);
                qsVar12.i = obj;
                return qsVar12;
            case 16:
                qs qsVar13 = new qs(obj3, obj2, continuation, (byte) 16);
                qsVar13.i = obj;
                return qsVar13;
            case 17:
                qs qsVar14 = new qs(obj3, obj2, continuation, (byte) 17);
                qsVar14.i = obj;
                return qsVar14;
            case 18:
                return new qs((qq4) this.i, (Function1) obj3, (uhl) obj2, continuation, (byte) 18);
            case 19:
                qs qsVar15 = new qs(obj3, obj2, continuation, (byte) 19);
                qsVar15.i = obj;
                return qsVar15;
            case 20:
                return new qs((nbb) this.i, (String) obj3, (pr4) obj2, continuation, (byte) 20);
            case 21:
                qs qsVar16 = new qs(obj3, obj2, continuation, (byte) 21);
                qsVar16.i = obj;
                return qsVar16;
            case 22:
                qs qsVar17 = new qs(continuation, obj3, obj2, (byte) 22);
                qsVar17.i = obj;
                return qsVar17;
            case 23:
                return new qs((fac) this.i, (tfg) obj3, (bpy) obj2, continuation, (byte) 23);
            case 24:
                qs qsVar18 = new qs(obj3, obj2, continuation, (byte) 24);
                qsVar18.i = obj;
                return qsVar18;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                qs qsVar19 = new qs(obj3, obj2, continuation, (byte) 25);
                qsVar19.i = obj;
                return qsVar19;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                qs qsVar20 = new qs(obj3, obj2, continuation, (byte) 26);
                qsVar20.i = obj;
                return qsVar20;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                qs qsVar21 = new qs(obj3, obj2, continuation, (byte) 27);
                qsVar21.i = obj;
                return qsVar21;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                qs qsVar22 = new qs(obj3, obj2, continuation, (byte) 28);
                qsVar22.i = obj;
                return qsVar22;
            default:
                qs qsVar23 = new qs(obj3, obj2, continuation, (byte) 29);
                qsVar23.i = obj;
                return qsVar23;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((qs) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((qs) create((li2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((qs) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((qs) create((q15) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((qs) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((qs) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((qs) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((qs) create((yu6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((qs) create((oau) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((qs) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((qs) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((qs) create((orb) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((qs) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((qs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((qs) create((x20) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((qs) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((qs) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((qs) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((qs) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((qs) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:315:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:332:0x092a  */
    /* JADX WARN: Code duplicated, block: B:333:0x092f  */
    /* JADX WARN: Code duplicated, block: B:334:0x094c  */
    /* JADX WARN: Code duplicated, block: B:335:0x0968  */
    /* JADX WARN: Code duplicated, block: B:336:0x0984  */
    /* JADX WARN: Code duplicated, block: B:337:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:338:0x09bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v91, types: [i5n, xqi] */
    /* JADX WARN: Type inference failed for: r3v43, types: [y9a] */
    /* JADX WARN: Type inference failed for: r3v45, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v49, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v50, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r7v17, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, android.widget.TextView, com.google.android.material.button.MaterialButton, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        float f;
        float f2;
        float fCos;
        float fSin;
        float fCos2;
        float fSin2;
        float fCos3;
        float fSin3;
        htr htrVar;
        Bitmap bitmap;
        CropImageView cropImageView;
        Bitmap bitmap2;
        CropImageView cropImageView2;
        CropImageView cropImageView3;
        CropImageView cropImageView4;
        Object fctVar;
        ?? C;
        t7f mukVar;
        Object fctVar2;
        byte b = this.h;
        byte b2 = 1;
        ?? r7 = 0;
        Object obj2 = this.j;
        Object obj3 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ts) this.i).e.j((SaveToListItem) obj2, a.c((j020) obj3));
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                wxs wxsVar = (wxs) this.i;
                Integer num = (Integer) ((w5x) obj2).getValue();
                int iIntValue = ((Number) ((w5x) obj3).getValue()).intValue();
                ybb ybbVar = wxsVar.e;
                if (iIntValue <= 1) {
                    ybbVar.invoke(sgb.a);
                } else if (num != null) {
                    ybbVar.invoke(new tgb(num.intValue() + 1, iIntValue));
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((Boolean) ((uhl) obj3).getValue()).booleanValue()) {
                    yuu yuuVar = (yuu) this.i;
                    yy1 yy1Var = (yy1) obj2;
                    cw8 cw8Var = yy1Var.j;
                    bw8 bw8Var = yy1Var.k;
                    e6x e6xVar = yuuVar.h;
                    Boolean bool = Boolean.FALSE;
                    e6xVar.getClass();
                    e6xVar.m(null, bool);
                    yuuVar.j.l(cw8Var);
                    yuuVar.k.l(bw8Var);
                }
                return Unit.a;
            case 3:
                Pair pair = (Pair) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uw1 uw1Var = (uw1) pair.b;
                dr9 dr9Var = (dr9) pair.c;
                if (((Boolean) ((uhl) obj3).getValue()).booleanValue()) {
                    cfz cfzVar = (cfz) obj2;
                    cfzVar.getClass();
                    uw1Var.getClass();
                    dr9Var.getClass();
                    cfzVar.u = uw1Var.b;
                    cfzVar.v = uw1Var.c;
                    cfzVar.w = uw1Var.d;
                    float[] fArr = uw1Var.a.a;
                    float fW = f9j.w(((float) Math.toDegrees(fArr[1])) + (-((float) dr9Var.b)));
                    float fW2 = f9j.w(((float) Math.toDegrees(fArr[0])) + (-((float) dr9Var.a)));
                    float fW3 = f9j.w((float) Math.toDegrees(fArr[2]));
                    iwt iwtVar = iwt.YXZ;
                    iwtVar.getClass();
                    float f3 = fW * 0.017453292f;
                    float f4 = fW2 * 0.017453292f;
                    float f5 = fW3 * 0.017453292f;
                    md20 yaw = iwtVar.getYaw();
                    yaw.getClass();
                    int[] iArr = tbd.a;
                    switch (iArr[yaw.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            f = f3;
                            break;
                        case 4:
                        case 5:
                        case 6:
                            f = f4;
                            break;
                        case 7:
                        case 8:
                        case 9:
                            f = f5;
                            break;
                        default:
                            k530.l("index must be X, Y, Z, R, G, B, S, T or P");
                            return null;
                    }
                    md20 pitch = iwtVar.getPitch();
                    pitch.getClass();
                    switch (iArr[pitch.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            f2 = f3;
                            break;
                        case 4:
                        case 5:
                        case 6:
                            f2 = f4;
                            break;
                        case 7:
                        case 8:
                        case 9:
                            f2 = f5;
                            break;
                        default:
                            k530.l("index must be X, Y, Z, R, G, B, S, T or P");
                            return null;
                    }
                    md20 roll = iwtVar.getRoll();
                    roll.getClass();
                    switch (iArr[roll.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            double d = f * 0.5f;
                            fCos = (float) Math.cos(d);
                            fSin = (float) Math.sin(d);
                            double d2 = f2 * 0.5f;
                            fCos2 = (float) Math.cos(d2);
                            fSin2 = (float) Math.sin(d2);
                            double d3 = f3 * 0.5f;
                            fCos3 = (float) Math.cos(d3);
                            fSin3 = (float) Math.sin(d3);
                            switch (gtr.a[iwtVar.ordinal()]) {
                                case 1:
                                    float f6 = fSin * fCos2;
                                    float f7 = fCos * fSin2;
                                    float f8 = fCos * fCos2;
                                    float f9 = fSin * fSin2;
                                    htrVar = new htr((f6 * fCos3) - (f7 * fSin3), (f8 * fSin3) - (f9 * fCos3), (f7 * fCos3) + (f6 * fSin3), (f8 * fCos3) + (f9 * fSin3));
                                    break;
                                case 2:
                                    float fA = h18.a(fSin2, fSin3, fCos, fSin * fCos2 * fCos3);
                                    float f10 = ((fSin2 * fCos) * fCos3) - ((fSin * fSin3) * fCos2);
                                    float f11 = fSin * fSin2;
                                    htrVar = new htr(fA, f10, h18.a(fSin3, fCos, fCos2, f11 * fCos3), ((fCos * fCos2) * fCos3) - (f11 * fSin3));
                                    break;
                                case 3:
                                    float f12 = fSin * fCos2;
                                    float f13 = fCos * fSin2;
                                    float f14 = fCos * fCos2;
                                    float f15 = fSin * fSin2;
                                    htrVar = new htr((f13 * fCos3) + (f12 * fSin3), (f12 * fCos3) - (f13 * fSin3), (f14 * fSin3) - (f15 * fCos3), (f14 * fCos3) + (f15 * fSin3));
                                    break;
                                case 4:
                                    float f16 = fSin * fSin2;
                                    float f17 = fCos * fCos2;
                                    float f18 = fSin * fCos2;
                                    float f19 = fCos * fSin2;
                                    htrVar = new htr((f17 * fSin3) + (f16 * fCos3), (f19 * fSin3) + (f18 * fCos3), (f19 * fCos3) - (f18 * fSin3), (f17 * fCos3) - (f16 * fSin3));
                                    break;
                                case 5:
                                    float f20 = fCos * fCos2;
                                    float f21 = fSin * fSin2;
                                    float f22 = fSin * fCos2;
                                    float f23 = fCos * fSin2;
                                    htrVar = new htr((f20 * fSin3) - (f21 * fCos3), (f23 * fCos3) + (f22 * fSin3), (f22 * fCos3) - (f23 * fSin3), (f20 * fCos3) + (f21 * fSin3));
                                    break;
                                case 6:
                                    float f24 = fCos * fSin2;
                                    float f25 = fSin * fCos2;
                                    float f26 = fSin * fSin2;
                                    float f27 = fCos * fCos2;
                                    htrVar = new htr((f24 * fCos3) - (f25 * fSin3), (f27 * fSin3) + (f26 * fCos3), (f24 * fSin3) + (f25 * fCos3), (f27 * fCos3) - (f26 * fSin3));
                                    break;
                                default:
                                    k530.a();
                                    return null;
                            }
                            cfzVar.z(x2j.A(cfzVar.c(), htrVar, cfzVar.f()));
                            break;
                        case 4:
                        case 5:
                        case 6:
                            f3 = f4;
                            double d4 = f * 0.5f;
                            fCos = (float) Math.cos(d4);
                            fSin = (float) Math.sin(d4);
                            double d5 = f2 * 0.5f;
                            fCos2 = (float) Math.cos(d5);
                            fSin2 = (float) Math.sin(d5);
                            double d6 = f3 * 0.5f;
                            fCos3 = (float) Math.cos(d6);
                            fSin3 = (float) Math.sin(d6);
                            switch (gtr.a[iwtVar.ordinal()]) {
                                case 1:
                                    float f28 = fSin * fCos2;
                                    float f29 = fCos * fSin2;
                                    float f30 = fCos * fCos2;
                                    float f31 = fSin * fSin2;
                                    htrVar = new htr((f28 * fCos3) - (f29 * fSin3), (f30 * fSin3) - (f31 * fCos3), (f29 * fCos3) + (f28 * fSin3), (f30 * fCos3) + (f31 * fSin3));
                                    break;
                                case 2:
                                    float fA2 = h18.a(fSin2, fSin3, fCos, fSin * fCos2 * fCos3);
                                    float f110 = ((fSin2 * fCos) * fCos3) - ((fSin * fSin3) * fCos2);
                                    float f111 = fSin * fSin2;
                                    htrVar = new htr(fA2, f110, h18.a(fSin3, fCos, fCos2, f111 * fCos3), ((fCos * fCos2) * fCos3) - (f111 * fSin3));
                                    break;
                                case 3:
                                    float f112 = fSin * fCos2;
                                    float f113 = fCos * fSin2;
                                    float f114 = fCos * fCos2;
                                    float f115 = fSin * fSin2;
                                    htrVar = new htr((f113 * fCos3) + (f112 * fSin3), (f112 * fCos3) - (f113 * fSin3), (f114 * fSin3) - (f115 * fCos3), (f114 * fCos3) + (f115 * fSin3));
                                    break;
                                case 4:
                                    float f116 = fSin * fSin2;
                                    float f117 = fCos * fCos2;
                                    float f118 = fSin * fCos2;
                                    float f119 = fCos * fSin2;
                                    htrVar = new htr((f117 * fSin3) + (f116 * fCos3), (f119 * fSin3) + (f118 * fCos3), (f119 * fCos3) - (f118 * fSin3), (f117 * fCos3) - (f116 * fSin3));
                                    break;
                                case 5:
                                    float f210 = fCos * fCos2;
                                    float f211 = fSin * fSin2;
                                    float f212 = fSin * fCos2;
                                    float f213 = fCos * fSin2;
                                    htrVar = new htr((f210 * fSin3) - (f211 * fCos3), (f213 * fCos3) + (f212 * fSin3), (f212 * fCos3) - (f213 * fSin3), (f210 * fCos3) + (f211 * fSin3));
                                    break;
                                case 6:
                                    float f214 = fCos * fSin2;
                                    float f215 = fSin * fCos2;
                                    float f216 = fSin * fSin2;
                                    float f217 = fCos * fCos2;
                                    htrVar = new htr((f214 * fCos3) - (f215 * fSin3), (f217 * fSin3) + (f216 * fCos3), (f214 * fSin3) + (f215 * fCos3), (f217 * fCos3) - (f216 * fSin3));
                                    break;
                                default:
                                    k530.a();
                                    return null;
                            }
                            cfzVar.z(x2j.A(cfzVar.c(), htrVar, cfzVar.f()));
                            break;
                        case 7:
                        case 8:
                        case 9:
                            f3 = f5;
                            double d7 = f * 0.5f;
                            fCos = (float) Math.cos(d7);
                            fSin = (float) Math.sin(d7);
                            double d8 = f2 * 0.5f;
                            fCos2 = (float) Math.cos(d8);
                            fSin2 = (float) Math.sin(d8);
                            double d9 = f3 * 0.5f;
                            fCos3 = (float) Math.cos(d9);
                            fSin3 = (float) Math.sin(d9);
                            switch (gtr.a[iwtVar.ordinal()]) {
                                case 1:
                                    float f218 = fSin * fCos2;
                                    float f219 = fCos * fSin2;
                                    float f32 = fCos * fCos2;
                                    float f33 = fSin * fSin2;
                                    htrVar = new htr((f218 * fCos3) - (f219 * fSin3), (f32 * fSin3) - (f33 * fCos3), (f219 * fCos3) + (f218 * fSin3), (f32 * fCos3) + (f33 * fSin3));
                                    break;
                                case 2:
                                    float fA3 = h18.a(fSin2, fSin3, fCos, fSin * fCos2 * fCos3);
                                    float f1110 = ((fSin2 * fCos) * fCos3) - ((fSin * fSin3) * fCos2);
                                    float f1111 = fSin * fSin2;
                                    htrVar = new htr(fA3, f1110, h18.a(fSin3, fCos, fCos2, f1111 * fCos3), ((fCos * fCos2) * fCos3) - (f1111 * fSin3));
                                    break;
                                case 3:
                                    float f1112 = fSin * fCos2;
                                    float f1113 = fCos * fSin2;
                                    float f1114 = fCos * fCos2;
                                    float f1115 = fSin * fSin2;
                                    htrVar = new htr((f1113 * fCos3) + (f1112 * fSin3), (f1112 * fCos3) - (f1113 * fSin3), (f1114 * fSin3) - (f1115 * fCos3), (f1114 * fCos3) + (f1115 * fSin3));
                                    break;
                                case 4:
                                    float f1116 = fSin * fSin2;
                                    float f1117 = fCos * fCos2;
                                    float f1118 = fSin * fCos2;
                                    float f1119 = fCos * fSin2;
                                    htrVar = new htr((f1117 * fSin3) + (f1116 * fCos3), (f1119 * fSin3) + (f1118 * fCos3), (f1119 * fCos3) - (f1118 * fSin3), (f1117 * fCos3) - (f1116 * fSin3));
                                    break;
                                case 5:
                                    float f2110 = fCos * fCos2;
                                    float f2111 = fSin * fSin2;
                                    float f2112 = fSin * fCos2;
                                    float f2113 = fCos * fSin2;
                                    htrVar = new htr((f2110 * fSin3) - (f2111 * fCos3), (f2113 * fCos3) + (f2112 * fSin3), (f2112 * fCos3) - (f2113 * fSin3), (f2110 * fCos3) + (f2111 * fSin3));
                                    break;
                                case 6:
                                    float f2114 = fCos * fSin2;
                                    float f2115 = fSin * fCos2;
                                    float f2116 = fSin * fSin2;
                                    float f2117 = fCos * fCos2;
                                    htrVar = new htr((f2114 * fCos3) - (f2115 * fSin3), (f2117 * fSin3) + (f2116 * fCos3), (f2114 * fSin3) + (f2115 * fCos3), (f2117 * fCos3) - (f2116 * fSin3));
                                    break;
                                default:
                                    k530.a();
                                    return null;
                            }
                            cfzVar.z(x2j.A(cfzVar.c(), htrVar, cfzVar.f()));
                            break;
                        default:
                            k530.l("index must be X, Y, Z, R, G, B, S, T or P");
                            return null;
                    }
                }
                return Unit.a;
            case 4:
                ek2 ek2Var = (ek2) obj3;
                li2 li2Var = (li2) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!Intrinsics.f(li2Var, hi2.a)) {
                    if (li2Var instanceof gi2) {
                        ((ek2) obj2).invoke(((gi2) li2Var).a);
                    } else if (li2Var instanceof ii2) {
                        ek2Var.invoke(new pm2(((ii2) li2Var).a));
                    } else if (li2Var instanceof ji2) {
                        ek2Var.invoke(new qm2(((ji2) li2Var).a));
                    } else if (!Intrinsics.f(li2Var, ki2.a)) {
                        k530.a();
                        return null;
                    }
                }
                return Unit.a;
            case 5:
                Object obj4 = this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                kyf kyfVar = (kyf) obj4;
                ?? r8 = (ExtendedFloatingActionButton) obj2;
                Context context = r8.getContext();
                context.getClass();
                boolean z = kyfVar instanceof jyf;
                if (z) {
                    r8.e(r8.w);
                } else {
                    r8.e(r8.x);
                }
                r8.setBackgroundTintList(ColorStateList.valueOf(j740.y(R.attr.denaliColorBackgroundAccent, context)));
                r8.setTextColor(j740.y(R.attr.denaliColorTextDark, context));
                r8.setElevation(context.getResources().getDimension(R.dimen.high_elevation));
                r8.setIconTint(ColorStateList.valueOf(j740.y(R.attr.denaliColorTextDark, context)));
                r8.setTypeface(context.getResources().getFont(R.font.qazaqtouraeonik_medium));
                ViewGroup.LayoutParams layoutParams = r8.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = r8.getContext().getResources().getDimensionPixelSize(R.dimen.space_24);
                }
                if (r8.C) {
                    r8.setPadding(r8.getContext().getResources().getDimensionPixelSize(R.dimen.space_16), r8.getContext().getResources().getDimensionPixelSize(R.dimen.space_12), r8.getContext().getResources().getDimensionPixelSize(R.dimen.space_16), r8.getContext().getResources().getDimensionPixelSize(R.dimen.space_12));
                }
                jyf jyfVar = z ? (jyf) kyfVar : null;
                float f34 = jyfVar != null ? jyfVar.a : 0.0f;
                int dimensionPixelSize = r8.getResources().getDimensionPixelSize(R.dimen.space_24);
                int dimensionPixelSize2 = (r8.getResources().getDimensionPixelSize(R.dimen.homepage_map_button_height) + dimensionPixelSize) * (-1);
                Number numberValueOf = f34 > 0.0f ? Float.valueOf((f34 * dimensionPixelSize) + ((1.0f - f34) * dimensionPixelSize2)) : Integer.valueOf(dimensionPixelSize2);
                ViewGroup.LayoutParams layoutParams2 = r8.getLayoutParams();
                r7 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : 0;
                if (r7 != 0) {
                    ((ViewGroup.MarginLayoutParams) r7).bottomMargin = numberValueOf.intValue();
                    r8.setLayoutParams(r7);
                }
                return Unit.a;
            case 6:
                gc3 gc3Var = (gc3) obj3;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                to6 to6Var = (to6) this.i;
                zks zksVar = new zks();
                if (al6.t0(to6Var) && (cropImageView = (CropImageView) ((hc3) obj2).c.get()) != null) {
                    zksVar.b = true;
                    cropImageView.M = null;
                    cropImageView.h();
                    yw6 yw6Var = cropImageView.C;
                    if (yw6Var != null) {
                        Uri uri = gc3Var.b;
                        Exception exc = gc3Var.c;
                        float[] cropPoints = cropImageView.getCropPoints();
                        cropImageView.getCropRect();
                        cropImageView.getWholeImageRect();
                        cropImageView.getRotatedDegrees();
                        int i = gc3Var.d;
                        cropPoints.getClass();
                        ((CropImageActivity) yw6Var).t(uri, exc, i);
                    }
                }
                if (!zksVar.b && (bitmap = gc3Var.a) != null) {
                    bitmap.recycle();
                }
                return Unit.a;
            case 7:
                uc3 uc3Var = (uc3) obj3;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                to6 to6Var2 = (to6) this.i;
                zks zksVar2 = new zks();
                if (al6.t0(to6Var2) && (cropImageView2 = (CropImageView) ((vc3) obj2).f.get()) != null) {
                    zksVar2.b = true;
                    Exception exc2 = uc3Var.g;
                    cropImageView2.L = null;
                    cropImageView2.h();
                    if (exc2 == null) {
                        int i2 = uc3Var.d;
                        cropImageView2.k = i2;
                        cropImageView2.m = uc3Var.e;
                        cropImageView2.n = uc3Var.f;
                        cropImageView2.f(uc3Var.b, 0, uc3Var.a, uc3Var.c, i2);
                    }
                    cx6 cx6Var = cropImageView2.B;
                    if (cx6Var != null) {
                        CropImageActivity cropImageActivity = (CropImageActivity) cx6Var;
                        if (exc2 == null) {
                            CropImageOptions cropImageOptions = cropImageActivity.d;
                            if (cropImageOptions == null) {
                                Intrinsics.l("cropImageOptions");
                                throw null;
                            }
                            Rect rect = cropImageOptions.W;
                            if (rect != null && (cropImageView4 = cropImageActivity.e) != null) {
                                cropImageView4.setCropRect(rect);
                            }
                            CropImageOptions cropImageOptions2 = cropImageActivity.d;
                            if (cropImageOptions2 == null) {
                                Intrinsics.l("cropImageOptions");
                                throw null;
                            }
                            int i3 = cropImageOptions2.X;
                            if (i3 > 0 && (cropImageView3 = cropImageActivity.e) != null) {
                                cropImageView3.setRotatedDegrees(i3);
                            }
                            CropImageOptions cropImageOptions3 = cropImageActivity.d;
                            if (cropImageOptions3 == null) {
                                Intrinsics.l("cropImageOptions");
                                throw null;
                            }
                            if (cropImageOptions3.D1) {
                                cropImageActivity.s();
                            }
                        } else {
                            cropImageActivity.t(null, exc2, 1);
                        }
                    }
                }
                if (!zksVar2.b && (bitmap2 = uc3Var.b) != null) {
                    bitmap2.recycle();
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lk3 lk3Var = (lk3) obj2;
                String str = (String) obj3;
                try {
                    ect ectVar = gct.c;
                    tfj.h(lk3Var.c, "BrazeDeepLinkParser", "Detected brace ablink domain. Performing redirect in the app", null, null, null, 28);
                    t2o t2oVarNewBuilder = lk3Var.b.newBuilder();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    t2oVarNewBuilder.f(10L, timeUnit);
                    t2oVarNewBuilder.A = ua20.c(RtspHeaders.Values.TIMEOUT, 10L, timeUnit);
                    t2oVarNewBuilder.d(10L, timeUnit);
                    t2oVarNewBuilder.h = false;
                    OkHttpClient okHttpClientB = t2oVarNewBuilder.b();
                    m6t m6tVar = new m6t();
                    m6tVar.h(str);
                    m6tVar.d();
                    kbt kbtVarExecute = FirebasePerfOkHttpClient.execute(okHttpClientB.newCall(m6tVar.b()));
                    try {
                        fctVar = kbtVarExecute.g.f("location");
                        kbtVarExecute.close();
                        Throwable thB = gct.b(fctVar);
                        if (thB != null) {
                            tfj.h(lk3Var.c, "BrazeDeepLinkParser", rr4.l("Unable to process Braze deep link: ", str), thB, null, null, 24);
                        }
                        if (fctVar instanceof fct) {
                            return null;
                        }
                        return fctVar;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(kbtVarExecute, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th3);
                }
                break;
            case 9:
                q15 q15Var = (q15) this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(!((Set) obj3).contains(jys.m551boximpl(q15Var.m626getIdDKY8Xjw())));
            case 10:
                Object obj5 = this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((v7b) ((s0f) obj3).c).f(new xw5(((Boolean) ((q3c) obj2).F2.b.getValue()).booleanValue(), (s5w) obj5));
                return Unit.a;
            case 11:
                Object obj6 = this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List<d26> list = (List) obj6;
                w7f w7fVar = (w7f) obj2;
                k3l k3lVar = ((ConnectSuggestionsFragment) obj3).g;
                if (k3lVar == null) {
                    Intrinsics.l("suggestionItemFactory");
                    throw null;
                }
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (d26 d26Var : list) {
                    a36 a36VarQ = p9q.Q(d26Var, (Context) k3lVar.c, true, true, false, 8);
                    s16 s16Var = a36VarQ == null ? null : new s16(d26Var.getConnection().getUser().getRemoteId(), a36VarQ, (jv1) k3lVar.d, (ft4) k3lVar.e, (l8i) k3lVar.f, null, 0, ((b06) k3lVar.g).a((x16) k3lVar.h), 224);
                    if (s16Var != null) {
                        arrayList.add(s16Var);
                    }
                }
                w7fVar.k(arrayList, true);
                return Unit.a;
            case 12:
                Object obj7 = this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cvk cvkVar = (cvk) obj7;
                ?? r1 = (i5n) ((pl40) obj2).d;
                tuc tucVar = (tuc) obj3;
                l8i l8iVar = (l8i) tucVar.b;
                cvkVar.getClass();
                if (cvkVar instanceof xuk) {
                    xuk xukVar = (xuk) cvkVar;
                    String str2 = xukVar.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    List list2 = xukVar.b;
                    if (!list2.isEmpty()) {
                        List<suk> list3 = list2;
                        C = new ArrayList(jz4.q(10, list3));
                        for (suk sukVar : list3) {
                            if (sukVar != null) {
                                if (sukVar instanceof puk) {
                                    mukVar = new ouk(l8iVar, new tck(tucVar, b2));
                                } else if (sukVar instanceof ruk) {
                                    ruk rukVar = (ruk) sukVar;
                                    mukVar = new muk(rukVar.b, rukVar, (l8i) tucVar.b, new pbf(tucVar, (byte) 29));
                                }
                                C.add(mukVar);
                            }
                            k530.a();
                            return null;
                        }
                    }
                    C = a.c(new nuk(l8iVar, str2));
                } else if (cvkVar instanceof bvk) {
                    C = a.c(new nuk(l8iVar, ((bvk) cvkVar).a()));
                } else {
                    if (!(cvkVar instanceof yuk)) {
                        k530.a();
                        return null;
                    }
                    C = y9a.b;
                }
                r1.k(C);
                return Unit.a;
            case 13:
                yu6 yu6Var = (yu6) this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new cgu(new ov4((x930) obj2, yu6Var.a, yu6Var.b, yu6Var.c, yu6Var.d, (zks) obj3, null));
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                va7 va7Var = (va7) this.i;
                ofy ofyVar = va7Var.b;
                String str3 = (String) obj2;
                File fileA = va7Var.a(str3);
                if (fileA == null) {
                    return Unit.a;
                }
                File file = new File(fileA.getParentFile(), d6e.m(fileA.getName(), DiskFileUpload.postfix));
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    ua7 ua7Var = (ua7) obj3;
                    try {
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new BufferedOutputStream(fileOutputStream));
                        try {
                            k4q.H(va7Var.d, ua7.Companion.serializer(), ua7Var, gZIPOutputStream);
                            Unit unit = Unit.a;
                            gZIPOutputStream.close();
                            fileOutputStream.close();
                            if (fileA.exists()) {
                                fileA.delete();
                            }
                            if (file.renameTo(fileA)) {
                                tfj.i(ofyVar.a(), "CustomRouteDraftFileDataSource", "Draft saved | size=" + fileA.length() + " bytes | path=" + fileA.getAbsolutePath(), null, 12);
                                return Unit.a;
                            }
                            file.delete();
                            tfj.k(ofyVar.a(), "CustomRouteDraftFileDataSource", "Failed to rename draft file, from=" + file.getAbsolutePath() + " to=" + fileA.getAbsolutePath(), null, null, null, 28);
                            return Unit.a;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                vbh.o(gZIPOutputStream, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } catch (Throwable th7) {
                            vbh.o(fileOutputStream, th6);
                            throw th7;
                        }
                    }
                } catch (Exception e) {
                    file.delete();
                    tfj.k(ofyVar.a(), "CustomRouteDraftFileDataSource", rr4.l("Error saving draft key=", str3), e, null, null, 24);
                }
                break;
            case 15:
                oau oauVar = (oau) this.i;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                t1u t1uVarA = oauVar.a();
                s1u s1uVar = jv7.l;
                Iterator it = t1uVarA.i.iterator();
                List list4 = (List) obj3;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((((r0u) it2.next()).d.isEmpty() || !it.hasNext()) ? jv7.l : (s1u) it.next());
                }
                return t1u.a(t1uVarA, null, 0.0d, 0.0d, 0.0d, null, arrayList2, 255);
            case 16:
                ghl ghlVar = (ghl) this.i;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ghlVar.e((d0r) obj2, obj3);
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                to6 to6Var3 = (to6) this.i;
                ap8 ap8Var = (ap8) obj2;
                ycd ycdVar = ap8Var.f;
                b9j b9jVar = (b9j) obj3;
                ln1.f0(to6Var3, null, null, new vo8(ycdVar, b9jVar, ap8Var, (Continuation) null), 3);
                ln1.f0(to6Var3, null, null, new vo8(ap8Var, ycdVar, b9jVar, (Continuation) null), 3);
                ln1.f0(to6Var3, null, null, new ym7((Object) ycdVar, (Object) b9jVar, (Continuation) r7, (byte) 16), 3);
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                qq4 qq4Var = (qq4) ((uhl) obj3).getValue();
                Float f35 = qq4Var != null ? new Float(qq4Var.b) : null;
                if (((qq4) this.i) == null && f35 != null && f35.floatValue() < 1.0f) {
                    ((Function1) obj2).invoke(o3m.b);
                }
                return Unit.a;
            case 19:
                ghl ghlVar2 = (ghl) this.i;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d0r d0rVar = s5a.c;
                l5a l5aVar = (l5a) obj2;
                d0r d0rVar2 = new d0r(rr4.l("embedded_upsell_cooloff_end_", l5aVar.name()));
                ((duy) ((s5a) obj3).b).getClass();
                Long l = new Long(wu9.f(l5aVar.m565getDurationUwyO8pc()) + System.currentTimeMillis());
                ghlVar2.getClass();
                ghlVar2.f(d0rVar2, l);
                return Unit.a;
            case 20:
                pr4 pr4Var = (pr4) obj3;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                nbb nbbVar = (nbb) this.i;
                kw2 kw2VarD6 = nbbVar.D6((String) obj2);
                gxr gxrVar = kw2VarD6 instanceof gxr ? (gxr) kw2VarD6 : null;
                if (gxrVar == null) {
                    return Unit.a;
                }
                Object objFirstOrNull = CollectionsKt.firstOrNull(gxrVar.d);
                xiw xiwVar = objFirstOrNull instanceof xiw ? (xiw) objFirstOrNull : null;
                if (xiwVar == null) {
                    return Unit.a;
                }
                xiwVar.c = (int) ((Number) pr4Var.f()).floatValue();
                xiwVar.d = (int) ((Number) pr4Var.l()).floatValue();
                nbbVar.n = gxrVar.a(nbbVar.n, xiwVar);
                nbbVar.B6();
                nbbVar.C6();
                return Unit.a;
            case 21:
                return b(obj);
            case 22:
                Object obj8 = this.i;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                wx8 wx8Var = (wx8) obj2;
                List<v0g> list5 = (List) obj8;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list5));
                for (v0g v0gVar : list5) {
                    Function2 function2 = (Function2) obj3;
                    arrayList3.add(new ux8(v0gVar.a, v0gVar.b, v0gVar.c, new p6c(function2, v0gVar, (byte) 0), new p6c(function2, v0gVar, (byte) 1)));
                }
                List list6 = wx8Var.c;
                wx8Var.c = arrayList3;
                oo3.v(new tx8(arrayList3, list6), true).c(wx8Var);
                return Unit.a;
            case 23:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                fac facVar = (fac) this.i;
                tfg tfgVar = (tfg) obj2;
                bpy bpyVar = (bpy) obj3;
                facVar.getClass();
                tfgVar.getClass();
                facVar.B6();
                boolean zIsEmpty = tfgVar.b.isEmpty();
                e6x e6xVar2 = facVar.d;
                if (zIsEmpty) {
                    e6xVar2.getClass();
                    e6xVar2.m(null, hac.a);
                } else {
                    iac iacVar = new iac(tfgVar, 0, false, bpyVar);
                    e6xVar2.getClass();
                    e6xVar2.m(null, iacVar);
                }
                return Unit.a;
            case 24:
                x20 x20Var = (x20) this.i;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                h1e h1eVar = ((phc) obj2).c;
                xk10 xk10Var = (xk10) obj3;
                xk10Var.getClass();
                boolean z2 = (xk10Var instanceof bk10) || (xk10Var instanceof ek10);
                Integer num2 = xk10Var.c;
                return h1eVar.b(x20Var, z2, new bpy(num2 != null ? num2.intValue() : xk10Var.c()));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return e(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ghl ghlVar3 = (ghl) this.i;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ggc ggcVar = (ggc) obj3;
                try {
                    ect ectVar3 = gct.c;
                    String overrideKey = ggcVar.getOverrideKey();
                    overrideKey.getClass();
                    Boolean bool2 = (Boolean) ghlVar3.c(new d0r(overrideKey));
                    fctVar2 = Intrinsics.f(bool2, Boolean.TRUE) ? mf8.TOGGLE_ON : Intrinsics.f(bool2, Boolean.FALSE) ? mf8.TOGGLE_OFF : null;
                    break;
                } catch (Throwable th8) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th8);
                }
                thc thcVar = (thc) obj2;
                Throwable thB2 = gct.b(fctVar2);
                if (thB2 == null) {
                    return (mf8) fctVar2;
                }
                tfj.h(thcVar.b.a(), "FeatureToggleOverrideWorkerImpl", rr4.l("Problem getting feature flag override for ", ggcVar.getOverrideKey()), thB2, null, null, 24);
                ln1.f0(thcVar.c, null, null, new rhc(thcVar, ggcVar, r7, b2), 3);
                return null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return f(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return g(obj);
            default:
                ghl ghlVar4 = (ghl) this.i;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ghlVar4.getClass();
                ghlVar4.f(new d0r(((isp) obj2).a()), (String) obj3);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs(Continuation continuation, Object obj, Object obj2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }
}
