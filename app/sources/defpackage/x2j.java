package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Size;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.parks.ParkDetailsActivity;
import com.facebook.AccessToken;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x2j {
    public static final /* synthetic */ int a = 0;

    public static final wkk A(ubd ubdVar, htr htrVar, ubd ubdVar2) {
        wkk wkkVar = new wkk(null, null, null, new vbd(ubdVar, 1.0f), 7);
        htr htrVarY = waj.Y(htrVar);
        float f = htrVarY.b;
        float f2 = f * f;
        float f3 = htrVarY.c;
        float f4 = f3 * f3;
        float f5 = htrVarY.a;
        float f6 = f5 * f;
        float f7 = htrVarY.d;
        float f8 = f3 * f7;
        float f9 = f5 * f3;
        float f10 = f * f7;
        int i = 8;
        float f11 = f5 * f5;
        float f12 = f * f3;
        float f13 = f5 * f7;
        wkk wkkVarB = wkkVar.b(new wkk(new vbd(i, 1.0f - ((f4 + f2) * 2.0f), (f8 + f6) * 2.0f, (f9 - f10) * 2.0f), new vbd(i, (f6 - f8) * 2.0f, 1.0f - ((f4 + f11) * 2.0f), (f13 + f12) * 2.0f), new vbd(i, (f10 + f9) * 2.0f, (f12 - f13) * 2.0f, 1.0f - ((f2 + f11) * 2.0f)), null, 8));
        float f14 = 0.0f;
        return wkkVarB.b(new wkk(new vbd(14, ubdVar2.a, f14, f14), new vbd(13, f14, ubdVar2.b, f14), new vbd(11, f14, f14, ubdVar2.c), null, 8));
    }

    public static wkk B(ubd ubdVar) {
        return A(ubdVar, new htr(0.0f, 0.0f, 0.0f, 1.0f), new ubd(1.0f, 1.0f, 1.0f));
    }

    public static final void C(d030 d030Var, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        wce wceVar;
        byte b;
        d030 d030Var2;
        String str;
        uhl uhlVar;
        vlf vlfVar = vlf.t;
        d030Var.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1609992360);
        int i2 = i | (wceVar2.j(d030Var) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            tfj tfjVarA = ((ofy) wceVar2.n(p7j.a)).a();
            boolean zH = wceVar2.h(d030Var);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = a3j.F(d030Var, 0);
                wceVar2.R0(objO0);
            }
            String str2 = (String) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(str2, vlfVar);
                wceVar2.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = b.d(null, vlfVar);
                wceVar2.R0(objO2);
            }
            uhl uhlVar3 = (uhl) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = b.d(Boolean.TRUE, vlfVar);
                wceVar2.R0(objO3);
            }
            uhl uhlVar4 = (uhl) objO3;
            boolean zJ = wceVar2.j(d030Var) | wceVar2.h(str2);
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = zJ | (i3 == 32);
            Object objO4 = wceVar2.o0();
            if (z || objO4 == pk5Var) {
                str = str2;
                uhlVar = uhlVar2;
                n9e n9eVar = new n9e(d030Var, str, function1, uhlVar, uhlVar3);
                wceVar2.R0(n9eVar);
                objO4 = n9eVar;
            } else {
                str = str2;
                uhlVar = uhlVar2;
            }
            yg8.b(0, 1, wceVar2, (Function0) objO4, false);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, py8.d.d(wceVar2), bb20.k);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            o7l o7lVarZ = o41.Z(phw.d(l7lVar, 1.0f));
            boolean zJ2 = wceVar2.j(d030Var) | (i3 == 32) | wceVar2.j(tfjVarA) | wceVar2.h(str);
            Object objO5 = wceVar2.o0();
            if (zJ2 || objO5 == pk5Var) {
                nw1 nw1Var = new nw1(d030Var, function1, tfjVarA, str, uhlVar, uhlVar4);
                function2 = function1;
                wceVar2.R0(nw1Var);
                objO5 = nw1Var;
            } else {
                function2 = function1;
            }
            Function1 function3 = (Function1) objO5;
            boolean zJ3 = wceVar2.j(d030Var2);
            Object objO6 = wceVar2.o0();
            if (zJ3 || objO6 == pk5Var) {
                objO6 = new z320(uhlVar3, d030Var, (byte) 11);
                wceVar2.R0(objO6);
            }
            wceVar = wceVar2;
            szr.b(function3, o7lVarZ, (Function1) objO6, wceVar, 0, 0);
            if (((Boolean) uhlVar4.getValue()).booleanValue()) {
                wceVar.F0(965131568);
                hct.k.g(0, 2, wceVar, null, l29.d);
                wceVar.w(false);
            } else {
                wceVar.F0(965223824);
                wceVar.w(false);
            }
            b = 1;
            wceVar.w(true);
        } else {
            function2 = function1;
            wceVar = wceVar2;
            b = 1;
            d030Var2 = d030Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kz20(d030Var2, function2, i, b);
        }
    }

    public static final Object D(xyu xyuVar, float f, float f2, mr1 mr1Var, Function1 function1, gpw gpwVar) {
        return mr1Var.c(xyuVar, new Float(f), new Float(f2), function1, gpwVar);
    }

    public static void E(String str, String str2, HashMap map) {
        map.put(str, t6t.create(zfl.f, str2));
    }

    public static void F(RecyclerView recyclerView) {
        recyclerView.getClass();
        Drawable drawable = recyclerView.getContext().getDrawable(R.drawable.denali_divider);
        if (drawable != null) {
            recyclerView.i(new h5f(drawable));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object G(xyu xyuVar, float f, ue1 ue1Var, ch8 ch8Var, Function1 function1, yk6 yk6Var) {
        jpw jpwVar;
        float f2;
        bls blsVar;
        if (yk6Var instanceof jpw) {
            jpwVar = (jpw) yk6Var;
            int i = jpwVar.l;
            if ((i & Level.ALL_INT) != 0) {
                jpwVar.l = i - Level.ALL_INT;
            } else {
                jpwVar = new jpw(yk6Var);
            }
        } else {
            jpwVar = new jpw(yk6Var);
        }
        Object obj = jpwVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jpwVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            bls blsVar2 = new bls();
            boolean z = ((Number) ue1Var.c()).floatValue() == 0.0f;
            ipw ipwVar = new ipw(f, blsVar2, xyuVar, function1, (byte) 0);
            jpwVar.i = ue1Var;
            jpwVar.j = blsVar2;
            jpwVar.h = f;
            jpwVar.l = 1;
            if (cn3.s(ue1Var, ch8Var, !z, ipwVar, jpwVar) == vo6Var) {
                return vo6Var;
            }
            f2 = f;
            blsVar = blsVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f2 = jpwVar.h;
            blsVar = jpwVar.j;
            ue1Var = jpwVar.i;
            hzg.W(obj);
        }
        return new oe1(new Float(f2 - blsVar.b), ue1Var);
    }

    public static final void H(se1 se1Var, xyu xyuVar, Function1 function1, float f) {
        float fA;
        try {
            fA = xyuVar.a(f);
        } catch (CancellationException unused) {
            se1Var.a();
            fA = 0.0f;
        }
        function1.invoke(Float.valueOf(fA));
        if (Math.abs(f - fA) > 0.5f) {
            se1Var.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object I(xyu xyuVar, float f, float f2, ue1 ue1Var, te1 te1Var, Function1 function1, yk6 yk6Var) {
        kpw kpwVar;
        float fFloatValue;
        ue1 ue1Var2;
        bls blsVar;
        float f3 = f;
        if (yk6Var instanceof kpw) {
            kpwVar = (kpw) yk6Var;
            int i = kpwVar.m;
            if ((i & Level.ALL_INT) != 0) {
                kpwVar.m = i - Level.ALL_INT;
            } else {
                kpwVar = new kpw(yk6Var);
            }
        } else {
            kpwVar = new kpw(yk6Var);
        }
        kpw kpwVar2 = kpwVar;
        Object obj = kpwVar2.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kpwVar2.m;
        if (i2 == 0) {
            hzg.W(obj);
            bls blsVar2 = new bls();
            fFloatValue = ((Number) ue1Var.c()).floatValue();
            Float f4 = new Float(f3);
            boolean z = ((Number) ue1Var.c()).floatValue() == 0.0f;
            ipw ipwVar = new ipw(f2, blsVar2, xyuVar, function1, (byte) 1);
            kpwVar2.j = ue1Var;
            kpwVar2.k = blsVar2;
            kpwVar2.h = f3;
            kpwVar2.i = fFloatValue;
            kpwVar2.m = 1;
            if (cn3.t(ue1Var, f4, te1Var, !z, ipwVar, kpwVar2) == vo6Var) {
                return vo6Var;
            }
            ue1Var2 = ue1Var;
            blsVar = blsVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            float f5 = kpwVar2.i;
            float f6 = kpwVar2.h;
            blsVar = kpwVar2.k;
            ue1Var2 = kpwVar2.j;
            hzg.W(obj);
            fFloatValue = f5;
            f3 = f6;
        }
        return new oe1(new Float(f3 - blsVar.b), p45.y(ue1Var2, 0.0f, M(((Number) ue1Var2.c()).floatValue(), fFloatValue), 29));
    }

    public static void J(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f2 != 0.0f) {
            matrix.preScale(f4, 1.0f);
        }
        if (f != 0.0f) {
            matrix.preScale(1.0f, f3);
        }
    }

    public static void K(Matrix matrix, PointF pointF, PointF pointF2, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        matrix.reset();
        if (pointF2 != null) {
            float f8 = pointF2.x;
            if (f8 != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f8, pointF2.y);
            }
        }
        if (f5 != 0.0f) {
            matrix.preRotate(f5);
        }
        if (f4 != 0.0f) {
            matrix.preScale(f7, 1.0f);
        }
        if (f3 != 0.0f) {
            matrix.preScale(1.0f, f6);
        }
        if (f != 1.0f || f2 != 1.0f) {
            matrix.preScale(f, f2);
        }
        if (pointF != null) {
            float f9 = pointF.x;
            if (f9 == 0.0f && pointF.y == 0.0f) {
                return;
            }
            matrix.preTranslate(-f9, -pointF.y);
        }
    }

    public static z6l L(JSONObject jSONObject) {
        float[] fArr;
        float[] fArr2;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("use_case");
            String string2 = jSONObject.getString("asset_uri");
            String strOptString = jSONObject.optString("rules_uri", null);
            int i = jSONObject.getInt("version_id");
            b7l b7lVar = b7l.a;
            JSONArray jSONArray = jSONObject.getJSONArray("thresholds");
            Set set = qp6.a;
            if (set.contains(b7l.class)) {
                fArr2 = null;
            } else {
                try {
                    if (set.contains(b7lVar) || jSONArray == null) {
                        fArr = null;
                        fArr2 = fArr;
                    } else {
                        try {
                            fArr = new float[jSONArray.length()];
                            int length = jSONArray.length();
                            if (length > 0) {
                                int i2 = 0;
                                while (true) {
                                    int i3 = i2 + 1;
                                    try {
                                        String string3 = jSONArray.getString(i2);
                                        string3.getClass();
                                        fArr[i2] = Float.parseFloat(string3);
                                    } catch (JSONException unused) {
                                    }
                                    if (i3 >= length) {
                                        break;
                                    }
                                    i2 = i3;
                                }
                            }
                        } catch (Throwable th) {
                            qp6.a(b7lVar, th);
                            fArr = null;
                        }
                        fArr2 = fArr;
                    }
                } catch (Throwable th2) {
                    qp6.a(b7l.class, th2);
                    fArr2 = null;
                }
            }
            string.getClass();
            string2.getClass();
            return new z6l(string, string2, strOptString, i, fArr2);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static final float M(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return (f2 <= 0.0f ? f >= f2 : f <= f2) ? f : f2;
    }

    public static itx N(gtx gtxVar, etx etxVar, kcx kcxVar) {
        gtxVar.getClass();
        etxVar.getClass();
        kcxVar.getClass();
        return new itx(gtxVar, etxVar, kcxVar);
    }

    public static final boolean O(vbd vbdVar, vbd vbdVar2) {
        vbdVar.getClass();
        vbdVar2.getClass();
        return Math.abs(vbdVar.a - vbdVar2.a) < 0.001f && Math.abs(vbdVar.b - vbdVar2.b) < 0.001f && Math.abs(vbdVar.c - vbdVar2.c) < 0.001f && Math.abs(vbdVar.d - vbdVar2.d) < 0.001f;
    }

    public static final double P(vie vieVar, vie vieVar2) {
        vieVar.getClass();
        vieVar2.getClass();
        double d = vieVar2.b - vieVar.b;
        double d2 = vieVar2.c - vieVar.c;
        return Math.sqrt((d2 * d2) + (d * d));
    }

    public static void Q(z6l z6lVar, ArrayList arrayList) {
        File[] fileArrListFiles;
        String str = z6lVar.a;
        int i = z6lVar.d;
        File fileY = fb20.y();
        if (fileY != null && (fileArrListFiles = fileY.listFiles()) != null && fileArrListFiles.length != 0) {
            String str2 = str + '_' + i;
            int length = fileArrListFiles.length;
            int i2 = 0;
            while (i2 < length) {
                File file = fileArrListFiles[i2];
                i2++;
                String name = file.getName();
                name.getClass();
                if (c.t(name, str, false) && !c.t(name, str2, false)) {
                    file.delete();
                }
            }
        }
        String str3 = str + '_' + i;
        String str4 = z6lVar.b;
        lgk lgkVar = new lgk(arrayList, (byte) 4);
        File file2 = new File(fb20.y(), str3);
        if (str4 == null || file2.exists()) {
            lgkVar.b(file2);
        } else {
            new hwc(str4, file2, lgkVar).execute(new String[0]);
        }
    }

    public static final String R(b40 b40Var, Context context) {
        b40Var.getClass();
        context.getClass();
        k8j location = b40Var.getLocation();
        if (location == null) {
            return "";
        }
        Resources resources = context.getResources();
        resources.getClass();
        String city = location.getCity();
        String regionName = location.getRegionName();
        if (regionName == null) {
            regionName = location.getRegion();
        }
        String countryName = location.getCountryName();
        if (countryName == null) {
            countryName = location.getCountry();
        }
        return bb20.K(resources, city, regionName, countryName);
    }

    public static List S(vie vieVar, vie vieVar2) {
        vieVar.getClass();
        vieVar2.getClass();
        return a0(iz4.j(vieVar, vieVar2));
    }

    public static String T() {
        return p7v.a;
    }

    public static final vie U(cuq cuqVar) {
        cuqVar.getClass();
        double[] dArr = (double[]) w52.K(cuqVar.a);
        if (dArr != null) {
            return i0(dArr);
        }
        return null;
    }

    public static final String V(s8q s8qVar, Context context, nbq nbqVar) {
        context.getClass();
        nbqVar.getClass();
        ri1.a.getClass();
        String strA = ri1.a(context);
        long j = s8qVar.a;
        leg legVarN0 = n0(nbqVar);
        String strA2 = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
        return new oeg(strA, d6e.j(j, "photos/", "/image"), legVarN0, tdg.b, strA2, false, null, false, false, null, null, null, null, null, null, 65504).p;
    }

    public static final htr W(wkk wkkVar) {
        htr htrVar;
        wkkVar.getClass();
        vbd vbdVar = wkkVar.a;
        float f = vbdVar.a;
        float f2 = vbdVar.b;
        float f3 = vbdVar.c;
        float fSqrt = 1.0f / ((float) Math.sqrt((f3 * f3) + ((f2 * f2) + (f * f))));
        float f4 = f * fSqrt;
        float f5 = f2 * fSqrt;
        float f6 = f3 * fSqrt;
        vbd vbdVar2 = wkkVar.b;
        float f7 = vbdVar2.a;
        float f8 = vbdVar2.b;
        float f9 = vbdVar2.c;
        float fSqrt2 = 1.0f / ((float) Math.sqrt((f9 * f9) + ((f8 * f8) + (f7 * f7))));
        float f10 = f7 * fSqrt2;
        float f11 = f8 * fSqrt2;
        float f12 = f9 * fSqrt2;
        vbd vbdVar3 = wkkVar.c;
        float f13 = vbdVar3.a;
        float f14 = vbdVar3.b;
        float f15 = vbdVar3.c;
        float fSqrt3 = 1.0f / ((float) Math.sqrt((f15 * f15) + ((f14 * f14) + (f13 * f13))));
        float f16 = f13 * fSqrt3;
        float f17 = f14 * fSqrt3;
        float f18 = f15 * fSqrt3;
        float f19 = f4 + f11 + f18;
        if (f19 > 0.0f) {
            float fSqrt4 = ((float) Math.sqrt(f19 + 1.0f)) * 2.0f;
            htrVar = new htr((f12 - f17) / fSqrt4, (f16 - f6) / fSqrt4, (f5 - f10) / fSqrt4, fSqrt4 * 0.25f);
        } else if (f4 > f11 && f4 > f18) {
            float fSqrt5 = ((float) Math.sqrt(((f4 + 1.0f) - f11) - f18)) * 2.0f;
            htrVar = new htr(0.25f * fSqrt5, (f10 + f5) / fSqrt5, (f16 + f6) / fSqrt5, (f12 - f17) / fSqrt5);
        } else if (f11 > f18) {
            float fSqrt6 = ((float) Math.sqrt(((f11 + 1.0f) - f4) - f18)) * 2.0f;
            htrVar = new htr((f10 + f5) / fSqrt6, 0.25f * fSqrt6, (f17 + f12) / fSqrt6, (f16 - f6) / fSqrt6);
        } else {
            float fSqrt7 = ((float) Math.sqrt(((f18 + 1.0f) - f4) - f11)) * 2.0f;
            htrVar = new htr((f16 + f6) / fSqrt7, (f17 + f12) / fSqrt7, 0.25f * fSqrt7, (f5 - f10) / fSqrt7);
        }
        return waj.Y(htrVar);
    }

    public static List X() {
        return hr10.f;
    }

    public static final boolean Y(vf1 vf1Var) {
        int length = vf1Var.c.length();
        List list = vf1Var.b;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                uf1 uf1Var = (uf1) list.get(i);
                if ((uf1Var.a instanceof idi) && wf1.b(0, length, uf1Var.b, uf1Var.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final double Z(List list) {
        list.getClass();
        int size = list.size();
        double dE = 0.0d;
        for (int i = 1; i < size; i++) {
            dE += new xih(((vie) list.get(i - 1)).b((vie) list.get(i))).e();
        }
        return dE;
    }

    public static final void a(x200 x200Var, z340 z340Var, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1196050587);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(x200Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(z340Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new x4u(z340Var, (byte) 17);
                wceVar.R0(objO0);
            }
            y3e y3eVar = (y3e) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ttz((byte) 12);
                wceVar.R0(objO1);
            }
            Function1 function1 = (Function1) objO1;
            boolean z2 = (i3 & 14) == 4;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new lqw((Object) x200Var, (byte) 28);
                wceVar.R0(objO2);
            }
            int i4 = ((i3 >> 3) & SyslogConstants.LOG_ALERT) | 384;
            l7l l7lVar = l7l.b;
            uwm.d(y3eVar, l7lVar, function1, null, (Function1) objO2, wceVar, i4);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(x200Var, z340Var, o7lVar2, i, (byte) 2);
        }
    }

    public static final List a0(List list) {
        Iterable iterable;
        list.getClass();
        if (list.size() < 2) {
            return list;
        }
        List listC = a.c(CollectionsKt.U(list));
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                vie vieVar = (vie) next2;
                vie vieVar2 = (vie) next;
                int iB = (int) ((vieVar2.b(vieVar) / 0.001d) / 1.0d);
                ArrayList arrayList2 = new ArrayList(iB);
                int i = 0;
                while (i < iB) {
                    i++;
                    double d = ((double) i) / ((double) (iB + 1));
                    double d2 = vieVar2.b;
                    double dA = phd.a(vieVar.b, d2, d, d2);
                    double d3 = vieVar2.c;
                    arrayList2.add(new vie(dA, phd.a(vieVar.c, d3, d, d3), (n3l) null));
                }
                arrayList.add(arrayList2);
                next = next2;
            }
            iterable = arrayList;
        } else {
            iterable = y9a.b;
        }
        return CollectionsKt.s0(CollectionsKt.s0(listC, jz4.r(iterable)), a.c(CollectionsKt.d0(list)));
    }

    public static final void b(x200 x200Var, z340 z340Var, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1987450912);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(x200Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 16;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(z340Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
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
            int i3 = i2 & 896;
            boolean z = i3 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new itz(function1, b);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean z2 = i3 == 256;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new itz(function1, (byte) 18);
                wceVar.R0(objO1);
            }
            zti.q(function0, (Function0) objO1, ut3.J0(ut3.H0(phw.e(l7lVar, 1.0f), 24.0f, 0.0f, 2), 0.0f, 34.0f, 0.0f, 0.0f, 13), wceVar, 384);
            a(x200Var, z340Var, null, wceVar, i2 & 126);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(x200Var, z340Var, function1, i, (byte) 3);
        }
    }

    public static Intent b0(long j, Context context) {
        Intent intent = new Intent(context, (Class<?>) ParkDetailsActivity.class);
        intent.putExtra("parkIdKey", j);
        return intent;
    }

    public static final void c(esm esmVar, rk5 rk5Var, int i) {
        int i2;
        esmVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1645504347);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(esmVar) : wceVar.j(esmVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && wceVar.j(esmVar))) {
                z = true;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new wdj((Object) esmVar, (Continuation) null, (byte) 17);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, esmVar, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(esmVar, i, (byte) 20);
        }
    }

    public static final e4f c0(AccessToken accessToken, Uri uri, i030 i030Var) {
        uri.getClass();
        String path = uri.getPath();
        if (Action.FILE_ATTRIBUTE.equalsIgnoreCase(uri.getScheme()) && path != null) {
            GraphRequest$ParcelableResourceWithMimeType graphRequest$ParcelableResourceWithMimeType = new GraphRequest$ParcelableResourceWithMimeType(ParcelFileDescriptor.open(new File(path), 268435456));
            Bundle bundle = new Bundle(1);
            bundle.putParcelable(Action.FILE_ATTRIBUTE, graphRequest$ParcelableResourceWithMimeType);
            return new e4f(accessToken, "me/staging_resources", bundle, v4g.POST, i030Var);
        }
        if (!"content".equalsIgnoreCase(uri.getScheme())) {
            lr6.k("The image Uri must be either a file:// or content:// Uri");
            return null;
        }
        GraphRequest$ParcelableResourceWithMimeType graphRequest$ParcelableResourceWithMimeType2 = new GraphRequest$ParcelableResourceWithMimeType(uri);
        Bundle bundle2 = new Bundle(1);
        bundle2.putParcelable(Action.FILE_ATTRIBUTE, graphRequest$ParcelableResourceWithMimeType2);
        return new e4f(accessToken, "me/staging_resources", bundle2, v4g.POST, i030Var);
    }

    public static final void d(aum aumVar, rk5 rk5Var, int i) {
        int i2;
        aumVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1516651511);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(aumVar) : wceVar.j(aumVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 0;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !wceVar.j(aumVar))) {
                z = false;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new xbm(aumVar, null, b);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, aumVar, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wbm(aumVar, i, b);
        }
    }

    public static final boolean d0(Long l) {
        return (l == null || l.longValue() == 0) ? false : true;
    }

    public static final void e(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2035854624);
        if (wceVar.t0(i & 1, i != 0)) {
            float fW = yg8.w(wceVar, R.dimen.space_24);
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, fW, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            o7l o7lVarN = phw.n(l7lVar, 28.0f);
            owt owtVarC = pwt.c(16.0f, 16.0f, 16.0f, 16.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarN, ry8.d.e(wceVar), owtVarC);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            q8g.a(cn3.o0(R.drawable.ic_denali_community_filled, wceVar, 0), "", fk3.a.a(phw.n(l7lVar, 16.0f), jy9.g), o29.d.d(wceVar), wceVar, 56, 0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lus(i, (byte) 9);
        }
    }

    public static final hpw e0(npw npwVar, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        j39 j39Var = (j39) wceVar.n(lm5.h);
        ch8 ch8VarA = hxw.a(wceVar);
        boolean zH = wceVar.h(j39Var) | wceVar.h(npwVar) | wceVar.h(ch8VarA);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new hpw(npwVar, ch8VarA, uq50.b0(400.0f, 5, null));
            wceVar.R0(objO0);
        }
        return (hpw) objO0;
    }

    public static final void f(erq erqVar, aum aumVar, t6m t6mVar, rk5 rk5Var, int i) {
        int i2;
        erqVar.getClass();
        aumVar.getClass();
        t6mVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1300997854);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(erqVar) : wceVar.j(erqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(aumVar) : wceVar.j(aumVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(t6mVar) : wceVar.j(t6mVar) ? 256 : 128;
        }
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            uhl uhlVarD0 = ut3.d0(aumVar.M, wceVar, 0);
            boolean zH = ((i2 & 14) == 4 || ((i2 & 8) != 0 && wceVar.j(erqVar))) | ((i2 & SyslogConstants.LOG_ALERT) == 32 || ((i2 & 64) != 0 && wceVar.j(aumVar))) | wceVar.h(uhlVarD0);
            if ((i2 & 896) == 256 || ((i2 & 512) != 0 && wceVar.j(t6mVar))) {
                z = true;
            }
            boolean z2 = zH | z;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                unf unfVar = new unf((Object) erqVar, (Object) aumVar, (Object) uhlVarD0, (Object) t6mVar, (Continuation) null, (byte) 18);
                wceVar.R0(unfVar);
                objO0 = unfVar;
            }
            isg.m(erqVar, aumVar, (Function2) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) erqVar, (Object) aumVar, (Object) t6mVar, i, (byte) 3);
        }
    }

    public static final boolean f0(x210 x210Var) {
        x210Var.getClass();
        return x210Var != x210.INFLEXIBLE;
    }

    public static final void g(ugm ugmVar, t6m t6mVar, rk5 rk5Var, int i) {
        t6mVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1299398177);
        int i2 = (wceVar.h(ugmVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(t6mVar) : wceVar.j(t6mVar) ? 32 : 16;
        }
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z2 = (i2 & 14) == 4;
            if ((i2 & SyslogConstants.LOG_ALERT) == 32 || ((i2 & 64) != 0 && wceVar.j(t6mVar))) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new w8l((Object) ugmVar, (Object) t6mVar, (Continuation) null, (byte) 17);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, ugmVar, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((Object) ugmVar, (Object) t6mVar, i, (byte) 11);
        }
    }

    public static final hpw g0(b0p b0pVar, ch8 ch8Var, qzw qzwVar) {
        return new hpw(b0pVar, ch8Var, qzwVar);
    }

    public static final void h(final float f, final int i, final int i2, final int i3, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1181241372);
        int i4 = (wceVar.e(f) ? 256 : 128) | i3;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            b5f b5fVar = new b5f(i);
            o7l o7lVarH0 = ut3.H0(l7l.b, 8.0f, 0.0f, 2);
            byte b = 25;
            j42 j42Var = new j42(f, true, new b31(b));
            j42 j42Var2 = new j42(f, true, new b31(b));
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new Function1() { // from class: v2j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        gwh gwhVar = (gwh) obj;
                        gwhVar.getClass();
                        gwh.g(gwhVar, i2, null, e250.b, 14);
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            cm60.o(b5fVar, o7lVarH0, null, null, j42Var, j42Var2, null, false, null, (Function1) objO0, wceVar, 48, 0, 924);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(i, i2, i3, f) { // from class: w2j
                public final /* synthetic */ byte b;
                public final /* synthetic */ byte c;
                public final /* synthetic */ float d;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.d = f;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(55);
                    x2j.h(this.d, this.b, this.c, iI0, (rk5) obj);
                    return Unit.a;
                }
            };
        }
    }

    public static final float[] h0(wkk wkkVar) {
        wkkVar.getClass();
        vbd vbdVar = wkkVar.a;
        float f = vbdVar.a;
        float f2 = vbdVar.b;
        float f3 = vbdVar.c;
        float f4 = vbdVar.d;
        vbd vbdVar2 = wkkVar.b;
        float f5 = vbdVar2.a;
        float f6 = vbdVar2.b;
        float f7 = vbdVar2.c;
        float f8 = vbdVar2.d;
        vbd vbdVar3 = wkkVar.c;
        float f9 = vbdVar3.a;
        float f10 = vbdVar3.b;
        float f11 = vbdVar3.c;
        float f12 = vbdVar3.d;
        vbd vbdVar4 = wkkVar.d;
        return new float[]{f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, vbdVar4.a, vbdVar4.b, vbdVar4.c, vbdVar4.d};
    }

    public static final void i(Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1960493033);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new itz(function1, (byte) 12);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean z2 = i3 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new itz(function1, HttpConstants.CR);
                wceVar.R0(objO1);
            }
            zti.q(function0, (Function0) objO1, ut3.J0(ut3.H0(phw.e(l7l.b, 1.0f), 24.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 34.0f, 7), wceVar, 384);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p1m(function1, i, (byte) 3);
        }
    }

    public static final vie i0(double[] dArr) {
        dArr.getClass();
        if (dArr.length == 2) {
            return new vie(dArr[0], dArr[1], (n3l) null);
        }
        return null;
    }

    public static final void j(esm esmVar, t6m t6mVar, rk5 rk5Var, int i) {
        int i2;
        esmVar.getClass();
        t6mVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(947569764);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(esmVar) : wceVar.j(esmVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(t6mVar) : wceVar.j(t6mVar) ? 32 : 16;
        }
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean zJ = ((i2 & 14) == 4 || ((i2 & 8) != 0 && wceVar.j(esmVar))) | wceVar.j(context);
            if ((i2 & SyslogConstants.LOG_ALERT) == 32 || ((i2 & 64) != 0 && wceVar.j(t6mVar))) {
                z = true;
            }
            boolean z2 = zJ | z;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                qcm qcmVar = new qcm((Object) esmVar, (Object) context, (Object) t6mVar, (Continuation) null, (byte) 0);
                wceVar.R0(qcmVar);
                objO0 = qcmVar;
            }
            isg.k(wceVar, esmVar, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(esmVar, t6mVar, i, (byte) 24);
        }
    }

    public static final ArrayList j0(cci cciVar) {
        cciVar.getClass();
        return k0(cciVar.a.a);
    }

    public static final void k(djm djmVar, rk5 rk5Var, int i) {
        int i2;
        djmVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2024531255);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(djmVar) : wceVar.j(djmVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && wceVar.j(djmVar))) {
                z = true;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new wdj((Object) djmVar, (Continuation) null, (byte) 18);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, djmVar, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(djmVar, i, (byte) 21);
        }
    }

    public static final ArrayList k0(double[][] dArr) {
        dArr.getClass();
        ArrayList arrayList = new ArrayList();
        for (double[] dArr2 : dArr) {
            vie vieVarI0 = i0(dArr2);
            if (vieVarI0 != null) {
                arrayList.add(vieVarI0);
            }
        }
        return arrayList;
    }

    public static final void l(aum aumVar, rk5 rk5Var, int i) {
        int i2;
        aum aumVar2;
        aumVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(661860202);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(aumVar) : wceVar.j(aumVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Activity activity = (Activity) wceVar.n(s3j.a);
            l8i l8iVar = (l8i) wceVar.n(s5j.a);
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(l8iVar);
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && wceVar.j(aumVar))) {
                z = true;
            }
            boolean zJ2 = zJ | z | wceVar.j(activity);
            Object objO0 = wceVar.o0();
            if (zJ2 || objO0 == qk5.a) {
                aumVar2 = aumVar;
                qcm qcmVar = new qcm((Object) l8iVar, (Object) aumVar2, (Object) activity, (Continuation) null, (byte) 1);
                wceVar.R0(qcmVar);
                objO0 = qcmVar;
            } else {
                aumVar2 = aumVar;
            }
            isg.k(wceVar, unit, (Function2) objO0);
        } else {
            aumVar2 = aumVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wbm(aumVar2, i, b);
        }
    }

    public static final Long l0(long j) {
        if (j == 0) {
            return null;
        }
        return Long.valueOf(j);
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
    public static final void m(rvp rvpVar, Function1 function1, Function0 function0, long j, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        rvp rvpVar2 = rvpVar;
        rvpVar2.getClass();
        qvp qvpVar = rvpVar2.a;
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1682310384);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(rvpVar2) : wceVar2.j(rvpVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.g(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(gh5Var) ? 16384 : 8192;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean zF = wceVar2.f(qvpVar.ordinal());
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zF || objO0 == pk5Var) {
                objO0 = b.d(Boolean.valueOf(qvpVar.getExpanded()), vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            wceVar2.F0(-1792560897);
            tfg tfgVar = rvpVar2.c;
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            Iterator it = tfgVar.b.iterator();
            while (it.hasNext()) {
                pvp pvpVar = (pvp) it.next();
                boolean zEquals = rvpVar2.b.equals(pvpVar.a);
                wceVar2.F0(-1792556938);
                tf1 tf1Var = new tf1();
                Iterator it2 = it;
                tf1Var.e(pvpVar.c.a.c(wceVar2, 0));
                tf1Var.e("  ");
                mx8 mx8Var = zfx.a;
                int iH = tf1Var.h(new nvw(o29.d.d(wceVar2), 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65534));
                try {
                    int i3 = i2;
                    tf1Var.e(pvpVar.d.c(wceVar2, 0));
                    Unit unit = Unit.a;
                    tf1Var.g(iH);
                    vf1 vf1VarI = tf1Var.i();
                    wceVar2.w(false);
                    toy toyVar = new toy(vf1VarI);
                    x8g x8gVar = pvpVar.b;
                    ik6 ik6Var = ik6.NoTint;
                    mx8 mx8Var2 = mx8.a;
                    bx8 bx8Var = bx8.t;
                    if (!zEquals) {
                        bx8Var = null;
                    }
                    bx8 bx8Var2 = bx8Var;
                    boolean zJ = ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar2.j(pvpVar);
                    Object objO1 = wceVar2.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new o0o(function1, pvpVar, HttpConstants.CR);
                        wceVar2.R0(objO1);
                    }
                    arrayList.add(new bk6(toyVar, null, ik6Var, null, x8gVar, null, bx8Var2, null, (Function0) objO1, 426));
                    rvpVar2 = rvpVar;
                    it = it2;
                    i2 = i3;
                } catch (Throwable th) {
                    tf1Var.g(iH);
                    throw th;
                }
            }
            int i4 = i2;
            wceVar2.w(false);
            tfg tfgVarG = isg.G(new dk6(0, isg.c0(arrayList)));
            int i5 = ok6.a;
            wceVar = wceVar2;
            nk6.a.a(tfgVarG, null, new z1o(j), null, uhlVar, function0, gh5Var, wceVar, ((i4 >> 3) & 896) | ((i4 << 9) & 458752) | (3670016 & (i4 << 6)), 10);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j3j(rvpVar, function1, function0, j, gh5Var, i);
        }
    }

    public static final double[][] m0(List list) {
        list.getClass();
        List<vie> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (vie vieVar : list2) {
            vieVar.getClass();
            arrayList.add(new double[]{vieVar.b, vieVar.c});
        }
        return (double[][]) arrayList.toArray(new double[0][]);
    }

    public static final void n(ce8 ce8Var, o7l o7lVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-521525131);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(ce8Var) : wceVar.j(ce8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (ce8Var == null) {
            wceVar.F0(-1858273804);
            wceVar.w(false);
        } else {
            wceVar.F0(-1858273803);
            owt owtVar = qdv.a;
            elv elvVar = elv.q;
            be8.Companion.getClass();
            elvVar.N(be8.c, ce8Var.a, function1, o7lVar, false, false, false, null, wceVar, (i2 & 896) | ((i2 << 6) & 7168), 240);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((byte) 20, i, (Object) ce8Var, (Object) o7lVar, function1);
        }
    }

    public static final leg n0(nbq nbqVar) {
        int i = mbq.a[nbqVar.ordinal()];
        if (i == 1) {
            return zdg.c;
        }
        if (i == 2) {
            return beg.c;
        }
        if (i == 3) {
            return feg.c;
        }
        if (i == 4) {
            return heg.c;
        }
        k530.a();
        return null;
    }

    public static final void o(ugm ugmVar, aum aumVar, rk5 rk5Var, int i) {
        aumVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1798958212);
        int i2 = (wceVar.h(ugmVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(aumVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32 || wceVar.j(aumVar));
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new w8l((Object) ugmVar, (Object) aumVar, (Continuation) null, (byte) 19);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, ugmVar, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((Object) ugmVar, (Object) aumVar, i, (byte) 10);
        }
    }

    public static final wkk o0(float[] fArr) {
        return new wkk(new vbd(fArr[0], fArr[1], fArr[2], fArr[3]), new vbd(fArr[4], fArr[5], fArr[6], fArr[7]), new vbd(fArr[8], fArr[9], fArr[10], fArr[11]), new vbd(fArr[12], fArr[13], fArr[14], fArr[15]));
    }

    public static final void p(lj00 lj00Var, boolean z, boolean z2, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1074862722);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(lj00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 & 7168;
            boolean z3 = ((i2 & SyslogConstants.LOG_ALERT) == 32) | (i3 == 2048);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z3 || objO0 == pk5Var) {
                objO0 = new kk4((byte) 8, function1, z);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = oy2.C(l7l.b, null, (Function0) objO0);
            boolean z4 = i3 == 2048;
            Object objO1 = wceVar.o0();
            if (z4 || objO1 == pk5Var) {
                objO1 = new itz(function1, (byte) 14);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            boolean z5 = i3 == 2048;
            Object objO2 = wceVar.o0();
            if (z5 || objO2 == pk5Var) {
                objO2 = new itz(function1, (byte) 15);
                wceVar.R0(objO2);
            }
            mri.s(lj00Var, z2, function0, (Function0) objO2, o7lVarC, wceVar, (i2 & 14) | ((i2 >> 3) & SyslogConstants.LOG_ALERT));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dgj(lj00Var, z, z2, function1, i, (byte) 2);
        }
    }

    public static final Object p0(z58 z58Var) {
        z58Var.getClass();
        try {
            ect ectVar = gct.c;
            long jC = z58Var.c("Keys.VideoReserveWorker.VideoId", 0L);
            String strD = z58Var.d("Keys.VideoReserveWorker.UploadUrl");
            if (strD == null) {
                throw new IllegalArgumentException("missing Keys.VideoReserveWorker.UploadUrl");
            }
            String strD2 = z58Var.d("Keys.VideoReserveWorker.UploadKey");
            if (strD2 == null) {
                throw new IllegalArgumentException("missing Keys.VideoReserveWorker.UploadKey");
            }
            if (jC != 0) {
                return new hh20(jC, strD, strD2);
            }
            throw new IllegalArgumentException("missing Keys.VideoReserveWorker.VideoId");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final void q(cqt cqtVar, boolean z, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1945023708);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cqtVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean zF = Intrinsics.f(cqtVar, xpt.a);
            l7l l7lVar = l7l.b;
            if (zF) {
                jwo.q(wceVar, -797233236, l7lVar, 24.0f, wceVar);
                wceVar.w(false);
            } else if (Intrinsics.f(cqtVar, aqt.a)) {
                jwo.q(wceVar, -797064441, l7lVar, 24.0f, wceVar);
                qej.t(phw.g(phw.e(l7lVar, 1.0f), 430.0f), wceVar, 6);
                jwo.t(l7lVar, 40.0f, wceVar, false);
            } else {
                boolean z2 = cqtVar instanceof bqt;
                pk5 pk5Var = qk5.a;
                if (z2) {
                    jwo.q(wceVar, -796734384, l7lVar, 24.0f, wceVar);
                    tjt tjtVar = ((bqt) cqtVar).a;
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new ttz(HttpConstants.CR);
                        wceVar.R0(objO0);
                    }
                    scj.i(tjtVar, (Function1) objO0, null, z, wceVar, ((i2 << 6) & 7168) | 48);
                    jwo.t(l7lVar, 40.0f, wceVar, false);
                } else if (Intrinsics.f(cqtVar, ypt.a)) {
                    jwo.q(wceVar, -796355688, l7lVar, 24.0f, wceVar);
                    boolean z3 = (i2 & 896) == 256;
                    Object objO1 = wceVar.o0();
                    if (z3 || objO1 == pk5Var) {
                        objO1 = new itz(function1, (byte) 17);
                        wceVar.R0(objO1);
                    }
                    mcj.q(0, wceVar, null, (Function0) objO1);
                    jwo.t(l7lVar, 40.0f, wceVar, false);
                } else {
                    if (!Intrinsics.f(cqtVar, zpt.a)) {
                        throw yjx.p(wceVar, -857002556, false);
                    }
                    jwo.q(wceVar, -796021539, l7lVar, 24.0f, wceVar);
                    wceVar.w(false);
                }
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) cqtVar, z, (Object) function1, i, (byte) 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    public static itx q0(int i, Size size, lv2 lv2Var, int i2, ftx ftxVar, kcx kcxVar) {
        size.getClass();
        lv2Var.getClass();
        HashMap map = lv2Var.f;
        ftxVar.getClass();
        kcxVar.getClass();
        gtx gtxVar = (gtx) itx.h.get(Integer.valueOf(i));
        if (gtxVar == null) {
            gtxVar = gtx.PRIV;
        }
        etx etxVar = etx.NOT_SUPPORT;
        Size size2 = uhw.a;
        int height = size.getHeight() * size.getWidth();
        if (i2 == 1) {
            if (height <= uhw.a((Size) lv2Var.b.get(Integer.valueOf(i)))) {
                etxVar = etx.S720P_16_9;
            } else if (height <= uhw.a((Size) lv2Var.d.get(Integer.valueOf(i)))) {
                etxVar = etx.S1440P_4_3;
            }
        } else if (ftxVar == ftx.FEATURE_COMBINATION_TABLE) {
            Size size3 = (Size) map.get(Integer.valueOf(i));
            for (etx etxVar2 : itx.f) {
                if (size.equals(etxVar2.getRelatedFixedSize())) {
                    etxVar = etxVar2;
                    break;
                }
            }
            if (etxVar == etx.NOT_SUPPORT && size.equals(size3)) {
                etxVar = etx.MAXIMUM;
            }
        } else {
            Size size4 = lv2Var.a;
            if (height <= size4.getHeight() * size4.getWidth()) {
                etxVar = etx.VGA;
            } else if (height <= uhw.a(lv2Var.c)) {
                etxVar = etx.PREVIEW;
            } else if (height <= uhw.a(lv2Var.e)) {
                etxVar = etx.RECORD;
            } else {
                Size size5 = (Size) map.get(Integer.valueOf(i));
                Size size6 = (Size) lv2Var.i.get(Integer.valueOf(i));
                if (size5 != null) {
                    if (height <= size5.getHeight() * size5.getWidth()) {
                        if (i2 != 2) {
                            etxVar = etx.MAXIMUM;
                        } else if (size6 != null) {
                            if (height <= size6.getHeight() * size6.getWidth()) {
                                etxVar = etx.ULTRA_MAXIMUM;
                            }
                        }
                    } else if (size6 != null) {
                        if (height <= size6.getHeight() * size6.getWidth()) {
                            etxVar = etx.ULTRA_MAXIMUM;
                        }
                    }
                } else if (i2 != 2) {
                    etxVar = etx.MAXIMUM;
                } else if (size6 != null) {
                    if (height <= size6.getHeight() * size6.getWidth()) {
                        etxVar = etx.ULTRA_MAXIMUM;
                    }
                }
            }
        }
        return N(gtxVar, etxVar, kcxVar);
    }

    public static final void r(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1776112887);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9.r.y(new bpy(R.string.review_trail), null, function0, phw.e(e78.T(l7l.b, "trail_details_review_trail_button"), 1.0f), xp3.MEDIUM, false, false, null, null, 0, 0, wceVar, ((i2 << 6) & 896) | 27696, 4064);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function0, i, (byte) 24);
        }
    }

    public static Bundle r0(Context context, String str) {
        JSONArray jSONArray;
        int i;
        Object obj;
        SharedPreferences sharedPreferences;
        String str2;
        if (TextUtils.isEmpty(str)) {
            jSONArray = null;
        } else {
            try {
                jSONArray = new JSONArray(str);
            } catch (JSONException e) {
                zvz.S("JSON parsing error", e);
                jSONArray = null;
            }
        }
        if (jSONArray == null) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            String strOptString = jSONObjectOptJSONObject.optString("bk");
            String strOptString2 = jSONObjectOptJSONObject.optString("sk");
            int iOptInt = jSONObjectOptJSONObject.optInt(LinkHeader.Parameters.Type, -1);
            if (iOptInt == 0) {
                i = 1;
            } else if (iOptInt != 1) {
                i = iOptInt != 2 ? 0 : 3;
            } else {
                i = 2;
            }
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && i != 0) {
                List listF = fe20.e(new hz50('/')).f(strOptString2);
                if (listF.size() > 2 || listF.isEmpty()) {
                    obj = null;
                } else {
                    if (listF.size() == 1) {
                        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                        str2 = (String) listF.get(0);
                    } else {
                        sharedPreferences = context.getSharedPreferences((String) listF.get(0), 0);
                        str2 = (String) listF.get(1);
                    }
                    obj = sharedPreferences.getAll().get(str2);
                }
                if (obj != null) {
                    int i3 = i - 1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (obj instanceof Boolean) {
                                bundle.putBoolean(strOptString, ((Boolean) obj).booleanValue());
                            }
                        } else if (obj instanceof Integer) {
                            bundle.putInt(strOptString, ((Integer) obj).intValue());
                        } else if (obj instanceof Long) {
                            bundle.putLong(strOptString, ((Long) obj).longValue());
                        } else if (obj instanceof Float) {
                            bundle.putFloat(strOptString, ((Float) obj).floatValue());
                        }
                    } else if (obj instanceof String) {
                        bundle.putString(strOptString, (String) obj);
                    }
                }
            }
        }
        return bundle;
    }

    public static final void s(int i, rk5 rk5Var, Function1 function1, boolean z) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(588803237);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ttz((byte) 14);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(ut3.J0(yhv.c(l7lVar, false, (Function1) objO0), 0.0f, 16.0f, 0.0f, 0.0f, 13), 24.0f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            bx9 bx9Var = biw.a;
            jy9.G.F(phw.e(phw.g(l7lVar, 48.0f), 0.4f), 0.0f, false, wceVar, 6, 6);
            e78.d(wceVar, phw.g(l7lVar, 40.0f));
            if (z) {
                wceVar.F0(-1240265966);
                qej.t(phw.g(phw.e(l7lVar, 1.0f), 430.0f), wceVar, 6);
                jwo.t(l7lVar, 40.0f, wceVar, false);
            } else {
                wceVar.F0(-1240049741);
                wceVar.w(false);
            }
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = i4 == 32;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new itz(function1, (byte) 20);
                wceVar.R0(objO1);
            }
            r((Function0) objO1, wceVar, 0);
            e78.d(wceVar, phw.g(l7lVar, 16.0f));
            boolean z3 = i4 == 32;
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new itz(function1, (byte) 21);
                wceVar.R0(objO2);
            }
            x(0, wceVar, new e0g(jy9.p), (Function0) objO2);
            jwo.t(l7lVar, 40.0f, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clg(z, function1, i, (byte) 2);
        }
    }

    public static void s0(Context context) {
        if (((Boolean) qb40.d.c.a(xa40.Q5)).booleanValue() && context != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
        try {
            mx50 mx50VarF = mx50.f(context);
            nx50 nx50VarG = nx50.g(context);
            ox50 ox50VarN = ox50.n(context);
            mx50VarF.getClass();
            synchronized (mx50.class) {
                mx50VarF.d(false);
            }
            synchronized (mx50.class) {
                mx50VarF.d(true);
            }
            nx50VarG.h();
            ox50VarN.o();
        } catch (IOException e) {
            g470.A.g.h("clearStorageOnIdlessMode", e);
        }
        try {
            if (context.getSharedPreferences("query_info_shared_prefs", 0).edit().clear().commit()) {
            } else {
                throw new IOException("Failed to remove query_info_shared_prefs");
            }
        } catch (IOException e2) {
            g470.A.g.h("clearStorageOnIdlessMode_scar", e2);
        }
    }

    public static final void t(final a300 a300Var, final ktt kttVar, final cqt cqtVar, final boolean z, final boolean z2, Function1 function1, final boolean z3, final boolean z4, rk5 rk5Var, final int i) {
        int i2;
        Function1 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1185237205);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(a300Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(kttVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(cqtVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.i(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.i(z3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar.i(z4) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            Object objO0 = wceVar.o0();
            byte b = 11;
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ttz(b);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(yhv.c(l7lVar, false, (Function1) objO0), 24.0f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            int i4 = i3 >> 6;
            p(a300Var.a, z, z2, function1, wceVar, i4 & 8176);
            function2 = function1;
            if (z) {
                wceVar.F0(-1424394320);
                q(cqtVar, z4, function2, wceVar, (i4 & 14) | ((i3 >> 18) & SyslogConstants.LOG_ALERT) | ((i3 >> 9) & 896));
                wceVar.w(false);
            } else {
                wceVar.F0(-1424287370);
                e78.d(wceVar, phw.g(l7lVar, 32.0f));
                wceVar.w(false);
            }
            int i5 = 458752 & i3;
            boolean z5 = i5 == 131072;
            Object objO1 = wceVar.o0();
            byte b2 = 9;
            if (z5 || objO1 == pk5Var) {
                objO1 = new itz(function2, b2);
                wceVar.R0(objO1);
            }
            r((Function0) objO1, wceVar, 0);
            byte b3 = 10;
            if (z2) {
                wceVar.F0(-1423827113);
                wceVar.w(false);
            } else {
                wceVar.F0(-1424076973);
                e78.d(wceVar, phw.g(l7lVar, 16.0f));
                boolean z6 = i5 == 131072;
                Object objO2 = wceVar.o0();
                if (z6 || objO2 == pk5Var) {
                    objO2 = new itz(function2, b3);
                    wceVar.R0(objO2);
                }
                x(0, wceVar, new e0g(jy9.p), (Function0) objO2);
                wceVar.w(false);
            }
            e78.d(wceVar, phw.g(l7lVar, 32.0f));
            jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
            e78.d(wceVar, phw.g(l7lVar, 16.0f));
            gfz gfzVar = new gfz((Object) function2, (byte) 1);
            boolean z7 = i5 == 131072;
            Object objO3 = wceVar.o0();
            if (z7 || objO3 == pk5Var) {
                objO3 = new chy(function2, (byte) 10);
                wceVar.R0(objO3);
            }
            Function1 function3 = (Function1) objO3;
            int i6 = i3 >> 9;
            r2j.n(kttVar, z2, function3, z3, gfzVar, wceVar, ((i3 >> 3) & 14) | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 7168));
            wceVar = wceVar;
            if (z2) {
                wceVar.F0(-1422417481);
                wceVar.w(false);
            } else {
                wceVar.F0(-1422551060);
                boolean z8 = i5 == 131072;
                Object objO4 = wceVar.o0();
                if (z8 || objO4 == pk5Var) {
                    objO4 = new itz(function2, (byte) 11);
                    wceVar.R0(objO4);
                }
                v((Function0) objO4, wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final Function1 function4 = function2;
            f6sVarE.d = new Function2() { // from class: s200
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    x2j.t(a300Var, kttVar, cqtVar, z, z2, function4, z3, z4, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0185  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0201  */
    /* JADX WARN: Code duplicated, block: B:61:0x0205  */
    /* JADX WARN: Code duplicated, block: B:64:0x0269  */
    /* JADX WARN: Code duplicated, block: B:65:0x0277  */
    /* JADX WARN: Code duplicated, block: B:68:0x028b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void u(u320 u320Var, int i, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        pk5 pk5Var;
        boolean zH;
        Object objO0;
        Object objO1;
        int i3 = i;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1234259559);
        int i4 = i2 | (wceVar.h(u320Var) ? 4 : 2) | (wceVar.f(i3) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            String str = u320Var.d;
            String str2 = u320Var.c;
            uhl uhlVarN0 = al6.N0(str, wceVar);
            uhl uhlVarN1 = al6.N0(u320Var.g, wceVar);
            String strC = dpy.e(!u320Var.e ? R.string.save_to_specific_list : R.string.remove_from_list, new apy(str2)).c(wceVar, 0);
            Object objO2 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO2 == pk5Var2) {
                objO2 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO2;
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            jy9 jy9Var = jy9.t;
            float fW = yg8.w(wceVar, R.dimen.space_24);
            l7l l7lVar = l7l.b;
            jy9Var.D(ut3.H0(l7lVar, fW, 0.0f, 2), null, 0.0f, wceVar, 0, 6);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            sig sigVar = (sig) wceVar.n(tig.a);
            put putVar = new put(0);
            boolean z = ((i4 & 14) == 4) | ((i4 & 896) == 256);
            Object objO3 = wceVar.o0();
            if (z) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO3 == pk5Var) {
                }
                o7l o7lVarG0 = ut3.G0(androidx.compose.foundation.b.b(o7lVarE, lglVar, sigVar, false, null, putVar, (Function0) objO3, 12), yg8.w(wceVar, R.dimen.space_24), yg8.w(wceVar, R.dimen.space_16));
                zH = wceVar.h(strC);
                objO0 = wceVar.o0();
                if (zH || objO0 == pk5Var) {
                    objO0 = new nln(strC, (byte) 17);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC = yhv.c(o7lVarG0, true, (Function1) objO0);
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                p9q.m(u320Var.f, (String) uhlVarN0.getValue(), wceVar, 0);
                uvh uvhVar = new uvh(1.0f, true);
                x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, uvhVar);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, wa1Var);
                h7z.f(wceVar, q2qVarP3, wa1Var2);
                u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF3, wa1Var4);
                vlf vlfVar = vlf.u;
                vlfVar.I(new apy(str2), ut3.J0(l7lVar, 16.0f, 0.0f, 0.0f, 0.0f, 14), null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24624, 0, 1004);
                apy apyVarF = dpy.f((CharSequence) uhlVarN1.getValue());
                uiy uiyVar = uiy.Size100;
                o7l o7lVarJ0 = ut3.J0(l7lVar, 16.0f, 0.0f, 0.0f, 0.0f, 14);
                mx8 mx8Var = zfx.a;
                vlfVar.I(apyVarF, o7lVarJ0, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24624, 0, 996);
                wceVar.w(true);
                if (u320Var.h) {
                    wceVar.F0(489448064);
                    e(wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(489498997);
                    wceVar.w(false);
                }
                egc egcVar = egc.z;
                boolean z2 = u320Var.e;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new fmt((byte) 18);
                    wceVar.R0(objO1);
                }
                o7l o7lVarC2 = yhv.c(l7lVar, false, (Function1) objO1);
                StringBuilder sb = new StringBuilder("save_to_list_checkbox_");
                i3 = i;
                sb.append(i3);
                egcVar.i(strC, z2, e78.T(o7lVarC2, sb.toString()), false, null, lglVar, wceVar, 1769472, 24);
                wceVar = wceVar;
                wceVar.w(true);
                wceVar.w(true);
            }
            objO3 = new ngr(function1, u320Var, (byte) 19);
            wceVar.R0(objO3);
            o7l o7lVarG1 = ut3.G0(androidx.compose.foundation.b.b(o7lVarE, lglVar, sigVar, false, null, putVar, (Function0) objO3, 12), yg8.w(wceVar, R.dimen.space_24), yg8.w(wceVar, R.dimen.space_16));
            zH = wceVar.h(strC);
            objO0 = wceVar.o0();
            if (zH) {
                objO0 = new nln(strC, (byte) 17);
                wceVar.R0(objO0);
            } else {
                objO0 = new nln(strC, (byte) 17);
                wceVar.R0(objO0);
            }
            o7l o7lVarC3 = yhv.c(o7lVarG1, true, (Function1) objO0);
            idu iduVarA2 = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarC3);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            p9q.m(u320Var.f, (String) uhlVarN0.getValue(), wceVar, 0);
            uvh uvhVar2 = new uvh(1.0f, true);
            x05 x05VarA3 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode5 = Long.hashCode(wceVar.T);
            q2q q2qVarP5 = wceVar.p();
            o7l o7lVarF5 = e78.F(wceVar, uvhVar2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA3, wa1Var);
            h7z.f(wceVar, q2qVarP5, wa1Var2);
            u.A(iHashCode5, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF5, wa1Var4);
            vlf vlfVar2 = vlf.u;
            vlfVar2.I(new apy(str2), ut3.J0(l7lVar, 16.0f, 0.0f, 0.0f, 0.0f, 14), null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24624, 0, 1004);
            apy apyVarF2 = dpy.f((CharSequence) uhlVarN1.getValue());
            uiy uiyVar2 = uiy.Size100;
            o7l o7lVarJ1 = ut3.J0(l7lVar, 16.0f, 0.0f, 0.0f, 0.0f, 14);
            mx8 mx8Var2 = zfx.a;
            vlfVar2.I(apyVarF2, o7lVarJ1, null, o29.d, uiyVar2, 0, 0, null, null, null, wceVar, 24624, 0, 996);
            wceVar.w(true);
            if (u320Var.h) {
                wceVar.F0(489448064);
                e(wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(489498997);
                wceVar.w(false);
            }
            egc egcVar2 = egc.z;
            boolean z3 = u320Var.e;
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new fmt((byte) 18);
                wceVar.R0(objO1);
            }
            o7l o7lVarC4 = yhv.c(l7lVar, false, (Function1) objO1);
            StringBuilder sb2 = new StringBuilder("save_to_list_checkbox_");
            i3 = i;
            sb2.append(i3);
            egcVar2.i(strC, z3, e78.T(o7lVarC4, sb2.toString()), false, null, lglVar, wceVar, 1769472, 24);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 5, i3, i2, o7lVar, u320Var, function1);
        }
    }

    public static final void v(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1268964676);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.show_all_reviews_cta);
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            jy9Var.y(bpyVar, null, function0, ut3.H0(o7lVarE, 0.0f, y29.E, 1), xp3.MEDIUM, false, false, null, null, 0, 0, wceVar, ((i2 << 6) & 896) | 24624, 4064);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function0, i, (byte) 25);
        }
    }

    public static final void w(tfg tfgVar, rk5 rk5Var, int i) {
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-828163576);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        byte b = 14;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            y29 y29Var = y29.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(l7lVar, 1.5f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            mbj.m(tfgVar, new e0g(jy9.p), wceVar, i2 & 14, 0);
            e78.d(wceVar, phw.n(l7lVar, y29.G));
            tsi.B(6, 0, wceVar, phw.e(l7lVar, 1.0f));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar, i, b);
        }
    }

    public static final void x(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-291149108);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            egc.p.k(new bpy(R.string.suggest_trail_update), siy.Size100, e78.T(o7lVar, "trail_details_suggest_edit_link"), null, null, null, null, null, false, function0, 0, 0, wceVar, ((i2 << 27) & 1879048192) | 48, 0, 3576);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pcv(function0, o7lVar, i, (byte) 5);
        }
    }

    public static final void y(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        byte b;
        Function0 function2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1306382072);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.j;
            String strD0 = uq50.d0(wceVar, R.string.button_back_content_description);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.v;
            a8g a8gVar = a8g.SMALL;
            vlfVar.r(bx8Var, uq50.d0(wceVar, R.string.button_back_content_description), strD0, null, true, a8gVar, null, null, function0, wceVar, ((i3 << 24) & 234881024) | 221184, 200);
            if (function1 != null) {
                wceVar.F0(2116671333);
                function2 = function1;
                vlfVar.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), null, true, a8gVar, null, null, function2, wceVar, ((i3 << 21) & 234881024) | 221184, 200);
                wceVar.w(false);
            } else {
                function2 = function1;
                wceVar.F0(2117058926);
                wceVar.w(false);
            }
            b = 1;
            wceVar.w(true);
        } else {
            b = 1;
            function0 = function0;
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dsu(function0, function2, i, b);
        }
    }

    public static final void z(final b300 b300Var, final cqt cqtVar, final boolean z, final ktt kttVar, final boolean z2, final z340 z340Var, final Function1 function1, final o7l o7lVar, final boolean z3, final boolean z4, rk5 rk5Var, final int i) {
        b300Var.getClass();
        cqtVar.getClass();
        kttVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-286360212);
        int i2 = i | (wceVar.h(b300Var) ? 4 : 2) | (wceVar.h(cqtVar) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.h(kttVar) ? 2048 : 1024) | (wceVar.i(z2) ? 16384 : 8192) | (wceVar.h(z340Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.h(o7lVar) ? 8388608 : 4194304) | (wceVar.i(z3) ? 67108864 : 33554432) | (wceVar.i(z4) ? 536870912 : 268435456);
        if (wceVar.t0(i2 & 1, (306783379 & i2) != 306783378)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            utt title = b300Var.getTitle();
            byte b = 12;
            if (title == null) {
                wceVar.F0(-1398923363);
                wceVar.w(false);
            } else {
                wceVar.F0(-1398923362);
                a3j.o(title, ut3.J0(ut3.H0(ut3.J0(l7l.b, 0.0f, 16.0f, 0.0f, 0.0f, 13), 24.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8.0f, 7), szr.K(2127200007, wceVar, new x9w(b300Var, function1, b)), wceVar, 432);
                wceVar.w(false);
            }
            if (b300Var.equals(z200.a)) {
                wceVar.F0(-1398187391);
                s(((i2 >> 6) & 14) | ((i2 >> 15) & SyslogConstants.LOG_ALERT), wceVar, function1, z);
                wceVar.w(false);
            } else if (b300Var instanceof a300) {
                wceVar.F0(-1397942243);
                int i3 = i2 >> 6;
                int i4 = i2 << 3;
                t((a300) b300Var, kttVar, cqtVar, z, z2, function1, z3, z4, wceVar, (i2 & 14) | (i3 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (i2 & 57344) | (458752 & (i2 >> 3)) | (3670016 & i3) | (i3 & 29360128));
                wceVar.w(false);
            } else if (b300Var instanceof x200) {
                wceVar.F0(-1397395465);
                int i5 = i2 >> 12;
                b((x200) b300Var, z340Var, function1, wceVar, (i5 & 896) | (i2 & 14) | (i5 & SyslogConstants.LOG_ALERT));
                wceVar.w(false);
            } else {
                if (!(b300Var instanceof y200)) {
                    throw yjx.p(wceVar, 93443244, false);
                }
                wceVar.F0(-1397141110);
                i(function1, wceVar, (i2 >> 18) & 14);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(cqtVar, z, kttVar, z2, z340Var, function1, o7lVar, z3, z4, i) { // from class: t200
                public final /* synthetic */ cqt c;
                public final /* synthetic */ boolean d;
                public final /* synthetic */ ktt e;
                public final /* synthetic */ boolean f;
                public final /* synthetic */ z340 g;
                public final /* synthetic */ Function1 h;
                public final /* synthetic */ o7l i;
                public final /* synthetic */ boolean j;
                public final /* synthetic */ boolean k;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    x2j.z(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }
}
