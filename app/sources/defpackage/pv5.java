package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ImageReader;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.facebook.FacebookException;
import com.facebook.Profile;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapView;
import com.mapbox.maps.ScreenCoordinate;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pv5 implements gb30, ex7, dzq, h9c, f9c, wao, ab20 {
    public static pv5 b;

    public pv5() {
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
    }

    public static wzi f(vzi vziVar, kz2 kz2Var) {
        IOException iOException = (IOException) kz2Var.d;
        if (!(iOException instanceof HttpDataSource$InvalidResponseCodeException)) {
            return null;
        }
        int i = ((HttpDataSource$InvalidResponseCodeException) iOException).d;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (vziVar.d) {
            if (vziVar.a(2)) {
                return new wzi(2, 60000L);
            }
            if (vziVar.a(1)) {
                return new wzi(1, 300000L);
            }
            return null;
        }
        if (vziVar.a(1)) {
            return new wzi(1, 300000L);
        }
        if (vziVar.a(2)) {
            return new wzi(2, 60000L);
        }
        return null;
    }

    public static long h(kz2 kz2Var) {
        for (Throwable cause = (IOException) kz2Var.d; cause != null; cause = cause.getCause()) {
            if ((cause instanceof ParserException) || (cause instanceof FileNotFoundException) || (cause instanceof HttpDataSource$CleartextNotPermittedException) || (cause instanceof Loader$UnexpectedLoaderException)) {
                return -9223372036854775807L;
            }
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).b == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((kz2Var.c - 1) * 1000, Level.TRACE_INT);
    }

    public static ArrayList l(List list) {
        list.getClass();
        ArrayList<vr7> arrayList = new ArrayList();
        for (Object obj : list) {
            cuq cuqVarA = ((vr7) obj).a();
            vr7.a.getClass();
            if (!Intrinsics.f(cuqVarA, tr7.b)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (vr7 vr7Var : arrayList) {
            arrayList2.add(new cci(vr7Var.a(), vr7Var.getType() == ur7.FreeDraw, null));
        }
        return arrayList2;
    }

    public static ArrayList m(List list, List list2) {
        list.getClass();
        list2.getClass();
        List list3 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
        int i = 0;
        for (Object obj : list3) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            b1u b1uVar = (b1u) obj;
            cci cciVar = (cci) CollectionsKt.W(i - 1, list2);
            List listJ0 = (i == 0 || cciVar == null) ? y9a.b : x2j.j0(cciVar);
            ur7 ur7Var = (i == 0 || cciVar == null) ? ur7.Empty : cciVar.b ? ur7.FreeDraw : ur7.SmartTap;
            vr7.a.getClass();
            arrayList.add(tr7.a(b1uVar, listJ0, ur7Var));
            i = i2;
        }
        return arrayList;
    }

    @Override // defpackage.dzq
    public CharSequence a(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        return TextUtils.isEmpty(editTextPreference.U) ? editTextPreference.b.getString(R.string.not_set) : editTextPreference.U;
    }

    public Object c(Object obj) throws Throwable {
        UnsupportedOperationException unsupportedOperationException;
        Throwable th;
        Bitmap bitmapCreateBitmap;
        hu2 hu2Var = (hu2) obj;
        int i = hu2Var.c;
        Object obj2 = hu2Var.a;
        int i2 = hu2Var.f;
        wfu wfuVar = null;
        try {
            try {
                if (i == 35) {
                    icg icgVar = (icg) obj2;
                    boolean z = i2 % 180 != 0;
                    wfu wfuVar2 = new wfu(new wgw(ImageReader.newInstance(z ? icgVar.d() : icgVar.getWidth(), z ? icgVar.getWidth() : icgVar.d(), 1, 2)));
                    try {
                        jdw jdwVarC = ImageProcessingUtil.c(icgVar, wfuVar2, ByteBuffer.allocateDirect(icgVar.getWidth() * icgVar.d() * 4), i2);
                        icgVar.close();
                        if (jdwVarC == null) {
                            throw new ImageCaptureException("Can't covert YUV to RGB", null);
                        }
                        bitmapCreateBitmap = khg.s(jdwVarC);
                        jdwVarC.close();
                        wfuVar = wfuVar2;
                    } catch (UnsupportedOperationException e) {
                        unsupportedOperationException = e;
                        throw new ImageCaptureException("Can't convert " + (i == 35 ? "YUV" : "JPEG") + " to bitmap", unsupportedOperationException);
                    } catch (Throwable th2) {
                        th = th2;
                        wfuVar = wfuVar2;
                        if (wfuVar == null) {
                            throw th;
                        }
                        wfuVar.close();
                        throw th;
                    }
                } else {
                    if (i != 256 && i != 4101) {
                        throw new IllegalArgumentException("Invalid postview image format : " + i);
                    }
                    icg icgVar2 = (icg) obj2;
                    Bitmap bitmapS = khg.s(icgVar2);
                    icgVar2.close();
                    Matrix matrix = new Matrix();
                    matrix.postRotate(i2);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapS, 0, 0, bitmapS.getWidth(), bitmapS.getHeight(), matrix, true);
                }
                if (wfuVar != null) {
                    wfuVar.close();
                }
                return bitmapCreateBitmap;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (UnsupportedOperationException e2) {
            unsupportedOperationException = e2;
        }
    }

    @Override // defpackage.f9c
    public Object e() {
        return new ocj();
    }

    public int g(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // defpackage.ab20
    public void i(JSONObject jSONObject) {
        String strOptString = jSONObject == null ? null : jSONObject.optString("id");
        if (strOptString == null) {
            Parcelable.Creator<Profile> creator = Profile.CREATOR;
            Log.w("Profile", "No user ID returned on Me request");
        } else {
            String strOptString2 = jSONObject.optString("link");
            String strOptString3 = jSONObject.optString("profile_picture", null);
            rt60.k.l().H(new Profile(strOptString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString("name"), strOptString2 != null ? Uri.parse(strOptString2) : null, strOptString3 != null ? Uri.parse(strOptString3) : null), true);
        }
    }

    public void j(float f, DisplayMetrics displayMetrics, MapView mapView, Point point, Function0 function0) {
        displayMetrics.getClass();
        mapView.getClass();
        point.getClass();
        double d = ((double) f) + 0.1d;
        ScreenCoordinate screenCoordinatePixelForCoordinate = mapView.getMapboxMapDeprecated().pixelForCoordinate(point);
        screenCoordinatePixelForCoordinate.getClass();
        if (screenCoordinatePixelForCoordinate.getX() != -1.0d || screenCoordinatePixelForCoordinate.getX() != -1.0d) {
            double d2 = displayMetrics.widthPixels;
            double d3 = d2 * 0.1d;
            double d4 = displayMetrics.heightPixels;
            double d5 = 0.1d * d4;
            double d6 = 0.9d * d2;
            double d7 = (1.0d - d) * d4;
            boolean z = screenCoordinatePixelForCoordinate.getX() < d3;
            boolean z2 = screenCoordinatePixelForCoordinate.getX() > d6;
            boolean z3 = screenCoordinatePixelForCoordinate.getY() < d5;
            boolean z4 = screenCoordinatePixelForCoordinate.getY() > d7;
            if (!z3 && !z2 && !z4 && !z) {
                return;
            }
        }
        function0.invoke();
    }

    @Override // defpackage.gb30
    public cc3 k(String str, l13 l13Var, EnumMap enumMap) {
        int i;
        cc3 cc3Var;
        int i2;
        int i3;
        if (str.isEmpty()) {
            k530.l("Found empty contents");
            return null;
        }
        if (l13Var != l13.DATA_MATRIX) {
            k530.l("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(l13Var)));
            return null;
        }
        fyx fyxVar = fyx.FORCE_NONE;
        fyx fyxVar2 = (fyx) enumMap.get(naa.DATA_MATRIX_SHAPE);
        if (fyxVar2 != null) {
            fyxVar = fyxVar2;
        }
        if (enumMap.get(naa.MIN_SIZE) != null) {
            rbc.f();
            return null;
        }
        if (enumMap.get(naa.MAX_SIZE) != null) {
            rbc.f();
            return null;
        }
        byte b2 = 0;
        byte b3 = 1;
        saa[] saaVarArr = {new elv(), new e3o((byte) 27), new fky(b2), new fky(b3), new cv5(), new a0t()};
        waa waaVar = new waa(str);
        waaVar.b = fyxVar;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            waaVar.d((char) 236);
            waaVar.g = (byte) 2;
            waaVar.d += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            waaVar.d((char) 237);
            waaVar.g = (byte) 2;
            waaVar.d += 7;
        }
        int i4 = 0;
        while (waaVar.b()) {
            saaVarArr[i4].x(waaVar);
            int i5 = waaVar.e;
            if (i5 >= 0) {
                waaVar.e = -1;
                i4 = i5;
            }
        }
        StringBuilder sb = waaVar.c;
        int length = sb.length();
        waaVar.c(sb.length());
        short s = waaVar.f.b;
        if (length < s && i4 != 0 && i4 != 5 && i4 != 4) {
            waaVar.d((char) 254);
        }
        if (sb.length() < s) {
            sb.append((char) 129);
        }
        while (sb.length() < s) {
            int length2 = ((sb.length() + 1) * 149) % 253;
            int i6 = length2 + 130;
            if (i6 > 254) {
                i6 = length2 - 124;
            }
            sb.append((char) i6);
        }
        String string = sb.toString();
        zxx zxxVarE = zxx.e(string.length(), fyxVar);
        byte b4 = zxxVarE.e;
        byte b5 = zxxVarE.d;
        int[] iArr = jta.a;
        int length3 = string.length();
        short s2 = zxxVarE.b;
        short s3 = zxxVarE.c;
        if (length3 != s2) {
            k530.l("The number of codewords does not match the selected symbol");
            return null;
        }
        StringBuilder sb2 = new StringBuilder(s2 + s3);
        sb2.append(string);
        int iC = zxxVarE.c();
        if (iC == 1) {
            sb2.append(jta.a(s3, string));
        } else {
            sb2.setLength(sb2.capacity());
            int[] iArr2 = new int[iC];
            int[] iArr3 = new int[iC];
            int[] iArr4 = new int[iC];
            int i7 = 0;
            while (i7 < iC) {
                int i8 = i7 + 1;
                iArr2[i7] = zxxVarE.a(i8);
                iArr3[i7] = zxxVarE.h;
                iArr4[i7] = 0;
                if (i7 > 0) {
                    iArr4[i7] = iArr4[i7 - 1] + iArr2[i7];
                }
                i7 = i8;
            }
            for (int i9 = 0; i9 < iC; i9++) {
                StringBuilder sb3 = new StringBuilder(iArr2[i9]);
                for (int i10 = i9; i10 < s2; i10 += iC) {
                    sb3.append(string.charAt(i10));
                }
                String strA = jta.a(iArr3[i9], sb3.toString());
                int i11 = i9;
                int i12 = 0;
                while (i11 < iArr3[i9] * iC) {
                    sb2.setCharAt(s2 + i11, strA.charAt(i12));
                    i11 += iC;
                    i12++;
                }
            }
        }
        String string2 = sb2.toString();
        int iB = zxxVarE.b() * b5;
        int iD = zxxVarE.d() * b4;
        bq8 bq8Var = new bq8(string2, iB, iD);
        int i13 = bq8Var.b;
        byte[] bArr = (byte[]) bq8Var.d;
        int i14 = 0;
        int i15 = 0;
        int i16 = 4;
        while (true) {
            if (i16 == iD && i14 == 0) {
                int i17 = iD - 1;
                bq8Var.i(i17, b2, i15, b3);
                bq8Var.i(i17, b3, i15, 2);
                bq8Var.i(i17, 2, i15, 3);
                bq8Var.i(b2, iB - 2, i15, 4);
                int i18 = iB - 1;
                bq8Var.i(b2, i18, i15, 5);
                bq8Var.i(1, i18, i15, 6);
                bq8Var.i(2, i18, i15, 7);
                bq8Var.i(3, i18, i15, 8);
                i15++;
            }
            i = iD - 2;
            if (i16 == i && i14 == 0 && iB % 4 != 0) {
                bq8Var.i(iD - 3, 0, i15, 1);
                bq8Var.i(i, 0, i15, 2);
                bq8Var.i(iD - 1, 0, i15, 3);
                bq8Var.i(0, iB - 4, i15, 4);
                bq8Var.i(0, iB - 3, i15, 5);
                bq8Var.i(0, iB - 2, i15, 6);
                int i19 = iB - 1;
                bq8Var.i(0, i19, i15, 7);
                bq8Var.i(1, i19, i15, 8);
                i15++;
            }
            if (i16 == i && i14 == 0 && iB % 8 == 4) {
                bq8Var.i(iD - 3, 0, i15, 1);
                bq8Var.i(i, 0, i15, 2);
                bq8Var.i(iD - 1, 0, i15, 3);
                bq8Var.i(0, iB - 2, i15, 4);
                int i20 = iB - 1;
                bq8Var.i(0, i20, i15, 5);
                bq8Var.i(1, i20, i15, 6);
                bq8Var.i(2, i20, i15, 7);
                bq8Var.i(3, i20, i15, 8);
                i15++;
            }
            if (i16 == iD + 4 && i14 == 2 && iB % 8 == 0) {
                int i21 = iD - 1;
                bq8Var.i(i21, 0, i15, 1);
                int i22 = iB - 1;
                bq8Var.i(i21, i22, i15, 2);
                int i23 = iB - 3;
                bq8Var.i(0, i23, i15, 3);
                int i24 = iB - 2;
                bq8Var.i(0, i24, i15, 4);
                bq8Var.i(0, i22, i15, 5);
                bq8Var.i(1, i23, i15, 6);
                bq8Var.i(1, i24, i15, 7);
                bq8Var.i(1, i22, i15, 8);
                i15++;
            }
            while (true) {
                if (i16 < iD && i14 >= 0 && bArr[(i16 * i13) + i14] < 0) {
                    bq8Var.n(i16, i14, i15);
                    i15++;
                }
                int i25 = i16 - 2;
                int i26 = i14 + 2;
                if (i25 < 0 || i26 >= iB) {
                    break;
                }
                i16 = i25;
                i14 = i26;
            }
            int i27 = i16 - 1;
            int i28 = i14 + 5;
            while (true) {
                if (i27 >= 0 && i28 < iB && bArr[(i27 * i13) + i28] < 0) {
                    bq8Var.n(i27, i28, i15);
                    i15++;
                }
                int i29 = i27 + 2;
                int i30 = i28 - 2;
                if (i29 >= iD || i30 < 0) {
                    break;
                }
                i27 = i29;
                i28 = i30;
            }
            i16 = i27 + 5;
            i14 = i28 - 1;
            if (i16 >= iD && i14 >= iB) {
                break;
            }
            b3 = 1;
            i13 = i13;
            b2 = 0;
            zxxVarE = zxxVarE;
        }
        int i31 = iB - 1;
        boolean z = true;
        int i32 = iD - 1;
        if (bArr[(i32 * i13) + i31] < 0) {
            bArr[(i32 * i13) + i31] = 1;
            bArr[(i * i13) + (iB - 2)] = 1;
        }
        int iB2 = zxxVarE.b() * b5;
        int iD2 = zxxVarE.d() * b4;
        ak3 ak3Var = new ak3((zxxVarE.b() * b5) + (zxxVarE.b() << 1), (zxxVarE.d() * b4) + (zxxVarE.d() << 1));
        int i33 = 0;
        int i34 = 0;
        while (i34 < iD2) {
            int i35 = i34 % b4;
            if (i35 == 0) {
                int i36 = 0;
                int i37 = 0;
                while (i36 < (zxxVarE.b() * b5) + (zxxVarE.b() << 1)) {
                    ak3Var.v(i37, i33, i36 % 2 == 0 ? z : false);
                    i37++;
                    i36++;
                    z = true;
                }
                i33++;
            }
            int i38 = 0;
            for (int i39 = 0; i39 < iB2; i39++) {
                int i40 = i39 % b5;
                if (i40 == 0) {
                    ak3Var.v(i38, i33, true);
                    i38++;
                }
                ak3Var.v(i38, i33, bArr[(i34 * i13) + i39] == 1);
                int i41 = i38 + 1;
                if (i40 == b5 - 1) {
                    ak3Var.v(i41, i33, i34 % 2 == 0);
                    i38 += 2;
                } else {
                    i38 = i41;
                }
            }
            int i42 = i33 + 1;
            if (i35 == b4 - 1) {
                int i43 = 0;
                for (int i44 = 0; i44 < (zxxVarE.b() * b5) + (zxxVarE.b() << 1); i44++) {
                    ak3Var.v(i43, i42, true);
                    i43++;
                }
                i33 += 2;
            } else {
                i33 = i42;
            }
            i34++;
            z = true;
        }
        int i45 = ak3Var.d;
        int i46 = ak3Var.c;
        int iMax = Math.max(200, i46);
        int iMax2 = Math.max(200, i45);
        int iMin = Math.min(iMax / i46, iMax2 / i45);
        int i47 = (iMax - (i46 * iMin)) / 2;
        int i48 = (iMax2 - (i45 * iMin)) / 2;
        if (200 < i45 || 200 < i46) {
            cc3Var = new cc3(i46, i45);
            i2 = 0;
            i3 = 0;
        } else {
            cc3Var = new cc3(200, 200);
            i2 = i47;
            i3 = i48;
        }
        int[] iArr5 = cc3Var.e;
        int length4 = iArr5.length;
        for (int i49 = 0; i49 < length4; i49++) {
            iArr5[i49] = 0;
        }
        int i50 = i3;
        int i51 = 0;
        while (i51 < i45) {
            int i52 = i2;
            int i53 = 0;
            while (i53 < i46) {
                if (ak3Var.p(i53, i51) == 1) {
                    cc3Var.c(i52, i50, iMin, iMin);
                }
                i53++;
                i52 += iMin;
            }
            i51++;
            i50 += iMin;
        }
        return cc3Var;
    }

    @Override // defpackage.ab20
    public void r(FacebookException facebookException) {
        Parcelable.Creator<Profile> creator = Profile.CREATOR;
        Log.e("Profile", Intrinsics.j(facebookException, "Got unexpected exception: "));
    }

    @Override // defpackage.ex7
    public Iterable v(Object obj) {
        Collection collectionI;
        fw3 fw3Var = (fw3) obj;
        return (fw3Var == null || (collectionI = fw3Var.i()) == null) ? y9a.b : collectionI;
    }

    public /* synthetic */ pv5(boolean z) {
    }

    public /* synthetic */ pv5(Object obj) {
    }

    @Override // defpackage.h9c
    public void b(Object obj) {
    }

    @Override // defpackage.wao
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }
}
