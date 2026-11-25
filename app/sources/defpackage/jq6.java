package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.compose.runtime.a;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.work.impl.WorkDatabase_Impl;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mapbox.maps.CustomGeometrySourceOptions;
import com.mapbox.maps.CustomRasterSourceOptions;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.plugin.attribution.generated.AttributionSettings;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.regex.Matcher;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlin.text.c;
import kotlinx.serialization.SerializationException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jq6 implements bbt {
    public static final Class[] b = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    public static final pk5 c = new pk5(3);
    public static final zgx d = new zgx(0);
    public static final Object e = new Object();

    public static ArrayList A(g4f g4fVar, HttpURLConnection httpURLConnection) throws Throwable {
        InputStream inputStream;
        ArrayList arrayListQ;
        InputStream inputStream2 = null;
        try {
            try {
                if (!y8c.g()) {
                    Log.e("h4f", "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                    throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                }
                InputStream errorStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                try {
                    arrayListQ = e78.s(errorStream, httpURLConnection, g4fVar);
                    bb20.q(errorStream);
                } catch (FacebookException e2) {
                    inputStream = errorStream;
                    e = e2;
                    ug5 ug5Var = ahj.d;
                    ug5.q(ohj.REQUESTS, "Response", "Response <Error>: %s", e);
                    arrayListQ = e78.q(g4fVar, httpURLConnection, e);
                    bb20.q(inputStream);
                } catch (Exception e3) {
                    inputStream = errorStream;
                    e = e3;
                    ug5 ug5Var2 = ahj.d;
                    ug5.q(ohj.REQUESTS, "Response", "Response <Error>: %s", e);
                    arrayListQ = e78.q(g4fVar, httpURLConnection, new FacebookException(e));
                    bb20.q(inputStream);
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = errorStream;
                    bb20.q(inputStream2);
                    throw th;
                }
                bb20.C(httpURLConnection);
                int size = g4fVar.d.size();
                if (size != arrayListQ.size()) {
                    lr6.k(String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(arrayListQ.size()), Integer.valueOf(size)}, 2)));
                    return null;
                }
                d0(g4fVar, arrayListQ);
                g7 g7VarI = g7.g.I();
                AccessToken accessToken = (AccessToken) g7VarI.d;
                if (accessToken != null) {
                    long time = new Date().getTime();
                    if (accessToken.g.canExtendToken() && time - ((Date) g7VarI.f).getTime() > CoreConstants.MILLIS_IN_ONE_HOUR && time - accessToken.h.getTime() > CoreConstants.MILLIS_IN_ONE_DAY) {
                        if (Intrinsics.f(Looper.getMainLooper(), Looper.myLooper())) {
                            g7VarI.p();
                        } else {
                            new Handler(Looper.getMainLooper()).post(new a7(g7VarI, (byte) 0));
                        }
                    }
                }
                return arrayListQ;
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
            }
        } catch (FacebookException e4) {
            e = e4;
            inputStream = null;
        } catch (Exception e5) {
            e = e5;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void A0(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int iE0 = E0(i, parcel);
        parcel.writeStringList(list);
        F0(iE0, parcel);
    }

    public static final List B(m80 m80Var, Context context, int i) {
        int i2;
        int color;
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.denaliColorTextSecondary});
        typedArrayObtainStyledAttributes.getClass();
        int color2 = typedArrayObtainStyledAttributes.getColor(0, -65281);
        typedArrayObtainStyledAttributes.recycle();
        dox doxVar = new dox(Integer.valueOf(color2), R.drawable.ic_denali_star_rating_inline);
        eox eoxVar = new eox(String.valueOf((float) m80Var.b().b()));
        String strH = d6e.h(i, "(", ")");
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(new int[]{R.attr.denaliColorTextSecondary});
        typedArrayObtainStyledAttributes2.getClass();
        int color3 = typedArrayObtainStyledAttributes2.getColor(0, -65281);
        typedArrayObtainStyledAttributes2.recycle();
        cox coxVar = new cox(strH, color3);
        String string = context.getString(R.string.list_item_separator_dot);
        string.getClass();
        eox eoxVar2 = new eox(string);
        h80 h80VarA = m80Var.b().a();
        h80VarA.getClass();
        int iC = jwo.C(h80VarA);
        if (iC == 0) {
            i2 = R.drawable.ic_denali_difficulty_easy;
        } else if (iC == 1) {
            i2 = R.drawable.ic_denali_difficulty_moderate;
        } else if (iC == 2) {
            i2 = R.drawable.ic_denali_difficulty_hard;
        } else {
            if (iC != 3) {
                k530.a();
                return null;
            }
            i2 = R.drawable.ic_denali_difficulty_strenuous;
        }
        h80 h80VarA2 = m80Var.b().a();
        h80VarA2.getClass();
        int iC2 = jwo.C(h80VarA2);
        if (iC2 == 0) {
            color = context.getColor(R.color.color_difficulty_easy);
        } else if (iC2 == 1) {
            color = context.getColor(R.color.color_difficulty_moderate);
        } else if (iC2 == 2) {
            color = context.getColor(R.color.color_difficulty_hard);
        } else {
            if (iC2 != 3) {
                k530.a();
                return null;
            }
            color = context.getColor(R.color.color_difficulty_strenuous);
        }
        return iz4.j(doxVar, eoxVar, coxVar, eoxVar2, new dox(Integer.valueOf(color), i2), new eox(q0(m80Var.b().a(), context)));
    }

    public static void B0(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int iE0 = E0(i, parcel);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        F0(iE0, parcel);
    }

    public static final ArrayList C(m80 m80Var, Context context, cc10 cc10Var) {
        m80Var.getClass();
        context.getClass();
        float fB = (float) m80Var.b().b();
        String strQ0 = q0(m80Var.b().a(), context);
        l80 l80VarC = m80Var.c();
        Resources resources = context.getResources();
        resources.getClass();
        String strF = cc10Var.f(resources, l80VarC.d(), bc10.SINGLE_PLACE);
        l80 l80VarC2 = m80Var.c();
        Resources resources2 = context.getResources();
        resources2.getClass();
        String strD = fhz.d(l80VarC2, resources2);
        eox eoxVar = new eox(String.valueOf(fB));
        String string = context.getString(R.string.list_item_separator_dot);
        string.getClass();
        eox eoxVar2 = new eox(string);
        eox eoxVar3 = new eox(strQ0);
        String string2 = context.getString(R.string.list_item_separator_dot);
        string2.getClass();
        ArrayList arrayListL = iz4.l(eoxVar, eoxVar2, eoxVar3, new eox(string2), new eox(strF));
        if (!StringsKt.T(strD)) {
            String string3 = context.getString(R.string.list_item_separator_dot);
            string3.getClass();
            arrayListL.add(new eox(string3));
            arrayListL.add(new eox(strD));
        }
        return arrayListL;
    }

    public static void C0(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int iE0 = E0(i, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        F0(iE0, parcel);
    }

    public static final int D(emv emvVar, u8h u8hVar, String str) {
        emvVar.getClass();
        u8hVar.getClass();
        str.getClass();
        M(u8hVar, emvVar);
        int iD = emvVar.d(str);
        if (iD != -3 || !u8hVar.a.k) {
            return iD;
        }
        u8hVar.getClass();
        emvVar.getClass();
        v69 v69Var = u8hVar.c;
        sb1 sb1Var = new sb1(emvVar, u8hVar, (byte) 6);
        ConcurrentHashMap concurrentHashMap = v69Var.a;
        Map map = (Map) concurrentHashMap.get(emvVar);
        pk5 pk5Var = c;
        Object obj = map != null ? map.get(pk5Var) : null;
        Object objInvoke = obj != null ? obj : null;
        if (objInvoke == null) {
            objInvoke = sb1Var.invoke();
            Object concurrentHashMap2 = concurrentHashMap.get(emvVar);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(emvVar, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(pk5Var, objInvoke);
        }
        Integer num = (Integer) ((Map) objInvoke).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static void D0(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    public static final int E(emv emvVar, u8h u8hVar, String str, String str2) {
        emvVar.getClass();
        u8hVar.getClass();
        str.getClass();
        int iD = D(emvVar, u8hVar, str);
        if (iD != -3) {
            return iD;
        }
        throw new SerializationException(emvVar.i() + " does not contain element with name '" + str + CoreConstants.SINGLE_QUOTE_CHAR + str2);
    }

    public static int E0(int i, Parcel parcel) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static final Paint F(o71 o71Var) {
        if (!(o71Var instanceof o71)) {
            fmg.a("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + tos.a.b(o71Var.getClass()).t());
        }
        return o71Var.a;
    }

    public static void F0(int i, Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final rsw G(MapboxStyleManager mapboxStyleManager, String str) {
        Object objD;
        mapboxStyleManager.getClass();
        str.getClass();
        try {
            objD = doy.d(mapboxStyleManager.getStyleSourceProperty(str, LinkHeader.Parameters.Type));
        } catch (RuntimeException unused) {
            objD = null;
        }
        String str2 = (String) objD;
        if (str2 == null) {
            return null;
        }
        switch (str2.hashCode()) {
            case -1602807287:
                if (str2.equals("raster-array")) {
                    mdg mdgVarA = new vge(str, (byte) 28).a();
                    mdgVarA.d = mapboxStyleManager;
                    return mdgVarA;
                }
                break;
            case -1408217266:
                if (str2.equals("custom-geometry")) {
                    CustomGeometrySourceOptions customGeometrySourceOptionsBuild = new CustomGeometrySourceOptions.Builder().build();
                    customGeometrySourceOptionsBuild.getClass();
                    a57 a57Var = new a57(str, customGeometrySourceOptionsBuild);
                    a57Var.d = mapboxStyleManager;
                    return a57Var;
                }
                break;
            case -938121859:
                if (str2.equals("raster")) {
                    mdg mdgVarA2 = new oxr(str).a();
                    mdgVarA2.d = mapboxStyleManager;
                    return mdgVarA2;
                }
                break;
            case -820387517:
                if (str2.equals("vector")) {
                    mdg mdgVarC = new o4g(str, (byte) 3).c();
                    mdgVarC.d = mapboxStyleManager;
                    return mdgVarC;
                }
                break;
            case -302402727:
                if (str2.equals("custom-raster")) {
                    CustomRasterSourceOptions customRasterSourceOptionsBuild = new CustomRasterSourceOptions.Builder().build();
                    customRasterSourceOptionsBuild.getClass();
                    a57 a57Var2 = new a57(str, customRasterSourceOptionsBuild);
                    a57Var2.d = mapboxStyleManager;
                    return a57Var2;
                }
                break;
            case -79074375:
                if (str2.equals("geojson")) {
                    wje wjeVarA = new vje(str).a();
                    wjeVarA.d = mapboxStyleManager;
                    return wjeVarA;
                }
                break;
            case 100313435:
                if (str2.equals(ContentType.Image.TYPE)) {
                    mdg mdgVarA3 = new o4g(str, (byte) 1).a();
                    mdgVarA3.d = mapboxStyleManager;
                    return mdgVarA3;
                }
                break;
            case 1272076220:
                if (str2.equals("raster-dem")) {
                    kxr kxrVarB = new o4g(str, (byte) 2).b();
                    kxrVarB.d = mapboxStyleManager;
                    return kxrVarB;
                }
                break;
        }
        MapboxLogger.logW("StyleSourcePlugin", "Source type: " + str2 + " unknown.");
        return null;
    }

    public static final boolean H(u8h u8hVar, emv emvVar) {
        emvVar.getClass();
        u8hVar.getClass();
        if (u8hVar.a.b) {
            return true;
        }
        List annotations = emvVar.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof s9h) {
                return true;
            }
        }
        return false;
    }

    public static final boolean I(int i, int i2, long j) {
        int iJ = b96.j(j);
        if (i > b96.h(j) || iJ > i) {
            return false;
        }
        return i2 <= b96.g(j) && b96.i(j) <= i2;
    }

    public static boolean J(Object obj) {
        return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof GraphRequest$ParcelableResourceWithMimeType);
    }

    public static boolean K(Object obj) {
        return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
    }

    public static final boolean L(xi50 xi50Var, bi3 bi3Var) {
        if (xi50Var == null) {
            return false;
        }
        int i = fj5.a[bi3Var.ordinal()];
        if (i == 1) {
            return xi50Var.u();
        }
        if (i == 2) {
            return xi50Var.n();
        }
        if (i == 3) {
            return xi50Var.y();
        }
        if (i == 4) {
            return xi50Var.p();
        }
        k530.a();
        return false;
    }

    public static final void M(u8h u8hVar, emv emvVar) {
        emvVar.getClass();
        u8hVar.getClass();
        Intrinsics.f(emvVar.b(), aex.u);
    }

    public static e4f N(AccessToken accessToken, String str, b4f b4fVar) {
        return new e4f(accessToken, str, null, null, b4fVar);
    }

    public static e4f O(AccessToken accessToken, String str, JSONObject jSONObject, b4f b4fVar) {
        e4f e4fVar = new e4f(accessToken, str, null, v4g.POST, b4fVar);
        e4fVar.c = jSONObject;
        return e4fVar;
    }

    public static String P(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof Boolean) || (obj instanceof Number)) {
            return obj.toString();
        }
        if (!(obj instanceof Date)) {
            k530.l("Unsupported parameter type.");
            return null;
        }
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
        str.getClass();
        return str;
    }

    public static final egh Q(ceh cehVar, ArrayList arrayList, Function0 function0) {
        egh a52Var;
        nzj nzjVar;
        uos uosVar = tos.a;
        if (cehVar.equals(uosVar.b(Collection.class)) || cehVar.equals(uosVar.b(List.class)) || cehVar.equals(uosVar.b(List.class)) || cehVar.equals(uosVar.b(ArrayList.class))) {
            a52Var = new a52((egh) arrayList.get(0), (byte) 0);
        } else if (cehVar.equals(uosVar.b(HashSet.class))) {
            a52Var = new njf((egh) arrayList.get(0));
        } else if (cehVar.equals(uosVar.b(Set.class)) || cehVar.equals(uosVar.b(Set.class)) || cehVar.equals(uosVar.b(LinkedHashSet.class))) {
            a52Var = new a52((egh) arrayList.get(0), (byte) 1);
        } else if (cehVar.equals(uosVar.b(HashMap.class))) {
            a52Var = new mjf((egh) arrayList.get(0), (egh) arrayList.get(1));
        } else if (cehVar.equals(uosVar.b(Map.class)) || cehVar.equals(uosVar.b(Map.class)) || cehVar.equals(uosVar.b(LinkedHashMap.class))) {
            a52Var = new ydi((egh) arrayList.get(0), (egh) arrayList.get(1));
        } else {
            if (cehVar.equals(uosVar.b(Map.Entry.class))) {
                egh eghVar = (egh) arrayList.get(0);
                egh eghVar2 = (egh) arrayList.get(1);
                eghVar.getClass();
                eghVar2.getClass();
                nzjVar = new nzj(eghVar, eghVar2, (byte) 0);
            } else if (cehVar.equals(uosVar.b(Pair.class))) {
                egh eghVar3 = (egh) arrayList.get(0);
                egh eghVar4 = (egh) arrayList.get(1);
                eghVar3.getClass();
                eghVar4.getClass();
                nzjVar = new nzj(eghVar3, eghVar4, (byte) 1);
            } else if (cehVar.equals(uosVar.b(tz00.class))) {
                egh eghVar5 = (egh) arrayList.get(0);
                egh eghVar6 = (egh) arrayList.get(1);
                egh eghVar7 = (egh) arrayList.get(2);
                eghVar5.getClass();
                eghVar6.getClass();
                eghVar7.getClass();
                a52Var = new uz00(eghVar5, eghVar6, eghVar7);
            } else if (vbh.E(cehVar).isArray()) {
                Object objInvoke = function0.invoke();
                objInvoke.getClass();
                a52Var = cn3.b((ceh) objInvoke, (egh) arrayList.get(0));
            } else {
                a52Var = null;
            }
            a52Var = nzjVar;
        }
        if (a52Var != null) {
            return a52Var;
        }
        egh[] eghVarArr = (egh[]) arrayList.toArray(new egh[0]);
        egh[] eghVarArr2 = (egh[]) Arrays.copyOf(eghVarArr, eghVarArr.length);
        return isg.v(vbh.E(cehVar), (egh[]) Arrays.copyOf(eghVarArr2, eghVarArr2.length));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    public static void R(JSONObject jSONObject, String str, c4f c4fVar) {
        String strGroup;
        boolean z;
        Matcher matcher = e4f.k.matcher(str);
        if (matcher.matches()) {
            strGroup = matcher.group(1);
            strGroup.getClass();
        } else {
            strGroup = str;
        }
        if (c.t(strGroup, "me/", false) || c.t(strGroup, "/me/", false)) {
            int iR = StringsKt.R(str, ServerSentEventKt.COLON, 0, false, 6);
            int iR2 = StringsKt.R(str, CallerData.NA, 0, false, 6);
            if (iR <= 3 || (iR2 != -1 && iR >= iR2)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            boolean z2 = z && c.n(next, ContentType.Image.TYPE, true);
            next.getClass();
            objOpt.getClass();
            S(next, objOpt, c4fVar, z2);
        }
    }

    public static void S(String str, Object obj, c4f c4fVar, boolean z) {
        Class<?> cls = obj.getClass();
        if (JSONObject.class.isAssignableFrom(cls)) {
            JSONObject jSONObject = (JSONObject) obj;
            if (z) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String str2 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                    Object objOpt = jSONObject.opt(next);
                    objOpt.getClass();
                    S(str2, objOpt, c4fVar, z);
                }
                return;
            }
            if (jSONObject.has("id")) {
                String strOptString = jSONObject.optString("id");
                strOptString.getClass();
                S(str, strOptString, c4fVar, z);
                return;
            } else if (jSONObject.has(RtspHeaders.Values.URL)) {
                String strOptString2 = jSONObject.optString(RtspHeaders.Values.URL);
                strOptString2.getClass();
                S(str, strOptString2, c4fVar, z);
                return;
            } else {
                if (jSONObject.has("fbsdk:create_object")) {
                    String string = jSONObject.toString();
                    string.getClass();
                    S(str, string, c4fVar, z);
                    return;
                }
                return;
            }
        }
        if (!JSONArray.class.isAssignableFrom(cls)) {
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                c4fVar.a(str, obj.toString());
                return;
            }
            if (!Date.class.isAssignableFrom(cls)) {
                String str3 = e4f.j;
                y8c y8cVar = y8c.a;
                return;
            } else {
                String str4 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                str4.getClass();
                c4fVar.a(str, str4);
                return;
            }
        }
        JSONArray jSONArray = (JSONArray) obj;
        int length = jSONArray.length();
        if (length <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            String str5 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i)}, 2));
            Object objOpt2 = jSONArray.opt(i);
            objOpt2.getClass();
            S(str5, objOpt2, c4fVar, z);
            if (i2 >= length) {
                return;
            } else {
                i = i2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public static void T(g4f g4fVar, ahj ahjVar, int i, URL url, FilterOutputStream filterOutputStream, boolean z) throws JSONException {
        String strB;
        gu50 gu50Var = new gu50(filterOutputStream, ahjVar, z);
        ?? r3 = 1;
        if (i == 1) {
            e4f e4fVar = (e4f) g4fVar.d.get(0);
            HashMap map = new HashMap();
            for (String str : e4fVar.d.keySet()) {
                Object obj = e4fVar.d.get(str);
                if (J(obj)) {
                    str.getClass();
                    map.put(str, new a4f(e4fVar, obj));
                }
            }
            ahjVar.a();
            Bundle bundle = e4fVar.d;
            for (String str2 : bundle.keySet()) {
                Object obj2 = bundle.get(str2);
                if (K(obj2)) {
                    str2.getClass();
                    gu50Var.j(str2, obj2, e4fVar);
                }
            }
            ahjVar.a();
            e0(map, gu50Var);
            JSONObject jSONObject = e4fVar.c;
            if (jSONObject != null) {
                String path = url.getPath();
                path.getClass();
                R(jSONObject, path, gu50Var);
                return;
            }
            return;
        }
        Iterator<E> it = g4fVar.iterator();
        while (true) {
            if (!it.hasNext()) {
                strB = y8c.b();
                break;
            }
            AccessToken accessToken = ((e4f) it.next()).a;
            if (accessToken != null) {
                strB = accessToken.i;
                break;
            }
        }
        if (strB.length() == 0) {
            lr6.k("App ID was not specified at the request or Settings.");
            return;
        }
        gu50Var.a("batch_app_id", strB);
        HashMap map2 = new HashMap();
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = g4fVar.iterator();
        while (it2.hasNext()) {
            e4f e4fVar2 = (e4f) it2.next();
            e4fVar2.getClass();
            String str3 = e4f.j;
            JSONObject jSONObject2 = new JSONObject();
            String strH = e4fVar2.h(String.format("https://graph.%s", Arrays.copyOf(new Object[]{y8c.e()}, (int) r3)));
            e4fVar2.a();
            Uri uri = Uri.parse(e4fVar2.b(strH, r3));
            String str4 = String.format("%s?%s", Arrays.copyOf(new Object[]{uri.getPath(), uri.getQuery()}, 2));
            jSONObject2.put("relative_url", str4);
            jSONObject2.put("method", e4fVar2.h);
            AccessToken accessToken2 = e4fVar2.a;
            if (accessToken2 != null) {
                ahj.d.t(accessToken2.f);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it3 = e4fVar2.d.keySet().iterator();
            while (it3.hasNext()) {
                Object obj3 = e4fVar2.d.get(it3.next());
                if (J(obj3)) {
                    String str5 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{Action.FILE_ATTRIBUTE, Integer.valueOf(map2.size())}, 2));
                    arrayList.add(str5);
                    map2.put(str5, new a4f(e4fVar2, obj3));
                }
            }
            if (!arrayList.isEmpty()) {
                jSONObject2.put("attached_files", TextUtils.join(",", arrayList));
            }
            JSONObject jSONObject3 = e4fVar2.c;
            if (jSONObject3 != null) {
                ArrayList arrayList2 = new ArrayList();
                R(jSONObject3, str4, new d4f(arrayList2));
                jSONObject2.put("body", TextUtils.join("&", arrayList2));
            }
            jSONArray.put(jSONObject2);
            r3 = 1;
        }
        gu50Var.l(jSONArray, g4fVar);
        ahjVar.a();
        e0(map2, gu50Var);
    }

    public static final rkj W(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Object objD = d6e.d(2024497114, -610207850, wceVar);
        if (objD == qk5.a) {
            objD = new rkj();
            wceVar.R0(objD);
        }
        rkj rkjVar = (rkj) objD;
        wceVar.D();
        wceVar.D();
        return rkjVar;
    }

    public static final String X(String str, String str2, Function0 function0, Function0 function1, Function1 function2) {
        str.getClass();
        str2.getClass();
        function2.getClass();
        String str3 = (String) function0.invoke();
        String strZ = Z(str, d6e.m(str3, "Mutable"), str2, str3, d6e.m(str3, "(Mutable)"));
        if (strZ != null) {
            return strZ;
        }
        String strZ2 = Z(str, str3.concat("MutableMap.MutableEntry"), str2, str3.concat("Map.Entry"), str3.concat("(Mutable)Map.(Mutable)Entry"));
        if (strZ2 != null) {
            return strZ2;
        }
        String str4 = (String) function1.invoke();
        StringBuilder sbN = coi.n(str4);
        sbN.append((String) function2.invoke("Array<"));
        String string = sbN.toString();
        StringBuilder sbN2 = coi.n(str4);
        sbN2.append((String) function2.invoke("Array<out "));
        String string2 = sbN2.toString();
        StringBuilder sbN3 = coi.n(str4);
        sbN3.append((String) function2.invoke("Array<(out) "));
        String strZ3 = Z(str, string, str2, string2, sbN3.toString());
        if (strZ3 != null) {
            return strZ3;
        }
        return null;
    }

    public static final String Y(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ckl cklVar = (ckl) it.next();
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(mcj.g0(cklVar));
        }
        return sb.toString();
    }

    public static final String Z(String str, String str2, String str3, String str4, String str5) {
        d6e.y(str, str3, str4);
        if (!c.t(str, str2, false) || !c.t(str3, str4, false)) {
            return null;
        }
        String strSubstring = str.substring(str2.length());
        String strSubstring2 = str3.substring(str4.length());
        String strConcat = str5.concat(strSubstring);
        if (strSubstring.equals(strSubstring2)) {
            return strConcat;
        }
        if (s0(strSubstring, strSubstring2)) {
            return strConcat.concat("!");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public static final Object a0(rkj rkjVar, lwx lwxVar) {
        elj eljVarD = rkjVar.d();
        dlj dljVarC = rkjVar.c();
        float fG = rkjVar.g();
        float fA = 0.0f;
        if (fG < 0.0f && eljVarD == null) {
            fA = 1.0f;
        } else if (eljVarD != null && fG < 0.0f) {
            if (dljVarC != null) {
                fA = dljVarC.a(eljVarD);
            } else {
                fA = 1.0f;
            }
        }
        float f = fA;
        Object objA = kil.a(rkjVar.o, new qkj(rkjVar, rkjVar.d(), f, !(f == rkjVar.f()), null), lwxVar);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objA != vo6Var) {
            objA = Unit.a;
        }
        return objA == vo6Var ? objA : Unit.a;
    }

    public static final AttributionSettings b(Function1 function1) {
        ic2 ic2Var = new ic2();
        ic2Var.a = true;
        ic2Var.b = Color.parseColor("#FF1E8CAB");
        ic2Var.c = 8388691;
        ic2Var.d = 92.0f;
        ic2Var.e = 4.0f;
        ic2Var.f = 4.0f;
        ic2Var.g = 4.0f;
        ic2Var.h = true;
        function1.invoke(ic2Var);
        return new AttributionSettings(ic2Var.a, ic2Var.b, ic2Var.c, ic2Var.d, ic2Var.e, ic2Var.f, ic2Var.g, ic2Var.h);
    }

    public static reg b0(rk5 rk5Var, int i) throws XmlPullParserException, IOException {
        reg regVar;
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-1374982615);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        Resources resources = (Resources) wceVar.n(AndroidCompositionLocals_androidKt.c);
        Configuration configuration = (Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a);
        Resources.Theme theme = context.getTheme();
        boolean zH = wceVar.h(configuration) | wceVar.f(i) | wceVar.h(resources) | wceVar.h(theme);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            theme.getClass();
            try {
                TypedValue typedValue = new TypedValue();
                resources.getValue(i, typedValue, true);
                XmlResourceParser xml = resources.getXml(i);
                go00.d(xml);
                Unit unit = Unit.a;
                regVar = qpy.e(theme, resources, xml, typedValue.changingConfigurations).a;
            } catch (XmlPullParserException unused) {
                TypedValue typedValue2 = new TypedValue();
                resources.getValue(R.drawable.ic_denali_tooling_missing_icon, typedValue2, true);
                XmlResourceParser xml2 = resources.getXml(R.drawable.ic_denali_tooling_missing_icon);
                go00.d(xml2);
                Unit unit2 = Unit.a;
                regVar = qpy.e(theme, resources, xml2, typedValue2.changingConfigurations).a;
            }
            objO0 = regVar;
            wceVar.R0(objO0);
        }
        reg regVar2 = (reg) objO0;
        wceVar.C();
        return regVar2;
    }

    public static final void c(boolean z, ufx ufxVar, float f, gh5 gh5Var, xi50 xi50Var, rk5 rk5Var, int i) {
        gh5 gh5Var2;
        ufx ufxVar2;
        float f2;
        int i2;
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1105564042);
        int i3 = i | 3254 | (wceVar.h(xi50Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                mx8 mx8Var = zfx.a;
                ufxVar2 = py8.d;
                f2 = 24.0f;
                i2 = i3 & (-897);
                z2 = true;
            } else {
                wceVar.w0();
                ufxVar2 = ufxVar;
                f2 = f;
                i2 = i3 & (-897);
                z2 = z;
            }
            wceVar.x();
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            bi3 bi3Var = (bi3) uhlVar.component1();
            Function1 function1Component2 = uhlVar.component2();
            int i4 = i2 & 458752;
            boolean zF = wceVar.f(bi3Var == null ? -1 : bi3Var.ordinal()) | (i4 == 131072) | wceVar.h(function1Component2);
            Object objO1 = wceVar.o0();
            if (zF || objO1 == pk5Var) {
                objO1 = new ga(bi3Var, xi50Var, function1Component2, (byte) 16);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            owt owtVarD = pwt.d(f2, f2, 0.0f, 0.0f, 12);
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(hzg.i(l7lVar, owtVarD), ufxVar2.a(wceVar, 0).a, bb20.k);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            z = z2;
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            wceVar.F0(-1362628650);
            ufxVar = ufxVar2;
            f = f2;
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.N());
            q2q q2qVarP2 = wceVar.P();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            if (z) {
                wceVar.F0(2047287015);
                o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 12.0f, 0.0f, 16.0f, 5);
                boolean z3 = i4 == 131072;
                Object objO2 = wceVar.o0();
                if (z3 || objO2 == pk5Var) {
                    objO2 = new z64(xi50Var, (byte) 7);
                    wceVar.R0(objO2);
                }
                d(48, wceVar, o7lVarJ0, function0, (Function1) objO2);
                wceVar.C();
            } else {
                wceVar.F0(2047617196);
                wceVar.C();
            }
            gh5Var2 = gh5Var;
            gh5Var2.invoke(wceVar, 6);
            wceVar.z();
            wceVar.C();
            wceVar.z();
        } else {
            gh5Var2 = gh5Var;
            wceVar.w0();
        }
        boolean z4 = z;
        ufx ufxVar3 = ufxVar;
        float f3 = f;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dj5(z4, ufxVar3, f3, gh5Var2, xi50Var, i);
        }
    }

    public static final void c0(d74 d74Var, Continuation continuation, boolean z) {
        Object objE;
        Object objP = d74Var.p();
        Throwable thD = d74Var.d(objP);
        if (thD != null) {
            ect ectVar = gct.c;
            objE = new fct(thD);
        } else {
            ect ectVar2 = gct.c;
            objE = d74Var.e(objP);
        }
        if (!z) {
            continuation.resumeWith(objE);
            return;
        }
        continuation.getClass();
        ji9 ji9Var = (ji9) continuation;
        Continuation continuation2 = ji9Var.f;
        Object obj = ji9Var.h;
        CoroutineContext context = continuation2.getContext();
        Object objC = dry.c(context, obj);
        oa10 oa10VarC = objC != dry.a ? go6.c(continuation2, context, objC) : null;
        try {
            continuation2.resumeWith(objE);
            Unit unit = Unit.a;
        } finally {
            if (oa10VarC == null || oa10VarC.i0()) {
                dry.a(context, objC);
            }
        }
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
    public static final void d(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, Function1 function1) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1321925683);
        int i2 = 4;
        int i3 = (wceVar.j(function1) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        int i4 = i3 | (wceVar.j(function0) ? 256 : 128) | 3072;
        byte b2 = 0;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO0;
            wceVar.F0(-939725892);
            String strResolve = l8.BottomSheetDragHandle.resolve(wceVar, 6);
            wceVar.C();
            wceVar.F0(-939723212);
            wra<bi3> entries = bi3.getEntries();
            ArrayList arrayList = new ArrayList(jz4.q(10, entries));
            for (bi3 bi3Var : entries) {
                String strResolve2 = bi3Var.getAccessibilityString().resolve(wceVar, 0);
                boolean zF = wceVar.f(bi3Var.ordinal()) | ((i4 & 14) == i2);
                Object objO1 = wceVar.o0();
                if (zF || objO1 == pk5Var) {
                    objO1 = new pb(function1, bi3Var, (byte) 28);
                    wceVar.R0(objO1);
                }
                arrayList.add(new r47(strResolve2, (Function0) objO1));
                i2 = 4;
            }
            wceVar.C();
            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVar, lglVar, null, false, null, null, function0, 28);
            boolean zH = wceVar.h(strResolve) | wceVar.j(arrayList);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new ej5(strResolve, arrayList, b2);
                wceVar.R0(objO2);
            }
            o7l o7lVarO = phw.o(yhv.c(o7lVarB, true, (Function1) objO2), 32.0f, 4.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarO, hz8.d.d(wceVar), pwt.b(2.0f)), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq(i, o7lVar, function0, function1);
        }
    }

    public static void d0(g4f g4fVar, ArrayList arrayList) {
        ArrayList arrayList2 = g4fVar.d;
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        if (size > 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                e4f e4fVar = (e4f) arrayList2.get(i);
                if (e4fVar.g != null) {
                    arrayList3.add(new android.util.Pair(e4fVar.g, arrayList.get(i)));
                }
                if (i2 >= size) {
                    break;
                } else {
                    i = i2;
                }
            }
        }
        if (arrayList3.size() > 0) {
            z21 z21Var = new z21(arrayList3, g4fVar, (byte) 14);
            Handler handler = g4fVar.b;
            if ((handler == null ? null : Boolean.valueOf(handler.post(z21Var))) == null) {
                z21Var.run();
            }
        }
    }

    public static final void e(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1145333496);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.E;
            byte b2 = 25;
            j42 j42Var = new j42(f, true, new b31(b2));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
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
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            l7l l7lVar = l7l.b;
            jy9Var.F(phw.g(phw.e(l7lVar, 1.0f), 310.0f), f, false, wceVar, 6, 4);
            x05 x05VarA2 = v05.a(new j42(10.0f, true, new b31(b2)), ia3Var, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.N());
            q2q q2qVarP2 = wceVar.P();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            o7l o7lVarG = phw.g(phw.r(l7lVar, 169.0f), f);
            float f2 = y29.A;
            jy9Var.F(o7lVarG, f2, false, wceVar, 0, 4);
            jy9Var.F(phw.g(phw.r(l7lVar, 144.0f), f), f2, false, wceVar, 0, 4);
            jy9Var.F(phw.g(phw.r(l7lVar, 198.0f), f), f2, false, wceVar, 0, 4);
            wceVar.z();
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ivb(o7lVar, i, (byte) 0);
        }
    }

    public static void e0(HashMap map, gu50 gu50Var) {
        for (Map.Entry entry : map.entrySet()) {
            String str = e4f.j;
            if (J(((a4f) entry.getValue()).b())) {
                gu50Var.j((String) entry.getKey(), ((a4f) entry.getValue()).b(), ((a4f) entry.getValue()).a());
            }
        }
    }

    public static final void f(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1069862721);
        int i2 = i | 6;
        byte b2 = 2;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            cso csoVarM = ut3.M(2, y29.E, 0.0f);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new j0b((byte) 3);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            p45.f(l7lVar, null, csoVarM, j42Var, null, null, false, null, (Function1) objO0, wceVar, 805306374, 490);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ivb(o7lVar, i, b2);
        }
    }

    public static void f0(g4f g4fVar, HttpURLConnection httpURLConnection) throws Throwable {
        boolean z;
        Throwable th;
        ahj ahjVar = new ahj(ohj.REQUESTS);
        ArrayList arrayList = g4fVar.d;
        int size = arrayList.size();
        Iterator<E> it = g4fVar.iterator();
        loop0: while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            e4f e4fVar = (e4f) it.next();
            Iterator<String> it2 = e4fVar.d.keySet().iterator();
            while (it2.hasNext()) {
                if (J(e4fVar.d.get(it2.next()))) {
                    z = false;
                    break loop0;
                }
            }
        }
        FilterOutputStream gZIPOutputStream = null;
        v4g v4gVar = size == z ? ((e4f) arrayList.get(0)).h : null;
        if (v4gVar == null) {
            v4gVar = v4g.POST;
        }
        httpURLConnection.setRequestMethod(v4gVar.name());
        if (z) {
            httpURLConnection.setRequestProperty("Content-Type", HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
            httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        } else {
            httpURLConnection.setRequestProperty("Content-Type", String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{e4f.j}, (int) z)));
        }
        URL url = httpURLConnection.getURL();
        ahjVar.a();
        g4fVar.c.getClass();
        ahjVar.a();
        url.getClass();
        ahjVar.a();
        httpURLConnection.getRequestMethod().getClass();
        ahjVar.a();
        httpURLConnection.getRequestProperty("User-Agent").getClass();
        ahjVar.a();
        httpURLConnection.getRequestProperty("Content-Type").getClass();
        ahjVar.a();
        httpURLConnection.setConnectTimeout(0);
        httpURLConnection.setReadTimeout(0);
        v4g v4gVar2 = v4g.POST;
        String str = ahjVar.b;
        ohj ohjVar = ahjVar.a;
        if (v4gVar != v4gVar2) {
            ug5.r(ohjVar, str, ahjVar.c.toString());
            ahjVar.c = new StringBuilder();
            return;
        }
        httpURLConnection.setDoOutput(true);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            if (z) {
                try {
                    gZIPOutputStream = new GZIPOutputStream(bufferedOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    gZIPOutputStream = bufferedOutputStream;
                    if (gZIPOutputStream == null) {
                        throw th;
                    }
                    gZIPOutputStream.close();
                    throw th;
                }
            } else {
                gZIPOutputStream = bufferedOutputStream;
            }
            for (d7 d7Var : g4fVar.e) {
            }
            Iterator<E> it3 = g4fVar.iterator();
            while (it3.hasNext()) {
                b4f b4fVar = ((e4f) it3.next()).g;
            }
            T(g4fVar, ahjVar, size, url, gZIPOutputStream, z);
            gZIPOutputStream.close();
            ug5.r(ohjVar, str, ahjVar.c.toString());
            ahjVar.c = new StringBuilder();
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static final void g(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(31205647);
        int i2 = i | 6;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.E;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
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
            jy9.G.w(0, wceVar, ut3.H0(phw.g(phw.e(l7lVar, 1.0f), y29.I), f, 0.0f, 2), false);
            f(null, wceVar, 0);
            wceVar.z();
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ivb(o7lVar, i, b2);
        }
    }

    public static final egh g0(ceh cehVar) {
        cehVar.getClass();
        egh eghVarK0 = k0(cehVar);
        if (eghVarK0 != null) {
            return eghVarK0;
        }
        throw new SerializationException(yg8.S(cehVar));
    }

    public static final void h(int i, rk5 rk5Var, o7l o7lVar, boolean z) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1933187026);
        int i2 = i | 54;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            lr6 lr6Var = wx9.d;
            ipa ipaVarF = bpa.f(uq50.o0(500, 0, lr6Var, 2), 2);
            w1b w1bVarG = bpa.g(uq50.o0(300, 0, lr6Var, 2), 2);
            gh5 gh5VarK = szr.K(703238826, wceVar, new vh5((byte) 5));
            l7l l7lVar = l7l.b;
            j740.g(true, l7lVar, ipaVarF, w1bVarG, null, gh5VarK, wceVar, 196662, 16);
            z = true;
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cn6(o7lVar, z, i, b2);
        }
    }

    public static final egh h0(fgh fghVar) {
        fghVar.getClass();
        return i0(env.a, fghVar);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0144  */
    /* JADX WARN: Code duplicated, block: B:110:0x014a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0161  */
    /* JADX WARN: Code duplicated, block: B:121:0x016a  */
    /* JADX WARN: Code duplicated, block: B:127:0x018b  */
    /* JADX WARN: Code duplicated, block: B:129:0x018f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0193  */
    /* JADX WARN: Code duplicated, block: B:132:0x0196  */
    /* JADX WARN: Code duplicated, block: B:134:0x019a  */
    /* JADX WARN: Code duplicated, block: B:135:0x019d  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:173:0x0268  */
    /* JADX WARN: Code duplicated, block: B:176:0x0279  */
    /* JADX WARN: Code duplicated, block: B:179:0x029a  */
    /* JADX WARN: Code duplicated, block: B:249:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:252:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:254:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:256:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:268:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:270:0x040e  */
    /* JADX WARN: Code duplicated, block: B:272:0x0454  */
    /* JADX WARN: Code duplicated, block: B:275:0x0466  */
    /* JADX WARN: Code duplicated, block: B:277:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:121:0x016a, please report this as an issue */
    public static final void i(final o7l o7lVar, e1i e1iVar, final aso asoVar, final boolean z, final nbd nbdVar, final boolean z2, final t51 t51Var, yy yyVar, l42 l42Var, ja3 ja3Var, i42 i42Var, final Function1 function1, rk5 rk5Var, final int i, final int i2, final int i3) {
        int i4;
        yy yyVar2;
        int i5;
        boolean z3;
        e1i e1iVar2;
        wce wceVar;
        final l42 l42Var2;
        final ja3 ja3Var2;
        final i42 i42Var2;
        f6s f6sVarE;
        int i6;
        l42 l42Var3;
        ja3 ja3Var3;
        i42 i42Var3;
        ja3 ja3Var4;
        int i7;
        uhl uhlVarN0;
        boolean z4;
        Object objO0;
        pk5 pk5Var;
        zfh zfhVar;
        boolean z5;
        Object objO1;
        Object objO2;
        to6 to6Var;
        l4f l4fVar;
        u4u u4uVar;
        boolean zF;
        Object objO3;
        int i8;
        zfh zfhVar2;
        lbo lboVar;
        lbo lboVar2;
        o7l o7lVarE;
        boolean zF2;
        Object objO4;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(924924659);
        if ((i & 6) == 0) {
            i4 = (wceVar2.h(o7lVar) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= wceVar2.h(e1iVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar2.h(asoVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= wceVar2.i(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= wceVar2.i(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= wceVar2.h(nbdVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i4 |= wceVar2.i(z2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= wceVar2.h(t51Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= 33554432;
        }
        int i9 = i3 & 512;
        if (i9 != 0) {
            i4 |= 805306368;
            yyVar2 = yyVar;
        } else {
            yyVar2 = yyVar;
            if ((i & 805306368) == 0) {
                i4 |= wceVar2.h(yyVar2) ? 536870912 : 268435456;
            }
        }
        int i10 = i3 & 1024;
        if (i10 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = i2 | (wceVar2.h(l42Var) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i11 = i3 & 2048;
        if (i11 != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= wceVar2.h(ja3Var) ? 32 : 16;
        }
        int i12 = i5;
        int i13 = i3 & 4096;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                i12 |= wceVar2.h(i42Var) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i12 |= wceVar2.j(function1) ? 2048 : 1024;
            }
            if ((i4 & 306783379) == 306783378 || (i12 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i4 & 1, z3)) {
                wceVar2.y0();
                if ((i & 1) != 0 || wceVar2.R()) {
                    i6 = i4 & (-234881025);
                    if (i9 != 0) {
                        yyVar2 = null;
                    }
                    if (i10 != 0) {
                        l42Var3 = null;
                    } else {
                        l42Var3 = l42Var;
                    }
                    if (i11 != 0) {
                        ja3Var3 = null;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i13 != 0) {
                        i42Var3 = null;
                    } else {
                        i42Var3 = i42Var;
                    }
                    ja3Var4 = ja3Var3;
                } else {
                    wceVar2.w0();
                    i6 = i4 & (-234881025);
                    l42Var3 = l42Var;
                    i12 = i12;
                    yyVar2 = yyVar2;
                    ja3Var4 = ja3Var;
                    i42Var3 = i42Var;
                }
                wceVar2.x();
                i7 = i6 >> 3;
                int i14 = i7 & 14;
                int i15 = i14 | ((i12 >> 6) & SyslogConstants.LOG_ALERT);
                uhlVarN0 = al6.N0(function1, wceVar2);
                int i16 = i6;
                int i17 = i12;
                z4 = (((i15 & 14) ^ 6) <= 4 && wceVar2.h(e1iVar)) || (i15 & 6) == 4;
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (z4 || objO0 == pk5Var) {
                    exh exhVar = new exh();
                    exhVar.a = b.b(Integer.MAX_VALUE);
                    exhVar.b = b.b(Integer.MAX_VALUE);
                    ofj ofjVar = ofj.w;
                    de1 de1Var = new de1(uhlVarN0, (byte) 12);
                    mxt mxtVar = pqw.a;
                    objO0 = new tzh(new k49(new qzh(new k49(de1Var, ofjVar), e1iVar, exhVar, (byte) 1), ofjVar), w5x.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 1);
                    wceVar2.R0(objO0);
                }
                zfhVar = (zfh) objO0;
                int i18 = i16 >> 9;
                int i19 = i14 | (i18 & SyslogConstants.LOG_ALERT);
                z5 = ((((i19 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar2.i(z)) || (i19 & 48) == 32) | ((((i19 & 14) ^ 6) <= 4 && wceVar2.h(e1iVar)) || (i19 & 6) == 4);
                objO1 = wceVar2.o0();
                if (z5 || objO1 == pk5Var) {
                    objO1 = new f0i(e1iVar, z);
                    wceVar2.R0(objO1);
                }
                d0i d0iVar = (d0i) objO1;
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = isg.y(h.b, wceVar2);
                    wceVar2.R0(objO2);
                }
                to6Var = (to6) objO2;
                l4fVar = (l4f) wceVar2.n(lm5.g);
                u4uVar = ((Boolean) wceVar2.n(lm5.w)).booleanValue() ? null : s9x.a;
                int i20 = i17 << 18;
                int i21 = (i16 & 65520) | (i18 & 3670016) | (i20 & 29360128) | (i20 & 234881024) | ((i17 << 27) & 1879048192);
                zF = ((((i21 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar2.h(e1iVar)) || (i21 & 48) == 32) | ((((i21 & 896) ^ 384) <= 256 && wceVar2.h(asoVar)) || (i21 & 384) == 256) | ((((i21 & 7168) ^ 3072) <= 2048 && wceVar2.i(false)) || (i21 & 3072) == 2048) | ((((57344 & i21) ^ 24576) <= 16384 && wceVar2.i(z)) || (i21 & 24576) == 16384) | wceVar2.f(0) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && wceVar2.h(yyVar2)) || (i21 & 1572864) == 1048576) | ((((i21 & 29360128) ^ 12582912) <= 8388608 && wceVar2.h(ja3Var4)) || (i21 & 12582912) == 8388608) | ((((i21 & 234881024) ^ 100663296) <= 67108864 && wceVar2.h(i42Var3)) || (i21 & 100663296) == 67108864) | ((((i21 & 1879048192) ^ 805306368) <= 536870912 && wceVar2.h(l42Var3)) || (i21 & 805306368) == 536870912) | wceVar2.h(l4fVar) | wceVar2.h(u4uVar);
                objO3 = wceVar2.o0();
                if (!zF || objO3 == pk5Var) {
                    wceVar = wceVar2;
                    i8 = 4;
                    l42 l42Var4 = l42Var3;
                    objO3 = new r0i(e1iVar, z, asoVar, zfhVar, l42Var4, i42Var3, to6Var, l4fVar, u4uVar, yyVar2, ja3Var4);
                    zfhVar2 = zfhVar;
                    l42Var2 = l42Var4;
                    wceVar.R0(objO3);
                } else {
                    zfhVar2 = zfhVar;
                    l42Var2 = l42Var3;
                    wceVar = wceVar2;
                    i8 = 4;
                }
                lzh lzhVar = (lzh) objO3;
                if (z) {
                    lboVar = lbo.Vertical;
                } else {
                    lboVar = lbo.Horizontal;
                }
                lboVar2 = lboVar;
                if (z2) {
                    wceVar.F0(-2077147368);
                    zF2 = ((((i7 & 14) ^ 6) <= i8 && wceVar.h(e1iVar)) || (i7 & 6) == i8) | wceVar.f(0);
                    objO4 = wceVar.o0();
                    if (zF2 || objO4 == pk5Var) {
                        objO4 = new k0i(e1iVar);
                        wceVar.R0(objO4);
                    }
                    o7lVarE = szr.E((k0i) objO4, e1iVar.p, lboVar2);
                    wceVar.C();
                } else {
                    wceVar.F0(-2076718545);
                    wceVar.C();
                    o7lVarE = l7l.b;
                }
                e1iVar2 = e1iVar;
                oo3.j(zfhVar2, nie.G(bb20.g0(o7lVar.d(e1iVar.m).d(e1iVar.n), zfhVar2, d0iVar, lboVar2, z2).d(o7lVarE).d(e1iVar.o.c()), e1iVar, lboVar2, t51Var, z2, nbdVar, e1iVar.g, null), e1iVar2.q, lzhVar, wceVar, 0);
                ja3Var2 = ja3Var4;
                i42Var2 = i42Var3;
            } else {
                e1iVar2 = e1iVar;
                wceVar = wceVar2;
                wceVar.w0();
                l42Var2 = l42Var;
                ja3Var2 = ja3Var;
                i42Var2 = i42Var;
                yyVar2 = yyVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final e1i e1iVar3 = e1iVar2;
                final yy yyVar3 = yyVar2;
                f6sVarE.d = new Function2() { // from class: o0i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i | 1);
                        int iI1 = p45.i0(i2);
                        jq6.i(o7lVar, e1iVar3, asoVar, z, nbdVar, z2, t51Var, yyVar3, l42Var2, ja3Var2, i42Var2, function1, (rk5) obj, iI0, iI1, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i12 |= 384;
        if ((i2 & 3072) == 0) {
            i12 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i4 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (wceVar2.t0(i4 & 1, z3)) {
            wceVar2.y0();
            if ((i & 1) != 0) {
                i6 = i4 & (-234881025);
                if (i9 != 0) {
                    yyVar2 = null;
                }
                if (i10 != 0) {
                    l42Var3 = null;
                } else {
                    l42Var3 = l42Var;
                }
                if (i11 != 0) {
                    ja3Var3 = null;
                } else {
                    ja3Var3 = ja3Var;
                }
                if (i13 != 0) {
                    i42Var3 = null;
                } else {
                    i42Var3 = i42Var;
                }
                ja3Var4 = ja3Var3;
            } else {
                i6 = i4 & (-234881025);
                if (i9 != 0) {
                    yyVar2 = null;
                }
                if (i10 != 0) {
                    l42Var3 = null;
                } else {
                    l42Var3 = l42Var;
                }
                if (i11 != 0) {
                    ja3Var3 = null;
                } else {
                    ja3Var3 = ja3Var;
                }
                if (i13 != 0) {
                    i42Var3 = null;
                } else {
                    i42Var3 = i42Var;
                }
                ja3Var4 = ja3Var3;
            }
            wceVar2.x();
            i7 = i6 >> 3;
            int i110 = i7 & 14;
            int i111 = i110 | ((i12 >> 6) & SyslogConstants.LOG_ALERT);
            uhlVarN0 = al6.N0(function1, wceVar2);
            int i112 = i6;
            int i113 = i12;
            if (((i111 & 14) ^ 6) <= 4) {
            }
            objO0 = wceVar2.o0();
            pk5Var = qk5.a;
            if (z4) {
                exh exhVar2 = new exh();
                exhVar2.a = b.b(Integer.MAX_VALUE);
                exhVar2.b = b.b(Integer.MAX_VALUE);
                ofj ofjVar2 = ofj.w;
                de1 de1Var2 = new de1(uhlVarN0, (byte) 12);
                mxt mxtVar2 = pqw.a;
                objO0 = new tzh(new k49(new qzh(new k49(de1Var2, ofjVar2), e1iVar, exhVar2, (byte) 1), ofjVar2), w5x.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 1);
                wceVar2.R0(objO0);
            } else {
                exh exhVar3 = new exh();
                exhVar3.a = b.b(Integer.MAX_VALUE);
                exhVar3.b = b.b(Integer.MAX_VALUE);
                ofj ofjVar3 = ofj.w;
                de1 de1Var3 = new de1(uhlVarN0, (byte) 12);
                mxt mxtVar3 = pqw.a;
                objO0 = new tzh(new k49(new qzh(new k49(de1Var3, ofjVar3), e1iVar, exhVar3, (byte) 1), ofjVar3), w5x.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 1);
                wceVar2.R0(objO0);
            }
            zfhVar = (zfh) objO0;
            int i114 = i112 >> 9;
            int i115 = i110 | (i114 & SyslogConstants.LOG_ALERT);
            z5 = ((((i115 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar2.i(z)) || (i115 & 48) == 32) | ((((i115 & 14) ^ 6) <= 4 && wceVar2.h(e1iVar)) || (i115 & 6) == 4);
            objO1 = wceVar2.o0();
            if (z5) {
                objO1 = new f0i(e1iVar, z);
                wceVar2.R0(objO1);
            } else {
                objO1 = new f0i(e1iVar, z);
                wceVar2.R0(objO1);
            }
            d0i d0iVar2 = (d0i) objO1;
            objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO2);
            }
            to6Var = (to6) objO2;
            l4fVar = (l4f) wceVar2.n(lm5.g);
            u4uVar = ((Boolean) wceVar2.n(lm5.w)).booleanValue() ? null : s9x.a;
            int i22 = i113 << 18;
            int i23 = (i112 & 65520) | (i114 & 3670016) | (i22 & 29360128) | (i22 & 234881024) | ((i113 << 27) & 1879048192);
            zF = ((((i23 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar2.h(e1iVar)) || (i23 & 48) == 32) | ((((i23 & 896) ^ 384) <= 256 && wceVar2.h(asoVar)) || (i23 & 384) == 256) | ((((i23 & 7168) ^ 3072) <= 2048 && wceVar2.i(false)) || (i23 & 3072) == 2048) | ((((57344 & i23) ^ 24576) <= 16384 && wceVar2.i(z)) || (i23 & 24576) == 16384) | wceVar2.f(0) | ((((i23 & 3670016) ^ 1572864) <= 1048576 && wceVar2.h(yyVar2)) || (i23 & 1572864) == 1048576) | ((((i23 & 29360128) ^ 12582912) <= 8388608 && wceVar2.h(ja3Var4)) || (i23 & 12582912) == 8388608) | ((((i23 & 234881024) ^ 100663296) <= 67108864 && wceVar2.h(i42Var3)) || (i23 & 100663296) == 67108864) | ((((i23 & 1879048192) ^ 805306368) <= 536870912 && wceVar2.h(l42Var3)) || (i23 & 805306368) == 536870912) | wceVar2.h(l4fVar) | wceVar2.h(u4uVar);
            objO3 = wceVar2.o0();
            if (zF) {
                wceVar = wceVar2;
                i8 = 4;
                l42 l42Var5 = l42Var3;
                objO3 = new r0i(e1iVar, z, asoVar, zfhVar, l42Var5, i42Var3, to6Var, l4fVar, u4uVar, yyVar2, ja3Var4);
                zfhVar2 = zfhVar;
                l42Var2 = l42Var5;
                wceVar.R0(objO3);
            } else {
                wceVar = wceVar2;
                i8 = 4;
                l42 l42Var6 = l42Var3;
                objO3 = new r0i(e1iVar, z, asoVar, zfhVar, l42Var6, i42Var3, to6Var, l4fVar, u4uVar, yyVar2, ja3Var4);
                zfhVar2 = zfhVar;
                l42Var2 = l42Var6;
                wceVar.R0(objO3);
            }
            lzh lzhVar2 = (lzh) objO3;
            if (z) {
                lboVar = lbo.Vertical;
            } else {
                lboVar = lbo.Horizontal;
            }
            lboVar2 = lboVar;
            if (z2) {
                wceVar.F0(-2077147368);
                zF2 = ((((i7 & 14) ^ 6) <= i8 && wceVar.h(e1iVar)) || (i7 & 6) == i8) | wceVar.f(0);
                objO4 = wceVar.o0();
                if (zF2) {
                    objO4 = new k0i(e1iVar);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new k0i(e1iVar);
                    wceVar.R0(objO4);
                }
                o7lVarE = szr.E((k0i) objO4, e1iVar.p, lboVar2);
                wceVar.C();
            } else {
                wceVar.F0(-2076718545);
                wceVar.C();
                o7lVarE = l7l.b;
            }
            e1iVar2 = e1iVar;
            oo3.j(zfhVar2, nie.G(bb20.g0(o7lVar.d(e1iVar.m).d(e1iVar.n), zfhVar2, d0iVar2, lboVar2, z2).d(o7lVarE).d(e1iVar.o.c()), e1iVar, lboVar2, t51Var, z2, nbdVar, e1iVar.g, null), e1iVar2.q, lzhVar2, wceVar, 0);
            ja3Var2 = ja3Var4;
            i42Var2 = i42Var3;
        } else {
            e1iVar2 = e1iVar;
            wceVar = wceVar2;
            wceVar.w0();
            l42Var2 = l42Var;
            ja3Var2 = ja3Var;
            i42Var2 = i42Var;
            yyVar2 = yyVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final e1i e1iVar4 = e1iVar2;
            final yy yyVar4 = yyVar2;
            f6sVarE.d = new Function2() { // from class: o0i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    jq6.i(o7lVar, e1iVar4, asoVar, z, nbdVar, z2, t51Var, yyVar4, l42Var2, ja3Var2, i42Var2, function1, (rk5) obj, iI0, iI1, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final egh i0(xzo xzoVar, fgh fghVar) throws IllegalAccessException, InvocationTargetException {
        xzoVar.getClass();
        fghVar.getClass();
        egh eghVarJ0 = j0(xzoVar, fghVar, true);
        if (eghVarJ0 != null) {
            return eghVarJ0;
        }
        throw new SerializationException(yg8.S(yg8.L(fghVar)));
    }

    public static final o71 j() {
        return new o71(new Paint(7));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6 A[RETURN] */
    public static final egh j0(xzo xzoVar, fgh fghVar, boolean z) throws IllegalAccessException, InvocationTargetException {
        egh eghVarA;
        egh eghVarB;
        egh xuqVar;
        ceh cehVarL = yg8.L(fghVar);
        boolean zF = fghVar.f();
        List<KTypeProjection> arguments = fghVar.getArguments();
        ArrayList arrayList = new ArrayList(jz4.q(10, arguments));
        for (KTypeProjection kTypeProjection : arguments) {
            kTypeProjection.getClass();
            fgh fghVar2 = kTypeProjection.b;
            if (fghVar2 == null) {
                bwm.s(fghVar2, "Star projections in type arguments are not allowed, but had ");
                return null;
            }
            arrayList.add(fghVar2);
        }
        if (arrayList.isEmpty()) {
            if (!vbh.E(cehVarL).isInterface() || xzoVar.b(cehVarL, y9a.b) == null) {
                bnv bnvVar = cnv.a;
                if (zF) {
                    eghVarA = cnv.b.a(cehVarL);
                } else {
                    eghVarA = cnv.a.a(cehVarL);
                    if (eghVarA == null) {
                        eghVarA = null;
                    }
                }
            } else {
                eghVarA = null;
            }
        } else if (xzoVar.a) {
            eghVarA = null;
        } else {
            bnv bnvVar2 = cnv.a;
            Object objB = !zF ? cnv.c.b(cehVarL, arrayList) : cnv.d.b(cehVarL, arrayList);
            ect ectVar = gct.c;
            if (objB instanceof fct) {
                objB = null;
            }
            eghVarA = (egh) objB;
        }
        if (eghVarA != null) {
            return eghVarA;
        }
        if (arrayList.isEmpty()) {
            eghVarB = k0(cehVarL);
            if (eghVarB == null && (eghVarB = xzoVar.b(cehVarL, y9a.b)) == null) {
                if (vbh.E(cehVarL).isInterface()) {
                    xuqVar = new xuq(cehVarL);
                    eghVarB = xuqVar;
                } else {
                    eghVarB = null;
                }
            }
            if (eghVarB != null) {
                if (zF) {
                    return cn3.V(eghVarB);
                }
                return eghVarB;
            }
        } else {
            ArrayList arrayListL0 = l0(xzoVar, arrayList, z);
            if (arrayListL0 != null) {
                egh eghVarQ = Q(cehVarL, arrayListL0, new de1(arrayList, (byte) 25));
                if (eghVarQ == null) {
                    eghVarB = xzoVar.b(cehVarL, arrayListL0);
                    if (eghVarB == null) {
                        if (vbh.E(cehVarL).isInterface()) {
                            xuqVar = new xuq(cehVarL);
                            eghVarB = xuqVar;
                        } else {
                            eghVarB = null;
                        }
                    }
                } else {
                    eghVarB = eghVarQ;
                }
                if (eghVarB != null) {
                    if (zF) {
                        return cn3.V(eghVarB);
                    }
                    return eghVarB;
                }
            }
        }
        return null;
    }

    public static final void k(o7l o7lVar, Function2 function2, rk5 rk5Var, int i, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function2) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new ehx(vlf.o);
                wceVar.R0(objO0);
            }
            l((ehx) objO0, o7lVar, function2, wceVar, (i3 << 3) & 1008);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ahx(o7lVar, function2, i, i2);
        }
    }

    public static final egh k0(ceh cehVar) throws IllegalAccessException, InvocationTargetException {
        cehVar.getClass();
        egh eghVarV = isg.v(vbh.E(cehVar), (egh[]) Arrays.copyOf(new egh[0], 0));
        return eghVarV == null ? (egh) m5r.a.get(cehVar) : eghVarV;
    }

    public static final void l(ehx ehxVar, o7l o7lVar, Function2 function2, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-511989831);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(ehxVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function2) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            int iHashCode = Long.hashCode(wceVar.N());
            a aVarC = wceVar.c();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            q2q q2qVarP = wceVar.P();
            vuh vuhVar = vuh.i;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, ehxVar, ehxVar.c);
            h7z.f(wceVar, aVarC, ehxVar.d);
            h7z.f(wceVar, function2, ehxVar.e);
            jk5.j0.getClass();
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
            wceVar.z();
            if (wceVar.W()) {
                wceVar.F0(-1259187287);
                wceVar.C();
            } else {
                wceVar.F0(-1259245908);
                boolean zJ = wceVar.j(ehxVar);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new dcs((Object) ehxVar, (byte) 15);
                    wceVar.R0(objO0);
                }
                wceVar.l0((Function0) objO0);
                wceVar.C();
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lj9(ehxVar, o7lVar, function2, i, (byte) 7);
        }
    }

    public static final ArrayList l0(xzo xzoVar, List list, boolean z) throws IllegalAccessException, InvocationTargetException {
        xzoVar.getClass();
        if (z) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(i0(xzoVar, (fgh) it.next()));
            }
            return arrayList;
        }
        List<fgh> list3 = list;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
        for (fgh fghVar : list3) {
            fghVar.getClass();
            egh eghVarJ0 = j0(xzoVar, fghVar, false);
            if (eghVarJ0 == null) {
                return null;
            }
            arrayList2.add(eghVarJ0);
        }
        return arrayList2;
    }

    public static final void m(MapboxStyleManager mapboxStyleManager, rsw rswVar) {
        mapboxStyleManager.getClass();
        rswVar.getClass();
        rswVar.b(mapboxStyleManager);
    }

    public static void m0(z4 z4Var, r96 r96Var, r96 r96Var2, wb wbVar) {
        cn1.d0(r96Var, "onNext is null");
        cn1.d0(r96Var2, "onError is null");
        cn1.d0(wbVar, "onComplete is null");
        o0(z4Var, new vnh(r96Var, r96Var2, wbVar));
    }

    public static final o7l n(float f, o7l o7lVar, boolean z) {
        return o7lVar.d(new k62(f, z));
    }

    public static void n0(qgn qgnVar) {
        ef3 ef3Var = new ef3();
        vnh vnhVar = new vnh(cn1.f, ef3Var, ef3Var);
        qgnVar.b(vnhVar);
        if (ef3Var.getCount() != 0) {
            try {
                ef3Var.await();
            } catch (InterruptedException e2) {
                jj9.dispose(vnhVar);
                Thread.currentThread().interrupt();
                i1f.n("Interrupted while waiting for subscription to complete.", e2);
                return;
            }
        }
        Throwable th = ef3Var.b;
        if (th != null) {
            throw jza.d(th);
        }
    }

    public static final boolean o(Object obj) {
        if (obj instanceof kqw) {
            kqw kqwVar = (kqw) obj;
            if (kqwVar.b() == jy9.B || kqwVar.b() == vlf.t || kqwVar.b() == ofj.w) {
                Object value = kqwVar.getValue();
                if (value == null) {
                    return true;
                }
                return o(value);
            }
        } else if (!(obj instanceof b4e) || !(obj instanceof Serializable)) {
            for (int i = 0; i < 7; i++) {
                if (b[i].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void o0(qgn qgnVar, mzn mznVar) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        ee5 ee5Var = new ee5(linkedBlockingQueue, (byte) 1);
        mznVar.c(ee5Var);
        qgnVar.b(ee5Var);
        while (!ee5Var.isDisposed()) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e2) {
                    ee5Var.dispose();
                    mznVar.onError(e2);
                    return;
                }
            }
            if (ee5Var.isDisposed() || objPoll == ee5.d || o9n.acceptFull(objPoll, mznVar)) {
                return;
            }
        }
    }

    public static final void p(d3s d3sVar, Throwable th) {
        CancellationException cancellationExceptionC = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationExceptionC == null) {
            cancellationExceptionC = cn3.c("Channel was consumed, consumer had failed", th);
        }
        d3sVar.a(cancellationExceptionC);
    }

    public static HttpURLConnection p0(g4f g4fVar) throws Throwable {
        ArrayList arrayList = g4fVar.d;
        Iterator<E> it = g4fVar.iterator();
        while (it.hasNext()) {
            e4f e4fVar = (e4f) it.next();
            if (v4g.GET == e4fVar.h && bb20.c0(e4fVar.d.getString("fields"))) {
                ug5 ug5Var = ahj.d;
                ohj ohjVar = ohj.DEVELOPER_ERRORS;
                StringBuilder sb = new StringBuilder("GET requests for /");
                String str = e4fVar.b;
                if (str == null) {
                    str = "";
                }
                sb.append(str);
                sb.append(" should contain an explicit \"fields\" parameter.");
                ug5.r(ohjVar, "Request", sb.toString());
            }
        }
        try {
            URL url = arrayList.size() == 1 ? new URL(((e4f) arrayList.get(0)).g()) : new URL(String.format("https://graph.%s", Arrays.copyOf(new Object[]{y8c.e()}, 1)));
            HttpURLConnection httpURLConnectionV = null;
            try {
                httpURLConnectionV = v(url);
                f0(g4fVar, httpURLConnectionV);
                return httpURLConnectionV;
            } catch (IOException e2) {
                bb20.C(httpURLConnectionV);
                throw new FacebookException("could not construct request body", e2);
            } catch (JSONException e3) {
                bb20.C(httpURLConnectionV);
                throw new FacebookException("could not construct request body", e3);
            }
        } catch (MalformedURLException e4) {
            throw new FacebookException("could not construct URL for request", e4);
        }
    }

    public static final String q0(h80 h80Var, Context context) {
        int i;
        h80Var.getClass();
        context.getClass();
        int iX = jwo.x(h80Var);
        if (iX == 0) {
            i = R.string.easy;
        } else if (iX == 1) {
            i = R.string.moderate;
        } else if (iX == 2) {
            i = R.string.hard;
        } else {
            if (iX != 3) {
                k530.a();
                return null;
            }
            i = R.string.trail_difficulty_strenuous;
        }
        String string = context.getResources().getString(i);
        string.getClass();
        return string;
    }

    public static w470 r0(BasePendingResult basePendingResult, nup nupVar) {
        hey heyVar = new hey();
        basePendingResult.a(new fp30(basePendingResult, heyVar, nupVar));
        return heyVar.a;
    }

    public static final boolean s0(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.equals(c.q(str2, CallerData.NA, "", false))) {
            return true;
        }
        if (c.m(str2, CallerData.NA, false) && str.concat(CallerData.NA).equals(str2)) {
            return true;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(str);
        sb.append(")?");
        return sb.toString().equals(str2);
    }

    public static final uhl t(lgl lglVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = b.d(Boolean.FALSE, vlf.t);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        byte b2 = 0;
        boolean z = (((i & 14) ^ 6) > 4 && wceVar.h(lglVar)) || (i & 6) == 4;
        Object objO1 = wceVar.o0();
        if (z || objO1 == pk5Var) {
            objO1 = new amd(lglVar, uhlVar, null, b2);
            wceVar.R0(objO1);
        }
        isg.k(wceVar, lglVar, (Function2) objO1);
        return uhlVar;
    }

    public static void t0(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iE0 = E0(i, parcel);
        parcel.writeBundle(bundle);
        F0(iE0, parcel);
    }

    public static final long u(InputStream inputStream, OutputStream outputStream) throws IOException {
        inputStream.getClass();
        outputStream.getClass();
        byte[] bArr = new byte[8192];
        int i = inputStream.read(bArr);
        long j = 0;
        while (i >= 0) {
            outputStream.write(bArr, 0, i);
            j += (long) i;
            i = inputStream.read(bArr);
        }
        return j;
    }

    public static void u0(Parcel parcel, int i, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iE0 = E0(i, parcel);
        parcel.writeByteArray(bArr);
        F0(iE0, parcel);
    }

    public static HttpURLConnection v(URL url) {
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
        if (uRLConnection == null) {
            k530.j("null cannot be cast to non-null type java.net.HttpURLConnection");
            return null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        if (e4f.l == null) {
            e4f.l = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "15.0.2"}, 2));
        }
        httpURLConnection.setRequestProperty("User-Agent", e4f.l);
        httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
        httpURLConnection.setChunkedStreamingMode(0);
        return httpURLConnection;
    }

    public static void v0(Parcel parcel, int i, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iE0 = E0(i, parcel);
        parcel.writeStrongBinder(iBinder);
        F0(iE0, parcel);
    }

    public static final dgd w(WorkDatabase_Impl workDatabase_Impl, String[] strArr, Callable callable) {
        return mwr.F(workDatabase_Impl, true, strArr, new vz(callable, (byte) 3));
    }

    public static void w0(Parcel parcel, int i, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iE0 = E0(i, parcel);
        parcel.writeIntArray(iArr);
        F0(iE0, parcel);
    }

    public static final Object x(k98 k98Var, Function2 function2, Continuation continuation) {
        return k98Var.a(new gzq(function2, null, (byte) 1), continuation);
    }

    public static void x0(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int iE0 = E0(i, parcel);
        parcelable.writeToParcel(parcel, i2);
        F0(iE0, parcel);
    }

    public static final void y(u8h u8hVar, vxg vxgVar, egh eghVar, Object obj) {
        u8hVar.getClass();
        eghVar.getClass();
        e7i e7iVar = e7i.OBJ;
        q9h[] q9hVarArr = new q9h[e7i.getEntries().size()];
        e7iVar.getClass();
        new qcx(u8hVar.a.d ? new xk5(vxgVar, u8hVar) : new uf3(vxgVar), u8hVar, e7iVar, q9hVarArr).v(eghVar, obj);
    }

    public static void y0(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int iE0 = E0(i, parcel);
        parcel.writeString(str);
        F0(iE0, parcel);
    }

    public static ArrayList z(g4f g4fVar) throws Throwable {
        Exception exc;
        HttpURLConnection httpURLConnectionP0;
        ArrayList arrayListA;
        roy.j(g4fVar);
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionP0 = p0(g4fVar);
            exc = null;
        } catch (Exception e2) {
            exc = e2;
            httpURLConnectionP0 = null;
        } catch (Throwable th) {
            th = th;
            bb20.C(httpURLConnection);
            throw th;
        }
        try {
            if (httpURLConnectionP0 != null) {
                arrayListA = A(g4fVar, httpURLConnectionP0);
            } else {
                ArrayList arrayListQ = e78.q(g4fVar.d, null, new FacebookException(exc));
                d0(g4fVar, arrayListQ);
                arrayListA = arrayListQ;
            }
            bb20.C(httpURLConnectionP0);
            return arrayListA;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = httpURLConnectionP0;
            bb20.C(httpURLConnection);
            throw th;
        }
    }

    public static void z0(Parcel parcel, int i, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int iE0 = E0(i, parcel);
        parcel.writeStringArray(strArr);
        F0(iE0, parcel);
    }

    public void U(f3 f3Var, f3 f3Var2) {
        f3Var.b = f3Var2;
    }

    public void V(f3 f3Var, Thread thread) {
        f3Var.a = thread;
    }

    public boolean q(h3 h3Var, u2 u2Var, u2 u2Var2) {
        synchronized (h3Var) {
            try {
                if (h3Var.c != u2Var) {
                    return false;
                }
                h3Var.c = u2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean r(h3 h3Var, Object obj, Object obj2) {
        synchronized (h3Var) {
            try {
                if (h3Var.b != obj) {
                    return false;
                }
                h3Var.b = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean s(h3 h3Var, f3 f3Var, f3 f3Var2) {
        synchronized (h3Var) {
            try {
                if (h3Var.d != f3Var) {
                    return false;
                }
                h3Var.d = f3Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
