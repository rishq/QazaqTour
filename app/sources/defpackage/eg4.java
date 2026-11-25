package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.Base64;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.google.zxing.WriterException;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.gson.GeometryGeoJson;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleManager;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.date.GMTDateParser;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eg4 {
    public static final gh5 b;
    public static final gh5 d;
    public static final gh5 f;
    public static final gh5 h;
    public final rao a = new rao();
    public static final gh5 c = new gh5(false, 1431179289, new zh5(2));
    public static final gh5 e = new gh5(false, 2121846329, new zh5(3));
    public static final gh5 g = new gh5(false, 725822922, new hi5(9));
    public static final gh5 i = new gh5(false, -451116774, new qi5((byte) 6));
    public static final gh5 j = new gh5(false, -531055400, new qi5((byte) 7));
    public static final gh5 k = new gh5(false, -610994026, new qi5((byte) 8));
    public static final int[][] l = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] m = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] n = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, SyslogConstants.LOG_AUDIT, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, SyslogConstants.LOG_ALERT, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, SyslogConstants.LOG_LOCAL1, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    public static final int[][] o = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    public static final char[] p = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
    public static final i650 q = new i650(29);

    static {
        byte b2 = 1;
        b = new gh5(false, 1771016428, new qh5(b2));
        byte b3 = 4;
        d = new gh5(false, 1714569518, new yh5(b3));
        f = new gh5(false, 701582100, new zh5(b3));
        h = new gh5(false, -2121135892, new ti5(b2));
    }

    public static final void A(long j2, long j3, long j4) {
        if (j3 < 0 || j4 > j2) {
            StringBuilder sbP = fbu.p(j3, "startIndex (", ") and endIndex (");
            sbP.append(j4);
            wg3.m(hza.c(j2, ") are not within the range [0..size(", "))", sbP));
        } else {
            if (j3 <= j4) {
                return;
            }
            k530.l(u.n(fbu.p(j3, "startIndex (", ") > endIndex ("), j4, CoreConstants.RIGHT_PARENTHESIS_CHAR));
        }
    }

    public static final void B(long j2, long j3, long j4) {
        if (j3 < 0 || j3 > j2 || j2 - j3 < j4 || j4 < 0) {
            StringBuilder sbP = fbu.p(j3, "offset (", ") and byteCount (");
            sbP.append(j4);
            k530.l(hza.c(j2, ") are not within the range [0..size(", "))", sbP));
        }
    }

    public static void D(int i2, int i3, ak3 ak3Var) throws WriterException {
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = i2 + i4;
            if (!O(ak3Var.p(i5, i3))) {
                throw new WriterException();
            }
            ak3Var.u(i5, i3, 0);
        }
    }

    public static void E(int i2, int i3, ak3 ak3Var) {
        for (int i4 = 0; i4 < 7; i4++) {
            int[] iArr = l[i4];
            for (int i5 = 0; i5 < 7; i5++) {
                ak3Var.u(i2 + i5, i3 + i4, iArr[i5]);
            }
        }
    }

    public static void F(int i2, int i3, ak3 ak3Var) throws WriterException {
        for (int i4 = 0; i4 < 7; i4++) {
            int i5 = i3 + i4;
            if (!O(ak3Var.p(i2, i5))) {
                throw new WriterException();
            }
            ak3Var.u(i2, i5, 0);
        }
    }

    public static final fgh G(fgh fghVar, fgh fghVar2, boolean z) {
        KTypeProjection kTypeProjectionA;
        fgh fghVar3 = (fgh) zlv.n(vlv.e(fghVar, x4h.o));
        fghVar3.getClass();
        p3 p3Var = (p3) fghVar3;
        List arguments = p3Var.getArguments();
        if (arguments.isEmpty()) {
            return fghVar3;
        }
        gjk gjkVar = gjk.o;
        z210 z210VarH0 = gjkVar.h0((cut) fghVar3);
        int iD = gjkVar.D(z210VarH0);
        ArrayList<igh> arrayList = new ArrayList(iD);
        for (int i2 = 0; i2 < iD; i2++) {
            arrayList.add((igh) gjkVar.J(z210VarH0, i2));
        }
        if (arrayList.size() != arguments.size()) {
            StringBuilder sb = new StringBuilder("Error inside type '");
            sb.append(fghVar2);
            sb.append("'. '");
            sb.append(fghVar3);
            int size = arrayList.size();
            int size2 = arguments.size();
            sb.append("' params (");
            sb.append(size);
            sb.append(") vs args (");
            sb.append(size2);
            sb.append(") mismatch.");
            throw new IllegalStateException(sb.toString().toString());
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (igh ighVar : arrayList) {
            if (z) {
                KTypeProjection.c.getClass();
                kTypeProjectionA = KTypeProjection.d;
            } else {
                fgh fghVar4 = (fgh) CollectionsKt.firstOrNull(ighVar.getUpperBounds());
                if (fghVar4 == null) {
                    ktg.l("Error inside type '", fghVar2, "'. Parameter '", ighVar, "' has no upper bounds. There must always be at least the default 'Any?' upper bound");
                    return null;
                }
                fgh fghVarG = G(fghVar4, fghVar2, true);
                KTypeProjection.c.getClass();
                kTypeProjectionA = mgh.a(fghVarG);
            }
            arrayList2.add(kTypeProjectionA);
        }
        peh pehVarO = p3Var.o();
        if (pehVarO == null) {
            ktg.l("Error inside type '", fghVar2, "'. The current type '", fghVar3, "' is not denotable");
            return null;
        }
        p3 p3VarV = e78.v(pehVarO, arrayList2, p3Var.f(), null, 12);
        int size3 = arrayList.size();
        ArrayList arrayList3 = new ArrayList(size3);
        for (int i3 = 0; i3 < size3; i3++) {
            KTypeProjection.c.getClass();
            arrayList3.add(KTypeProjection.d);
        }
        return d3j.A(p3VarV, e78.v(pehVarO, arrayList3, true, null, 12), !z);
    }

    public static final sf J(b40 b40Var, Context context) {
        b40Var.getClass();
        context.getClass();
        List<a8k> mapPhotos = b40Var.getMapPhotos();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = mapPhotos.iterator();
        while (it.hasNext()) {
            pd00 trailPhoto = ((a8k) it.next()).getTrailPhoto();
            if (trailPhoto != null) {
                arrayList.add(trailPhoto);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String localPath = ((pd00) obj).getLocalPath();
            if (localPath != null && localPath.length() != 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String localPath2 = ((pd00) it2.next()).getLocalPath();
            if (localPath2 != null) {
                arrayList3.add(localPath2);
            }
        }
        int photoCount = b40Var.getPhotoCount();
        long remoteId = b40Var.getRemoteId();
        v2y v2yVarB = myh.b(new gi(context, remoteId, (byte) 0));
        v2y v2yVarB2 = myh.b(new gi(context, remoteId, (byte) 1));
        if (!arrayList3.isEmpty()) {
            String str = (String) v2yVarB.getValue();
            str.getClass();
            return new pf(str, arrayList3);
        }
        if (photoCount != 0) {
            String str2 = (String) v2yVarB.getValue();
            str2.getClass();
            return new qf(photoCount, remoteId, str2);
        }
        String updatedAt = b40Var.getMetadata().getUpdatedAt();
        if (updatedAt == null) {
            cck mapSummaryStats = b40Var.getMapSummaryStats();
            updatedAt = mapSummaryStats != null ? String.valueOf(mapSummaryStats.hashCode()) : null;
        }
        String str3 = (String) v2yVarB2.getValue();
        str3.getClass();
        return new rf(str3, updatedAt != null ? remoteId + "-" + updatedAt : null);
    }

    public static final String K(Context context) {
        context.getClass();
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            StringBuilder sb = new StringBuilder();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            signatureArr.getClass();
            int length = signatureArr.length;
            int i2 = 0;
            while (i2 < length) {
                Signature signature = signatureArr[i2];
                i2++;
                messageDigest.update(signature.toByteArray());
                sb.append(Base64.encodeToString(messageDigest.digest(), 0));
                sb.append(ServerSentEventKt.COLON);
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            return sb.toString();
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static LayerPosition L(rth rthVar, t5k t5kVar) {
        t5kVar.getClass();
        ArrayList arrayList = t5kVar.a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof rth) {
                arrayList2.add(obj);
            }
        }
        int iIndexOf = arrayList2.indexOf(rthVar);
        rth rthVar2 = (rth) CollectionsKt.W(iIndexOf - 1, arrayList2);
        if (rthVar2 != null) {
            return new LayerPosition((String) CollectionsKt.d0(rthVar2.c()), null, null);
        }
        if (t5kVar instanceof ifx) {
            return ((ifx) t5kVar).b;
        }
        rth rthVar3 = (rth) CollectionsKt.W(iIndexOf + 1, arrayList2);
        if (rthVar3 == null || !rthVar3.a()) {
            return null;
        }
        return new LayerPosition(null, (String) CollectionsKt.U(rthVar3.c()), null);
    }

    public static final long M(onx onxVar, List list, rk5 rk5Var) {
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.F0(543861664);
        if (onxVar == null) {
            wceVar.w(false);
            return 0L;
        }
        long j2 = ((mug) ub1.c(((long) (-u84.O(44.0f * ((list.size() - 1) - list.indexOf(onxVar)), wceVar))) << 32, null, null, wceVar, 384, 10).getValue()).a;
        wceVar.w(false);
        return j2;
    }

    public static boolean O(int i2) {
        return i2 == -1;
    }

    public static Map Q(Object[] objArr, Object[] objArr2) {
        int length = objArr.length;
        int length2 = objArr2.length;
        if (length != length2) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 44 + String.valueOf(length2).length());
            sb.append("Key and values array lengths not equal: ");
            sb.append(length);
            sb.append(" != ");
            sb.append(length2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length == 0) {
            return Collections.EMPTY_MAP;
        }
        if (length == 1) {
            return Collections.singletonMap(objArr[0], objArr2[0]);
        }
        Map j52Var = length <= 256 ? new j52(length) : new HashMap(length, 1.0f);
        for (int i2 = 0; i2 < objArr.length; i2++) {
            j52Var.put(objArr[i2], objArr2[i2]);
        }
        return Collections.unmodifiableMap(j52Var);
    }

    public static void R(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static void S(rth rthVar, MapboxStyleManager mapboxStyleManager, t5k t5kVar) {
        t5kVar.getClass();
        LayerPosition layerPositionB = rthVar.b(t5kVar);
        MapboxLogger.logD("LayerPositionAwareNode", "[" + rthVar + "] repositionLayersForCurrentNode() called with: layerPosition = " + layerPositionB);
        List listC = rthVar.c();
        if (listC.isEmpty()) {
            MapboxLogger.logW("LayerPositionAwareNode", "Cannot reposition layer for " + mapboxStyleManager + ", associatedLayers is empty.");
        }
        mapboxStyleManager.moveStyleLayer((String) CollectionsKt.d0(listC), layerPositionB).onError(new v90(listC, layerPositionB, mapboxStyleManager, HttpConstants.CR));
        if (listC.size() > 1) {
            for (int size = listC.size() - 2; -1 < size; size--) {
                mapboxStyleManager.moveStyleLayer((String) listC.get(size), new LayerPosition(null, (String) listC.get(size + 1), null));
            }
        }
    }

    public static final void T(bjy bjyVar, Resources resources, mjy mjyVar, boolean z, Function1 function1) {
        if (z) {
            bjyVar.a.a(new ljy(mjyVar.getKey(), resources.getString(mjyVar.m571getStringId9Hzcbyc()), mjyVar.m570getDrawableId3I4p1mQ(), function1));
        }
    }

    public static final tfg U(tfg tfgVar) {
        tfgVar.getClass();
        ArrayList<z2a> arrayList = new ArrayList();
        for (Object obj : tfgVar) {
            if (((z2a) obj).c == m0a.Moderate) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (z2a z2aVar : arrayList) {
            arrayList2.add(new hbi(z2aVar.a, z2aVar.b));
        }
        lbi lbiVar = new lbi(isg.c0(arrayList2), m0a.Moderate.getGraphSectionColor());
        ArrayList<z2a> arrayList3 = new ArrayList();
        for (Object obj2 : tfgVar) {
            if (((z2a) obj2).c == m0a.Difficult) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        for (z2a z2aVar2 : arrayList3) {
            arrayList4.add(new hbi(z2aVar2.a, z2aVar2.b));
        }
        return isg.H(lbiVar, new lbi(isg.c0(arrayList4), m0a.Difficult.getGraphSectionColor()));
    }

    public static String V(String str) {
        return d6e.B("Slug(slug=", str, ")");
    }

    public static final String W(float f2) {
        if (Float.isNaN(f2)) {
            return "NaN";
        }
        if (Float.isInfinite(f2)) {
            return f2 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0d, iMax);
        float f3 = f2 * fPow;
        int i2 = (int) f3;
        if (f3 - i2 >= 0.5f) {
            i2++;
        }
        float f4 = i2 / fPow;
        return iMax > 0 ? String.valueOf(f4) : String.valueOf((int) f4);
    }

    public static void X(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static final void a(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1467765058);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVar, ry8.d.d(wceVar), pwt.b(y29.m));
            float f2 = y29.E;
            o7l o7lVarF0 = ut3.F0(o7lVarN, f2);
            byte b2 = 25;
            idu iduVarA = hdu.a(new j42(f2, true, new b31(b2)), jy9.m, wceVar, 48);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true);
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31(b2)), jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.review_photos_auto_upload_null_state_title), null, null, null, riy.Size100, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlfVar.C(new bpy(R.string.review_photos_auto_upload_null_state_subtitle), tiy.Size100, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
            wceVar = wceVar;
            wceVar.w(true);
            jy9.r.y(new bpy(R.string.review_photos_auto_upload_null_state_allow_cta), null, function0, null, null, false, false, null, null, 0, 0, wceVar, ((i3 << 6) & 896) | 48, 4088);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i2, (byte) 4);
        }
    }

    public static final void b(gj3 gj3Var, Function1 function1, rk5 rk5Var, int i2) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1829254188);
        int i3 = (wceVar.h(gj3Var) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            String str = gj3Var.a;
            boolean zH = wceVar.h(str);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                try {
                    Geometry geometryFromJson = GeometryGeoJson.fromJson(lj3.a(str));
                    geometryFromJson.getClass();
                    Feature featureP = s7j.P(geometryFromJson);
                    Geometry geometryFromJson2 = GeometryGeoJson.fromJson(str);
                    geometryFromJson2.getClass();
                    objO0 = new Pair(featureP, s7j.P(geometryFromJson2));
                } catch (Exception e2) {
                    function1.invoke(new mj3(e2));
                    objO0 = new Pair(null, null);
                }
                wceVar.R0(objO0);
            }
            Pair pair = (Pair) objO0;
            Feature feature = (Feature) pair.b;
            Feature feature2 = (Feature) pair.c;
            if (feature == null) {
                wceVar.F0(767222592);
                wceVar.w(false);
            } else {
                wceVar.F0(767222593);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                String str2 = (String) objO1;
                boolean zH2 = wceVar.h(null);
                Object objO2 = wceVar.o0();
                if (zH2 || objO2 == pk5Var) {
                    objO2 = new xje(str2);
                    Unit unit = Unit.a;
                    wceVar.R0(objO2);
                }
                xje xjeVar = (xje) objO2;
                xjeVar.j(new lje(gfj.m0(a.c(feature))));
                Object objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = dsh.Fill.getId();
                    wceVar.R0(objO3);
                }
                String str3 = (String) objO3;
                Object objD = d6e.d(-700871750, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new iyc();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                iyc iycVar = (iyc) objD;
                Value valueValueOf = Value.valueOf("#121212");
                valueValueOf.getClass();
                ((nqw) iycVar.i).setValue(new s05(valueValueOf));
                ((nqw) iycVar.n).setValue(new rl9(0.3d));
                Unit unit2 = Unit.a;
                d0f.g(xjeVar, str3, iycVar, wceVar, 56);
                wceVar.w(false);
                wceVar.w(false);
            }
            if (feature2 == null) {
                wceVar.F0(767643076);
                wceVar.w(false);
            } else {
                wceVar.F0(767643077);
                Object objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                String str4 = (String) objO4;
                boolean zH3 = wceVar.h(null);
                Object objO5 = wceVar.o0();
                if (zH3 || objO5 == pk5Var) {
                    objO5 = new xje(str4);
                    Unit unit3 = Unit.a;
                    wceVar.R0(objO5);
                }
                xje xjeVar2 = (xje) objO5;
                xjeVar2.j(new lje(gfj.m0(a.c(feature2))));
                Object objO6 = wceVar.o0();
                if (objO6 == pk5Var) {
                    objO6 = dsh.Line.getId();
                    wceVar.R0(objO6);
                }
                String str5 = (String) objO6;
                Object objD2 = d6e.d(986585308, -492369756, wceVar);
                if (objD2 == pk5Var) {
                    objD2 = new ybi();
                    wceVar.R0(objD2);
                }
                wceVar.w(false);
                ybi ybiVar = (ybi) objD2;
                Value valueValueOf2 = Value.valueOf("#FFFFFF");
                valueValueOf2.getClass();
                ((nqw) ybiVar.r).setValue(new s05(valueValueOf2));
                ((nqw) ybiVar.X).setValue(new rl9(1.0d));
                Unit unit4 = Unit.a;
                yqk.l(xjeVar2, str5, ybiVar, wceVar, 56);
                wceVar.w(false);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(gj3Var, function1, i2, (byte) 28);
        }
    }

    public static final void c(rgv rgvVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-954926513);
        int i3 = (wceVar.j(rgvVar) ? 4 : 2) | i2;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            cm60.d(rgvVar, gh5Var, wceVar, i3 & 126);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i45(rgvVar, gh5Var, i2, b2);
        }
    }

    public static final void d(lly llyVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2080741862);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(llyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            cm60.e(llyVar, gh5Var, wceVar, i3 & 126);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h45(llyVar, gh5Var, i2, b2);
        }
    }

    public static final void e(ebi ebiVar, zf7 zf7Var, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-549260737);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(ebiVar) : wceVar.j(ebiVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(zf7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            if (zf7Var != null) {
                if (zf7Var instanceof xf7) {
                    wceVar.F0(441417142);
                    g(o7lVar, wceVar, (i3 >> 6) & 14);
                    wceVar.w(false);
                } else if (zf7Var instanceof yf7) {
                    wceVar.F0(441422016);
                    yf7 yf7Var = (yf7) zf7Var;
                    int i4 = i3;
                    s(ebiVar, yf7Var.a, yf7Var.b, o7lVar, wceVar, ((i4 << 3) & 7168) | (i4 & 14));
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, 441414954, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) ebiVar, (Object) zf7Var, (Object) o7lVar, i2, (byte) 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x013d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0147  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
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
    public static final void f(gh5 gh5Var, zf7 zf7Var, w5x w5xVar, lf7 lf7Var, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        Object objO0;
        pk5 pk5Var;
        Object objO1;
        Object objO2;
        byte b2;
        Object objO3;
        fbi fbiVar;
        boolean zH;
        Object objO4;
        zf7Var.getClass();
        w5xVar.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-733091933);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(gh5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(zf7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(w5xVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.h(lf7Var) ? 2048 : 1024;
        }
        int i5 = i3 & 16;
        if (i5 == 0) {
            if ((i2 & 24576) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i5 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = pqw.b(new rd1(w5xVar, (byte) 7));
                    wceVar.R0(objO0);
                }
                w5x w5xVar2 = (w5x) objO0;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = pqw.b(new rd1(w5xVar, (byte) 8));
                    wceVar.R0(objO1);
                }
                w5x w5xVar3 = (w5x) objO1;
                objO2 = wceVar.o0();
                b2 = 9;
                if (objO2 == pk5Var) {
                    objO2 = pqw.b(new rd1(w5xVar, b2));
                    wceVar.R0(objO2);
                }
                w5x w5xVar4 = (w5x) objO2;
                objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new fbi(true);
                    wceVar.R0(objO3);
                }
                fbiVar = (fbi) objO3;
                zH = wceVar.h(fbiVar) | ((i4 & 7168) == 2048);
                objO4 = wceVar.o0();
                if (zH || objO4 == pk5Var) {
                    objO4 = new l26((Object) fbiVar, (Object) lf7Var, (Continuation) null, (byte) 27);
                    wceVar.R0(objO4);
                }
                isg.k(wceVar, fbiVar, (Function2) objO4);
                ss4 ss4Var = ss4.m;
                mx8 mx8Var = zfx.a;
                ss4Var.C(new jai(l29.d, 8.0f, 58), o7lVar4, fbiVar, e250.a, szr.K(1266876733, wceVar, new lb((Object) gh5Var, (Object) zf7Var, (Object) w5xVar2, (Object) w5xVar3, (Object) w5xVar4, (byte) 2)), wceVar, ((i4 >> 9) & SyslogConstants.LOG_ALERT) | 27648, 0);
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(gh5Var, zf7Var, w5xVar, lf7Var, o7lVar3, i2, i3);
            }
        }
        i4 |= 24576;
        o7lVar2 = o7lVar;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            if (i5 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = pqw.b(new rd1(w5xVar, (byte) 7));
                wceVar.R0(objO0);
            }
            w5x w5xVar5 = (w5x) objO0;
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = pqw.b(new rd1(w5xVar, (byte) 8));
                wceVar.R0(objO1);
            }
            w5x w5xVar6 = (w5x) objO1;
            objO2 = wceVar.o0();
            b2 = 9;
            if (objO2 == pk5Var) {
                objO2 = pqw.b(new rd1(w5xVar, b2));
                wceVar.R0(objO2);
            }
            w5x w5xVar7 = (w5x) objO2;
            objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new fbi(true);
                wceVar.R0(objO3);
            }
            fbiVar = (fbi) objO3;
            zH = wceVar.h(fbiVar) | ((i4 & 7168) == 2048);
            objO4 = wceVar.o0();
            if (zH) {
                objO4 = new l26((Object) fbiVar, (Object) lf7Var, (Continuation) null, (byte) 27);
                wceVar.R0(objO4);
            } else {
                objO4 = new l26((Object) fbiVar, (Object) lf7Var, (Continuation) null, (byte) 27);
                wceVar.R0(objO4);
            }
            isg.k(wceVar, fbiVar, (Function2) objO4);
            ss4 ss4Var2 = ss4.m;
            mx8 mx8Var2 = zfx.a;
            ss4Var2.C(new jai(l29.d, 8.0f, 58), o7lVar4, fbiVar, e250.a, szr.K(1266876733, wceVar, new lb((Object) gh5Var, (Object) zf7Var, (Object) w5xVar5, (Object) w5xVar6, (Object) w5xVar7, (byte) 2)), wceVar, ((i4 >> 9) & SyslogConstants.LOG_ALERT) | 27648, 0);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi(gh5Var, zf7Var, w5xVar, lf7Var, o7lVar3, i2, i3);
        }
    }

    public static final void g(o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1351144425);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(25187276, wceVar, new mg(o7lVar, (byte) 20)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i2, b2);
        }
    }

    public static final void h(s600 s600Var, Function0 function0, rk5 rk5Var, int i2) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1259056814);
        byte b2 = 16;
        int i3 = i2 | (wceVar.j(s600Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            t600 t600Var = (t600) ut3.d0(s600Var.g, wceVar, 0).getValue();
            bqj bqjVar = new bqj();
            bqjVar.put(f7w.Expanded, new o6w(0.94f));
            bqjVar.put(f7w.MidExpanded, new l6w((t600Var.c != null || (t600Var.b instanceof l600)) ? 780.0f : 528.0f));
            bqjVar.put(f7w.Hidden, m6w.b);
            egc.w.j(null, szr.K(-2085832466, wceVar, new pk(t600Var, s600Var, function0, b2)), bqjVar.b(), false, t600Var.a, null, null, null, null, null, function0, null, null, wceVar, 48, (i3 >> 3) & 14, 7145);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(s600Var, function0, i2, (byte) 12);
        }
    }

    public static final void i(w5x w5xVar, Function0 function0, Function1 function1, gh5 gh5Var, rk5 rk5Var, int i2) {
        vlf vlfVar = vlf.t;
        w5xVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(412135913);
        byte b2 = 2;
        int i3 = (i2 & 6) == 0 ? (wceVar.h(w5xVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            i9b i9bVar = (i9b) w5xVar.getValue();
            i9bVar.getClass();
            Boolean boolValueOf = Boolean.valueOf(!(i9bVar instanceof h9b));
            boolean z = (i3 & 14) == 4;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new df7(w5xVar, uhlVar, null, b2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, boolValueOf, (Function2) objO1);
            boolean zH = wceVar.h((i9b) w5xVar.getValue()) | ((i3 & 896) == 256);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                if (((i9b) w5xVar.getValue()).b().b.isEmpty()) {
                    objO2 = y9a.b;
                } else {
                    vei veiVarB = a.b();
                    cpy title = ((i9b) w5xVar.getValue()).getTitle();
                    ((i9b) w5xVar.getValue()).getClass();
                    veiVarB.add(new zj6(title, ((i9b) w5xVar.getValue()).getDescription()));
                    tfg tfgVarB = ((i9b) w5xVar.getValue()).b();
                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVarB));
                    for (f9b f9bVar : tfgVarB.b) {
                        f9bVar.getClass();
                        arrayList.add(new bk6(f9b.b, null, null, null, f9b.c, null, null, null, new p2a(function1, f9bVar, (byte) 7), 494));
                    }
                    veiVarB.add(new dk6(0, isg.c0(arrayList)));
                    objO2 = a.a(veiVarB);
                }
                wceVar.R0(objO2);
            }
            List list = (List) objO2;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = b.d(y9a.b, vlfVar);
                wceVar.R0(objO3);
            }
            uhl uhlVar2 = (uhl) objO3;
            if (!list.isEmpty()) {
                uhlVar2.setValue(list);
            }
            int i4 = ok6.a;
            nk6.a.a(isg.c0((List) uhlVar2.getValue()), null, null, new hzk(24.0f), uhlVar, function0, gh5Var, wceVar, ((i3 << 12) & 458752) | 24576 | ((i3 << 9) & 3670016), 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) w5xVar, (Object) function0, (Object) function1, (Object) gh5Var, i2, (byte) 16);
        }
    }

    public static final void j(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(649022748);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-1159952175, wceVar, new mg(o7lVar, (byte) 29)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i2, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0132  */
    /* JADX WARN: Code duplicated, block: B:104:0x0138  */
    /* JADX WARN: Code duplicated, block: B:110:0x014a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x014c  */
    /* JADX WARN: Code duplicated, block: B:116:0x016b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0170  */
    /* JADX WARN: Code duplicated, block: B:120:0x0175  */
    /* JADX WARN: Code duplicated, block: B:121:0x0178  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181  */
    /* JADX WARN: Code duplicated, block: B:127:0x018b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x018d  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df A[PHI: r0 r7 r9
  0x00df: PHI (r0v17 int) = (r0v11 int), (r0v18 int), (r0v19 int) binds: [B:82:0x00f2, B:73:0x00dc, B:74:0x00de] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r7v9 o7l) = (r7v5 o7l), (r7v2 o7l), (r7v2 o7l) binds: [B:82:0x00f2, B:73:0x00dc, B:74:0x00de] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r9v16 int) = (r9v8 int), (r9v6 int), (r9v6 int) binds: [B:82:0x00f2, B:73:0x00dc, B:74:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:87:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:91:0x010c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118  */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    public static final void k(final String str, final long j2, final Function2 function2, o7l o7lVar, int i2, int i3, rk5 rk5Var, final int i4, final int i5) {
        int i6;
        Function2 function3;
        o7l o7lVar2;
        int i7;
        int i8;
        boolean z;
        final o7l o7lVar3;
        final int i9;
        final int i10;
        f6s f6sVarE;
        final int i11;
        int i12;
        boolean z2;
        int i13;
        boolean z3;
        boolean z4;
        Object obj;
        int i14;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objO0;
        int i15;
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(509969168);
        if ((i4 & 6) == 0) {
            i6 = (wceVar.h(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar.g(j2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            function3 = function2;
            i6 |= wceVar.j(function3) ? 256 : 128;
        } else {
            function3 = function2;
        }
        int i16 = i5 & 8;
        if (i16 == 0) {
            if ((i4 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar.h(o7lVar2) ? 2048 : 1024;
            }
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    i7 = i2;
                    int i17 = wceVar.f(i7) ? 16384 : 8192;
                    i6 |= i17;
                } else {
                    i7 = i2;
                }
                i6 |= i17;
            } else {
                i7 = i2;
            }
            if ((i4 & 196608) == 0) {
                if ((i5 & 32) == 0) {
                    i8 = i3;
                    if (wceVar.f(i8)) {
                        i15 = 131072;
                    }
                    i6 |= i15;
                } else {
                    i8 = i3;
                }
                i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                i6 |= i15;
            } else {
                i8 = i3;
            }
            if ((i6 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i6 & 1, z)) {
                wceVar.y0();
                if ((i4 & 1) != 0 || wceVar.R()) {
                    if (i16 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if ((i5 & 16) != 0) {
                        i6 &= -57345;
                        i7 = R.color.color_neutral_50;
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        i11 = 2132017802;
                    }
                    wceVar.x();
                    i12 = i6 & 14;
                    if (i12 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i13 = i6 & SyslogConstants.LOG_ALERT;
                    if (i13 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = ((((i6 & 458752) ^ 196608) <= 131072 && wceVar.f(i11)) || (i6 & 196608) == 131072) | z2 | z3 | ((((57344 & i6) ^ 24576) <= 16384 && wceVar.f(i7)) || (i6 & 24576) == 16384);
                    Object objO1 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (!z4 || objO1 == pk5Var) {
                        final int i18 = i7;
                        obj = new Function1() { // from class: icf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Context context = (Context) obj2;
                                context.getClass();
                                TextView textView = new TextView(context);
                                textView.setText(sm30.F(str, context, uq50.g0(j2), new iqc((byte) 19)));
                                textView.setTextAppearance(i11);
                                int color = context.getColor(i18);
                                textView.setTextColor(color);
                                textView.setLinkTextColor(color);
                                textView.setLinksClickable(true);
                                textView.setMovementMethod(LinkMovementMethod.getInstance());
                                return textView;
                            }
                        };
                        i14 = i18;
                        wceVar.R0(obj);
                    } else {
                        i14 = i7;
                        obj = objO1;
                    }
                    Function1 function1 = (Function1) obj;
                    if (i12 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (i13 == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z5 | z6 | ((i6 & 896) == 256);
                    objO0 = wceVar.o0();
                    if (z7 || objO0 == pk5Var) {
                        x32 x32Var = new x32((Object) str, j2, (Object) function3, (byte) 8);
                        wceVar.R0(x32Var);
                        objO0 = x32Var;
                    }
                    o7l o7lVar4 = o7lVar2;
                    szr.b(function1, o7lVar4, (Function1) objO0, wceVar, (i6 >> 6) & SyslogConstants.LOG_ALERT, 0);
                    o7lVar3 = o7lVar4;
                    i10 = i11;
                    i9 = i14;
                } else {
                    wceVar.w0();
                    if ((i5 & 16) != 0) {
                        i6 &= -57345;
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                    }
                }
                i11 = i8;
                wceVar.x();
                i12 = i6 & 14;
                if (i12 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i13 = i6 & SyslogConstants.LOG_ALERT;
                if (i13 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = ((((i6 & 458752) ^ 196608) <= 131072 && wceVar.f(i11)) || (i6 & 196608) == 131072) | z2 | z3 | ((((57344 & i6) ^ 24576) <= 16384 && wceVar.f(i7)) || (i6 & 24576) == 16384);
                Object objO2 = wceVar.o0();
                pk5 pk5Var2 = qk5.a;
                if (z4) {
                    final int i19 = i7;
                    obj = new Function1() { // from class: icf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Context context = (Context) obj2;
                            context.getClass();
                            TextView textView = new TextView(context);
                            textView.setText(sm30.F(str, context, uq50.g0(j2), new iqc((byte) 19)));
                            textView.setTextAppearance(i11);
                            int color = context.getColor(i19);
                            textView.setTextColor(color);
                            textView.setLinkTextColor(color);
                            textView.setLinksClickable(true);
                            textView.setMovementMethod(LinkMovementMethod.getInstance());
                            return textView;
                        }
                    };
                    i14 = i19;
                    wceVar.R0(obj);
                } else {
                    final int i110 = i7;
                    obj = new Function1() { // from class: icf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Context context = (Context) obj2;
                            context.getClass();
                            TextView textView = new TextView(context);
                            textView.setText(sm30.F(str, context, uq50.g0(j2), new iqc((byte) 19)));
                            textView.setTextAppearance(i11);
                            int color = context.getColor(i110);
                            textView.setTextColor(color);
                            textView.setLinkTextColor(color);
                            textView.setLinksClickable(true);
                            textView.setMovementMethod(LinkMovementMethod.getInstance());
                            return textView;
                        }
                    };
                    i14 = i110;
                    wceVar.R0(obj);
                }
                Function1 function4 = (Function1) obj;
                if (i12 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (i13 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z5 | z6 | ((i6 & 896) == 256);
                objO0 = wceVar.o0();
                if (z7) {
                    x32 x32Var2 = new x32((Object) str, j2, (Object) function3, (byte) 8);
                    wceVar.R0(x32Var2);
                    objO0 = x32Var2;
                } else {
                    x32 x32Var3 = new x32((Object) str, j2, (Object) function3, (byte) 8);
                    wceVar.R0(x32Var3);
                    objO0 = x32Var3;
                }
                o7l o7lVar5 = o7lVar2;
                szr.b(function4, o7lVar5, (Function1) objO0, wceVar, (i6 >> 6) & SyslogConstants.LOG_ALERT, 0);
                o7lVar3 = o7lVar5;
                i10 = i11;
                i9 = i14;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                i9 = i7;
                i10 = i8;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: jcf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        eg4.k(str, j2, function2, o7lVar3, i9, i10, (rk5) obj2, p45.i0(i4 | 1), i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 3072;
        o7lVar2 = o7lVar;
        if ((i4 & 24576) == 0) {
            if ((i5 & 16) == 0) {
                i7 = i2;
                if (wceVar.f(i7)) {
                }
                i6 |= i17;
            } else {
                i7 = i2;
            }
            i6 |= i17;
        } else {
            i7 = i2;
        }
        if ((i4 & 196608) == 0) {
            if ((i5 & 32) == 0) {
                i8 = i3;
                if (wceVar.f(i8)) {
                    i15 = 131072;
                }
                i6 |= i15;
            } else {
                i8 = i3;
            }
            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            i6 |= i15;
        } else {
            i8 = i3;
        }
        if ((i6 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i6 & 1, z)) {
            wceVar.y0();
            if ((i4 & 1) != 0) {
                if (i16 != 0) {
                    o7lVar2 = l7l.b;
                }
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                    i7 = R.color.color_neutral_50;
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    i11 = 2132017802;
                } else {
                    i11 = i8;
                }
            } else {
                if (i16 != 0) {
                    o7lVar2 = l7l.b;
                }
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                    i7 = R.color.color_neutral_50;
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    i11 = 2132017802;
                } else {
                    i11 = i8;
                }
            }
            wceVar.x();
            i12 = i6 & 14;
            if (i12 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            i13 = i6 & SyslogConstants.LOG_ALERT;
            if (i13 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = ((((i6 & 458752) ^ 196608) <= 131072 && wceVar.f(i11)) || (i6 & 196608) == 131072) | z2 | z3 | ((((57344 & i6) ^ 24576) <= 16384 && wceVar.f(i7)) || (i6 & 24576) == 16384);
            Object objO3 = wceVar.o0();
            pk5 pk5Var3 = qk5.a;
            if (z4) {
                final int i111 = i7;
                obj = new Function1() { // from class: icf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Context context = (Context) obj2;
                        context.getClass();
                        TextView textView = new TextView(context);
                        textView.setText(sm30.F(str, context, uq50.g0(j2), new iqc((byte) 19)));
                        textView.setTextAppearance(i11);
                        int color = context.getColor(i111);
                        textView.setTextColor(color);
                        textView.setLinkTextColor(color);
                        textView.setLinksClickable(true);
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                        return textView;
                    }
                };
                i14 = i111;
                wceVar.R0(obj);
            } else {
                final int i112 = i7;
                obj = new Function1() { // from class: icf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Context context = (Context) obj2;
                        context.getClass();
                        TextView textView = new TextView(context);
                        textView.setText(sm30.F(str, context, uq50.g0(j2), new iqc((byte) 19)));
                        textView.setTextAppearance(i11);
                        int color = context.getColor(i112);
                        textView.setTextColor(color);
                        textView.setLinkTextColor(color);
                        textView.setLinksClickable(true);
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                        return textView;
                    }
                };
                i14 = i112;
                wceVar.R0(obj);
            }
            Function1 function5 = (Function1) obj;
            if (i12 == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (i13 == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z5 | z6 | ((i6 & 896) == 256);
            objO0 = wceVar.o0();
            if (z7) {
                x32 x32Var4 = new x32((Object) str, j2, (Object) function3, (byte) 8);
                wceVar.R0(x32Var4);
                objO0 = x32Var4;
            } else {
                x32 x32Var5 = new x32((Object) str, j2, (Object) function3, (byte) 8);
                wceVar.R0(x32Var5);
                objO0 = x32Var5;
            }
            o7l o7lVar6 = o7lVar2;
            szr.b(function5, o7lVar6, (Function1) objO0, wceVar, (i6 >> 6) & SyslogConstants.LOG_ALERT, 0);
            o7lVar3 = o7lVar6;
            i10 = i11;
            i9 = i14;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            i9 = i7;
            i10 = i8;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: jcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    eg4.k(str, j2, function2, o7lVar3, i9, i10, (rk5) obj2, p45.i0(i4 | 1), i5);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x0104  */
    /* JADX WARN: Code duplicated, block: B:88:0x013d  */
    /* JADX WARN: Code duplicated, block: B:91:0x014b  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public static final void l(final String str, final o7l o7lVar, final mcf mcfVar, long j2, long j3, Integer num, int i2, rk5 rk5Var, final int i3, final int i4) {
        long jD;
        long jD2;
        int i5;
        int i6;
        final Integer num2;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        wce wceVar;
        final long j4;
        final int i11;
        final long j5;
        f6s f6sVarE;
        Integer num3;
        long j6;
        long j7;
        Integer num4;
        int i12;
        str.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(243003953);
        int i13 = (wceVar2.h(str) ? 4 : 2) | i3 | (wceVar2.h(o7lVar) ? 32 : 16);
        if ((i3 & 384) == 0) {
            i13 |= wceVar2.f(mcfVar == null ? -1 : mcfVar.ordinal()) ? 256 : 128;
        }
        if ((i4 & 8) == 0) {
            jD = j2;
            int i14 = wceVar2.g(jD) ? 2048 : 1024;
            int i15 = i13 | i14;
            if ((i4 & 16) == 0) {
                jD2 = j3;
                int i16 = wceVar2.g(jD2) ? 16384 : 8192;
                i5 = i15 | i16;
                i6 = i4 & 32;
                if (i6 != 0) {
                    if ((196608 & i3) == 0) {
                        num2 = num;
                        if (wceVar2.h(num2)) {
                            i7 = 131072;
                        } else {
                            i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i5 |= i7;
                    }
                    i8 = i4 & 64;
                    if (i8 != 0) {
                        if ((1572864 & i3) == 0) {
                            i9 = i2;
                            if (wceVar2.f(i9)) {
                                i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i10 = 524288;
                            }
                            i5 |= i10;
                        }
                        if ((599187 & i5) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i5 & 1, z)) {
                            wceVar2.y0();
                            if ((i3 & 1) != 0 || wceVar2.R()) {
                                if ((i4 & 8) != 0) {
                                    mx8 mx8Var = zfx.a;
                                    jD = e19.d.d(wceVar2);
                                    i5 &= -7169;
                                }
                                if ((i4 & 16) != 0) {
                                    mx8 mx8Var2 = zfx.a;
                                    jD2 = l09.d.d(wceVar2);
                                    i5 &= -57345;
                                }
                                if (i6 != 0) {
                                    num3 = null;
                                } else {
                                    num3 = num2;
                                }
                                if (i8 != 0) {
                                    j6 = jD;
                                    j7 = jD2;
                                    num4 = num3;
                                    i12 = 184;
                                } else {
                                    j6 = jD;
                                    j7 = jD2;
                                    num4 = num3;
                                }
                                wceVar2.x();
                                int i17 = i5 >> 3;
                                wceVar = wceVar2;
                                v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i17 & SyslogConstants.LOG_ALERT) | (i17 & 896) | (i17 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                                j5 = j6;
                                j4 = j7;
                                i11 = i12;
                                num2 = num4;
                            } else {
                                wceVar2.w0();
                                if ((i4 & 8) != 0) {
                                    i5 &= -7169;
                                }
                                if ((i4 & 16) != 0) {
                                    i5 &= -57345;
                                }
                                j6 = jD;
                                j7 = jD2;
                                num4 = num2;
                            }
                            i12 = i9;
                            wceVar2.x();
                            int i18 = i5 >> 3;
                            wceVar = wceVar2;
                            v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i18 & SyslogConstants.LOG_ALERT) | (i18 & 896) | (i18 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                            j5 = j6;
                            j4 = j7;
                            i11 = i12;
                            num2 = num4;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            j4 = jD2;
                            i11 = i9;
                            j5 = jD;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: hcf
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i5 |= 1572864;
                    i9 = i2;
                    if ((599187 & i5) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i5 & 1, z)) {
                        wceVar2.y0();
                        if ((i3 & 1) != 0) {
                            if ((i4 & 8) != 0) {
                                mx8 mx8Var3 = zfx.a;
                                jD = e19.d.d(wceVar2);
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                mx8 mx8Var4 = zfx.a;
                                jD2 = l09.d.d(wceVar2);
                                i5 &= -57345;
                            }
                            if (i6 != 0) {
                                num3 = null;
                            } else {
                                num3 = num2;
                            }
                            if (i8 != 0) {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = 184;
                            } else {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = i9;
                            }
                        } else {
                            if ((i4 & 8) != 0) {
                                mx8 mx8Var5 = zfx.a;
                                jD = e19.d.d(wceVar2);
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                mx8 mx8Var6 = zfx.a;
                                jD2 = l09.d.d(wceVar2);
                                i5 &= -57345;
                            }
                            if (i6 != 0) {
                                num3 = null;
                            } else {
                                num3 = num2;
                            }
                            if (i8 != 0) {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = 184;
                            } else {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = i9;
                            }
                        }
                        wceVar2.x();
                        int i19 = i5 >> 3;
                        wceVar = wceVar2;
                        v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i19 & SyslogConstants.LOG_ALERT) | (i19 & 896) | (i19 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                        j5 = j6;
                        j4 = j7;
                        i11 = i12;
                        num2 = num4;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        j4 = jD2;
                        i11 = i9;
                        j5 = jD;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: hcf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                                return Unit.a;
                            }
                        };
                    }
                }
                i5 |= 196608;
                num2 = num;
                i8 = i4 & 64;
                if (i8 != 0) {
                    if ((1572864 & i3) == 0) {
                        i9 = i2;
                        if (wceVar2.f(i9)) {
                            i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((599187 & i5) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i5 & 1, z)) {
                        wceVar2.y0();
                        if ((i3 & 1) != 0) {
                            if ((i4 & 8) != 0) {
                                mx8 mx8Var7 = zfx.a;
                                jD = e19.d.d(wceVar2);
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                mx8 mx8Var8 = zfx.a;
                                jD2 = l09.d.d(wceVar2);
                                i5 &= -57345;
                            }
                            if (i6 != 0) {
                                num3 = null;
                            } else {
                                num3 = num2;
                            }
                            if (i8 != 0) {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = 184;
                            } else {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = i9;
                            }
                        } else {
                            if ((i4 & 8) != 0) {
                                mx8 mx8Var9 = zfx.a;
                                jD = e19.d.d(wceVar2);
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                mx8 mx8Var10 = zfx.a;
                                jD2 = l09.d.d(wceVar2);
                                i5 &= -57345;
                            }
                            if (i6 != 0) {
                                num3 = null;
                            } else {
                                num3 = num2;
                            }
                            if (i8 != 0) {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = 184;
                            } else {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = i9;
                            }
                        }
                        wceVar2.x();
                        int i110 = i5 >> 3;
                        wceVar = wceVar2;
                        v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i110 & SyslogConstants.LOG_ALERT) | (i110 & 896) | (i110 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                        j5 = j6;
                        j4 = j7;
                        i11 = i12;
                        num2 = num4;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        j4 = jD2;
                        i11 = i9;
                        j5 = jD;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: hcf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                                return Unit.a;
                            }
                        };
                    }
                }
                i5 |= 1572864;
                i9 = i2;
                if ((599187 & i5) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i5 & 1, z)) {
                    wceVar2.y0();
                    if ((i3 & 1) != 0) {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var11 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var12 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    } else {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var13 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var14 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    }
                    wceVar2.x();
                    int i111 = i5 >> 3;
                    wceVar = wceVar2;
                    v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i111 & SyslogConstants.LOG_ALERT) | (i111 & 896) | (i111 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                    j5 = j6;
                    j4 = j7;
                    i11 = i12;
                    num2 = num4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    j4 = jD2;
                    i11 = i9;
                    j5 = jD;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: hcf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            jD2 = j3;
            i5 = i15 | i16;
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((196608 & i3) == 0) {
                    num2 = num;
                    if (wceVar2.h(num2)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 64;
                if (i8 != 0) {
                    if ((1572864 & i3) == 0) {
                        i9 = i2;
                        if (wceVar2.f(i9)) {
                            i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((599187 & i5) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i5 & 1, z)) {
                        wceVar2.y0();
                        if ((i3 & 1) != 0) {
                            if ((i4 & 8) != 0) {
                                mx8 mx8Var15 = zfx.a;
                                jD = e19.d.d(wceVar2);
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                mx8 mx8Var16 = zfx.a;
                                jD2 = l09.d.d(wceVar2);
                                i5 &= -57345;
                            }
                            if (i6 != 0) {
                                num3 = null;
                            } else {
                                num3 = num2;
                            }
                            if (i8 != 0) {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = 184;
                            } else {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = i9;
                            }
                        } else {
                            if ((i4 & 8) != 0) {
                                mx8 mx8Var17 = zfx.a;
                                jD = e19.d.d(wceVar2);
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                mx8 mx8Var18 = zfx.a;
                                jD2 = l09.d.d(wceVar2);
                                i5 &= -57345;
                            }
                            if (i6 != 0) {
                                num3 = null;
                            } else {
                                num3 = num2;
                            }
                            if (i8 != 0) {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = 184;
                            } else {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = i9;
                            }
                        }
                        wceVar2.x();
                        int i112 = i5 >> 3;
                        wceVar = wceVar2;
                        v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i112 & SyslogConstants.LOG_ALERT) | (i112 & 896) | (i112 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                        j5 = j6;
                        j4 = j7;
                        i11 = i12;
                        num2 = num4;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        j4 = jD2;
                        i11 = i9;
                        j5 = jD;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: hcf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                                return Unit.a;
                            }
                        };
                    }
                }
                i5 |= 1572864;
                i9 = i2;
                if ((599187 & i5) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i5 & 1, z)) {
                    wceVar2.y0();
                    if ((i3 & 1) != 0) {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var19 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var110 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    } else {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var111 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var112 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    }
                    wceVar2.x();
                    int i113 = i5 >> 3;
                    wceVar = wceVar2;
                    v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i113 & SyslogConstants.LOG_ALERT) | (i113 & 896) | (i113 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                    j5 = j6;
                    j4 = j7;
                    i11 = i12;
                    num2 = num4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    j4 = jD2;
                    i11 = i9;
                    j5 = jD;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: hcf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 196608;
            num2 = num;
            i8 = i4 & 64;
            if (i8 != 0) {
                if ((1572864 & i3) == 0) {
                    i9 = i2;
                    if (wceVar2.f(i9)) {
                        i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i5 & 1, z)) {
                    wceVar2.y0();
                    if ((i3 & 1) != 0) {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var113 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var114 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    } else {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var115 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var116 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    }
                    wceVar2.x();
                    int i114 = i5 >> 3;
                    wceVar = wceVar2;
                    v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i114 & SyslogConstants.LOG_ALERT) | (i114 & 896) | (i114 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                    j5 = j6;
                    j4 = j7;
                    i11 = i12;
                    num2 = num4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    j4 = jD2;
                    i11 = i9;
                    j5 = jD;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: hcf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 1572864;
            i9 = i2;
            if ((599187 & i5) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i5 & 1, z)) {
                wceVar2.y0();
                if ((i3 & 1) != 0) {
                    if ((i4 & 8) != 0) {
                        mx8 mx8Var117 = zfx.a;
                        jD = e19.d.d(wceVar2);
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        mx8 mx8Var118 = zfx.a;
                        jD2 = l09.d.d(wceVar2);
                        i5 &= -57345;
                    }
                    if (i6 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i8 != 0) {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = 184;
                    } else {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = i9;
                    }
                } else {
                    if ((i4 & 8) != 0) {
                        mx8 mx8Var119 = zfx.a;
                        jD = e19.d.d(wceVar2);
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        mx8 mx8Var1110 = zfx.a;
                        jD2 = l09.d.d(wceVar2);
                        i5 &= -57345;
                    }
                    if (i6 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i8 != 0) {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = 184;
                    } else {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = i9;
                    }
                }
                wceVar2.x();
                int i115 = i5 >> 3;
                wceVar = wceVar2;
                v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i115 & SyslogConstants.LOG_ALERT) | (i115 & 896) | (i115 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                j5 = j6;
                j4 = j7;
                i11 = i12;
                num2 = num4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                j4 = jD2;
                i11 = i9;
                j5 = jD;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: hcf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        jD = j2;
        int i116 = i13 | i14;
        if ((i4 & 16) == 0) {
            jD2 = j3;
            if (wceVar2.g(jD2)) {
            }
            i5 = i116 | i16;
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((196608 & i3) == 0) {
                    num2 = num;
                    if (wceVar2.h(num2)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 64;
                if (i8 != 0) {
                    if ((1572864 & i3) == 0) {
                        i9 = i2;
                        if (wceVar2.f(i9)) {
                            i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((599187 & i5) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i5 & 1, z)) {
                        wceVar2.y0();
                        if ((i3 & 1) != 0) {
                            if ((i4 & 8) != 0) {
                                mx8 mx8Var1111 = zfx.a;
                                jD = e19.d.d(wceVar2);
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                mx8 mx8Var1112 = zfx.a;
                                jD2 = l09.d.d(wceVar2);
                                i5 &= -57345;
                            }
                            if (i6 != 0) {
                                num3 = null;
                            } else {
                                num3 = num2;
                            }
                            if (i8 != 0) {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = 184;
                            } else {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = i9;
                            }
                        } else {
                            if ((i4 & 8) != 0) {
                                mx8 mx8Var1113 = zfx.a;
                                jD = e19.d.d(wceVar2);
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                mx8 mx8Var1114 = zfx.a;
                                jD2 = l09.d.d(wceVar2);
                                i5 &= -57345;
                            }
                            if (i6 != 0) {
                                num3 = null;
                            } else {
                                num3 = num2;
                            }
                            if (i8 != 0) {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = 184;
                            } else {
                                j6 = jD;
                                j7 = jD2;
                                num4 = num3;
                                i12 = i9;
                            }
                        }
                        wceVar2.x();
                        int i117 = i5 >> 3;
                        wceVar = wceVar2;
                        v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i117 & SyslogConstants.LOG_ALERT) | (i117 & 896) | (i117 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                        j5 = j6;
                        j4 = j7;
                        i11 = i12;
                        num2 = num4;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        j4 = jD2;
                        i11 = i9;
                        j5 = jD;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: hcf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                                return Unit.a;
                            }
                        };
                    }
                }
                i5 |= 1572864;
                i9 = i2;
                if ((599187 & i5) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i5 & 1, z)) {
                    wceVar2.y0();
                    if ((i3 & 1) != 0) {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var1115 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var1116 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    } else {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var1117 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var1118 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    }
                    wceVar2.x();
                    int i118 = i5 >> 3;
                    wceVar = wceVar2;
                    v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i118 & SyslogConstants.LOG_ALERT) | (i118 & 896) | (i118 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                    j5 = j6;
                    j4 = j7;
                    i11 = i12;
                    num2 = num4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    j4 = jD2;
                    i11 = i9;
                    j5 = jD;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: hcf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 196608;
            num2 = num;
            i8 = i4 & 64;
            if (i8 != 0) {
                if ((1572864 & i3) == 0) {
                    i9 = i2;
                    if (wceVar2.f(i9)) {
                        i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i5 & 1, z)) {
                    wceVar2.y0();
                    if ((i3 & 1) != 0) {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var1119 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var11110 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    } else {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var11111 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var11112 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    }
                    wceVar2.x();
                    int i119 = i5 >> 3;
                    wceVar = wceVar2;
                    v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i119 & SyslogConstants.LOG_ALERT) | (i119 & 896) | (i119 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                    j5 = j6;
                    j4 = j7;
                    i11 = i12;
                    num2 = num4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    j4 = jD2;
                    i11 = i9;
                    j5 = jD;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: hcf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 1572864;
            i9 = i2;
            if ((599187 & i5) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i5 & 1, z)) {
                wceVar2.y0();
                if ((i3 & 1) != 0) {
                    if ((i4 & 8) != 0) {
                        mx8 mx8Var11113 = zfx.a;
                        jD = e19.d.d(wceVar2);
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        mx8 mx8Var11114 = zfx.a;
                        jD2 = l09.d.d(wceVar2);
                        i5 &= -57345;
                    }
                    if (i6 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i8 != 0) {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = 184;
                    } else {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = i9;
                    }
                } else {
                    if ((i4 & 8) != 0) {
                        mx8 mx8Var11115 = zfx.a;
                        jD = e19.d.d(wceVar2);
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        mx8 mx8Var11116 = zfx.a;
                        jD2 = l09.d.d(wceVar2);
                        i5 &= -57345;
                    }
                    if (i6 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i8 != 0) {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = 184;
                    } else {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = i9;
                    }
                }
                wceVar2.x();
                int i1110 = i5 >> 3;
                wceVar = wceVar2;
                v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i1110 & SyslogConstants.LOG_ALERT) | (i1110 & 896) | (i1110 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                j5 = j6;
                j4 = j7;
                i11 = i12;
                num2 = num4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                j4 = jD2;
                i11 = i9;
                j5 = jD;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: hcf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        jD2 = j3;
        i5 = i116 | i16;
        i6 = i4 & 32;
        if (i6 != 0) {
            if ((196608 & i3) == 0) {
                num2 = num;
                if (wceVar2.h(num2)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i5 |= i7;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                if ((1572864 & i3) == 0) {
                    i9 = i2;
                    if (wceVar2.f(i9)) {
                        i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i5 & 1, z)) {
                    wceVar2.y0();
                    if ((i3 & 1) != 0) {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var11117 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var11118 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    } else {
                        if ((i4 & 8) != 0) {
                            mx8 mx8Var11119 = zfx.a;
                            jD = e19.d.d(wceVar2);
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            mx8 mx8Var111110 = zfx.a;
                            jD2 = l09.d.d(wceVar2);
                            i5 &= -57345;
                        }
                        if (i6 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i8 != 0) {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = 184;
                        } else {
                            j6 = jD;
                            j7 = jD2;
                            num4 = num3;
                            i12 = i9;
                        }
                    }
                    wceVar2.x();
                    int i1111 = i5 >> 3;
                    wceVar = wceVar2;
                    v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i1111 & SyslogConstants.LOG_ALERT) | (i1111 & 896) | (i1111 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                    j5 = j6;
                    j4 = j7;
                    i11 = i12;
                    num2 = num4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    j4 = jD2;
                    i11 = i9;
                    j5 = jD;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: hcf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 1572864;
            i9 = i2;
            if ((599187 & i5) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i5 & 1, z)) {
                wceVar2.y0();
                if ((i3 & 1) != 0) {
                    if ((i4 & 8) != 0) {
                        mx8 mx8Var111111 = zfx.a;
                        jD = e19.d.d(wceVar2);
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        mx8 mx8Var111112 = zfx.a;
                        jD2 = l09.d.d(wceVar2);
                        i5 &= -57345;
                    }
                    if (i6 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i8 != 0) {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = 184;
                    } else {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = i9;
                    }
                } else {
                    if ((i4 & 8) != 0) {
                        mx8 mx8Var111113 = zfx.a;
                        jD = e19.d.d(wceVar2);
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        mx8 mx8Var111114 = zfx.a;
                        jD2 = l09.d.d(wceVar2);
                        i5 &= -57345;
                    }
                    if (i6 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i8 != 0) {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = 184;
                    } else {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = i9;
                    }
                }
                wceVar2.x();
                int i1112 = i5 >> 3;
                wceVar = wceVar2;
                v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i1112 & SyslogConstants.LOG_ALERT) | (i1112 & 896) | (i1112 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                j5 = j6;
                j4 = j7;
                i11 = i12;
                num2 = num4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                j4 = jD2;
                i11 = i9;
                j5 = jD;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: hcf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 196608;
        num2 = num;
        i8 = i4 & 64;
        if (i8 != 0) {
            if ((1572864 & i3) == 0) {
                i9 = i2;
                if (wceVar2.f(i9)) {
                    i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((599187 & i5) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i5 & 1, z)) {
                wceVar2.y0();
                if ((i3 & 1) != 0) {
                    if ((i4 & 8) != 0) {
                        mx8 mx8Var111115 = zfx.a;
                        jD = e19.d.d(wceVar2);
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        mx8 mx8Var111116 = zfx.a;
                        jD2 = l09.d.d(wceVar2);
                        i5 &= -57345;
                    }
                    if (i6 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i8 != 0) {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = 184;
                    } else {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = i9;
                    }
                } else {
                    if ((i4 & 8) != 0) {
                        mx8 mx8Var111117 = zfx.a;
                        jD = e19.d.d(wceVar2);
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        mx8 mx8Var111118 = zfx.a;
                        jD2 = l09.d.d(wceVar2);
                        i5 &= -57345;
                    }
                    if (i6 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i8 != 0) {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = 184;
                    } else {
                        j6 = jD;
                        j7 = jD2;
                        num4 = num3;
                        i12 = i9;
                    }
                }
                wceVar2.x();
                int i1113 = i5 >> 3;
                wceVar = wceVar2;
                v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i1113 & SyslogConstants.LOG_ALERT) | (i1113 & 896) | (i1113 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
                j5 = j6;
                j4 = j7;
                i11 = i12;
                num2 = num4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                j4 = jD2;
                i11 = i9;
                j5 = jD;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: hcf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 1572864;
        i9 = i2;
        if ((599187 & i5) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i5 & 1, z)) {
            wceVar2.y0();
            if ((i3 & 1) != 0) {
                if ((i4 & 8) != 0) {
                    mx8 mx8Var111119 = zfx.a;
                    jD = e19.d.d(wceVar2);
                    i5 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    mx8 mx8Var1111110 = zfx.a;
                    jD2 = l09.d.d(wceVar2);
                    i5 &= -57345;
                }
                if (i6 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i8 != 0) {
                    j6 = jD;
                    j7 = jD2;
                    num4 = num3;
                    i12 = 184;
                } else {
                    j6 = jD;
                    j7 = jD2;
                    num4 = num3;
                    i12 = i9;
                }
            } else {
                if ((i4 & 8) != 0) {
                    mx8 mx8Var1111111 = zfx.a;
                    jD = e19.d.d(wceVar2);
                    i5 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    mx8 mx8Var1111112 = zfx.a;
                    jD2 = l09.d.d(wceVar2);
                    i5 &= -57345;
                }
                if (i6 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i8 != 0) {
                    j6 = jD;
                    j7 = jD2;
                    num4 = num3;
                    i12 = 184;
                } else {
                    j6 = jD;
                    j7 = jD2;
                    num4 = num3;
                    i12 = i9;
                }
            }
            wceVar2.x();
            int i1114 = i5 >> 3;
            wceVar = wceVar2;
            v(str, mcfVar, j6, j7, i12, o7lVar, num4, wceVar, (i5 & 14) | (i1114 & SyslogConstants.LOG_ALERT) | (i1114 & 896) | (i1114 & 7168) | (57344 & (i5 >> 6)) | ((i5 << 12) & 458752) | ((i5 << 3) & 3670016));
            j5 = j6;
            j4 = j7;
            i11 = i12;
            num2 = num4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            j4 = jD2;
            i11 = i9;
            j5 = jD;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: hcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    eg4.l(str, o7lVar, mcfVar, j5, j4, num2, i11, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:178:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:179:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:181:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:189:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:193:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:197:0x0424  */
    /* JADX WARN: Code duplicated, block: B:198:0x0431  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v78, types: [boolean, int] */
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
    public static final void m(prg prgVar, Function0 function0, pog pogVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        final prg prgVar2;
        o7l o7lVar2;
        wce wceVar;
        Object ep5Var;
        int i4;
        int i5;
        int i6;
        sog sogVar;
        sog sogVar2;
        boolean z;
        wce wceVar2;
        boolean z2;
        int i7;
        boolean z3;
        boolean z4;
        Object obj;
        boolean z5;
        Object objO0;
        ?? r0;
        wce wceVar3;
        int i8;
        sog sogVar3;
        sog sogVar4;
        final pog pogVar2 = pogVar;
        String str = prgVar.a;
        function0.getClass();
        pogVar2.getClass();
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(-974657398);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar4.h(prgVar) : wceVar4.j(prgVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar4.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar4.h(pogVar2) : wceVar4.j(pogVar2) ? 256 : 128;
        }
        int i9 = i3 | 3072;
        if (wceVar4.t0(i9 & 1, (i9 & 1171) != 1170)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar4, 3);
            frg frgVar = prgVar.n;
            boolean z6 = prgVar.h;
            String str2 = prgVar.m;
            String str3 = prgVar.j;
            String str4 = prgVar.b;
            String str5 = prgVar.c;
            boolean zH = wceVar4.h(str) | wceVar4.h(str5) | wceVar4.h(str4);
            Object objO1 = wceVar4.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO1 == pk5Var) {
                if (str5 != null) {
                    objO1 = new jpf(str5, str);
                } else {
                    objO1 = str != null ? new ipf(str, str4) : null;
                }
                wceVar4.R0(objO1);
            }
            kpf kpfVar = (kpf) objO1;
            boolean z7 = kpfVar != null;
            tfg tfgVar = prgVar.d;
            Boolean boolValueOf = Boolean.valueOf(z7);
            int i10 = i9 & 896;
            boolean zH2 = wceVar4.h(e1iVarA) | (i10 == 256 || ((i9 & 512) != 0 && wceVar4.j(pogVar2)));
            int i11 = i9 & 14;
            boolean zI = (i11 == 4 || ((i9 & 8) != 0 && wceVar4.j(prgVar))) | zH2 | wceVar4.i(z7);
            Object objO2 = wceVar4.o0();
            if (zI || objO2 == pk5Var) {
                i4 = i10;
                i5 = i11;
                ep5Var = new ep5(e1iVarA, pogVar2, prgVar, z7, (Continuation) null);
                e1iVarA = e1iVarA;
                wceVar4.R0(ep5Var);
            } else {
                i4 = i10;
                i5 = i11;
                ep5Var = objO2;
            }
            isg.l(e1iVarA, tfgVar, boolValueOf, (Function2) ep5Var, wceVar4);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, py8.d.d(wceVar4), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar4.T);
            q2q q2qVarP = wceVar4.p();
            o7l o7lVarF = e78.F(wceVar4, o7lVarN);
            jk5.j0.getClass();
            Function0 function1 = ik5.b;
            wceVar4.J0();
            if (wceVar4.S) {
                wceVar4.o(function1);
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
            e1i e1iVar = e1iVarA;
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar4, o7lVarF, wa1Var4);
            if (kpfVar != null) {
                wceVar4.F0(-2104029889);
                p(kpfVar, prgVar, pogVar, e1iVar, phw.d(l7lVar, 1.0f), wceVar4, ((i9 << 3) & SyslogConstants.LOG_ALERT) | 24640 | i4);
                if (str3 != null) {
                    i8 = i4;
                    sogVar3 = new sog(0, pogVar, pog.class, "onShareClick", "onShareClick()V", 0, (byte) 14);
                } else {
                    i8 = i4;
                    sogVar3 = null;
                }
                if (str2 != null) {
                    sogVar4 = new sog(0, pogVar, pog.class, "onMoreInfoClick", "onMoreInfoClick()V", 0, HttpConstants.CR);
                } else {
                    sogVar4 = null;
                }
                tb20.j(function0, sogVar3, sogVar4, o41.Y(fk3.a.a(l7lVar, jy9.d)), wceVar4, (i9 >> 3) & 14);
                z = false;
                wceVar4.w(false);
                pogVar2 = pogVar;
                wceVar2 = wceVar4;
                i6 = i8;
                prgVar2 = prgVar;
            } else {
                i6 = i4;
                wceVar4.F0(-2103354895);
                o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
                pk5Var = pk5Var;
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar4, 0);
                int iHashCode2 = Long.hashCode(wceVar4.T);
                q2q q2qVarP2 = wceVar4.p();
                o7l o7lVarF2 = e78.F(wceVar4, o7lVarD2);
                wceVar4.J0();
                if (wceVar4.S) {
                    wceVar4.o(function1);
                } else {
                    wceVar4.U0();
                }
                h7z.f(wceVar4, x05VarA, wa1Var);
                h7z.f(wceVar4, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar4, wa1Var3, wceVar4, qa0Var);
                h7z.f(wceVar4, o7lVarF2, wa1Var4);
                if (str3 != null) {
                    sogVar = new sog(0, pogVar, pog.class, "onShareClick", "onShareClick()V", 0, (byte) 14);
                } else {
                    sogVar = null;
                }
                if (str2 != null) {
                    sogVar2 = new sog(0, pogVar, pog.class, "onMoreInfoClick", "onMoreInfoClick()V", 0, HttpConstants.CR);
                } else {
                    sogVar2 = null;
                }
                tb20.j(function0, sogVar, sogVar2, o41.Y(l7lVar), wceVar4, (i9 >> 3) & 14);
                pogVar2 = pogVar;
                p(null, prgVar, pogVar2, e1iVar, phd.b(1.0f, phw.e(l7lVar, 1.0f), true), wceVar4, ((i9 << 3) & SyslogConstants.LOG_ALERT) | 70 | i6);
                prgVar2 = prgVar;
                wce wceVar5 = wceVar4;
                wceVar5.w(true);
                z = false;
                wceVar5.w(false);
                wceVar2 = wceVar5;
            }
            zqg zqgVar = prgVar2.g;
            if (zqgVar != null) {
                if (zqgVar instanceof wqg) {
                    wceVar2.F0(-1176200760);
                    wceVar2.w(z);
                    Unit unit = Unit.a;
                } else {
                    if (!(zqgVar instanceof xqg)) {
                        int i12 = i5;
                        if (zqgVar instanceof vqg) {
                            wceVar2.F0(-2101975705);
                            boolean z8 = (i6 == 256 || ((i9 & 512) != 0 && wceVar2.j(pogVar2))) | (i12 == 4 || ((i9 & 8) != 0 && wceVar2.j(prgVar2)));
                            Object objO3 = wceVar2.o0();
                            Object obj2 = objO3;
                            if (z8 || objO3 == pk5Var) {
                                final byte b2 = 1;
                                Object obj3 = new Function0() { // from class: fpg
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() throws Exception {
                                        byte b3 = b2;
                                        prg prgVar3 = prgVar2;
                                        pog pogVar3 = pogVar2;
                                        switch (b3) {
                                            case 0:
                                                List list = ((xqg) prgVar3.g).a;
                                                uqg uqgVar = (uqg) pogVar3;
                                                uqgVar.getClass();
                                                list.getClass();
                                                Object value = uqgVar.n.b.getValue();
                                                Continuation continuation = null;
                                                prg prgVar4 = value instanceof prg ? (prg) value : null;
                                                if (prgVar4 != null) {
                                                    ps00 ps00Var = uqgVar.r;
                                                    String strE6 = uqgVar.E6();
                                                    String strF6 = uqgVar.F6();
                                                    ps00Var.getClass();
                                                    strE6.getClass();
                                                    ofy ofyVar = (ofy) ps00Var.c;
                                                    caz cazVar = (caz) ps00Var.e;
                                                    ofyVar.f(cazVar);
                                                    try {
                                                        new laz(ofyVar, cazVar).a(new tz0(new cju(strF6, ik0.Unknown, (am0) ps00Var.k, strE6, ur0.InspirationalListPage)));
                                                        ofyVar.c(cazVar);
                                                        ln1.f0(a930.G(uqgVar), null, null, new tqg(uqgVar, list, prgVar4, continuation, (byte) 0), 3);
                                                    } catch (Exception e2) {
                                                        ofyVar.e(cazVar);
                                                        throw e2;
                                                    }
                                                }
                                                return Unit.a;
                                            default:
                                                long j2 = ((vqg) prgVar3.g).a;
                                                uqg uqgVar2 = (uqg) pogVar3;
                                                uqgVar2.getClass();
                                                ln1.f0(a930.G(uqgVar2), null, null, new sqg(uqgVar2, j2, null, (byte) 0), 3);
                                                return Unit.a;
                                        }
                                    }
                                };
                                wceVar2.R0(obj3);
                                obj2 = obj3;
                            }
                            q(r21, (Function0) obj2, wceVar2, 6);
                            wceVar2.w(false);
                            Unit unit2 = Unit.a;
                        } else if (zqgVar instanceof yqg) {
                            wceVar2.F0(-2101547874);
                            boolean z9 = i6 == 256 || ((i9 & 512) != 0 && wceVar2.j(pogVar2));
                            Object objO4 = wceVar2.o0();
                            if (z9 || objO4 == pk5Var) {
                                i7 = 6;
                                Object sogVar5 = new sog(0, pogVar2, pog.class, "onShareChallengeAchievementClick", "onShareChallengeAchievementClick()V", 0, (byte) 1);
                                wceVar2.R0(sogVar5);
                                objO4 = sogVar5;
                            } else {
                                i7 = 6;
                            }
                            u((Function0) ((dfh) objO4), wceVar2, i7);
                            z3 = false;
                            wceVar2.w(false);
                            Unit unit3 = Unit.a;
                        } else {
                            z2 = false;
                        }
                        if (r18 != 0) {
                            if (r18 instanceof arg) {
                                wceVar2.F0(-1176161272);
                                wceVar2.w(z3);
                                wceVar3 = wceVar2;
                                r0 = z3;
                            } else if (r18 instanceof erg) {
                                wceVar2.F0(-2101173797);
                                erg ergVar = (erg) frgVar;
                                if (i6 != 256 || ((i9 & 512) != 0 && wceVar2.j(pogVar2))) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                objO0 = wceVar2.o0();
                                if (z5 || objO0 == pk5Var) {
                                    Object sogVar6 = new sog(0, pogVar2, pog.class, "onMoreInfoDismiss", "onMoreInfoDismiss()V", 0, (byte) 2);
                                    wceVar2.R0(sogVar6);
                                    objO0 = sogVar6;
                                }
                                pogVar2 = pogVar;
                                wce wceVar6 = wceVar2;
                                zvz.n(ergVar, (Function0) ((dfh) objO0), pogVar2, null, wceVar6, 8 | i6);
                                wce wceVar7 = wceVar6;
                                r0 = 0;
                                wceVar7.w(false);
                                wceVar3 = wceVar7;
                            }
                            if (prgVar2.i) {
                                wceVar3.F0(-2100875050);
                                r(wceVar3, r0);
                                wceVar3.w(r0);
                            } else {
                                wceVar3.F0(-2100836610);
                                wceVar3.w(r0);
                            }
                            o(prgVar2.f, pogVar2, wceVar3, (i9 >> 3) & SyslogConstants.LOG_ALERT);
                            n(prgVar2.e, pogVar2, wceVar3, i7 | i6);
                            wceVar3.w(true);
                            o7lVar2 = l7lVar;
                            wceVar = wceVar3;
                        }
                        throw yjx.p(wceVar2, -1176164461, false);
                    }
                    wceVar2.F0(-2102391539);
                    boolean z10 = (i6 == 256 || ((i9 & 512) != 0 && wceVar2.j(pogVar2))) | (i5 == 4 || ((i9 & 8) != 0 && wceVar2.j(prgVar2)));
                    Object objO5 = wceVar2.o0();
                    if (z10 || objO5 == pk5Var) {
                        z4 = false;
                        final boolean z11 = false ? 1 : 0;
                        Object obj4 = new Function0() { // from class: fpg
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() throws Exception {
                                byte b3 = z11;
                                prg prgVar3 = prgVar2;
                                pog pogVar3 = pogVar2;
                                switch (b3) {
                                    case 0:
                                        List list = ((xqg) prgVar3.g).a;
                                        uqg uqgVar = (uqg) pogVar3;
                                        uqgVar.getClass();
                                        list.getClass();
                                        Object value = uqgVar.n.b.getValue();
                                        Continuation continuation = null;
                                        prg prgVar4 = value instanceof prg ? (prg) value : null;
                                        if (prgVar4 != null) {
                                            ps00 ps00Var = uqgVar.r;
                                            String strE6 = uqgVar.E6();
                                            String strF6 = uqgVar.F6();
                                            ps00Var.getClass();
                                            strE6.getClass();
                                            ofy ofyVar = (ofy) ps00Var.c;
                                            caz cazVar = (caz) ps00Var.e;
                                            ofyVar.f(cazVar);
                                            try {
                                                new laz(ofyVar, cazVar).a(new tz0(new cju(strF6, ik0.Unknown, (am0) ps00Var.k, strE6, ur0.InspirationalListPage)));
                                                ofyVar.c(cazVar);
                                                ln1.f0(a930.G(uqgVar), null, null, new tqg(uqgVar, list, prgVar4, continuation, (byte) 0), 3);
                                            } catch (Exception e2) {
                                                ofyVar.e(cazVar);
                                                throw e2;
                                            }
                                        }
                                        return Unit.a;
                                    default:
                                        long j2 = ((vqg) prgVar3.g).a;
                                        uqg uqgVar2 = (uqg) pogVar3;
                                        uqgVar2.getClass();
                                        ln1.f0(a930.G(uqgVar2), null, null, new sqg(uqgVar2, j2, null, (byte) 0), 3);
                                        return Unit.a;
                                }
                            }
                        };
                        wceVar2.R0(obj4);
                        obj = obj4;
                    } else {
                        z4 = false;
                        obj = objO5;
                    }
                    t(z6, (Function0) obj, wceVar2, 6);
                    wceVar2.w(z4);
                    Unit unit4 = Unit.a;
                }
                i7 = 6;
                z3 = false;
                if (r18 != 0) {
                    if (r18 instanceof arg) {
                        wceVar2.F0(-1176161272);
                        wceVar2.w(z3);
                        wceVar3 = wceVar2;
                        r0 = z3;
                    } else if (r18 instanceof erg) {
                        wceVar2.F0(-2101173797);
                        erg ergVar2 = (erg) frgVar;
                        if (i6 != 256) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        objO0 = wceVar2.o0();
                        if (z5) {
                            Object sogVar7 = new sog(0, pogVar2, pog.class, "onMoreInfoDismiss", "onMoreInfoDismiss()V", 0, (byte) 2);
                            wceVar2.R0(sogVar7);
                            objO0 = sogVar7;
                        } else {
                            Object sogVar8 = new sog(0, pogVar2, pog.class, "onMoreInfoDismiss", "onMoreInfoDismiss()V", 0, (byte) 2);
                            wceVar2.R0(sogVar8);
                            objO0 = sogVar8;
                        }
                        pogVar2 = pogVar;
                        wce wceVar8 = wceVar2;
                        zvz.n(ergVar2, (Function0) ((dfh) objO0), pogVar2, null, wceVar8, 8 | i6);
                        wce wceVar9 = wceVar8;
                        r0 = 0;
                        wceVar9.w(false);
                        wceVar3 = wceVar9;
                    }
                    if (prgVar2.i) {
                        wceVar3.F0(-2100875050);
                        r(wceVar3, r0);
                        wceVar3.w(r0);
                    } else {
                        wceVar3.F0(-2100836610);
                        wceVar3.w(r0);
                    }
                    o(prgVar2.f, pogVar2, wceVar3, (i9 >> 3) & SyslogConstants.LOG_ALERT);
                    n(prgVar2.e, pogVar2, wceVar3, i7 | i6);
                    wceVar3.w(true);
                    o7lVar2 = l7lVar;
                    wceVar = wceVar3;
                }
                throw yjx.p(wceVar2, -1176164461, false);
            }
            z2 = z;
            throw yjx.p(wceVar2, -1176203064, z2);
        }
        prgVar2 = prgVar;
        wce wceVar10 = wceVar4;
        wceVar10.w0();
        o7lVar2 = o7lVar;
        wceVar = wceVar10;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) prgVar2, (Object) function0, (Object) pogVar2, (Object) o7lVar2, i2, (byte) 3);
        }
    }

    public static final void n(xrg xrgVar, pog pogVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        bpy bpyVar;
        int i4;
        pk5 pk5Var;
        e3o e3oVar = e3o.u;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-316901003);
        int i5 = i2 & 6;
        fk3 fk3Var = fk3.a;
        if (i5 == 0) {
            i3 = (wceVar2.h(fk3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(xrgVar) : wceVar2.j(xrgVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar2.h(pogVar) : wceVar2.j(pogVar) ? 256 : 128;
        }
        int i6 = i3;
        if (wceVar2.t0(i6 & 1, (i6 & 147) != 146)) {
            o7l o7lVarO = o41.O(fk3Var.a(l7l.b, jy9.j));
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarO, y29.G, y29.I);
            boolean z = xrgVar instanceof vrg;
            pk5 pk5Var2 = qk5.a;
            if (z) {
                bpy bpyVarH = yjx.h(-459201088, R.string.saved_as_new_list_toast_text, wceVar2);
                bpy bpyVar2 = new bpy(R.string.saved_as_new_list_toast_cta_text);
                int i7 = i6 & 896;
                boolean z2 = i7 == 256 || ((i6 & 512) != 0 && wceVar2.j(pogVar));
                Object objO0 = wceVar2.o0();
                if (z2 || objO0 == pk5Var2) {
                    bpyVar = bpyVar2;
                    i4 = i7;
                    pk5Var = pk5Var2;
                    sog sogVar = new sog(0, pogVar, pog.class, "onCopySuccessToastCtaClick", "onCopySuccessToastCtaClick()V", 0, (byte) 3);
                    wceVar2.R0(sogVar);
                    objO0 = sogVar;
                } else {
                    bpyVar = bpyVar2;
                    pk5Var = pk5Var2;
                    i4 = i7;
                }
                dfh dfhVar = (dfh) objO0;
                c39 c39Var = c39.SHORT;
                boolean z3 = i4 == 256 || ((i6 & 512) != 0 && wceVar2.j(pogVar));
                Object objO1 = wceVar2.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new sog(0, pogVar, pog.class, "onDismissToast", "onDismissToast()V", 0, (byte) 4);
                    wceVar2.R0(objO1);
                }
                e3oVar.g(bpyVarH, (Function0) ((dfh) objO1), o7lVarG0, c39Var, null, null, bpyVar, null, null, (Function0) dfhVar, null, false, wceVar2, 3072, 0, 3504);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                if (xrgVar instanceof trg) {
                    wceVar.F0(400842041);
                    c8j.y(szr.K(708405487, wceVar, new zfc(xrgVar, pogVar, o7lVarG0, HttpConstants.CR)), wceVar, 6);
                    wceVar.w(false);
                } else if (xrgVar instanceof urg) {
                    wceVar.F0(-458424352);
                    bpy bpyVar3 = new bpy(((urg) xrgVar).a);
                    boolean z4 = (i6 & 896) == 256 || ((i6 & 512) != 0 && wceVar.j(pogVar));
                    Object objO2 = wceVar.o0();
                    if (z4 || objO2 == pk5Var2) {
                        sog sogVar2 = new sog(0, pogVar, pog.class, "onDismissToast", "onDismissToast()V", 0, (byte) 6);
                        wceVar.R0(sogVar2);
                        objO2 = sogVar2;
                    }
                    e3oVar.f(bpyVar3, (Function0) ((dfh) objO2), o7lVarG0, c39.SHORT, null, null, null, null, null, null, null, false, wceVar, 3072, 0, 4080);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    if (!Intrinsics.f(xrgVar, wrg.a)) {
                        throw yjx.p(wceVar, 400826534, false);
                    }
                    wceVar.F0(400862457);
                    wceVar.w(false);
                }
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(xrgVar, pogVar, i2, (byte) 5);
        }
    }

    public static final void o(lrg lrgVar, pog pogVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-110078741);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(lrgVar) : wceVar.j(lrgVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar.h(pogVar) : wceVar.j(pogVar) ? 32 : 16;
        }
        byte b2 = 1;
        byte b3 = 6;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            if (lrgVar != null) {
                if (lrgVar instanceof jrg) {
                    wceVar.F0(1588522034);
                    c8j.y(szr.K(-507447762, wceVar, new gpg(pogVar, lrgVar, b2)), wceVar, 6);
                    wceVar.w(false);
                } else if (lrgVar instanceof krg) {
                    wceVar.F0(1588561103);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, 1588518639, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(lrgVar, pogVar, i2, b3);
        }
    }

    public static final void p(kpf kpfVar, prg prgVar, pog pogVar, e1i e1iVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(771854488);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar2.h(kpfVar) : wceVar2.j(kpfVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(prgVar) : wceVar2.j(prgVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar2.h(pogVar) : wceVar2.j(pogVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(e1iVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            o7lVar2 = o7lVar;
            i3 |= wceVar2.h(o7lVar2) ? 16384 : 8192;
        } else {
            o7lVar2 = o7lVar;
        }
        int i4 = i3;
        if (wceVar2.t0(i4 & 1, (i4 & 9363) != 9362)) {
            o7l o7lVarO = o41.O(o7lVar2);
            boolean z = ((i4 & 14) == 4 || ((i4 & 8) != 0 && wceVar2.j(kpfVar))) | ((i4 & SyslogConstants.LOG_ALERT) == 32 || ((i4 & 64) != 0 && wceVar2.j(prgVar))) | ((i4 & 896) == 256 || ((i4 & 512) != 0 && wceVar2.j(pogVar))) | ((i4 & 7168) == 2048);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                ai aiVar = new ai((Object) kpfVar, (Object) prgVar, (Object) pogVar, (Object) e1iVar, (byte) 20);
                wceVar2.R0(aiVar);
                objO0 = aiVar;
            }
            wceVar = wceVar2;
            p45.d(o7lVarO, e1iVar, null, null, null, null, false, null, (Function1) objO0, wceVar, (i4 >> 6) & SyslogConstants.LOG_ALERT, 508);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) kpfVar, (Object) prgVar, (Object) pogVar, (Object) e1iVar, (Object) o7lVar, i2, (byte) 19);
        }
    }

    public static final void q(boolean z, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(462379770);
        int i3 = (wceVar.i(z) ? 32 : 16) | i2 | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            c8j.y(szr.K(-2008916705, wceVar, new cq5(function0, z, (byte) 4)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cq5(z, function0, i2, (byte) 5);
        }
    }

    public static final void r(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1115030580);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            ka3 ka3Var = jy9.g;
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            Unit unit = Unit.a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = es6.g;
                wceVar.R0(objO0);
            }
            o7l o7lVarA = owx.a(o7lVarD, unit, (PointerInputEventHandler) objO0);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarA);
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
            hct hctVar = hct.k;
            mx8 mx8Var = zfx.a;
            hctVar.g(0, 2, wceVar, null, l29.d);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i2, b2);
        }
    }

    public static final void s(ebi ebiVar, o1a o1aVar, f3a f3aVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1995677019);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar2.h(ebiVar) : wceVar2.j(ebiVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(o1aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(f3aVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        int i4 = 0;
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar2.F0(2025431808);
            tfg tfgVar = f3aVar.a;
            tfg tfgVar2 = f3aVar.c;
            List list = tfgVar.b;
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((e3a) it.next()).d.a(wceVar2, 0));
            }
            wceVar2.w(false);
            boolean zH = wceVar2.h(tfgVar);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        iz4.p();
                        throw null;
                    }
                    e3a e3aVar = (e3a) next;
                    float f2 = f3aVar.e ? 1.0f : e3aVar.g;
                    tfg tfgVarG = isg.G(new hbi(e3aVar.b, e3aVar.c));
                    long jC = vz4.c(((vz4) arrayList.get(i4)).a, f2);
                    ufx ufxVar = e3aVar.f;
                    mx8 mx8Var = zfx.a;
                    arrayList2.add(new nbi(tfgVarG, jC, new rai(ufxVar, py8.d, f2)));
                    arrayList = arrayList;
                    it2 = it2;
                    i4 = i5;
                }
                objO0 = isg.c0(arrayList2);
                wceVar2.R0(objO0);
            }
            tfg tfgVar3 = (tfg) objO0;
            boolean zH2 = wceVar2.h(tfgVar2);
            Object objO1 = wceVar2.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new lai(tfgVar2);
                wceVar2.R0(objO1);
            }
            lai laiVar = (lai) objO1;
            e3o e3oVar = e3o.i;
            tfg tfgVar4 = o1aVar.c;
            mx8 mx8Var2 = zfx.a;
            l29 l29Var = l29.d;
            wceVar = wceVar2;
            e3oVar.B(tfgVar4, new hai(l29Var, null, null, new tai(4.0f, 2.0f), new rai(l29Var, m29.d, 1.0f), 0.0f, null, null, null, 4070), phw.g(phw.e(o7lVar, 1.0f), 128.0f), tfgVar3, f3aVar.d, laiVar, o1aVar.f, null, o1aVar.h, o1aVar.g, null, ebiVar.a, wceVar, 0, 1152);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) ebiVar, (Object) o1aVar, (Object) f3aVar, (Object) o7lVar, i2, (byte) 10);
        }
    }

    public static final void t(boolean z, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-305679114);
        int i3 = (wceVar.i(z) ? 32 : 16) | i2 | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.save_to_lists_button_text);
            bpy bpyVar2 = new bpy(R.string.save_to_lists_button_text);
            o7l o7lVarO = o41.O(phw.e(fk3.a.a(l7l.b, jy9.j), 1.0f));
            zfx.b.getClass();
            jy9Var.E(bpyVar, bpyVar2, function0, ut3.G0(o7lVarO, y29.G, y29.C), null, false, z, null, null, 0, 0, wceVar, (i3 & 896) | ((i3 << 15) & 3670016), 4016);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cq5(z, function0, i2, (byte) 6);
        }
    }

    public static final void u(Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-211623388);
        byte b2 = 16;
        int i3 = (wceVar.j(function0) ? 32 : 16) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            c8j.y(szr.K(-322025015, wceVar, new zw(function0, b2)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function0, i2, (byte) 17);
        }
    }

    public static final void v(final String str, final mcf mcfVar, final long j2, final long j3, final int i2, final o7l o7lVar, final Integer num, rk5 rk5Var, final int i3) {
        int i4;
        int i5;
        o7l o7lVar2;
        Integer num2;
        String str2;
        long j4;
        wce wceVar;
        Object obj;
        int i6;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1407316311);
        if ((i3 & 6) == 0) {
            i4 = (wceVar2.h(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar2.f(mcfVar.ordinal()) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar2.g(j2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar2.g(j3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 = i2;
            i4 |= wceVar2.f(i5) ? 16384 : 8192;
        } else {
            i5 = i2;
        }
        if ((196608 & i3) == 0) {
            o7lVar2 = o7lVar;
            i4 |= wceVar2.h(o7lVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            o7lVar2 = o7lVar;
        }
        if ((1572864 & i3) == 0) {
            num2 = num;
            i4 |= wceVar2.h(num2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            num2 = num;
        }
        if (wceVar2.t0(i4 & 1, (i4 & 599187) != 599186)) {
            int i7 = i4 & 14;
            int i8 = i4 & 896;
            boolean z = ((i4 & SyslogConstants.LOG_ALERT) == 32) | (i7 == 4) | (i8 == 256) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384) | ((3670016 & i4) == 1048576);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                final Integer num3 = num2;
                i6 = i4;
                final int i9 = i5;
                obj = new Function1() { // from class: fcf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Context context = (Context) obj2;
                        context.getClass();
                        TextView textView = new TextView(context);
                        textView.setText(sm30.G(uq50.g0(j2), str));
                        textView.setTextAppearance(mcfVar.getTextStyleId());
                        textView.setTextColor(r05.d(uq50.g0(j3), i9));
                        textView.setClipToOutline(true);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        Integer num4 = num3;
                        if (num4 != null) {
                            textView.setMaxLines(num4.intValue());
                            return textView;
                        }
                        textView.addOnLayoutChangeListener(new xg3(textView, (byte) 2));
                        return textView;
                    }
                };
                wceVar2.R0(obj);
            } else {
                i6 = i4;
                obj = objO0;
            }
            Function1 function1 = (Function1) obj;
            boolean z2 = (i7 == 4) | (i8 == 256);
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new n58(str, j2);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            szr.b(function1, o7lVar2, (Function1) objO1, wceVar, (i6 >> 12) & SyslogConstants.LOG_ALERT, 0);
        } else {
            str2 = str;
            j4 = j2;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final String str3 = str2;
            final long j5 = j4;
            f6sVarE.d = new Function2() { // from class: gcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    eg4.v(str3, mcfVar, j5, j3, i2, o7lVar, num, (rk5) obj2, p45.i0(i3 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void w(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1230085241);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, wa1Var);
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
            float f2 = y29.C;
            l7l l7lVar = l7l.b;
            jy9Var.F(phw.n(l7lVar, 64.0f), f2, false, wceVar, 6, 4);
            e78.d(wceVar, phw.r(l7lVar, y29.D));
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            float f3 = y29.A;
            jy9Var.F(phw.g(phw.e(l7lVar, 0.8f), 20.0f), f3, false, wceVar, 6, 4);
            jy9Var.F(phw.g(phw.e(l7lVar, 0.5f), 16.0f), f3, false, wceVar, 6, 4);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i2, b2);
        }
    }

    public static final Object x(lpi lpiVar, yk6 yk6Var) throws Throwable {
        try {
            if (lpiVar.isDone()) {
                return pgj.I(lpiVar);
            }
            d74 d74Var = new d74(1, ozg.b(yk6Var));
            d74Var.q();
            lpiVar.k(new a6e(lpiVar, d74Var, (byte) 12), ng9.INSTANCE);
            d74Var.i(new c1(lpiVar, (byte) 20));
            Object objO = d74Var.o();
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            return objO;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            cause.getClass();
            throw cause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x021f  */
    public static void y(ac3 ac3Var, kta ktaVar, jf20 jf20Var, int i2, ak3 ak3Var) throws WriterException {
        int i3;
        boolean zD;
        int i4;
        int i5;
        int i6;
        int i7;
        byte[][] bArr = (byte[][]) ak3Var.e;
        int i8 = ak3Var.c;
        int i9 = ak3Var.d;
        for (byte[] bArr2 : bArr) {
            Arrays.fill(bArr2, (byte) -1);
        }
        int length = l[0].length;
        E(0, 0, ak3Var);
        int i10 = i8 - length;
        E(i10, 0, ak3Var);
        E(0, i10, ak3Var);
        D(0, 7, ak3Var);
        int i11 = i8 - 8;
        D(i11, 7, ak3Var);
        D(0, i11, ak3Var);
        F(7, 0, ak3Var);
        int i12 = i9 - 8;
        F(i12, 0, ak3Var);
        int i13 = i9 - 7;
        F(7, i13, ak3Var);
        if (ak3Var.p(8, i12) == 0) {
            throw new WriterException();
        }
        ak3Var.u(8, i12, 1);
        byte b2 = jf20Var.a;
        int i14 = 5;
        if (b2 < 2) {
            i3 = 0;
        } else {
            int[] iArr = n[b2 - 1];
            i3 = 0;
            int length2 = iArr.length;
            int i15 = 0;
            while (i15 < length2) {
                int i16 = iArr[i15];
                if (i16 >= 0) {
                    int length3 = iArr.length;
                    int i17 = 0;
                    while (i17 < length3) {
                        int i18 = iArr[i17];
                        if (i18 >= 0 && O(ak3Var.p(i18, i16))) {
                            int i19 = i18 - 2;
                            int i20 = i16 - 2;
                            int i21 = 0;
                            while (i21 < i14) {
                                int[] iArr2 = m[i21];
                                int i22 = i21;
                                int i23 = 0;
                                while (i23 < i14) {
                                    int i24 = i23;
                                    ak3Var.u(i19 + i23, i20 + i22, iArr2[i24]);
                                    i23 = i24 + 1;
                                    i8 = i8;
                                    i14 = 5;
                                }
                                i21 = i22 + 1;
                                i14 = 5;
                            }
                        }
                        i17++;
                        i8 = i8;
                        i14 = 5;
                    }
                }
                i15++;
                i8 = i8;
                i14 = 5;
            }
        }
        int i25 = i8;
        int i26 = 8;
        while (i26 < i11) {
            int i27 = i26 + 1;
            int i28 = i27 % 2;
            if (O(ak3Var.p(i26, 6))) {
                ak3Var.u(i26, 6, i28);
            }
            if (O(ak3Var.p(6, i26))) {
                ak3Var.u(6, i26, i28);
            }
            i26 = i27;
        }
        ac3 ac3Var2 = new ac3();
        if (i2 < 0 || i2 >= 8) {
            throw new WriterException("Invalid mask pattern");
        }
        int bits = (ktaVar.getBits() << 3) | i2;
        ac3Var2.b(bits, 5);
        ac3Var2.b(z(bits, 1335), 10);
        ac3 ac3Var3 = new ac3();
        ac3Var3.b(21522, 15);
        if (ac3Var2.c != ac3Var3.c) {
            k530.l("Sizes don't match");
            return;
        }
        int i29 = i3;
        while (true) {
            int[] iArr3 = ac3Var2.b;
            if (i29 >= iArr3.length) {
                break;
            }
            iArr3[i29] = iArr3[i29] ^ ac3Var3.b[i29];
            i29++;
        }
        if (ac3Var2.c != 15) {
            throw new WriterException("should not happen but we got: " + ac3Var2.c);
        }
        int i30 = i3;
        while (true) {
            int i31 = ac3Var2.c;
            if (i30 >= i31) {
                break;
            }
            boolean zD2 = ac3Var2.d((i31 - 1) - i30);
            int[] iArr4 = o[i30];
            ak3Var.v(iArr4[i3], iArr4[1], zD2);
            if (i30 < 8) {
                ak3Var.v((i25 - i30) - 1, 8, zD2);
            } else {
                ak3Var.v(8, (i30 - 8) + i13, zD2);
            }
            i30++;
        }
        if (b2 >= 7) {
            ac3 ac3Var4 = new ac3();
            ac3Var4.b(b2, 6);
            ac3Var4.b(z(b2, 7973), 12);
            if (ac3Var4.c != 18) {
                throw new WriterException("should not happen but we got: " + ac3Var4.c);
            }
            int i32 = 17;
            for (int i33 = i3; i33 < 6; i33++) {
                for (int i34 = i3; i34 < 3; i34++) {
                    boolean zD3 = ac3Var4.d(i32);
                    i32--;
                    int i35 = (i9 - 11) + i34;
                    ak3Var.v(i33, i35, zD3);
                    ak3Var.v(i35, i33, zD3);
                }
            }
        }
        int i36 = i25 - 1;
        int i37 = i9 - 1;
        int i38 = i3;
        int i39 = -1;
        while (i36 > 0) {
            if (i36 == 6) {
                i36--;
            }
            while (i37 >= 0 && i37 < i9) {
                for (int i40 = i3; i40 < 2; i40++) {
                    int i41 = i36 - i40;
                    if (O(ak3Var.p(i41, i37))) {
                        if (i38 < ac3Var.c) {
                            zD = ac3Var.d(i38);
                            i38++;
                        } else {
                            zD = i3;
                        }
                        if (i2 != -1) {
                            switch (i2) {
                                case 0:
                                    i4 = i37 + i41;
                                    i5 = i4 & 1;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 1:
                                    i5 = i37 & 1;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 2:
                                    i5 = i41 % 3;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 3:
                                    i5 = (i37 + i41) % 3;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 4:
                                    i5 = ((i41 / 3) + (i37 / 2)) & 1;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 5:
                                    int i42 = i37 * i41;
                                    i5 = (i42 % 3) + (i42 & 1);
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 6:
                                    int i43 = i37 * i41;
                                    i6 = i43 & 1;
                                    i7 = i43 % 3;
                                    i4 = i7 + i6;
                                    i5 = i4 & 1;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 7:
                                    i7 = (i37 * i41) % 3;
                                    i6 = (i37 + i41) & 1;
                                    i4 = i7 + i6;
                                    i5 = i4 & 1;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                default:
                                    k530.l("Invalid mask pattern: ".concat(String.valueOf(i2)));
                                    return;
                            }
                        }
                        ak3Var.v(i41, i37, zD);
                    }
                }
                i37 += i39;
            }
            i39 = -i39;
            i37 += i39;
            i36 -= 2;
        }
        if (i38 == ac3Var.c) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i38 + '/' + ac3Var.c);
    }

    public static int z(int i2, int i3) {
        if (i3 == 0) {
            k530.l("0 polynomial");
            return 0;
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i3);
        int i4 = 32 - iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2 = i2 << (31 - iNumberOfLeadingZeros);
        while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2) >= i4) {
            iNumberOfLeadingZeros2 ^= i3 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2)) - i4);
        }
        return iNumberOfLeadingZeros2;
    }

    public final void C() {
        this.a.t0();
    }

    public final void H(bkw bkwVar, dr1 dr1Var, i60 i60Var, am5 am5Var) {
        ekw ekwVarX = dkw.a(bkwVar).x();
        try {
            I(dr1Var, ekwVarX, i60Var, am5Var);
            Unit unit = Unit.a;
            boolean z = true;
        } finally {
            ekwVarX.e(false);
        }
    }

    public final void I(dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        this.a.u0(dr1Var, ekwVar, i60Var, paoVar);
    }

    public final boolean N() {
        return this.a.v0();
    }

    public final boolean P() {
        return !this.a.v0();
    }
}
