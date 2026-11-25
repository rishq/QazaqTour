package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InitializationException;
import androidx.camera.core.internal.utils.ImageUtil$CodecFailedException;
import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.d;
import com.google.protobuf.f;
import com.google.protobuf.j;
import com.mapbox.bindgen.Value;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayOutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.a;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonEncodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class khg {
    public static ej6 h;
    public static final gh5 a = new gh5(false, -306246441, new xx4(HttpConstants.CR));
    public static final gh5 b = new gh5(false, -335009877, new rh5(24));
    public static final gh5 c = new gh5(false, -451716254, new rh5(25));
    public static final gh5 d = new gh5(false, 119000912, new yh5(27));
    public static final gh5 e = new gh5(false, -1281526026, new ji5((byte) 4));
    public static final gh5 f = new gh5(false, 1495573632, new ji5((byte) 5));
    public static final Object g = new Object();
    public static final wmw i = new wmw(2);
    public static final pkw j = new pkw();
    public static final v540 k = new v540((byte) 25);

    public static int A(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) {
        aug augVar = (aug) awgVar;
        augVar.f(z(i3, bArr));
        int i5 = i3 + 4;
        while (i5 < i4) {
            int iA0 = a0(bArr, i5, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            augVar.f(z(iA0, bArr));
            i5 = iA0 + 4;
        }
        return i5;
    }

    public static final Cursor A0(bvt bvtVar, nsx nsxVar, boolean z) {
        bvtVar.getClass();
        bvtVar.a();
        bvtVar.b();
        Cursor cursorO = bvtVar.l().L0().o(nsxVar);
        if (z && (cursorO instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorO;
            int count = abstractWindowedCursor.getCount();
            if ((abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) {
                try {
                    MatrixCursor matrixCursor = new MatrixCursor(cursorO.getColumnNames(), cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        Object[] objArr = new Object[cursorO.getColumnCount()];
                        int columnCount = cursorO.getColumnCount();
                        for (int i2 = 0; i2 < columnCount; i2++) {
                            int type = cursorO.getType(i2);
                            if (type == 0) {
                                objArr[i2] = null;
                            } else if (type == 1) {
                                objArr[i2] = Long.valueOf(cursorO.getLong(i2));
                            } else if (type == 2) {
                                objArr[i2] = Double.valueOf(cursorO.getDouble(i2));
                            } else if (type == 3) {
                                objArr[i2] = cursorO.getString(i2);
                            } else {
                                if (type != 4) {
                                    throw new IllegalStateException();
                                }
                                objArr[i2] = cursorO.getBlob(i2);
                            }
                        }
                        matrixCursor.addRow(objArr);
                    }
                    cursorO.close();
                    return matrixCursor;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(cursorO, th);
                        throw th2;
                    }
                }
            }
        }
        return cursorO;
    }

    public static long B(int i2, byte[] bArr) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public static final void B0(m4f m4fVar, p45 p45Var) {
        if (p45Var instanceof jeo) {
            zis zisVar = ((jeo) p45Var).i;
            float f2 = zisVar.b;
            float f3 = zisVar.a;
            m4fVar.g(0.0f, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(zisVar.c - f3)) << 32) | (((long) Float.floatToRawIntBits(zisVar.d - f2)) & 4294967295L));
            return;
        }
        if (p45Var instanceof ieo) {
            v71 v71Var = ((ieo) p45Var).i;
            m4fVar.k = null;
            m4fVar.i = 9205357640488583168L;
            m4fVar.h = 0L;
            m4fVar.j = 0.0f;
            m4fVar.g = true;
            m4fVar.n = false;
            m4fVar.l = v71Var;
            m4fVar.a();
            return;
        }
        if (!(p45Var instanceof keo)) {
            k530.a();
            return;
        }
        keo keoVar = (keo) p45Var;
        v71 v71Var2 = keoVar.j;
        if (v71Var2 != null) {
            m4fVar.k = null;
            m4fVar.i = 9205357640488583168L;
            m4fVar.h = 0L;
            m4fVar.j = 0.0f;
            m4fVar.g = true;
            m4fVar.n = false;
            m4fVar.l = v71Var2;
            m4fVar.a();
            return;
        }
        jwt jwtVar = keoVar.i;
        float f4 = jwtVar.b;
        float f5 = jwtVar.a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
        float f6 = jwtVar.c - f5;
        float f7 = jwtVar.d - f4;
        long jFloatToRawIntBits2 = Float.floatToRawIntBits(f6);
        m4fVar.g(Float.intBitsToFloat((int) (jwtVar.h >> 32)), jFloatToRawIntBits, (4294967295L & ((long) Float.floatToRawIntBits(f7))) | (jFloatToRawIntBits2 << 32));
    }

    public static int C(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) {
        rij rijVar = (rij) awgVar;
        rijVar.f(B(i3, bArr));
        int i5 = i3 + 8;
        while (i5 < i4) {
            int iA0 = a0(bArr, i5, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            rijVar.f(B(iA0, bArr));
            i5 = iA0 + 8;
        }
        return i5;
    }

    public static int C0(int i2, byte[] bArr, int i3, int i4, u42 u42Var) throws InvalidProtocolBufferException {
        if ((i2 >>> 3) == 0) {
            throw InvalidProtocolBufferException.a();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            return c0(bArr, i3, u42Var);
        }
        if (i5 == 1) {
            return i3 + 8;
        }
        if (i5 == 2) {
            return a0(bArr, i3, u42Var) + u42Var.a;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                return i3 + 4;
            }
            throw InvalidProtocolBufferException.a();
        }
        int i6 = (i2 & (-8)) | 4;
        int i7 = 0;
        while (i3 < i4) {
            i3 = a0(bArr, i3, u42Var);
            i7 = u42Var.a;
            if (i7 == i6) {
                break;
            }
            i3 = C0(i7, bArr, i3, i4, u42Var);
        }
        if (i3 > i4 || i7 != i6) {
            throw InvalidProtocolBufferException.f();
        }
        return i3;
    }

    public static float D(int i2, byte[] bArr) {
        return Float.intBitsToFloat(z(i2, bArr));
    }

    public static final Pair D0(ceh cehVar, String str) {
        cehVar.getClass();
        String str2 = "in the polymorphic scope of '" + cehVar.A() + CoreConstants.SINGLE_QUOTE_CHAR;
        if (str == null) {
            return new Pair("Class discriminator was missing and no default serializers were registered ".concat(str2), null);
        }
        String strJ = u.j("Serializer for subclass '", str, "' is not found ", str2);
        StringBuilder sbW = rr4.w("Check if class with serial name '", str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
        sbW.append(cehVar.A());
        sbW.append("' has to be sealed and '@Serializable'.");
        return new Pair(strJ, sbW.toString());
    }

    public static int E(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) {
        zbd zbdVar = (zbd) awgVar;
        zbdVar.f(D(i3, bArr));
        int i5 = i3 + 4;
        while (i5 < i4) {
            int iA0 = a0(bArr, i5, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            zbdVar.f(Float.intBitsToFloat(z(iA0, bArr)));
            i5 = iA0 + 4;
        }
        return i5;
    }

    public static final void E0(k9h k9hVar, String str) {
        k9hVar.getClass();
        throw new JsonEncodingException("Class with serial name " + str + " cannot be serialized polymorphically because it is represented as " + tos.a.b(k9hVar.getClass()).A() + CoreConstants.DOT, "Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.", null, 8);
    }

    public static int F(jwu jwuVar, byte[] bArr, int i2, int i3, int i4, u42 u42Var) throws InvalidProtocolBufferException {
        d dVarD = jwuVar.d();
        int iV0 = v0(dVarD, jwuVar, bArr, i2, i3, i4, u42Var);
        jwuVar.b(dVarD);
        u42Var.c = dVarD;
        return iV0;
    }

    public static final void F0(ceh cehVar, String str) {
        String string;
        cehVar.getClass();
        String str2 = "in the polymorphic scope of '" + cehVar.A() + CoreConstants.SINGLE_QUOTE_CHAR;
        if (str == null) {
            string = fbu.d(CoreConstants.DOT, "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbW = rr4.w("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            rr4.B(sbW, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbW.append(cehVar.A());
            sbW.append("' has to be sealed and '@Serializable'.");
            string = sbW.toString();
        }
        throw new SerializationException(string);
    }

    public static int G(jwu jwuVar, int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        int i5 = (i2 & (-8)) | 4;
        int iF = F(jwuVar, bArr, i3, i4, i5, u42Var);
        awgVar.add(u42Var.c);
        while (iF < i4) {
            int iA0 = a0(bArr, iF, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            iF = F(jwuVar, bArr, iA0, i4, i5, u42Var);
            awgVar.add(u42Var.c);
        }
        return iF;
    }

    public static void G0() {
        CopyOnWriteArrayList copyOnWriteArrayList = l71.d;
        ArrayList<l71> arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            l71 l71Var = (l71) obj;
            l71Var.getClass();
            if (l71Var.b.get() == null) {
                arrayList.add(obj);
            }
        }
        for (l71 l71Var2 : arrayList) {
            l71Var2.getClass();
            try {
                ect ectVar = gct.c;
                l71Var2.b();
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
        }
    }

    public static int H(jwu jwuVar, byte[] bArr, int i2, int i3, u42 u42Var) throws InvalidProtocolBufferException {
        d dVarD = jwuVar.d();
        int iW0 = w0(dVarD, jwuVar, bArr, i2, i3, u42Var);
        jwuVar.b(dVarD);
        u42Var.c = dVarD;
        return iW0;
    }

    public static byte[] H0(icg icgVar, Rect rect, int i2, int i3) {
        if (icgVar.getFormat() != 35) {
            rbc.g(icgVar.getFormat(), "Incorrect image format of the input image proxy: ");
            return null;
        }
        kx50 kx50Var = icgVar.k0()[0];
        kx50 kx50Var2 = icgVar.k0()[1];
        int i4 = 2;
        kx50 kx50Var3 = icgVar.k0()[2];
        ByteBuffer byteBufferH = kx50Var.h();
        ByteBuffer byteBufferH2 = kx50Var2.h();
        ByteBuffer byteBufferH3 = kx50Var3.h();
        byteBufferH.rewind();
        byteBufferH2.rewind();
        byteBufferH3.rewind();
        int iRemaining = byteBufferH.remaining();
        byte[] bArr = new byte[((icgVar.d() * icgVar.getWidth()) / 2) + iRemaining];
        int width = 0;
        for (int i5 = 0; i5 < icgVar.d(); i5++) {
            byteBufferH.get(bArr, width, icgVar.getWidth());
            width += icgVar.getWidth();
            byteBufferH.position(Math.min(iRemaining, kx50Var.k() + (byteBufferH.position() - icgVar.getWidth())));
        }
        int iD = icgVar.d() / 2;
        int width2 = icgVar.getWidth() / 2;
        int iK = kx50Var3.k();
        int iK2 = kx50Var2.k();
        int iJ = kx50Var3.j();
        int iJ2 = kx50Var2.j();
        byte[] bArr2 = new byte[iK];
        byte[] bArr3 = new byte[iK2];
        int i6 = 0;
        while (i6 < iD) {
            int i7 = i4;
            byteBufferH3.get(bArr2, 0, Math.min(iK, byteBufferH3.remaining()));
            byteBufferH2.get(bArr3, 0, Math.min(iK2, byteBufferH2.remaining()));
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < width2; i10++) {
                int i11 = width + 1;
                bArr[width] = bArr2[i8];
                width += 2;
                bArr[i11] = bArr3[i9];
                i8 += iJ;
                i9 += iJ2;
            }
            i6++;
            i4 = i7;
        }
        int i12 = i4;
        YuvImage yuvImage = new YuvImage(bArr, 17, icgVar.getWidth(), icgVar.d(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        q1b[] q1bVarArr = c1b.b;
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        z0b z0bVar = new z0b();
        String strValueOf = String.valueOf(1);
        ArrayList arrayList = z0bVar.a;
        z0bVar.c("Orientation", strValueOf, arrayList);
        z0bVar.c("XResolution", "72/1", arrayList);
        z0bVar.c("YResolution", "72/1", arrayList);
        z0bVar.c("ResolutionUnit", String.valueOf(i12), arrayList);
        z0bVar.c("YCbCrPositioning", String.valueOf(1), arrayList);
        z0bVar.c("Make", Build.MANUFACTURER, arrayList);
        z0bVar.c("Model", Build.MODEL, arrayList);
        if (icgVar.S0() != null) {
            icgVar.S0().c(z0bVar);
        }
        z0bVar.d(i3);
        z0bVar.c("ImageWidth", String.valueOf(icgVar.getWidth()), arrayList);
        z0bVar.c("ImageLength", String.valueOf(icgVar.d()), arrayList);
        ArrayList list = Collections.list(new y0b(z0bVar));
        if (!((Map) list.get(1)).isEmpty()) {
            z0bVar.b("ExposureProgram", String.valueOf(0), list);
            z0bVar.b("ExifVersion", "0230", list);
            z0bVar.b("ComponentsConfiguration", c1b.e, list);
            z0bVar.b("MeteringMode", String.valueOf(0), list);
            z0bVar.b("LightSource", String.valueOf(0), list);
            z0bVar.b("FlashpixVersion", "0100", list);
            z0bVar.b("FocalPlaneResolutionUnit", String.valueOf(i12), list);
            z0bVar.b("FileSource", String.valueOf(3), list);
            z0bVar.b("SceneType", String.valueOf(1), list);
            z0bVar.b("CustomRendered", String.valueOf(0), list);
            z0bVar.b("SceneCaptureType", String.valueOf(0), list);
            z0bVar.b("Contrast", String.valueOf(0), list);
            z0bVar.b("Saturation", String.valueOf(0), list);
            z0bVar.b("Sharpness", String.valueOf(0), list);
        }
        if (!((Map) list.get(i12)).isEmpty()) {
            z0bVar.b("GPSVersionID", "2300", list);
            z0bVar.b("GPSSpeedRef", "K", list);
            z0bVar.b("GPSTrackRef", "T", list);
            z0bVar.b("GPSImgDirectionRef", "T", list);
            z0bVar.b("GPSDestBearingRef", "T", list);
            z0bVar.b("GPSDestDistanceRef", "K", list);
        }
        if (yuvImage.compressToJpeg(rect, i2, new p1b(byteArrayOutputStream, new c1b(list)))) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new ImageUtil$CodecFailedException("YuvImage failed to encode jpeg.");
    }

    public static int I(jwu jwuVar, int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        int iH = H(jwuVar, bArr, i3, i4, u42Var);
        awgVar.add(u42Var.c);
        while (iH < i4) {
            int iA0 = a0(bArr, iH, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            iH = H(jwuVar, bArr, iA0, i4, u42Var);
            awgVar.add(u42Var.c);
        }
        return iH;
    }

    public static int J(byte[] bArr, int i2, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        eg3 eg3Var = (eg3) awgVar;
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a + iA0;
        while (iA0 < i3) {
            iA0 = c0(bArr, iA0, u42Var);
            eg3Var.f(u42Var.b != 0);
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.g();
    }

    public static int K(byte[] bArr, int i2, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        fl9 fl9Var = (fl9) awgVar;
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a + iA0;
        while (iA0 < i3) {
            fl9Var.f(Double.longBitsToDouble(B(iA0, bArr)));
            iA0 += 8;
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.g();
    }

    public static int L(byte[] bArr, int i2, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        aug augVar = (aug) awgVar;
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a + iA0;
        while (iA0 < i3) {
            augVar.f(z(iA0, bArr));
            iA0 += 4;
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.g();
    }

    public static int M(byte[] bArr, int i2, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        rij rijVar = (rij) awgVar;
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a + iA0;
        while (iA0 < i3) {
            rijVar.f(B(iA0, bArr));
            iA0 += 8;
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.g();
    }

    public static int N(byte[] bArr, int i2, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        zbd zbdVar = (zbd) awgVar;
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a + iA0;
        while (iA0 < i3) {
            zbdVar.f(Float.intBitsToFloat(z(iA0, bArr)));
            iA0 += 4;
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.g();
    }

    public static int O(byte[] bArr, int i2, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        aug augVar = (aug) awgVar;
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a + iA0;
        while (iA0 < i3) {
            iA0 = a0(bArr, iA0, u42Var);
            augVar.f(bi4.b(u42Var.a));
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.g();
    }

    public static int P(byte[] bArr, int i2, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        rij rijVar = (rij) awgVar;
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a + iA0;
        while (iA0 < i3) {
            iA0 = c0(bArr, iA0, u42Var);
            rijVar.f(bi4.c(u42Var.b));
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.g();
    }

    public static int Q(byte[] bArr, int i2, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        aug augVar = (aug) awgVar;
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a + iA0;
        while (iA0 < i3) {
            iA0 = a0(bArr, iA0, u42Var);
            augVar.f(u42Var.a);
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.g();
    }

    public static int R(byte[] bArr, int i2, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        rij rijVar = (rij) awgVar;
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a + iA0;
        while (iA0 < i3) {
            iA0 = c0(bArr, iA0, u42Var);
            rijVar.f(u42Var.b);
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.g();
    }

    public static int S(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) {
        aug augVar = (aug) awgVar;
        int iA0 = a0(bArr, i3, u42Var);
        augVar.f(bi4.b(u42Var.a));
        while (iA0 < i4) {
            int iA1 = a0(bArr, iA0, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            iA0 = a0(bArr, iA1, u42Var);
            augVar.f(bi4.b(u42Var.a));
        }
        return iA0;
    }

    public static int T(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) {
        rij rijVar = (rij) awgVar;
        int iC0 = c0(bArr, i3, u42Var);
        rijVar.f(bi4.c(u42Var.b));
        while (iC0 < i4) {
            int iA0 = a0(bArr, iC0, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            iC0 = c0(bArr, iA0, u42Var);
            rijVar.f(bi4.c(u42Var.b));
        }
        return iC0;
    }

    public static int U(byte[] bArr, int i2, u42 u42Var) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.e();
        }
        if (i3 == 0) {
            u42Var.c = "";
            return iA0;
        }
        u42Var.c = new String(bArr, iA0, i3, dwg.a);
        return iA0 + i3;
    }

    public static int V(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i3, u42Var);
        int i5 = u42Var.a;
        if (i5 < 0) {
            throw InvalidProtocolBufferException.e();
        }
        if (i5 == 0) {
            awgVar.add("");
        } else {
            awgVar.add(new String(bArr, iA0, i5, dwg.a));
            iA0 += i5;
        }
        while (iA0 < i4) {
            int iA1 = a0(bArr, iA0, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            iA0 = a0(bArr, iA1, u42Var);
            int i6 = u42Var.a;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.e();
            }
            if (i6 == 0) {
                awgVar.add("");
            } else {
                awgVar.add(new String(bArr, iA0, i6, dwg.a));
                iA0 += i6;
            }
        }
        return iA0;
    }

    public static int W(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i3, u42Var);
        int i5 = u42Var.a;
        if (i5 < 0) {
            throw InvalidProtocolBufferException.e();
        }
        if (i5 == 0) {
            awgVar.add("");
        } else {
            int i6 = iA0 + i5;
            if (!ma20.a.h(bArr, iA0, i6)) {
                throw InvalidProtocolBufferException.b();
            }
            awgVar.add(new String(bArr, iA0, i5, dwg.a));
            iA0 = i6;
        }
        while (iA0 < i4) {
            int iA1 = a0(bArr, iA0, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            iA0 = a0(bArr, iA1, u42Var);
            int i7 = u42Var.a;
            if (i7 < 0) {
                throw InvalidProtocolBufferException.e();
            }
            if (i7 == 0) {
                awgVar.add("");
            } else {
                int i8 = iA0 + i7;
                if (!ma20.a.h(bArr, iA0, i8)) {
                    throw InvalidProtocolBufferException.b();
                }
                awgVar.add(new String(bArr, iA0, i7, dwg.a));
                iA0 = i8;
            }
        }
        return iA0;
    }

    public static int X(byte[] bArr, int i2, u42 u42Var) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.e();
        }
        if (i3 == 0) {
            u42Var.c = "";
            return iA0;
        }
        u42Var.c = ma20.a.b(bArr, iA0, i3);
        return iA0 + i3;
    }

    public static int Y(int i2, byte[] bArr, int i3, int i4, j jVar, u42 u42Var) throws InvalidProtocolBufferException {
        if ((i2 >>> 3) == 0) {
            throw InvalidProtocolBufferException.a();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iC0 = c0(bArr, i3, u42Var);
            jVar.d(i2, Long.valueOf(u42Var.b));
            return iC0;
        }
        if (i5 == 1) {
            jVar.d(i2, Long.valueOf(B(i3, bArr)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iA0 = a0(bArr, i3, u42Var);
            int i6 = u42Var.a;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.e();
            }
            if (i6 > bArr.length - iA0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i6 == 0) {
                jVar.d(i2, xr3.d);
            } else {
                jVar.d(i2, xr3.k(bArr, iA0, i6));
            }
            return iA0 + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw InvalidProtocolBufferException.a();
            }
            jVar.d(i2, Integer.valueOf(z(i3, bArr)));
            return i3 + 4;
        }
        j jVarC = j.c();
        int i7 = (i2 & (-8)) | 4;
        int i8 = u42Var.d + 1;
        u42Var.d = i8;
        if (i8 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i9 = 0;
        while (i3 < i4) {
            int iA1 = a0(bArr, i3, u42Var);
            i9 = u42Var.a;
            if (i9 == i7) {
                i3 = iA1;
                break;
            }
            i3 = Y(i9, bArr, iA1, i4, jVarC, u42Var);
        }
        u42Var.d--;
        if (i3 > i4 || i9 != i7) {
            throw InvalidProtocolBufferException.f();
        }
        jVar.d(i2, jVarC);
        return i3;
    }

    public static int Z(int i2, byte[] bArr, int i3, u42 u42Var) {
        int i4 = i2 & ModuleDescriptor.MODULE_VERSION;
        int i5 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            u42Var.a = i4 | (b2 << 7);
            return i5;
        }
        int i6 = i4 | ((b2 & 127) << 7);
        int i7 = i3 + 2;
        byte b3 = bArr[i5];
        if (b3 >= 0) {
            u42Var.a = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & 127) << 14);
        int i9 = i3 + 3;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            u42Var.a = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & 127) << 21);
        int i11 = i3 + 4;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            u42Var.a = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                u42Var.a = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static final void a(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(49874747);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            f7w f7wVar = f7w.Collapsed;
            ks ksVarL = doj.L(f7wVar, wceVar, 0);
            t6w t6wVarL0 = mbj.l0(new tcq(f7wVar), wceVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new jw8(ksVarL);
                wceVar.R0(objO0);
            }
            jw8 jw8Var = (jw8) objO0;
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (objO1 == pk5Var) {
                objO1 = b.d(null, vlf.t);
                wceVar.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            boolean zH = wceVar.h(ksVarL);
            Object objO2 = wceVar.o0();
            byte b3 = 12;
            if (zH || objO2 == pk5Var) {
                objO2 = new e0(ksVarL, jw8Var, continuation, b3);
                wceVar.R0(objO2);
            }
            isg.m(ksVarL, jw8Var, (Function2) objO2, wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarD2, ay8.d.d(wceVar), bb20.k), wceVar, 0);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                z0 z0Var = new z0(1, jw8Var, jw8.class, "navigate", "navigate(Lcom/qazaqtour/debug/drawer/toolboxes/denali/demos/DemoSheetNavKey;)V", 0, (byte) 5);
                wceVar.R0(z0Var);
                objO3 = z0Var;
            }
            v5g.r(0, wceVar, coj.F(ut3.J0(o41.Y(l7lVar), 0.0f, 16.0f, 0.0f, 0.0f, 13), ksVarL), (Function1) ((dfh) objO3));
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new vf(uhlVar, b2);
                wceVar.R0(objO4);
            }
            sk6.b(6, wceVar, coj.F(ut3.J0(o41.Y(fk3.a.a(l7lVar, jy9.e)), 0.0f, 16.0f, 0.0f, 0.0f, 13), ksVarL), (Function1) objO4);
            v5g.y(coj.F(coj.r(l7lVar, ksVarL, new ycq(f7w.MidExpanded)), ksVarL), wceVar, 0);
            SnapshotStateList snapshotStateList = jw8Var.b;
            o7l o7lVarD3 = phw.d(l7lVar, 1.0f);
            Object objO5 = wceVar.o0();
            if (objO5 == pk5Var) {
                objO5 = new z9((byte) 15);
                wceVar.R0(objO5);
            }
            oq9 oq9Var = new oq9((Object) new sra((Function1) objO5), (byte) 12);
            Object objO6 = wceVar.o0();
            if (objO6 == pk5Var) {
                objO6 = new u8(jw8Var, (byte) 7);
                wceVar.R0(objO6);
            }
            wgj.e(snapshotStateList, o7lVarD3, null, (Function0) objO6, null, null, null, null, null, null, oq9Var, wceVar, 3126, 0, 4084);
            evg evgVar = evg.e;
            Object obj = (qw8) CollectionsKt.d0(jw8Var.b);
            if (obj instanceof pw8) {
                obj = lw8.a;
            }
            evgVar.z(ksVarL, obj, null, bpa.f(uq50.o0(300, 0, null, 6), 2), bpa.g(uq50.o0(300, 0, null, 6), 2), szr.K(1060559728, wceVar, new jq(ksVarL, (byte) 4)), t6wVarL0, null, null, null, szr.K(-248757312, wceVar, new fr(t6wVarL0, jw8Var, (byte) 0)), wceVar, 224256, 54, 900);
            wceVar = wceVar;
            v5g.n(coj.t(l7lVar, ksVarL, t6wVarL0), wceVar, 0);
            pk6 pk6Var = (pk6) uhlVar.getValue();
            Object objO7 = wceVar.o0();
            if (objO7 == pk5Var) {
                objO7 = new k9(uhlVar, (byte) 4);
                wceVar.R0(objO7);
            }
            sk6.a(pk6Var, (Function0) objO7, wceVar, 48);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i2, (byte) 2);
        }
    }

    public static int a0(byte[] bArr, int i2, u42 u42Var) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return Z(b2, bArr, i3, u42Var);
        }
        u42Var.a = b2;
        return i3;
    }

    public static final void b(final boolean z, final boolean z2, final Function0 function0, final Function0 function1, final long j2, rk5 rk5Var, final int i2) {
        ia3 ia3Var = jy9.o;
        jy9 jy9Var = al6.f;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1723642211);
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.i(z2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.f(0) ? 16384 : 8192) | (wceVar.g(j2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(1604139757);
                o7l o7lVarC = phw.c(l7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarV = a930.v(ut3.J0(o7lVarC, y29.D, 0.0f, y29.C, 0.0f, 10), null, function0, 3);
                x05 x05VarA = v05.a(jy9Var, ia3Var, wceVar, 6);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarV);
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
                o7l o7lVarN = phw.n(l7lVar, 32.0f);
                mok mokVarC = rj3.c(jy9.g, false);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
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
                ofj ofjVar = ofj.p;
                mx8 mx8Var = mx8.a;
                ofjVar.r(bx8.C, uq50.d0(wceVar, R.string.accessibility_searchbox_clear), null, null, wceVar, 0, 28);
                wceVar = wceVar;
                jwo.r(wceVar, true, true, false);
            } else if (z2) {
                wceVar.F0(1604882362);
                o7l o7lVarC2 = phw.c(l7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarJ0 = ut3.J0(o7lVarC2, y29.D, 0.0f, y29.C, 0.0f, 10);
                x05 x05VarA2 = v05.a(jy9Var, ia3Var, wceVar, 6);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarJ0);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                qyc.a(((i3 >> 12) & 14) | 3072 | ((i3 >> 6) & SyslogConstants.LOG_ALERT) | ((i3 >> 9) & 896), j2, wceVar, phw.x(phw.g(l7lVar, 32.0f), 3), function1);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar.F0(1605415717);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(z, z2, function0, function1, j2, i2) { // from class: so4
                public final /* synthetic */ boolean b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ long f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    khg.b(this.b, this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static int b0(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) {
        aug augVar = (aug) awgVar;
        int iA0 = a0(bArr, i3, u42Var);
        augVar.f(u42Var.a);
        while (iA0 < i4) {
            int iA1 = a0(bArr, iA0, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            iA0 = a0(bArr, iA1, u42Var);
            augVar.f(u42Var.a);
        }
        return iA0;
    }

    public static final void c(cpy cpyVar, rk5 rk5Var, int i2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-53953464);
        int i3 = i2 | (wceVar2.h(cpyVar) ? 4 : 2);
        if (wceVar2.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarW = phw.w(l7l.b, 3);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarW);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            ja3 ja3Var = jy9.m;
            wceVar = wceVar2;
            vlfVar.I(cpyVar, ut3.J0(new tf20(ja3Var), 0.0f, 0.0f, y29.D, 0.0f, 11), null, null, null, 0, 1, null, null, null, wceVar, (i3 & 14) | 1572864, 0, 956);
            ofj ofjVar = ofj.p;
            tf20 tf20Var = new tf20(ja3Var);
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.D, null, tf20Var, null, null, wceVar, 48, 24);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yyc(cpyVar, i2, (byte) 0);
        }
    }

    public static int c0(byte[] bArr, int i2, u42 u42Var) {
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        if (j2 >= 0) {
            u42Var.b = j2;
            return i3;
        }
        int i4 = i2 + 2;
        byte b2 = bArr[i3];
        long j3 = (j2 & 127) | (((long) (b2 & 127)) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            i5 += 7;
            j3 |= ((long) (b3 & 127)) << i5;
            b2 = b3;
            i4 = i6;
        }
        u42Var.b = j3;
        return i4;
    }

    public static final void d(dp5 dp5Var, Function1 function1, Function0 function0, Function1 function2, a4e a4eVar, Function1 function3, boolean z, boolean z2, rk5 rk5Var, int i2) {
        int i3;
        boolean z3;
        Object obj;
        Object obj2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1153840864);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(dp5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(a4eVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.e(24.0f) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.i(z) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= wceVar.i(z2) ? 67108864 : 33554432;
        }
        if (wceVar.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            ao5 ao5Var = dp5Var.b;
            if (ao5Var != null) {
                boolean z4 = ao5Var instanceof un5;
                l7l l7lVar = l7l.b;
                if (z4) {
                    wceVar.F0(1450531367);
                    un5 un5Var = (un5) ao5Var;
                    o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 24.0f, 0.0f, 2);
                    if (ao5Var instanceof mn5) {
                        obj2 = null;
                        o7lVarH0 = oy2.C(o7lVarH0, null, new cp5(function3, ((mn5) ao5Var).a, (byte) 0));
                    } else {
                        obj2 = null;
                    }
                    if (ao5Var instanceof tn5) {
                        ao5 ao5Var2 = dp5Var.b;
                        ao5Var2.getClass();
                        o7lVarH0 = oy2.C(o7lVarH0, obj2, new e64(dp5Var, a4eVar, (tn5) ao5Var2, (byte) 1));
                    }
                    boolean zH = wceVar.h(ao5Var) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new bp5((Object) ao5Var, (Object) function1, (byte) 0);
                        wceVar.R0(objO0);
                    }
                    oy2.o(un5Var, (Function0) objO0, function0, function2, o7lVarH0, z, wceVar, (i3 & 8064) | ((i3 >> 6) & 458752));
                    wceVar.w(false);
                } else if (ao5Var instanceof zn5) {
                    wceVar.F0(1452604802);
                    zn5 zn5Var = (zn5) ao5Var;
                    yn5 yn5Var = zn5Var.a;
                    o7l o7lVarH1 = ut3.H0(phw.e(l7lVar, 1.0f), 24.0f, 0.0f, 2);
                    if (yn5Var instanceof vn5) {
                        obj = null;
                        o7lVarH1 = oy2.C(o7lVarH1, null, new cp5(function3, ((vn5) yn5Var).a, (byte) 1));
                    } else {
                        obj = null;
                    }
                    if (yn5Var instanceof xn5) {
                        o7lVarH1 = oy2.C(o7lVarH1, obj, new x5(a4eVar, (xn5) yn5Var, (byte) 7));
                    }
                    zfj.z(zn5Var, function1, function2, o7lVarH1, z2, wceVar, (i3 & SyslogConstants.LOG_ALERT) | ((i3 >> 3) & 896) | ((i3 >> 12) & 57344), 0);
                    wceVar.w(false);
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            throw yjx.p(wceVar, 739526014, z3);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i9(dp5Var, function1, function0, function2, a4eVar, function3, z, z2, i2);
        }
    }

    public static int d0(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) {
        rij rijVar = (rij) awgVar;
        int iC0 = c0(bArr, i3, u42Var);
        rijVar.f(u42Var.b);
        while (iC0 < i4) {
            int iA0 = a0(bArr, iC0, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            iC0 = c0(bArr, iA0, u42Var);
            rijVar.f(u42Var.b);
        }
        return iC0;
    }

    public static final void e(final dp5 dp5Var, final Function1 function1, o7l o7lVar, final boolean z, final boolean z2, final boolean z3, final boolean z4, final Function0 function0, rk5 rk5Var, final int i2) {
        final o7l o7lVar2;
        float f2;
        byte b2;
        dp5Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-525395311);
        int i3 = i2 | (wceVar.h(dp5Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384 | (wceVar.e(24.0f) ? 2048 : 1024) | (wceVar.i(z) ? 16384 : 8192) | (wceVar.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.i(z3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.i(z4) ? 8388608 : 4194304) | (wceVar.j(function0) ? 67108864 : 33554432);
        if (wceVar.t0(i3 & 1, (i3 & 38347923) != 38347922)) {
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            float f3 = z ? y29.G : 0.0f;
            float f4 = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, f3, 0.0f, f4, 5);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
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
            if (z) {
                wceVar.F0(1920745552);
                vlf.u.y(new bpy(R.string.trail_advanced_conditions_header), ut3.H0(l7lVar, 24.0f, 0.0f, 2), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
                wceVar.w(false);
            } else {
                wceVar.F0(1920981307);
                wceVar.w(false);
            }
            le8 le8VarA = dp5Var.a;
            if (z4) {
                if (le8VarA instanceof ke8) {
                    ke8 ke8Var = (ke8) le8VarA;
                    tfg tfgVar = ke8Var.a;
                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                    int i4 = 0;
                    for (Object obj : tfgVar.b) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            iz4.p();
                            throw null;
                        }
                        je8 je8Var = (je8) obj;
                        boolean z5 = i4 > 0;
                        cpy cpyVar = je8Var.a;
                        x8g x8gVar = je8Var.b;
                        cpyVar.getClass();
                        arrayList.add(new je8(cpyVar, x8gVar, z5));
                        i4 = i5;
                    }
                    le8VarA = ke8.a(ke8Var, isg.c0(arrayList), 0, 2);
                } else if (!Intrinsics.f(le8VarA, ie8.a) && !Intrinsics.f(le8VarA, he8.a)) {
                    k530.a();
                    return;
                }
                f2 = 24.0f;
            } else {
                f2 = 24.0f;
            }
            cso csoVarM = ut3.M(2, f2, 0.0f);
            boolean z6 = ((i3 & 29360128) == 8388608) | ((i3 & 234881024) == 67108864);
            int i6 = i3 & SyslogConstants.LOG_ALERT;
            boolean z7 = z6 | (i6 == 32);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z7 || objO0 == pk5Var) {
                objO0 = new e43(z4, (Object) function0, (Object) function1, (byte) 1);
                wceVar.R0(objO0);
            }
            mwr.g(le8VarA, csoVarM, (Function1) objO0, phw.e(r15, 1.0f), wceVar, 3072);
            boolean z8 = i6 == 32;
            Object objO1 = wceVar.o0();
            if (z8 || objO1 == pk5Var) {
                objO1 = new qq(function1, (byte) 16);
                wceVar.R0(objO1);
            }
            Function1 function2 = (Function1) objO1;
            boolean z9 = i6 == 32;
            Object objO2 = wceVar.o0();
            if (z9 || objO2 == pk5Var) {
                objO2 = new q0(function1, (byte) 28);
                wceVar.R0(objO2);
            }
            Function0 function3 = (Function0) objO2;
            boolean z10 = i6 == 32;
            Object objO3 = wceVar.o0();
            if (z10 || objO3 == pk5Var) {
                objO3 = new qq(function1, (byte) 17);
                wceVar.R0(objO3);
            }
            Function1 function4 = (Function1) objO3;
            boolean z11 = i6 == 32;
            Object objO4 = wceVar.o0();
            if (z11 || objO4 == pk5Var) {
                b2 = 0;
                objO4 = new zo5(function1, b2);
                wceVar.R0(objO4);
            } else {
                b2 = 0;
            }
            a4e a4eVar = (a4e) objO4;
            if (i6 == 32) {
                b2 = 1;
            }
            Object objO5 = wceVar.o0();
            if (b2 != 0 || objO5 == pk5Var) {
                objO5 = new qq(function1, (byte) 18);
                wceVar.R0(objO5);
            }
            int i7 = i3 << 6;
            d(dp5Var, function2, function3, function4, a4eVar, (Function1) objO5, z2, z3, wceVar, (i7 & 234881024) | (i3 & 14) | ((i3 << 9) & 3670016) | (i7 & 29360128));
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(function1, o7lVar2, z, z2, z3, z4, function0, i2) { // from class: ap5
                public final /* synthetic */ Function1 c;
                public final /* synthetic */ o7l d;
                public final /* synthetic */ boolean e;
                public final /* synthetic */ boolean f;
                public final /* synthetic */ boolean g;
                public final /* synthetic */ boolean h;
                public final /* synthetic */ Function0 i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iI0 = p45.i0(1);
                    khg.e(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj2, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void e0(yr9 yr9Var, m4f m4fVar) {
        boolean z;
        float f2;
        k74 k74VarK = yr9Var.B0().k();
        m4f m4fVar2 = (m4f) yr9Var.B0().c;
        o4f o4fVar = m4fVar.a;
        if (m4fVar.s) {
            return;
        }
        m4fVar.a();
        if (!o4fVar.k()) {
            try {
                m4fVar.a.J(m4fVar.b, m4fVar.c, m4fVar, m4fVar.e);
            } catch (Throwable unused) {
            }
        }
        boolean z2 = o4fVar.O() > 0.0f;
        if (z2) {
            k74VarK.l();
        }
        Canvas canvasB = e31.b(k74VarK);
        boolean zIsHardwareAccelerated = canvasB.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            long j2 = m4fVar.t;
            float f3 = (int) (j2 >> 32);
            float f4 = (int) (j2 & 4294967295L);
            long j3 = m4fVar.u;
            float f5 = ((int) (j3 >> 32)) + f3;
            float f6 = ((int) (j3 & 4294967295L)) + f4;
            float fB = o4fVar.b();
            wz4 wz4VarH = o4fVar.h();
            int iX = o4fVar.x();
            if (fB < 1.0f || iX != 3 || wz4VarH != null || o4fVar.g() == 1) {
                o71 o71VarJ = m4fVar.p;
                if (o71VarJ == null) {
                    o71VarJ = jq6.j();
                    m4fVar.p = o71VarJ;
                }
                o71VarJ.c(fB);
                o71VarJ.d(iX);
                o71VarJ.f(wz4VarH);
                canvasB = canvasB;
                f2 = f3;
                canvasB.saveLayer(f2, f4, f5, f6, jq6.F(o71VarJ));
            } else {
                canvasB.save();
                canvasB = canvasB;
                f2 = f3;
            }
            canvasB.translate(f2, f4);
            canvasB.concat(o4fVar.u());
        }
        boolean z3 = !zIsHardwareAccelerated && m4fVar.w;
        if (z3) {
            k74VarK.q();
            p45 p45VarD = m4fVar.d();
            if (p45VarD instanceof jeo) {
                k74.u(k74VarK, ((jeo) p45VarD).i);
            } else if (p45VarD instanceof keo) {
                v71 v71VarA = m4fVar.m;
                if (v71VarA != null) {
                    v71VarA.a.rewind();
                } else {
                    v71VarA = z71.a();
                    m4fVar.m = v71VarA;
                }
                v71.c(v71VarA, ((keo) p45VarD).i);
                k74VarK.c(v71VarA, 1);
            } else {
                if (!(p45VarD instanceof ieo)) {
                    k530.a();
                    return;
                }
                k74VarK.c(((ieo) p45VarD).i, 1);
            }
        }
        if (m4fVar2 != null) {
            lp3 lp3Var = m4fVar2.r;
            if (!lp3Var.b) {
                fmg.a("Only add dependencies during a tracking");
            }
            ohl ohlVar = (ohl) lp3Var.e;
            if (ohlVar != null) {
                ohlVar.a(m4fVar);
            } else if (((m4f) lp3Var.c) != null) {
                ohl ohlVar2 = kuu.a;
                ohl ohlVar3 = new ohl();
                m4f m4fVar3 = (m4f) lp3Var.c;
                m4fVar3.getClass();
                ohlVar3.a(m4fVar3);
                ohlVar3.a(m4fVar);
                lp3Var.e = ohlVar3;
                lp3Var.c = null;
            } else {
                lp3Var.c = m4fVar;
            }
            ohl ohlVar4 = (ohl) lp3Var.f;
            if (ohlVar4 != null) {
                z = !ohlVar4.l(m4fVar);
            } else if (((m4f) lp3Var.d) != m4fVar) {
                z = true;
            } else {
                lp3Var.d = null;
                z = false;
            }
            if (z) {
                m4fVar.q++;
            }
        }
        if (((d31) k74VarK).a.isHardwareAccelerated()) {
            o4fVar.D(k74VarK);
        } else {
            m74 m74Var = m4fVar.o;
            if (m74Var == null) {
                m74Var = new m74();
                m4fVar.o = m74Var;
            }
            rt60 rt60Var = m74Var.c;
            j39 j39Var = m4fVar.b;
            huh huhVar = m4fVar.c;
            long jK0 = bb20.K0(m4fVar.u);
            j39 j39VarM = rt60Var.m();
            huh huhVarN = rt60Var.n();
            k74 k74VarK2 = rt60Var.k();
            long jO = rt60Var.o();
            m4f m4fVar4 = (m4f) rt60Var.c;
            rt60Var.I(j39Var);
            rt60Var.J(huhVar);
            rt60Var.G(k74VarK);
            rt60Var.K(jK0);
            rt60Var.c = m4fVar;
            k74VarK.q();
            try {
                m4fVar.c(m74Var);
                k74VarK.i();
                rt60Var.I(j39VarM);
                rt60Var.J(huhVarN);
                rt60Var.G(k74VarK2);
                rt60Var.K(jO);
                rt60Var.c = m4fVar4;
            } catch (Throwable th) {
                k74VarK.i();
                rt60Var.I(j39VarM);
                rt60Var.J(huhVarN);
                rt60Var.G(k74VarK2);
                rt60Var.K(jO);
                rt60Var.c = m4fVar4;
                throw th;
            }
        }
        if (z3) {
            k74VarK.i();
        }
        if (z2) {
            k74VarK.r();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasB.restore();
    }

    public static final void f(guj gujVar, vx6 vx6Var, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        gujVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-672953068);
        int i3 = i2 | (wceVar2.h(gujVar) ? 4 : 2) | (wceVar2.f(vx6Var == null ? -1 : vx6Var.ordinal()) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            o7l o7lVarF0 = ut3.F0(o7lVar, y29.E);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarF0);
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
            if (gujVar.a) {
                wceVar2.F0(738427476);
                vlf.r.K((i3 >> 9) & 14, wceVar2, fk3.a.a(l7l.b, jy9.i), function1);
                wceVar2.w(false);
            } else {
                wceVar2.F0(738560404);
                wceVar2.w(false);
            }
            if (vx6Var == null) {
                wceVar2.F0(738591775);
                wceVar2.w(false);
                wceVar = wceVar2;
            } else {
                wceVar2.F0(738591776);
                e3o.u.g(vx6Var.getMessage(), function0, null, null, vx6Var.getIcon(), vx6Var.getIconStyle(), null, null, new kwy(0.0f), null, null, false, wceVar2, (i3 >> 3) & SyslogConstants.LOG_ALERT, 0, 3788);
                wceVar = wceVar2;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(gujVar, vx6Var, function0, function1, o7lVar, i2, (byte) 4);
        }
    }

    public static final void f0(q0e q0eVar) {
        v5g.I(new isx(q0eVar));
    }

    public static final void g(k7w k7wVar, c cVar, vzf vzfVar, q3c q3cVar, q5z q5zVar, z7b z7bVar, z7b z7bVar2, z7b z7bVar3, acb acbVar, vi7 vi7Var, rk5 rk5Var, int i2) {
        int i3;
        q3c q3cVar2;
        z7b z7bVar4;
        z7b z7bVar5;
        z7b z7bVar6;
        acb acbVar2;
        vi7 vi7Var2;
        wce wceVar;
        k7wVar.getClass();
        cVar.getClass();
        vzfVar.getClass();
        q3cVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2010439865);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(k7wVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(cVar) : wceVar2.j(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar2.h(vzfVar) : wceVar2.j(vzfVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            q3cVar2 = q3cVar;
            i3 |= wceVar2.h(q3cVar2) ? 2048 : 1024;
        } else {
            q3cVar2 = q3cVar;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? wceVar2.h(q5zVar) : wceVar2.j(q5zVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            z7bVar4 = z7bVar;
            i3 |= wceVar2.j(z7bVar4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            z7bVar4 = z7bVar;
        }
        if ((1572864 & i2) == 0) {
            z7bVar5 = z7bVar2;
            i3 |= wceVar2.j(z7bVar5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            z7bVar5 = z7bVar2;
        }
        if ((12582912 & i2) == 0) {
            z7bVar6 = z7bVar3;
            i3 |= wceVar2.j(z7bVar6) ? 8388608 : 4194304;
        } else {
            z7bVar6 = z7bVar3;
        }
        if ((100663296 & i2) == 0) {
            acbVar2 = acbVar;
            i3 |= wceVar2.j(acbVar2) ? 67108864 : 33554432;
        } else {
            acbVar2 = acbVar;
        }
        if ((805306368 & i2) == 0) {
            vi7Var2 = vi7Var;
            i3 |= wceVar2.j(vi7Var2) ? 536870912 : 268435456;
        } else {
            vi7Var2 = vi7Var;
        }
        if (wceVar2.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            boolean z = k7wVar.h;
            ipa ipaVarF = bpa.f(null, 3);
            w1b w1bVarG = bpa.g(null, 3);
            gh5 gh5VarK = szr.K(798285679, wceVar2, new rsb(k7wVar, q3cVar2, cVar, vzfVar, z7bVar4, z7bVar5, z7bVar6, q5zVar, acbVar2, vi7Var2, (byte) 0));
            wceVar = wceVar2;
            j740.g(z, null, ipaVarF, w1bVarG, null, gh5VarK, wceVar, 200064, 18);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ssb(k7wVar, cVar, vzfVar, q3cVar, q5zVar, z7bVar, z7bVar2, z7bVar3, acbVar, vi7Var, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01f8 A[LOOP:1: B:77:0x012c->B:105:0x01f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x020c  */
    /* JADX WARN: Code duplicated, block: B:112:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0101  */
    /* JADX WARN: Code duplicated, block: B:71:0x010d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x013c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x013e A[ADDED_TO_REGION] */
    public static final void g0(imk imkVar, imk imkVar2, double d2, imk imkVar3, imk imkVar4, int i2) {
        fhw fhwVar;
        fhw fhwVar2;
        dr00 dr00Var;
        int i3;
        dr00 dr00Var2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        imk imkVar5 = imkVar3;
        Double dValueOf = Double.valueOf(1.0d);
        imkVar.getClass();
        int i20 = imkVar.a;
        int i21 = imkVar.b;
        imkVar2.getClass();
        int i22 = imkVar2.a;
        int i23 = imkVar2.b;
        imkVar4.getClass();
        switch (i2) {
            case 0:
            case 4:
                if (i21 != i22) {
                    k530.l("GEMM: # src1 cols must equal # src2 rows");
                } else {
                    fhwVar = new fhw(i20, i23);
                    if (imkVar5 != null) {
                        i18 = imkVar5.a;
                        i19 = imkVar5.b;
                        if (r0(i2, dr00.GEMM_3_T)) {
                            if (!new fhw(i19, i18).equals(fhwVar)) {
                                k530.l("GEMM_3_T: illegal src3 shape");
                            }
                        } else if (!new fhw(i18, i19).equals(fhwVar)) {
                            k530.l("GEMM: illegal src3 shape");
                        }
                    }
                    if (!fhwVar.equals(new fhw(imkVar4.a, imkVar4.b))) {
                        k530.l("GEMM: illegal dst shape");
                    } else {
                        dr00Var = dr00.GEMM_1_T;
                        if (!r0(i2, dr00Var)) {
                            i20 = i21;
                        }
                        if (r0(i2, dr00Var)) {
                            i3 = 1;
                        } else {
                            i3 = i21;
                        }
                        if (!r0(i2, dr00Var)) {
                            i21 = 1;
                        }
                        dr00Var2 = dr00.GEMM_2_T;
                        if (r0(i2, dr00Var2)) {
                            i4 = 1;
                        } else {
                            i4 = i23;
                        }
                        if (!r0(i2, dr00Var2)) {
                            i23 = 1;
                        }
                        i5 = 0;
                        i6 = fhwVar.b;
                        i7 = fhwVar.a;
                        if (imkVar5 == null) {
                            if (i7 >= 1 || i6 < 1) {
                                k530.l("Matrix.zeros: n, m must be positive integers");
                            } else {
                                int i24 = i7 * i6;
                                double[] dArr = new double[i24];
                                for (int i25 = 0; i25 < i24; i25++) {
                                    dArr[i25] = 0.0d;
                                }
                                imkVar5 = new imk(i7, i6, dArr);
                            }
                        }
                        if (r0(i2, dr00.GEMM_3_T)) {
                            imkVar5.i().r(dValueOf).a(imkVar4);
                        } else {
                            imkVar5.r(dValueOf).a(imkVar4);
                        }
                        i8 = 8;
                        a aVarK = ixr.k(8, ixr.l(0, i7));
                        i9 = aVarK.b;
                        i10 = aVarK.c;
                        i11 = aVarK.d;
                        if ((i11 <= 0 && i9 <= i10) || (i11 < 0 && i10 <= i9)) {
                            while (true) {
                                a aVarK2 = ixr.k(i8, ixr.l(i5, i6));
                                int i26 = aVarK2.b;
                                int i27 = aVarK2.c;
                                i12 = aVarK2.d;
                                if ((i12 > 0 || i26 > i27) && (i12 >= 0 || i27 > i26)) {
                                    i13 = i20;
                                    i14 = i21;
                                    i15 = i7;
                                    i16 = i23;
                                    i17 = i3;
                                } else {
                                    i14 = i21;
                                    while (true) {
                                        a aVarK3 = ixr.k(8, ixr.l(0, i20));
                                        int i28 = aVarK3.b;
                                        i16 = i23;
                                        int i29 = aVarK3.c;
                                        int i30 = aVarK3.d;
                                        if ((i30 <= 0 || i28 > i29) && (i30 >= 0 || i29 > i28)) {
                                            i13 = i20;
                                            i15 = i7;
                                            i17 = i3;
                                        } else {
                                            while (true) {
                                                int i31 = i30;
                                                int iMin = Math.min(i9 + 8, i7);
                                                i15 = i7;
                                                int i32 = i9;
                                                while (i32 < iMin) {
                                                    int i33 = iMin;
                                                    int iMin2 = Math.min(i26 + 8, i6);
                                                    int i34 = i3;
                                                    int i35 = i26;
                                                    while (i35 < iMin2) {
                                                        int i36 = iMin2;
                                                        int iMin3 = Math.min(i28 + 8, i20);
                                                        int i37 = i20;
                                                        double d3 = 0.0d;
                                                        int i38 = i28;
                                                        while (i38 < iMin3) {
                                                            int i39 = i38;
                                                            d3 = (imkVar.c[(i38 * i14) + (i32 * i34)] * d2 * imkVar2.c[(i35 * i16) + (i39 * i4)]) + d3;
                                                            i38 = i39 + 1;
                                                        }
                                                        imkVar4.d(i32, i35, Double.valueOf(imkVar4.b(i32, i35) + d3));
                                                        i35++;
                                                        iMin2 = i36;
                                                        i20 = i37;
                                                    }
                                                    i32++;
                                                    iMin = i33;
                                                    i3 = i34;
                                                }
                                                i13 = i20;
                                                i17 = i3;
                                                if (i28 != i29) {
                                                    i28 += i31;
                                                    i30 = i31;
                                                    i7 = i15;
                                                    i3 = i17;
                                                    i20 = i13;
                                                }
                                            }
                                        }
                                        if (i26 != i27) {
                                            i26 += i12;
                                            i23 = i16;
                                            i7 = i15;
                                            i3 = i17;
                                            i20 = i13;
                                        }
                                    }
                                }
                                if (i9 != i10) {
                                    i9 += i11;
                                    i11 = i11;
                                    i21 = i14;
                                    i23 = i16;
                                    i7 = i15;
                                    i3 = i17;
                                    i20 = i13;
                                    i8 = 8;
                                    i5 = 0;
                                }
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
            case 5:
                if (i20 != i22) {
                    k530.l("GEMM_1_T: # src1 rows must equal # src2 rows");
                } else {
                    fhwVar = new fhw(i21, i23);
                    if (imkVar5 != null) {
                        i18 = imkVar5.a;
                        i19 = imkVar5.b;
                        if (r0(i2, dr00.GEMM_3_T)) {
                            if (!new fhw(i19, i18).equals(fhwVar)) {
                                k530.l("GEMM_3_T: illegal src3 shape");
                            }
                        } else if (!new fhw(i18, i19).equals(fhwVar)) {
                            k530.l("GEMM: illegal src3 shape");
                        }
                    }
                    if (!fhwVar.equals(new fhw(imkVar4.a, imkVar4.b))) {
                        k530.l("GEMM: illegal dst shape");
                    } else {
                        dr00Var = dr00.GEMM_1_T;
                        if (!r0(i2, dr00Var)) {
                            i20 = i21;
                        }
                        if (r0(i2, dr00Var)) {
                            i3 = 1;
                        } else {
                            i3 = i21;
                        }
                        if (!r0(i2, dr00Var)) {
                            i21 = 1;
                        }
                        dr00Var2 = dr00.GEMM_2_T;
                        if (r0(i2, dr00Var2)) {
                            i4 = 1;
                        } else {
                            i4 = i23;
                        }
                        if (!r0(i2, dr00Var2)) {
                            i23 = 1;
                        }
                        i5 = 0;
                        i6 = fhwVar.b;
                        i7 = fhwVar.a;
                        if (imkVar5 == null) {
                            if (i7 >= 1) {
                            }
                            k530.l("Matrix.zeros: n, m must be positive integers");
                        }
                        if (r0(i2, dr00.GEMM_3_T)) {
                            imkVar5.i().r(dValueOf).a(imkVar4);
                        } else {
                            imkVar5.r(dValueOf).a(imkVar4);
                        }
                        i8 = 8;
                        a aVarK4 = ixr.k(8, ixr.l(0, i7));
                        i9 = aVarK4.b;
                        i10 = aVarK4.c;
                        i11 = aVarK4.d;
                        if (i11 <= 0) {
                        }
                        while (true) {
                            a aVarK5 = ixr.k(i8, ixr.l(i5, i6));
                            int i210 = aVarK5.b;
                            int i211 = aVarK5.c;
                            i12 = aVarK5.d;
                            if (i12 > 0) {
                                i13 = i20;
                                i14 = i21;
                                i15 = i7;
                                i16 = i23;
                                i17 = i3;
                            } else {
                                i13 = i20;
                                i14 = i21;
                                i15 = i7;
                                i16 = i23;
                                i17 = i3;
                            }
                            if (i9 != i10) {
                                i9 += i11;
                                i11 = i11;
                                i21 = i14;
                                i23 = i16;
                                i7 = i15;
                                i3 = i17;
                                i20 = i13;
                                i8 = 8;
                                i5 = 0;
                            }
                        }
                    }
                }
                break;
            case 2:
            case 6:
                if (i21 != i23) {
                    k530.l("GEMM_2_T: # src1 cols must equal # src2 columns");
                } else {
                    fhwVar2 = new fhw(i20, i22);
                    fhwVar = fhwVar2;
                    if (imkVar5 != null) {
                        i18 = imkVar5.a;
                        i19 = imkVar5.b;
                        if (r0(i2, dr00.GEMM_3_T)) {
                            if (!new fhw(i19, i18).equals(fhwVar)) {
                                k530.l("GEMM_3_T: illegal src3 shape");
                            }
                        } else if (!new fhw(i18, i19).equals(fhwVar)) {
                            k530.l("GEMM: illegal src3 shape");
                        }
                    }
                    if (!fhwVar.equals(new fhw(imkVar4.a, imkVar4.b))) {
                        k530.l("GEMM: illegal dst shape");
                    } else {
                        dr00Var = dr00.GEMM_1_T;
                        if (!r0(i2, dr00Var)) {
                            i20 = i21;
                        }
                        if (r0(i2, dr00Var)) {
                            i3 = 1;
                        } else {
                            i3 = i21;
                        }
                        if (!r0(i2, dr00Var)) {
                            i21 = 1;
                        }
                        dr00Var2 = dr00.GEMM_2_T;
                        if (r0(i2, dr00Var2)) {
                            i4 = 1;
                        } else {
                            i4 = i23;
                        }
                        if (!r0(i2, dr00Var2)) {
                            i23 = 1;
                        }
                        i5 = 0;
                        i6 = fhwVar.b;
                        i7 = fhwVar.a;
                        if (imkVar5 == null) {
                            if (i7 >= 1) {
                            }
                            k530.l("Matrix.zeros: n, m must be positive integers");
                        }
                        if (r0(i2, dr00.GEMM_3_T)) {
                            imkVar5.i().r(dValueOf).a(imkVar4);
                        } else {
                            imkVar5.r(dValueOf).a(imkVar4);
                        }
                        i8 = 8;
                        a aVarK6 = ixr.k(8, ixr.l(0, i7));
                        i9 = aVarK6.b;
                        i10 = aVarK6.c;
                        i11 = aVarK6.d;
                        if (i11 <= 0) {
                        }
                        while (true) {
                            a aVarK7 = ixr.k(i8, ixr.l(i5, i6));
                            int i212 = aVarK7.b;
                            int i213 = aVarK7.c;
                            i12 = aVarK7.d;
                            if (i12 > 0) {
                                i13 = i20;
                                i14 = i21;
                                i15 = i7;
                                i16 = i23;
                                i17 = i3;
                            } else {
                                i13 = i20;
                                i14 = i21;
                                i15 = i7;
                                i16 = i23;
                                i17 = i3;
                            }
                            if (i9 != i10) {
                                i9 += i11;
                                i11 = i11;
                                i21 = i14;
                                i23 = i16;
                                i7 = i15;
                                i3 = i17;
                                i20 = i13;
                                i8 = 8;
                                i5 = 0;
                            }
                        }
                    }
                }
                break;
            case 3:
            case 7:
                if (i20 != i23) {
                    k530.l("GEMM_1_T + GEMM_2_T: # src1 cols must equal # src2 columns");
                } else {
                    fhwVar2 = new fhw(i21, i22);
                    fhwVar = fhwVar2;
                    if (imkVar5 != null) {
                        i18 = imkVar5.a;
                        i19 = imkVar5.b;
                        if (r0(i2, dr00.GEMM_3_T)) {
                            if (!new fhw(i19, i18).equals(fhwVar)) {
                                k530.l("GEMM_3_T: illegal src3 shape");
                            }
                        } else if (!new fhw(i18, i19).equals(fhwVar)) {
                            k530.l("GEMM: illegal src3 shape");
                        }
                    }
                    if (!fhwVar.equals(new fhw(imkVar4.a, imkVar4.b))) {
                        k530.l("GEMM: illegal dst shape");
                    } else {
                        dr00Var = dr00.GEMM_1_T;
                        if (!r0(i2, dr00Var)) {
                            i20 = i21;
                        }
                        if (r0(i2, dr00Var)) {
                            i3 = 1;
                        } else {
                            i3 = i21;
                        }
                        if (!r0(i2, dr00Var)) {
                            i21 = 1;
                        }
                        dr00Var2 = dr00.GEMM_2_T;
                        if (r0(i2, dr00Var2)) {
                            i4 = 1;
                        } else {
                            i4 = i23;
                        }
                        if (!r0(i2, dr00Var2)) {
                            i23 = 1;
                        }
                        i5 = 0;
                        i6 = fhwVar.b;
                        i7 = fhwVar.a;
                        if (imkVar5 == null) {
                            if (i7 >= 1) {
                            }
                            k530.l("Matrix.zeros: n, m must be positive integers");
                        }
                        if (r0(i2, dr00.GEMM_3_T)) {
                            imkVar5.i().r(dValueOf).a(imkVar4);
                        } else {
                            imkVar5.r(dValueOf).a(imkVar4);
                        }
                        i8 = 8;
                        a aVarK8 = ixr.k(8, ixr.l(0, i7));
                        i9 = aVarK8.b;
                        i10 = aVarK8.c;
                        i11 = aVarK8.d;
                        if (i11 <= 0) {
                        }
                        while (true) {
                            a aVarK9 = ixr.k(i8, ixr.l(i5, i6));
                            int i214 = aVarK9.b;
                            int i215 = aVarK9.c;
                            i12 = aVarK9.d;
                            if (i12 > 0) {
                                i13 = i20;
                                i14 = i21;
                                i15 = i7;
                                i16 = i23;
                                i17 = i3;
                            } else {
                                i13 = i20;
                                i14 = i21;
                                i15 = i7;
                                i16 = i23;
                                i17 = i3;
                            }
                            if (i9 != i10) {
                                i9 += i11;
                                i11 = i11;
                                i21 = i14;
                                i23 = i16;
                                i7 = i15;
                                i3 = i17;
                                i20 = i13;
                                i8 = 8;
                                i5 = 0;
                            }
                        }
                    }
                }
                break;
            default:
                if (i21 != i22) {
                    k530.l("GEMM: # src1 cols must equal # src2 rows");
                } else {
                    fhwVar = new fhw(i20, i23);
                    if (imkVar5 != null) {
                        i18 = imkVar5.a;
                        i19 = imkVar5.b;
                        if (r0(i2, dr00.GEMM_3_T)) {
                            if (!new fhw(i19, i18).equals(fhwVar)) {
                                k530.l("GEMM_3_T: illegal src3 shape");
                            }
                        } else if (!new fhw(i18, i19).equals(fhwVar)) {
                            k530.l("GEMM: illegal src3 shape");
                        }
                    }
                    if (!fhwVar.equals(new fhw(imkVar4.a, imkVar4.b))) {
                        k530.l("GEMM: illegal dst shape");
                    } else {
                        dr00Var = dr00.GEMM_1_T;
                        if (!r0(i2, dr00Var)) {
                            i20 = i21;
                        }
                        if (r0(i2, dr00Var)) {
                            i3 = 1;
                        } else {
                            i3 = i21;
                        }
                        if (!r0(i2, dr00Var)) {
                            i21 = 1;
                        }
                        dr00Var2 = dr00.GEMM_2_T;
                        if (r0(i2, dr00Var2)) {
                            i4 = 1;
                        } else {
                            i4 = i23;
                        }
                        if (!r0(i2, dr00Var2)) {
                            i23 = 1;
                        }
                        i5 = 0;
                        i6 = fhwVar.b;
                        i7 = fhwVar.a;
                        if (imkVar5 == null) {
                            if (i7 >= 1) {
                            }
                            k530.l("Matrix.zeros: n, m must be positive integers");
                        }
                        if (r0(i2, dr00.GEMM_3_T)) {
                            imkVar5.i().r(dValueOf).a(imkVar4);
                        } else {
                            imkVar5.r(dValueOf).a(imkVar4);
                        }
                        i8 = 8;
                        a aVarK10 = ixr.k(8, ixr.l(0, i7));
                        i9 = aVarK10.b;
                        i10 = aVarK10.c;
                        i11 = aVarK10.d;
                        if (i11 <= 0) {
                        }
                        while (true) {
                            a aVarK11 = ixr.k(i8, ixr.l(i5, i6));
                            int i216 = aVarK11.b;
                            int i217 = aVarK11.c;
                            i12 = aVarK11.d;
                            if (i12 > 0) {
                                i13 = i20;
                                i14 = i21;
                                i15 = i7;
                                i16 = i23;
                                i17 = i3;
                            } else {
                                i13 = i20;
                                i14 = i21;
                                i15 = i7;
                                i16 = i23;
                                i17 = i3;
                            }
                            if (i9 != i10) {
                                i9 += i11;
                                i11 = i11;
                                i21 = i14;
                                i23 = i16;
                                i7 = i15;
                                i3 = i17;
                                i20 = i13;
                                i8 = 8;
                                i5 = 0;
                            }
                        }
                    }
                }
                break;
        }
    }

    public static final void h(hzc hzcVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        o7l o7lVar3;
        hzcVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1750729384);
        int i5 = i2 | (wceVar.h(hzcVar) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i5 |= wceVar.j(function0) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i5 | (wceVar.h(o7lVar2) ? 256 : 128);
        }
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            o7l o7lVar4 = i6 != 0 ? l7l.b : o7lVar2;
            c0f.d(phw.b(o7lVar4, 0.0f, 48.0f, 1), null, !(hzcVar instanceof gzc), function0, szr.K(-783923, wceVar, new r07((Object) hzcVar, (byte) 22)), wceVar, ((i4 << 6) & 7168) | 24576, 2);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xyc((byte) 0, i2, i3, o7lVar3, (Object) hzcVar, (Object) function0);
        }
    }

    public static /* synthetic */ void h0(imk imkVar, imk imkVar2, imk imkVar3, imk imkVar4, int i2) {
        double d2 = (i2 & 4) != 0 ? 1.0d : -1.0d;
        if ((i2 & 8) != 0) {
            imkVar3 = null;
        }
        g0(imkVar, imkVar2, d2, imkVar3, imkVar4, 0);
    }

    public static final void i(String str, boolean z, ofy ofyVar, cmf cmfVar, rk5 rk5Var, int i2) {
        int i3;
        str.getClass();
        ofyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1123510113);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar.h(ofyVar) : wceVar.j(ofyVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(cmfVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            String strP = u.p(rr4.w("https://", str, "/wmts/static/heatmaps/", cmfVar.b.getTileSlug(), "/"), cmfVar.a.getTileSlug(), "/{z}/{x}/{y}.png");
            int i4 = i3 << 6;
            j((wxr) al6.L0(new Object[]{strP}, wxr.B, new ya20("overlay.heatmaps", new zac(strP, (byte) 11), 500.0d), wceVar, 0), ksh.Heatmaps.getId(), 1.0d, z, ofyVar, wceVar, (i4 & 7168) | 384 | (i4 & 57344));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) str, z, (Object) ofyVar, (Object) cmfVar, i2, (byte) 9);
        }
    }

    public static void i0(imk imkVar, imk imkVar2, imk imkVar3, imk imkVar4, dr00 dr00Var, int i2) {
        if ((i2 & 8) != 0) {
            imkVar3 = null;
        }
        dr00Var.getClass();
        g0(imkVar, imkVar2, 1.0d, imkVar3, imkVar4, dr00Var.getValue());
    }

    public static final void j(final wxr wxrVar, final String str, final double d2, final boolean z, final ofy ofyVar, rk5 rk5Var, final int i2) {
        int i3;
        wxrVar.getClass();
        str.getClass();
        ofyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(138734663);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(wxrVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.d(d2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (i2 & 32768) == 0 ? wceVar.h(ofyVar) : wceVar.j(ofyVar) ? 16384 : 8192;
        }
        byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            Map map = z ? zmf.b : zmf.a;
            boolean zJ = wceVar.j(map);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new y7a(map, b2);
                wceVar.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            function1.getClass();
            a5c a5cVar = new a5c();
            function1.invoke(a5cVar);
            b5c b5cVarC = a5cVar.c();
            Unit unit = Unit.a;
            boolean z2 = (57344 & i3) == 16384 || ((i3 & 32768) != 0 && wceVar.j(ofyVar));
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new jhb(ofyVar, b3);
                wceVar.R0(objO1);
            }
            isg.f(unit, (Function1) objO1, wceVar);
            wceVar.G0(-1064542226);
            wceVar.G0(-492369756);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new mxr();
                wceVar.R0(objO2);
            }
            wceVar.w(false);
            mxr mxrVar = (mxr) objO2;
            ((nqw) mxrVar.v).setValue(new rl9(d2));
            ((nqw) mxrVar.B).setValue(new ujj(0L));
            ((nqw) mxrVar.C).setValue(new ujj(22L));
            ((nqw) mxrVar.g).setValue(new s05((Value) b5cVarC));
            ((nqw) mxrVar.k).setValue(new pl9(0.0d, 0.95d));
            egj.y(wxrVar, str, mxrVar, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 8);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: rmf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    khg.j(wxrVar, str, d2, z, ofyVar, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static s93 j0(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
        if (intentRegisterReceiver == null) {
            return null;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return new s93((((double) intentRegisterReceiver.getIntExtra("level", -1)) / ((double) intentRegisterReceiver.getIntExtra("scale", -1))) * 100.0d, intExtra == 2 || intExtra == 5);
    }

    public static final void k(lnh lnhVar, gh5 gh5Var, gh5 gh5Var2, gh5 gh5Var3, rk5 rk5Var, int i2) {
        int i3;
        lnhVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1362824950);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(lnhVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(gh5Var3) ? 2048 : 1024;
        }
        if (!wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.w0();
        } else if (lnhVar instanceof jnh) {
            wceVar.F0(290258746);
            hza.i((i3 >> 3) & 14, gh5Var, wceVar, false);
        } else if (lnhVar instanceof inh) {
            wceVar.F0(290260363);
            gh5Var2.invoke(((inh) lnhVar).a, wceVar, Integer.valueOf((i3 >> 3) & SyslogConstants.LOG_ALERT));
            wceVar.w(false);
        } else {
            if (!(lnhVar instanceof knh)) {
                throw yjx.p(wceVar, 290257212, false);
            }
            wceVar.F0(290262507);
            gh5Var3.invoke(((knh) lnhVar).a, wceVar, Integer.valueOf((i3 >> 6) & SyslogConstants.LOG_ALERT));
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) lnhVar, (Object) gh5Var, (Object) gh5Var2, (Object) gh5Var3, i2, (byte) 4);
        }
    }

    public static final Class k0(String str) {
        if (qp6.a.contains(khg.class)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Throwable th) {
            qp6.a(khg.class, th);
            return null;
        }
    }

    public static final void l(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1998621651);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.b(l7lVar, 36.0f, 0.0f, 2), isg.E(uiy.Size200, wceVar, 48));
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG);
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
            hctVar.g(48, 0, wceVar, ln1.q0(l7lVar, -2.0f, 0.0f, 2), l29.d);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqc(i2, b2);
        }
    }

    public static final CoroutineContext l0(bvt bvtVar, boolean z, yk6 yk6Var) {
        sn00 sn00Var = (sn00) yk6Var.getContext().get(sn00.c);
        CoroutineContext coroutineContext = sn00Var != null ? sn00Var.b : null;
        if (!bvtVar.r()) {
            CoroutineContext coroutineContextM = bvtVar.m();
            if (coroutineContext == null) {
                coroutineContext = h.b;
            }
            return coroutineContextM.plus(coroutineContext);
        }
        if (coroutineContext != null) {
            return bvtVar.m().plus(coroutineContext);
        }
        if (!z) {
            return bvtVar.m();
        }
        CoroutineContext coroutineContext2 = bvtVar.b;
        if (coroutineContext2 != null) {
            return coroutineContext2;
        }
        Intrinsics.l("transactionContext");
        throw null;
    }

    public static final void m(Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-249544775);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.j(function0) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(l7lVar, 24.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarI = hzg.i(phw.g(phw.e(l7lVar, 1.0f), 200.0f), pwt.b(16.0f));
            mx8 mx8Var = zfx.a;
            int i4 = i3;
            o7l o7lVarG0 = ut3.G0(yg8.n(o7lVarI, ey8.d.d(wceVar), bb20.k), 24.0f, 16.0f);
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarG0);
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
            vlfVar.y(new bpy(R.string.poi_page_something_went_wrong), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlfVar.C(new bpy(R.string.poi_page_try_again_later), tiy.Size200, ut3.J0(l7lVar, 0.0f, 8.0f, 0.0f, 24.0f, 5), null, null, null, 0, 0, null, wceVar, 432, 0, 1016);
            wceVar = wceVar;
            jy9.r.E(new bpy(R.string.retry), null, function0, null, null, false, false, null, null, 0, 0, wceVar, ((i4 << 6) & 896) | 48, 4088);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i2, (byte) 4);
        }
    }

    public static final Method m0(Class cls, String str, Class... clsArr) {
        if (!qp6.a.contains(khg.class)) {
            try {
                return cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (NoSuchMethodException unused) {
            } catch (Throwable th) {
                qp6.a(khg.class, th);
            }
        }
        return null;
    }

    public static boolean n0(s69 s69Var) {
        return s69Var.e().getIncludeAnnotationArguments();
    }

    public static final void o(u8h u8hVar, egh eghVar, egh eghVar2, String str) {
        emv descriptor = eghVar2.getDescriptor();
        descriptor.getClass();
        u8hVar.getClass();
        jq6.M(u8hVar, descriptor);
        if (yg8.o(descriptor).contains(str)) {
            String strI = eghVar.getDescriptor().i();
            String strI2 = eghVar2.getDescriptor().i();
            throw new JsonEncodingException(u.p(rr4.w("Class '", strI2, "' cannot be serialized ", (u8hVar.a.l == in4.ALL_JSON_OBJECTS && Intrinsics.f(strI, strI2)) ? "in ALL_JSON_OBJECTS class discriminator mode" : fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "as base class '", strI), " because it has property name that conflicts with JSON class discriminator '"), str, "'."), "You can either change class discriminator in JsonConfiguration, or rename property with @SerialName annotation.", null, 8);
        }
    }

    public static boolean o0(s69 s69Var) {
        return s69Var.e().getIncludeEmptyAnnotationArguments();
    }

    public static final void p(al6 al6Var) {
        al6Var.getClass();
        if (al6Var instanceof kmv) {
            k530.f("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (al6Var instanceof e5r) {
            k530.f("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (al6Var instanceof wuq) {
            k530.f("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final Method p0(Class cls, String str, Class... clsArr) {
        if (!qp6.a.contains(khg.class)) {
            try {
                return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (NoSuchMethodException unused) {
            } catch (Throwable th) {
                qp6.a(khg.class, th);
            }
        }
        return null;
    }

    public static final void q(l8i l8iVar, k7i k7iVar, k7i k7iVar2) {
        k7iVar.getClass();
        k7iVar2.getClass();
        if (k7iVar == k7i.INITIALIZED && k7iVar2 == k7i.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + k7i.CREATED + "' to be moved to '" + k7iVar2 + "' in component " + l8iVar).toString());
        }
        k7i k7iVar3 = k7i.DESTROYED;
        if (k7iVar != k7iVar3 || k7iVar == k7iVar2) {
            return;
        }
        throw new IllegalStateException(("State is '" + k7iVar3 + "' and cannot be moved to `" + k7iVar2 + "` in component " + l8iVar).toString());
    }

    public static final ej6 q0(y8o y8oVar) {
        y8oVar.getClass();
        if (h == null) {
            synchronized (g) {
                try {
                    if (h == null) {
                        h = y8oVar.getContext().k();
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ej6 ej6Var = h;
        if (ej6Var != null) {
            return ej6Var;
        }
        k530.f("Failed to create context key");
        return null;
    }

    public static final String r(u8h u8hVar, emv emvVar) {
        emvVar.getClass();
        u8hVar.getClass();
        for (Annotation annotation : emvVar.getAnnotations()) {
            if (annotation instanceof a9h) {
                return ((a9h) annotation).discriminator();
            }
        }
        return u8hVar.a.i;
    }

    public static final boolean r0(int i2, dr00 dr00Var) {
        dr00Var.getClass();
        return (i2 & dr00Var.getValue()) == dr00Var.getValue();
    }

    public static Bitmap s(icg icgVar) {
        int format = icgVar.getFormat();
        if (format == 1) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(icgVar.getWidth(), icgVar.d(), Bitmap.Config.ARGB_8888);
            icgVar.k0()[0].h().rewind();
            ImageProcessingUtil.d(bitmapCreateBitmap, icgVar.k0()[0].h(), icgVar.k0()[0].k());
            return bitmapCreateBitmap;
        }
        if (format == 35) {
            return ImageProcessingUtil.b(icgVar);
        }
        if (format != 256 && format != 4101) {
            wg3.i(icgVar.getFormat(), "Incorrect image format of the input image proxy: ", ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
            return null;
        }
        if (!u0(icgVar.getFormat())) {
            rbc.g(icgVar.getFormat(), "Incorrect image format of the input image proxy: ");
            return null;
        }
        ByteBuffer byteBufferH = icgVar.k0()[0].h();
        int iCapacity = byteBufferH.capacity();
        byte[] bArr = new byte[iCapacity];
        byteBufferH.rewind();
        byteBufferH.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iCapacity, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        k530.o("Decode jpeg byte array failed");
        return null;
    }

    public static final Object s0(Class cls, Object obj, Method method, Object... objArr) {
        if (!qp6.a.contains(khg.class)) {
            try {
                cls.getClass();
                method.getClass();
                if (obj != null) {
                    obj = cls.cast(obj);
                }
                try {
                    return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            } catch (Throwable th) {
                qp6.a(khg.class, th);
                return null;
            }
        }
        return null;
    }

    public static final qi6 t(s7a s7aVar, y8o y8oVar) {
        y8oVar.getClass();
        qi6 qi6VarT = s7aVar.t();
        if (qi6VarT == null) {
            qi6VarT = y8oVar.getContext().root();
        }
        return qi6VarT.b(q0(y8oVar), s7aVar);
    }

    public static boolean t0(r34 r34Var, String str) throws InitializationException {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) r34Var.b(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i2 : iArr) {
                    if (i2 == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (CameraAccessExceptionCompat e2) {
            throw new InitializationException(new CameraUnavailableException(e2));
        }
    }

    public static int u(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) {
        eg3 eg3Var = (eg3) awgVar;
        int iC0 = c0(bArr, i3, u42Var);
        eg3Var.f(u42Var.b != 0);
        while (iC0 < i4) {
            int iA0 = a0(bArr, iC0, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            iC0 = c0(bArr, iA0, u42Var);
            eg3Var.f(u42Var.b != 0);
        }
        return iC0;
    }

    public static boolean u0(int i2) {
        return i2 == 256 || i2 == 4101;
    }

    public static int v(byte[] bArr, int i2, u42 u42Var) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i2, u42Var);
        int i3 = u42Var.a;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.e();
        }
        if (i3 > bArr.length - iA0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i3 == 0) {
            u42Var.c = xr3.d;
            return iA0;
        }
        u42Var.c = xr3.k(bArr, iA0, i3);
        return iA0 + i3;
    }

    public static int v0(Object obj, jwu jwuVar, byte[] bArr, int i2, int i3, int i4, u42 u42Var) throws InvalidProtocolBufferException {
        f fVar = (f) jwuVar;
        int i5 = u42Var.d + 1;
        u42Var.d = i5;
        if (i5 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iF = fVar.F(obj, bArr, i2, i3, i4, u42Var);
        u42Var.d--;
        u42Var.c = obj;
        return iF;
    }

    public static int w(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i3, u42Var);
        int i5 = u42Var.a;
        if (i5 < 0) {
            throw InvalidProtocolBufferException.e();
        }
        if (i5 > bArr.length - iA0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i5 == 0) {
            awgVar.add(xr3.d);
        } else {
            awgVar.add(xr3.k(bArr, iA0, i5));
            iA0 += i5;
        }
        while (iA0 < i4) {
            int iA1 = a0(bArr, iA0, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            iA0 = a0(bArr, iA1, u42Var);
            int i6 = u42Var.a;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.e();
            }
            if (i6 > bArr.length - iA0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i6 == 0) {
                awgVar.add(xr3.d);
            } else {
                awgVar.add(xr3.k(bArr, iA0, i6));
                iA0 += i6;
            }
        }
        return iA0;
    }

    public static int w0(Object obj, jwu jwuVar, byte[] bArr, int i2, int i3, u42 u42Var) throws InvalidProtocolBufferException {
        int iZ = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZ = Z(i4, bArr, iZ, u42Var);
            i4 = u42Var.a;
        }
        int i5 = iZ;
        if (i4 < 0 || i4 > i3 - i5) {
            throw InvalidProtocolBufferException.g();
        }
        int i6 = u42Var.d + 1;
        u42Var.d = i6;
        if (i6 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i7 = i5 + i4;
        jwuVar.j(obj, bArr, i5, i7, u42Var);
        u42Var.d--;
        u42Var.c = obj;
        return i7;
    }

    public static double x(int i2, byte[] bArr) {
        return Double.longBitsToDouble(B(i2, bArr));
    }

    public static final Object x0(bvt bvtVar, boolean z, boolean z2, Function1 function1) {
        bvtVar.getClass();
        bvtVar.a();
        bvtVar.b();
        CoroutineContext coroutineContext = (CoroutineContext) bvtVar.i.get();
        if (coroutineContext == null) {
            coroutineContext = h.b;
        }
        return qri.U(new vw7(coroutineContext, bvtVar, z2, z, function1, null));
    }

    public static int y(int i2, byte[] bArr, int i3, int i4, awg awgVar, u42 u42Var) {
        fl9 fl9Var = (fl9) awgVar;
        fl9Var.f(x(i3, bArr));
        int i5 = i3 + 8;
        while (i5 < i4) {
            int iA0 = a0(bArr, i5, u42Var);
            if (i2 != u42Var.a) {
                break;
            }
            fl9Var.f(Double.longBitsToDouble(B(iA0, bArr)));
            i5 = iA0 + 8;
        }
        return i5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object y0(bvt bvtVar, Function1 function1, yk6 yk6Var) {
        xw7 xw7Var;
        Function1 function2;
        if (yk6Var instanceof xw7) {
            xw7Var = (xw7) yk6Var;
            int i2 = xw7Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                xw7Var.k = i2 - Level.ALL_INT;
            } else {
                xw7Var = new xw7(yk6Var);
            }
        } else {
            xw7Var = new xw7(yk6Var);
        }
        Object objL0 = xw7Var.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = xw7Var.k;
        byte b2 = 1;
        Continuation continuation = null;
        if (i3 == 0) {
            hzg.W(objL0);
            byte b3 = 0;
            if (bvtVar.r()) {
                ax7 ax7Var = new ax7(b3, bvtVar, continuation, function1);
                xw7Var.k = 1;
                Object objG = cvt.G(bvtVar, ax7Var, xw7Var);
                if (objG != obj) {
                    return objG;
                }
            } else if (bvtVar.r() && bvtVar.v() && bvtVar.s()) {
                zw7 zw7Var = new zw7(b2, bvtVar, continuation, function1);
                xw7Var.k = 2;
                Object objY = bvtVar.y(false, zw7Var, xw7Var);
                if (objY != obj) {
                    return objY;
                }
            } else {
                xw7Var.h = bvtVar;
                xw7Var.i = (lwx) function1;
                xw7Var.k = 3;
                objL0 = l0(bvtVar, true, xw7Var);
                function2 = function1;
                if (objL0 != obj) {
                }
            }
        }
        if (i3 == 1) {
            hzg.W(objL0);
            return objL0;
        }
        if (i3 == 2) {
            hzg.W(objL0);
            return objL0;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                hzg.W(objL0);
                return objL0;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Function1 function3 = (Function1) xw7Var.i;
        bvtVar = xw7Var.h;
        hzg.W(objL0);
        function2 = function3;
        ww7 ww7Var = new ww7((Continuation) null, bvtVar, function2);
        xw7Var.h = null;
        xw7Var.i = null;
        xw7Var.k = 4;
        Object objK0 = ln1.K0((CoroutineContext) objL0, ww7Var, xw7Var);
        return objK0 == obj ? obj : objK0;
    }

    public static int z(int i2, byte[] bArr) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object z0(bvt bvtVar, boolean z, boolean z2, Function1 function1, Continuation continuation) {
        bx7 bx7Var;
        boolean z3;
        bvt bvtVar2;
        boolean z4;
        Function1 function2;
        if (continuation instanceof bx7) {
            bx7Var = (bx7) continuation;
            int i2 = bx7Var.m;
            if ((i2 & Level.ALL_INT) != 0) {
                bx7Var.m = i2 - Level.ALL_INT;
            } else {
                bx7Var = new bx7(continuation);
            }
        } else {
            bx7Var = new bx7(continuation);
        }
        bx7 bx7Var2 = bx7Var;
        Object obj = bx7Var2.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = bx7Var2.m;
        if (i3 == 0) {
            hzg.W(obj);
            if (bvtVar.r() && bvtVar.v() && bvtVar.s()) {
                tw7 tw7Var = new tw7(z2, z, bvtVar, null, function1, (byte) 1);
                bx7Var2.m = 1;
                Object objY = bvtVar.y(z, tw7Var, bx7Var2);
                if (objY != vo6Var) {
                    return objY;
                }
            } else {
                z3 = z;
                bx7Var2.h = bvtVar;
                bx7Var2.i = function1;
                bx7Var2.j = z3;
                bx7Var2.k = z2;
                bx7Var2.m = 2;
                CoroutineContext coroutineContextL0 = l0(bvtVar, z2, bx7Var2);
                if (coroutineContextL0 != vo6Var) {
                    bvtVar2 = bvtVar;
                    obj = coroutineContextL0;
                    z4 = z2;
                    function2 = function1;
                }
            }
        }
        if (i3 == 1) {
            hzg.W(obj);
            return obj;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z5 = bx7Var2.k;
        z3 = bx7Var2.j;
        Function1 function3 = bx7Var2.i;
        bvt bvtVar3 = bx7Var2.h;
        hzg.W(obj);
        z4 = z5;
        function2 = function3;
        bvtVar2 = bvtVar3;
        uw7 uw7Var = new uw7((Continuation) null, bvtVar2, z3, z4, function2);
        bx7Var2.h = null;
        bx7Var2.i = null;
        bx7Var2.m = 3;
        Object objK0 = ln1.K0((CoroutineContext) obj, uw7Var, bx7Var2);
        return objK0 == vo6Var ? vo6Var : objK0;
    }
}
