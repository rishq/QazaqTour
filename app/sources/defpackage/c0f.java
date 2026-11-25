package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraDevice;
import android.location.Location;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonAccentSmall;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import io.ktor.utils.io.ByteChannelKt;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLSocket;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c0f {
    public static final gh5 a = new gh5(false, -40821690, new if4(2));
    public static final gh5 b = new gh5(false, -97886842, new kh5(9));
    public static final gh5 c = new gh5(false, 1150607296, new yh5(25));
    public static final gh5 d = new gh5(false, -1231296311, new yh5(26));
    public static final gh5 e = new gh5(false, 587795532, new li5(1));
    public static final gh5 f = new gh5(false, 1365851806, new li5(2));
    public static final q79 g = new q79();
    public static final uc10 h = new uc10(0, 0);
    public static final v540 i = new v540((byte) 16);

    public static rkr A(ekr ekrVar, zg1 zg1Var, zg1 zg1Var2, boolean z, zt8 zt8Var, ysw yswVar) {
        if (ekrVar == null) {
            a(7);
            throw null;
        }
        if (zg1Var == null) {
            a(8);
            throw null;
        }
        if (zg1Var2 == null) {
            a(9);
            throw null;
        }
        if (zt8Var == null) {
            a(10);
            throw null;
        }
        if (yswVar == null) {
            a(11);
            throw null;
        }
        rkr rkrVar = new rkr(ekrVar, zg1Var, ekrVar.k(), zt8Var, z, false, false, ew3.DECLARATION, null, yswVar);
        rkrVar.o = rkr.w0(rkrVar, ekrVar.getType(), zg1Var2);
        return rkrVar;
    }

    public static final boolean B(long j, long j2) {
        return j == j2;
    }

    public static String C(long j, leg legVar, String str, String str2) {
        legVar.getClass();
        return new oeg(str, d6e.j(j, "v4/trails/", "/static_map"), legVar, new sdg(2), str2, false, null, false, false, null, null, null, null, null, null, 65504).p;
    }

    public static c5e D() {
        return c5e.b;
    }

    public static final Map E(Activity activity) {
        if (activity == null) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            return aaaVar;
        }
        Set set = qlf.d;
        Set set2 = qlf.d;
        int iA = rjk.a(jz4.q(10, set2));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : set2) {
            linkedHashMap.put(obj, Boolean.valueOf(szr.S(activity, (String) obj)));
        }
        return linkedHashMap;
    }

    public static final dvk F(emr emrVar, dkl dklVar, p410 p410Var, boolean z, boolean z2, boolean z3) {
        dklVar.getClass();
        uhe uheVar = ndh.d;
        uheVar.getClass();
        hdh hdhVar = (hdh) z7j.K(emrVar, uheVar);
        if (hdhVar != null) {
            if (z) {
                z5c z5cVar = odh.a;
                jch jchVarB = odh.b(emrVar, dklVar, p410Var, z3);
                if (jchVarB != null) {
                    return mcj.L(jchVarB);
                }
            } else if (z2 && (hdhVar.c & 2) == 2) {
                fdh fdhVar = hdhVar.e;
                fdhVar.getClass();
                String string = dklVar.getString(fdhVar.d);
                String string2 = dklVar.getString(fdhVar.e);
                string.getClass();
                string2.getClass();
                return new dvk(string.concat(string2));
            }
        }
        return null;
    }

    public static int H(long j) {
        return Long.hashCode(j);
    }

    public static int I(String str) {
        if (str == null) {
            return -1;
        }
        String strN = b4l.n(str);
        strN.getClass();
        switch (strN) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/eac3":
                return 0;
            case "video/mp2p":
                return 10;
            case "video/mp2t":
                return 11;
            case "video/webm":
            case "audio/x-matroska":
            case "application/webm":
            case "audio/webm":
            case "video/x-matroska":
                return 6;
            case "audio/amr-wb":
            case "audio/amr":
            case "audio/3gpp":
                return 3;
            case "image/avif":
                return 21;
            case "image/heic":
            case "image/heif":
                return 20;
            case "image/jpeg":
                return 14;
            case "image/webp":
                return 18;
            case "application/mp4":
            case "audio/mp4":
            case "video/mp4":
                return 8;
            case "video/x-msvideo":
                return 16;
            case "text/vtt":
                return 13;
            case "image/bmp":
                return 19;
            case "image/png":
                return 17;
            case "video/x-flv":
                return 5;
            case "audio/ac4":
                return 1;
            case "audio/ogg":
                return 9;
            case "audio/wav":
                return 12;
            case "audio/flac":
                return 4;
            case "audio/midi":
                return 15;
            case "audio/mpeg":
                return 7;
            default:
                return -1;
        }
    }

    public static int J(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static final e7i K(u8h u8hVar, emv emvVar) {
        u8hVar.getClass();
        emvVar.getClass();
        al6 al6VarB = emvVar.b();
        if (al6VarB instanceof wuq) {
            return e7i.POLY_OBJ;
        }
        if (Intrinsics.f(al6VarB, aex.v)) {
            return e7i.LIST;
        }
        if (!Intrinsics.f(al6VarB, aex.w)) {
            return e7i.OBJ;
        }
        emv emvVarN = n(emvVar.h(0), u8hVar.b);
        al6 al6VarB2 = emvVarN.b();
        if ((al6VarB2 instanceof e5r) || Intrinsics.f(al6VarB2, kmv.u)) {
            return e7i.MAP;
        }
        throw ut3.L(emvVarN);
    }

    public static void L(l76 l76Var, View view, float[] fArr) {
        Class<?> cls = view.getClass();
        String str = "set" + l76Var.b;
        try {
            int i2 = tv7.a[l76Var.c.ordinal()];
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            boolean z = true;
            switch (i2) {
                case 1:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 2:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 3:
                    Method method = cls.getMethod(str, Drawable.class);
                    int iO = (o((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (o((int) (fArr[3] * 255.0f)) << 24) | (o((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | o((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iO);
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((o((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (o((int) (fArr[3] * 255.0f)) << 24) | (o((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | o((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 5:
                    throw new RuntimeException("unable to interpolate strings " + l76Var.b);
                case 6:
                    Method method2 = cls.getMethod(str, Boolean.TYPE);
                    if (fArr[0] <= 0.5f) {
                        z = false;
                    }
                    method2.invoke(view, Boolean.valueOf(z));
                    return;
                case 7:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e2) {
            StringBuilder sbU = u.u("Cannot access method ", str, " on View \"");
            sbU.append(cvt.z(view));
            sbU.append("\"");
            Log.e("CustomSupport", sbU.toString(), e2);
        } catch (NoSuchMethodException e3) {
            StringBuilder sbU2 = u.u("No method ", str, " on View \"");
            sbU2.append(cvt.z(view));
            sbU2.append("\"");
            Log.e("CustomSupport", sbU2.toString(), e3);
        } catch (InvocationTargetException e4) {
            StringBuilder sbU3 = u.u("Cannot invoke method ", str, " on View \"");
            sbU3.append(cvt.z(view));
            sbU3.append("\"");
            Log.e("CustomSupport", sbU3.toString(), e4);
        }
    }

    public static final Location M(vie vieVar) {
        Location location = new Location("");
        location.setLatitude(vieVar.b);
        location.setLongitude(vieVar.c);
        return location;
    }

    public static final vie N(Location location) {
        location.getClass();
        return new vie(location.getLatitude(), location.getLongitude(), (n3l) null);
    }

    public static String O(long j) {
        return d6e.j(j, "ObjectId(value=", ")");
    }

    public static /* synthetic */ void a(int i2) {
        String str = (i2 == 12 || i2 == 23 || i2 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i2 == 12 || i2 == 23 || i2 == 25) ? 2 : 3];
        switch (i2) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                objArr[0] = "enumClass";
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                objArr[0] = "owner";
                break;
        }
        if (i2 == 12) {
            objArr[1] = "createSetter";
        } else if (i2 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i2 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i2) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[2] = "isEnumValuesMethod";
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i2 != 12 && i2 != 23 && i2 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static final void b(final cv cvVar, final int i2, final Function0 function0, final Function1 function1, final Function1 function2, o7l o7lVar, final float f2, final boolean z, rk5 rk5Var, final int i3) {
        float f3;
        wce wceVar;
        final o7l o7lVar2;
        f6s f6sVarE;
        Function2 function3;
        cvVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1532097100);
        int i4 = i3 | (wceVar2.h(cvVar) ? 4 : 2) | (wceVar2.f(i2) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192) | 196608 | (wceVar2.e(f2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.i(z) ? 8388608 : 4194304);
        if (wceVar2.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            final oo ooVar = (oo) CollectionsKt.W(i2, cvVar.a);
            if (ooVar == null) {
                f6sVarE = wceVar2.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function3 = new Function2(i2, function0, function1, function2, f2, z, i3) { // from class: bo
                        public final /* synthetic */ boolean c;
                        public final /* synthetic */ Function0 d;
                        public final /* synthetic */ Function1 e;
                        public final /* synthetic */ Function1 f;
                        public final /* synthetic */ float g;
                        public final /* synthetic */ boolean h;

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(1);
                            cv cvVar2 = this.b;
                            boolean z2 = this.c;
                            Function0 function4 = this.d;
                            Function1 function5 = this.e;
                            Function1 function6 = this.f;
                            l7l l7lVar = l7l.b;
                            float f4 = this.g;
                            boolean z3 = this.h;
                            c0f.b(cvVar2, z2 ? 1 : 0, function4, function5, function6, l7lVar, f4, z3, (rk5) obj, iI0);
                            return Unit.a;
                        }
                    };
                }
            } else {
                f3 = f2;
                final int iN = ((j39) wceVar2.n(lm5.h)).N(f3);
                Object objO0 = wceVar2.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = ho.b;
                    wceVar2.R0(objO0);
                }
                y3e y3eVar = (y3e) ((dfh) objO0);
                Object objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new z9((byte) 11);
                    wceVar2.R0(objO1);
                }
                Function1 function4 = (Function1) objO1;
                boolean zF = wceVar2.f(iN) | wceVar2.j(ooVar) | ((i4 & 14) == 4) | ((29360128 & i4) == 8388608) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | ((i4 & 57344) == 16384);
                Object objO2 = wceVar2.o0();
                if (zF || objO2 == pk5Var) {
                    Function1 function5 = new Function1() { // from class: co
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            ejz ejzVar = (ejz) obj;
                            ejzVar.getClass();
                            LinearLayout linearLayout = ejzVar.a;
                            linearLayout.getClass();
                            linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), iN);
                            AdManagerAdView adManagerAdView = ejzVar.f;
                            po poVar = new po(b0f.m(adManagerAdView.getResponseInfo()), adManagerAdView.getAdUnitId(), b0f.g(adManagerAdView.getResponseInfo()));
                            qpy qpyVar = cvVar.b;
                            fo foVar = new fo(function1, poVar, (byte) 0);
                            fo foVar2 = new fo(function2, poVar, (byte) 1);
                            TextView textView = ejzVar.c;
                            DenaliButtonAccentSmall denaliButtonAccentSmall = ejzVar.d;
                            boolean z2 = z;
                            textView.setVisibility(z2 ? 8 : 0);
                            denaliButtonAccentSmall.setVisibility(z2 ? 0 : 8);
                            if (z2) {
                                textView = denaliButtonAccentSmall;
                            }
                            textView.setOnClickListener(new go(foVar, (byte) 0));
                            Context context = linearLayout.getContext();
                            context.getClass();
                            textView.setText(qpyVar.j(context));
                            adManagerAdView.b(ooVar);
                            adManagerAdView.setAdListener(new io(function0, ejzVar, foVar2));
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(function5);
                    objO2 = function5;
                }
                l7l l7lVar = l7l.b;
                wceVar = wceVar2;
                uwm.d(y3eVar, l7lVar, function4, null, (Function1) objO2, wceVar, 438);
                o7lVar2 = l7lVar;
            }
            f6sVarE.d = function3;
        }
        f3 = f2;
        wceVar = wceVar2;
        wceVar.w0();
        o7lVar2 = o7lVar;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final float f4 = f3;
            function3 = new Function2(i2, function0, function1, function2, o7lVar2, f4, z, i3) { // from class: eo
                public final /* synthetic */ boolean c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ Function1 e;
                public final /* synthetic */ Function1 f;
                public final /* synthetic */ o7l g;
                public final /* synthetic */ float h;
                public final /* synthetic */ boolean i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    cv cvVar2 = this.b;
                    boolean z2 = this.c;
                    Function0 function6 = this.d;
                    Function1 function7 = this.e;
                    Function1 function8 = this.f;
                    o7l o7lVar3 = this.g;
                    float f5 = this.h;
                    boolean z3 = this.i;
                    c0f.b(cvVar2, z2 ? 1 : 0, function6, function7, function8, o7lVar3, f5, z3, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
            f6sVarE.d = function3;
        }
    }

    public static final void c(b42 b42Var, u22 u22Var, ahz ahzVar, dol dolVar, rk5 rk5Var, int i2) {
        b42Var.getClass();
        u22Var.getClass();
        ahzVar.getClass();
        dolVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2106675825);
        int i3 = i2 | (wceVar.h(b42Var) ? 4 : 2) | (wceVar.h(u22Var) ? 32 : 16) | (wceVar.h(ahzVar) ? 256 : 128) | (wceVar.j(dolVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new lr((Object) b42Var, (Object) u22Var, (Object) ahzVar, (byte) 5);
                wceVar.R0(objO0);
            }
            p45.i(dolVar, "area_trail_list", null, null, null, null, null, null, (Function1) objO0, wceVar, ((i3 >> 9) & 14) | 48, 1020);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) b42Var, (Object) u22Var, (Object) ahzVar, (Object) dolVar, i2, (byte) 5);
        }
    }

    public static final void d(o7l o7lVar, ufx ufxVar, boolean z, Function0 function0, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        ufx ufxVar2;
        ufx ufxVar3;
        ufx ufxVar4;
        ufx ufxVar5;
        ufx ufxVar6;
        int i5;
        ufx ufxVar7;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-301965133);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
            o7lVar2 = o7lVar;
        } else if ((i2 & 6) == 0) {
            o7lVar2 = o7lVar;
            i4 = (wceVar.h(o7lVar2) ? 4 : 2) | i2;
        } else {
            o7lVar2 = o7lVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                ufx ufxVar8 = ufxVar;
                boolean zH = wceVar.h(ufxVar8);
                ufxVar6 = ufxVar8;
                if (zH) {
                    i5 = 32;
                    ufxVar7 = ufxVar8;
                }
                i4 |= i5;
                ufxVar2 = ufxVar7;
            } else {
                ufxVar6 = ufxVar;
            }
            i5 = 16;
            ufxVar7 = ufxVar6;
            i4 |= i5;
            ufxVar2 = ufxVar7;
        } else {
            ufxVar2 = ufxVar;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.j(gh5Var) ? 16384 : 8192;
        }
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                o7l o7lVar3 = i6 != 0 ? l7l.b : o7lVar2;
                if ((i3 & 2) != 0) {
                    mx8 mx8Var = zfx.a;
                    i4 &= -113;
                    ufxVar4 = gz8.d;
                } else {
                    ufxVar4 = ufxVar2;
                }
                ufxVar5 = ufxVar4;
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
                ufxVar5 = ufxVar2;
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    ufxVar5 = ufxVar2;
                }
            }
            wceVar.x();
            o7l o7lVarM = uq50.m(hzg.i(o7lVar2, pwt.b(8.0f)), 1.0f, ufxVar5.a(wceVar, (i4 >> 3) & 14).a, pwt.b(8.0f));
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar);
            }
            o7l o7lVarB = b.b(o7lVarM, (lgl) objO0, (sig) wceVar.n(tig.a), z, null, null, function0, 24);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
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
            hza.i((i4 >> 12) & 14, gh5Var, wceVar, true);
            ufxVar3 = ufxVar5;
        } else {
            wceVar.w0();
            ufxVar3 = ufxVar2;
        }
        o7l o7lVar4 = o7lVar2;
        ufx ufxVar9 = ufxVar3;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v73(o7lVar4, ufxVar9, z, function0, gh5Var, i2, i3);
        }
    }

    public static final void e(to5 to5Var, o7l o7lVar, rk5 rk5Var, int i2) {
        to5Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-19465035);
        int i3 = (wceVar.f(to5Var.ordinal()) ? 4 : 2) | i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            w6f w6fVarZ = sao.Z(to5Var);
            float fMo568getMeasurementD9Ej5fM = m8g.ExtraLarge.mo568getMeasurementD9Ej5fM();
            l7l l7lVar = l7l.b;
            o7l o7lVarN = phw.n(l7lVar, fMo568getMeasurementD9Ej5fM);
            owt owtVar = pwt.a;
            o7l o7lVarX = isg.X(o7lVarN, 2.0f, owtVar, false, 28);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(ut3.F0(yg8.n(o7lVarX, e19.d.d(wceVar), owtVar), 3.0f), w6fVarZ.b.a(wceVar, 0).a, owtVar);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN2);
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
            oo3.g(w6fVarZ.a.a(w6fVarZ.d, wceVar), null, phw.n(l7lVar, m8g.Medium.mo568getMeasurementD9Ej5fM()), new ee3(w6fVarZ.c.a(wceVar, 0).a, 5), wceVar, 48, 56);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(to5Var, o7lVar, i2, (byte) 15);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static final void f(qx6 qx6Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        vuh vuhVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        qa0 qa0Var;
        wa1 wa1Var3;
        ja3 ja3Var;
        l7l l7lVar;
        n3l n3lVar = qx6Var.b;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1200863425);
        int i3 = i2 | (wceVar.h(qx6Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            float f2 = y29.H;
            o7l o7lVarI0 = ut3.I0(o7lVarE, f2, f2, f2, y29.G);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var4 = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var4);
            wa1 wa1Var5 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var6 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var6);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var7 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var7);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE2 = phw.e(l7lVar2, 1.0f);
            ofj ofjVar = al6.h;
            ja3 ja3Var2 = jy9.l;
            idu iduVarA = hdu.a(ofjVar, ja3Var2, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            ofj ofjVar2 = ofjVar;
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var4);
            h7z.f(wceVar, q2qVarP2, wa1Var5);
            u.A(iHashCode2, wceVar, wa1Var6, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF2, wa1Var7);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.trail_details_crop_activity_distance);
            riy riyVar = riy.Size300;
            vuh vuhVar3 = vuhVar2;
            vlfVar.y(bpyVar, null, null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            if (n3lVar == null) {
                wceVar.F0(-96880155);
                wceVar.w(false);
            } else {
                wceVar.F0(-96880154);
                cc10 cc10Var = qx6Var.f ? q3l.a : ggg.a;
                Resources resources = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getResources();
                resources.getClass();
                vlfVar.y(dpy.f(cc10Var.j(resources, n3lVar.a)), null, null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            ?? r0 = 1;
            wceVar.w(true);
            wu9 wu9Var = qx6Var.a;
            if (wu9Var == null) {
                wceVar.F0(1124999102);
                wceVar.w(false);
                wa1Var = wa1Var4;
                wa1Var3 = wa1Var6;
                qa0Var = qa0Var2;
                wa1Var2 = wa1Var7;
                ja3Var = ja3Var2;
                l7lVar = l7lVar2;
            } else {
                wceVar.F0(1124999103);
                long j = wu9Var.b;
                o7l o7lVarE3 = jwo.e(l7lVar2, y29.C, wceVar, l7lVar2, 1.0f);
                idu iduVarA2 = hdu.a(ofjVar2, ja3Var2, wceVar, 6);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarE3);
                wceVar.J0();
                if (wceVar.S) {
                    vuhVar = vuhVar3;
                    wceVar.o(vuhVar);
                } else {
                    vuhVar = vuhVar3;
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA2, wa1Var4);
                h7z.f(wceVar, q2qVarP3, wa1Var5);
                u.A(iHashCode3, wceVar, wa1Var6, wceVar, qa0Var2);
                bpy bpyVarF = cy3.f(wceVar, o7lVarF3, wa1Var7, R.string.trail_details_crop_activity_time);
                uiy uiyVar = uiy.Size150;
                mx8 mx8Var = zfx.a;
                ofjVar2 = ofjVar2;
                r29 r29Var = r29.d;
                vuhVar3 = vuhVar;
                wa1Var = wa1Var4;
                wa1Var2 = wa1Var7;
                qa0Var = qa0Var2;
                wa1Var3 = wa1Var6;
                ja3Var = ja3Var2;
                l7lVar = l7lVar2;
                vlfVar.I(bpyVarF, null, null, r29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                String strD = ec10.d(wu9.q(j, cv9.SECONDS));
                strD.getClass();
                vlfVar.I(new apy(strD), null, null, r29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                r0 = 1;
                wceVar.w(true);
                Unit unit2 = Unit.a;
                wceVar.w(false);
            }
            e78.d(wceVar, phw.i(new uvh(1.0f, r0), 0.0f, f2, r0));
            ky6.a(qx6Var, function1, phw.e(l7lVar, 1.0f), wceVar, (i3 & 14) | 384 | (i3 & SyslogConstants.LOG_ALERT));
            o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
            idu iduVarA3 = hdu.a(ofjVar2, ja3Var, wceVar, 6);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarE4);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar3);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA3, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var5);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            bpy bpyVarF2 = cy3.f(wceVar, o7lVarF4, wa1Var2, R.string.trail_details_crop_activity_start_endpoint);
            tiy tiyVar = tiy.Size100;
            vlfVar.C(bpyVarF2, tiyVar, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
            vlfVar.C(new bpy(R.string.trail_details_crop_activity_end_endpoint), tiyVar, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) qx6Var, (Object) function1, (Object) o7lVar, i2, (byte) 25);
        }
    }

    public static final void g(boolean z, wo9 wo9Var, List list, Function1 function1, Function0 function0, rk5 rk5Var, int i2) {
        wo9 wo9Var2;
        wo9Var.getClass();
        list.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1814489034);
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.f(wo9Var.ordinal()) ? 32 : 16) | (wceVar.h(list) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wo9Var2 = wo9Var;
            c5q.e(z, null, 0.0f, true, function0, function0, szr.K(2104126230, wceVar, new x87(wo9Var2, list, function1, (byte) 10)), wceVar, (i3 & 14) | 1575936 | (57344 & i3) | ((i3 << 3) & 458752), 6);
        } else {
            wo9Var2 = wo9Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xo9(z, wo9Var2, list, function1, function0, i2, (byte) 3);
        }
    }

    public static final void h(wo9 wo9Var, List list, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wo9Var.getClass();
        list.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1679697060);
        int i3 = i2 | (wceVar.f(wo9Var.ordinal()) ? 4 : 2) | (wceVar.h(list) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            o7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(o7lVar2, 1.0f);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.menu_sort_by);
            riy riyVar = riy.Size400;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            zfx.b.getClass();
            float f2 = y29.G;
            vlfVar.y(bpyVar, ut3.G0(o7lVar2, f2, y29.C), null, l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 996);
            wceVar = wceVar;
            float f3 = y29.E;
            j42 j42Var = new j42(f3, true, new b31((byte) 25));
            o7l o7lVarG0 = ut3.G0(o7lVar2, f2, f3);
            x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarG0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            wceVar.F0(-2047331702);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wo9 wo9Var2 = (wo9) it.next();
                boolean z = wo9Var2 == wo9Var;
                boolean zF = ((i3 & 896) == 256) | wceVar.f(wo9Var2.ordinal());
                Object objO0 = wceVar.o0();
                if (zF || objO0 == qk5.a) {
                    objO0 = new bp5((byte) 29, (Object) wo9Var2, function1);
                    wceVar.R0(objO0);
                }
                j(wo9Var2, z, (Function0) objO0, null, wceVar, 0);
            }
            jwo.r(wceVar, false, true, true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((byte) 4, i2, (Object) wo9Var, (Object) list, (Object) o7lVar2, function1);
        }
    }

    public static final void i(boolean z, wo9 wo9Var, List list, Function1 function1, Function0 function0, rk5 rk5Var, int i2) {
        boolean z2;
        wo9 wo9Var2;
        List list2;
        Function1 function2;
        Function0 function3;
        wce wceVar;
        wo9Var.getClass();
        list.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1491436958);
        int i3 = (wceVar2.i(z) ? 4 : 2) | i2 | (wceVar2.f(wo9Var.ordinal()) ? 32 : 16) | (wceVar2.h(list) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function0) ? 16384 : 8192);
        int i4 = 0;
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z3 = (i3 & 14) == 4;
            Object objO1 = wceVar2.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new yo9(z, uhlVar, null);
                wceVar2.R0(objO1);
            }
            isg.k(wceVar2, boolValueOf, (Function2) objO1);
            if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                f6s f6sVarE = wceVar2.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new xo9(z, wo9Var, list, function1, function0, i2, (byte) 0);
                    return;
                }
                return;
            }
            z2 = z;
            wo9Var2 = wo9Var;
            function2 = function1;
            function3 = function0;
            list2 = list;
            wceVar = wceVar2;
            waj.x(function3, new vd9(39, i4), false, szr.K(-2051619499, wceVar2, new xo9(z2, wo9Var2, list2, function2, function3)), wceVar, ((i3 >> 12) & 14) | 3504, 0);
        } else {
            z2 = z;
            wo9Var2 = wo9Var;
            list2 = list;
            function2 = function1;
            function3 = function0;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new xo9(z2, wo9Var2, list2, function2, function3, i2, (byte) 2);
        }
    }

    public static final void j(wo9 wo9Var, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1052596295);
        int i3 = i2 | (wceVar.f(wo9Var.ordinal()) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            fb20 fb20Var = fb20.n;
            l7l l7lVar = l7l.b;
            int i4 = i3 >> 3;
            fb20Var.u(z, function0, phw.e(l7lVar, 1.0f), false, null, null, false, szr.K(-577666648, wceVar, new r07((Object) wo9Var, (byte) 7)), wceVar, (i4 & 14) | 14155776 | (i4 & SyslogConstants.LOG_ALERT), 56);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) wo9Var, z, (Object) function0, (Object) o7lVar2, i2, (byte) 7);
        }
    }

    public static final int k(String str) {
        if (str == null) {
            return 37;
        }
        switch (str.hashCode()) {
            case -2112168331:
                return !str.equals("rock-climbing") ? 37 : 51;
            case -1853223924:
                return !str.equals("surfing") ? 37 : 72;
            case -900565711:
                return !str.equals("skiing") ? 37 : 61;
            case -388811212:
                return !str.equals("snowshoeing") ? 37 : 63;
            case -350125963:
                return !str.equals("cross-country-skiing") ? 37 : 61;
            case -180325461:
                return !str.equals("road-biking") ? 37 : 8;
            case -171797602:
                return !str.equals("mountain-biking") ? 37 : 8;
            case 1118815609:
                return !str.equals("walking") ? 37 : 79;
            case 1227130104:
                return !str.equals("trail-running") ? 37 : 56;
            case 1550783935:
                return !str.equals("running") ? 37 : 56;
            case 2037530434:
                return !str.equals("paddle-sports") ? 37 : 46;
            default:
                return 37;
        }
    }

    public static final ZonedDateTime l(long j) {
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault());
        zonedDateTimeOfInstant.getClass();
        return zonedDateTimeOfInstant;
    }

    public static k7h m() {
        String property = System.getProperty("java.specification.version", "unknown");
        try {
            property.getClass();
            if (Integer.parseInt(property) < 9) {
                try {
                    Class<?> cls = Class.forName("m", true, null);
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                    Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                    Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                    Method method = cls.getMethod("put", SSLSocket.class, cls2);
                    Method method2 = cls.getMethod("get", SSLSocket.class);
                    Method method3 = cls.getMethod("remove", SSLSocket.class);
                    method.getClass();
                    method2.getClass();
                    method3.getClass();
                    cls3.getClass();
                    cls4.getClass();
                    return new k7h(method, method2, method3, cls3, cls4);
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                }
            }
            return null;
        } catch (NumberFormatException unused2) {
        }
    }

    public static final emv n(emv emvVar, xzo xzoVar) {
        emv emvVarN;
        egh eghVarB;
        emvVar.getClass();
        xzoVar.getClass();
        if (!Intrinsics.f(emvVar.b(), jmv.u)) {
            return emvVar.isInline() ? n(emvVar.h(0), xzoVar) : emvVar;
        }
        ceh cehVarK = p45.K(emvVar);
        emv descriptor = null;
        if (cehVarK != null && (eghVarB = xzoVar.b(cehVarK, y9a.b)) != null) {
            descriptor = eghVarB.getDescriptor();
        }
        return (descriptor == null || (emvVarN = n(descriptor, xzoVar)) == null) ? emvVar : emvVarN;
    }

    public static int o(int i2) {
        int i3 = (i2 & (~(i2 >> 31))) - 255;
        return (i3 & (i3 >> 31)) + 255;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final vei p(plh plhVar, List list, nkh nkhVar, List list2, a410 a410Var, boolean z) {
        list.getClass();
        list2.getClass();
        a410Var.getClass();
        vei veiVarB = a.b();
        if (z) {
            Object objB = plhVar.B();
            if (objB instanceof ieh) {
                if (fos.I(plhVar)) {
                    if (((ieh) objB).g()) {
                        Class<?> declaringClass = vbh.E((ceh) objB).getDeclaringClass();
                        declaringClass.getClass();
                        veiVarB.add(new nsg(plhVar, tos.a.b(declaringClass)));
                    }
                } else if (!(plhVar instanceof omh) || !vzd.w((ios) plhVar)) {
                    StringBuilder sb = new StringBuilder("Only top-level callables are supported for now: ");
                    sb.append(objB);
                    String name = plhVar.getName();
                    sb.append('/');
                    sb.append(name);
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                veiVarB.add(new cmh(plhVar, (rkh) it.next(), veiVarB.d(), ufh.CONTEXT, a410Var));
            }
            if (nkhVar != null) {
                String strB = vww.d.b();
                strB.getClass();
                rkh rkhVar = new rkh(0, strB);
                rkhVar.c = nkhVar;
                veiVarB.add(new cmh(plhVar, rkhVar, veiVarB.d(), ufh.EXTENSION_RECEIVER, a410Var));
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            veiVarB.add(new cmh(plhVar, (rkh) it2.next(), veiVarB.d(), ufh.VALUE, a410Var));
        }
        return a.a(veiVarB);
    }

    public static vz3 q(boolean z, w2l w2lVar, anh anhVar, int i2) {
        bnh bnhVar = bnh.k;
        if ((i2 & 4) != 0) {
            w2lVar = w2l.q;
        }
        w2l w2lVar2 = w2lVar;
        if ((i2 & 8) != 0) {
            anhVar = anh.d;
        }
        return new vz3(z, true, true, w2lVar2, anhVar, bnhVar);
    }

    public static CameraDevice.StateCallback r(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return new s24();
        }
        return arrayList.size() == 1 ? (CameraDevice.StateCallback) arrayList.get(0) : new r24(arrayList);
    }

    public static awh s(cw3 cw3Var, vmh vmhVar, ckl cklVar, zg1 zg1Var, int i2) {
        if (cw3Var == null) {
            a(32);
            throw null;
        }
        if (zg1Var == null) {
            a(33);
            throw null;
        }
        if (vmhVar == null) {
            return null;
        }
        vi6 vi6Var = new vi6(cw3Var, vmhVar, cklVar);
        Regex regex = gkl.a;
        return new awh(cw3Var, vi6Var, zg1Var, ckl.e(gkl.b + '_' + i2));
    }

    public static hkr t(ekr ekrVar, zg1 zg1Var) {
        if (ekrVar != null) {
            return z(ekrVar, zg1Var, true, ekrVar.c());
        }
        a(13);
        throw null;
    }

    public static rkr u(ekr ekrVar, zg1 zg1Var) {
        yg1 yg1Var = ofj.d;
        if (ekrVar == null) {
            a(0);
            throw null;
        }
        ysw yswVarC = ekrVar.c();
        if (yswVarC != null) {
            return A(ekrVar, zg1Var, yg1Var, true, ekrVar.getVisibility(), yswVarC);
        }
        a(6);
        throw null;
    }

    public static fkr v(x9l x9lVar) {
        if (x9lVar == null) {
            a(26);
            throw null;
        }
        z9l z9lVarC = w69.c(x9lVar);
        z9lVarC.getClass();
        x9l x9lVarT = vbh.t(z9lVarC, c2x.E);
        if (x9lVarT == null) {
            return null;
        }
        yg1 yg1Var = ofj.d;
        i6l i6lVar = i6l.FINAL;
        z69 z69Var = a79.e;
        ckl cklVar = k2x.b;
        ew3 ew3Var = ew3.SYNTHESIZED;
        fkr fkrVarS0 = fkr.s0(x9lVar, i6lVar, z69Var, false, cklVar, ew3Var, x9lVar.c());
        hkr hkrVar = new hkr(fkrVarS0, yg1Var, i6lVar, z69Var, false, false, false, ew3Var, null, x9lVar.c());
        fkrVarS0.v0(hkrVar, null, null, null);
        t210.c.getClass();
        t210 t210Var = t210.d;
        y210 y210VarF = x9lVarT.f();
        List listSingletonList = Collections.singletonList(new d410(x9lVar.H()));
        t210Var.getClass();
        y210VarF.getClass();
        listSingletonList.getClass();
        vcw vcwVarZ = isg.Z(t210Var, y210VarF, listSingletonList, false);
        List list = Collections.EMPTY_LIST;
        fkrVarS0.y0(vcwVarZ, list, null, null, list);
        hkrVar.x0(fkrVarS0.getReturnType());
        return fkrVarS0;
    }

    public static gcw w(x9l x9lVar) {
        if (x9lVar == null) {
            a(24);
            throw null;
        }
        yg1 yg1Var = ofj.d;
        gcw gcwVarB0 = gcw.B0(x9lVar, k2x.c, ew3.SYNTHESIZED, x9lVar.c());
        ckl cklVarE = ckl.e("value");
        int i2 = y69.a;
        z9l z9lVarC = w69.c(x9lVar);
        z9lVarC.getClass();
        lc20 lc20Var = new lc20(gcwVarB0, null, 0, yg1Var, cklVarE, z9lVarC.d().v(), false, false, false, null, x9lVar.c());
        List list = Collections.EMPTY_LIST;
        return gcwVarB0.v0(null, null, list, list, Collections.singletonList(lc20Var), x9lVar.H(), i6l.FINAL, a79.e);
    }

    public static gcw x(x9l x9lVar) {
        if (x9lVar == null) {
            a(22);
            throw null;
        }
        gcw gcwVarB0 = gcw.B0(x9lVar, k2x.a, ew3.SYNTHESIZED, x9lVar.c());
        List list = Collections.EMPTY_LIST;
        int i2 = y69.a;
        z9l z9lVarC = w69.c(x9lVar);
        z9lVarC.getClass();
        return gcwVarB0.v0(null, null, list, list, list, z9lVarC.d().h(x9lVar.H(), sc20.INVARIANT), i6l.FINAL, a79.e);
    }

    public static awh y(cw3 cw3Var, vmh vmhVar, zg1 zg1Var) {
        if (vmhVar == null) {
            return null;
        }
        return new awh(cw3Var, new s5c(cw3Var, vmhVar), zg1Var);
    }

    public static hkr z(ekr ekrVar, zg1 zg1Var, boolean z, ysw yswVar) {
        if (ekrVar == null) {
            a(17);
            throw null;
        }
        if (zg1Var == null) {
            a(18);
            throw null;
        }
        if (yswVar != null) {
            return new hkr(ekrVar, zg1Var, ekrVar.k(), ekrVar.getVisibility(), z, false, false, ew3.DECLARATION, null, yswVar);
        }
        a(19);
        throw null;
    }
}
