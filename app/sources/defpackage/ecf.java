package defpackage;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Size;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.utils.ImageUtil$CodecFailedException;
import androidx.media3.common.ParserException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.ui.dialog.ErrorDialog;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import com.qazaqtour.model.MapIdentifier;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.mapbox.bindgen.Expected;
import com.mapbox.maps.FeatureStateOperationCallback;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ecf implements uw3, FeatureStateOperationCallback, cm9, hu5, pyj, t8 {
    public final /* synthetic */ byte b;
    public final Object c;

    public ecf(long[] jArr) {
        pgl pglVar;
        this.b = (byte) 23;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            pglVar = new pgl(jArrCopyOf.length);
            int i = pglVar.b;
            if (i < 0) {
                wg3.m("");
                throw null;
            }
            if (jArrCopyOf.length != 0) {
                int length = jArrCopyOf.length + i;
                long[] jArrCopyOf2 = pglVar.a;
                if (jArrCopyOf2.length < length) {
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, Math.max(length, (jArrCopyOf2.length * 3) / 2));
                    pglVar.a = jArrCopyOf2;
                }
                int i2 = pglVar.b;
                if (i != i2) {
                    t52.g(jArrCopyOf2, jArrCopyOf2, jArrCopyOf.length + i, i, i2);
                }
                t52.g(jArrCopyOf, jArrCopyOf2, i, 0, jArrCopyOf.length);
                pglVar.b += jArrCopyOf.length;
            }
        } else {
            pglVar = new pgl();
        }
        this.c = pglVar;
    }

    public static ArrayList c(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(wht.a((wht) it.next(), false));
        }
        return arrayList;
    }

    public static hu2 q(ht2 ht2Var) throws ImageCaptureException {
        hu2 hu2Var = ht2Var.a;
        icg icgVar = (icg) hu2Var.a;
        Rect rect = hu2Var.e;
        try {
            byte[] bArrH0 = khg.H0(icgVar, rect, ht2Var.b, hu2Var.f);
            try {
                u0b u0bVar = new u0b(new k1b(new ByteArrayInputStream(bArrH0)));
                Size size = new Size(rect.width(), rect.height());
                Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
                int i = hu2Var.f;
                Matrix matrix = hu2Var.g;
                RectF rectF = io00.a;
                Matrix matrix2 = new Matrix(matrix);
                matrix2.postTranslate(-rect.left, -rect.top);
                return new hu2(bArrH0, u0bVar, 256, size, rect2, i, matrix2, hu2Var.h);
            } catch (IOException e) {
                throw new ImageCaptureException("Failed to extract Exif from YUV-generated JPEG", e);
            }
        } catch (ImageUtil$CodecFailedException e2) {
            throw new ImageCaptureException("Failed to encode the image to JPEG.", e2);
        }
    }

    public static ArrayList r(String str, List list) {
        List<yht> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (yht yhtVar : list2) {
            boolean zEquals = yhtVar.a.equals(str);
            String str2 = yhtVar.a;
            String str3 = yhtVar.b;
            str3.getClass();
            arrayList.add(new yht(str2, str3, zEquals));
        }
        return arrayList;
    }

    public static ArrayList w(String str, List list) {
        List<wht> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (wht whtVarA : list2) {
            if (Intrinsics.f(whtVarA.a, str)) {
                whtVarA = wht.a(whtVarA, !whtVarA.c);
            }
            arrayList.add(whtVarA);
        }
        return arrayList;
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        byte b = this.b;
        Object obj = this.c;
        str.getClass();
        str2.getClass();
        switch (b) {
            case 11:
                q06 q06Var = ((NavigatorComposeFragment) obj).N1;
                if (q06Var != null) {
                    q06.a(q06Var, "NavigatorComposeFragment", str, str2);
                    return;
                } else {
                    Intrinsics.l("connectionDialogDelegate");
                    throw null;
                }
            default:
                tfj.i((tfj) obj, "TriggerSmartDownloadIfEligibleUseCaseImpl", u.j("Connectivity error downloading ", str, ServerSentEventKt.SPACE, str2), null, 12);
                return;
        }
    }

    @Override // defpackage.hu5
    public void Q() {
        NavigatorComposeFragment navigatorComposeFragment = ((u8m) ((dsm) this.c)).E;
        zt9 zt9Var = navigatorComposeFragment.p0().i;
        ln1.f0((to6) zt9Var.f, null, null, new tqg(zt9Var, null, (byte) 4), 3);
        navigatorComposeFragment.r0().B6(e0m.b);
    }

    public void a(long j) {
        ((pgl) this.c).a(j);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02b6  */
    public void b(int i, int i2, d7c d7cVar) throws ParserException {
        int i3;
        byte b;
        int i4;
        int i5;
        byte b2;
        int i6;
        long j;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        int i11;
        nmk nmkVar = (nmk) this.c;
        dd20 dd20Var = nmkVar.b;
        SparseArray sparseArray = nmkVar.c;
        lop lopVar = nmkVar.m;
        lop lopVar2 = nmkVar.k;
        byte b3 = 2;
        int i12 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (nmkVar.V != 2) {
                    return;
                }
                mmk mmkVar = (mmk) sparseArray.get(nmkVar.b0);
                int i13 = nmkVar.e0;
                lop lopVar3 = nmkVar.r;
                if (i13 != 4 || !"V_VP9".equals(mmkVar.c)) {
                    d7cVar.H(i2);
                    return;
                }
                lopVar3.J(i2);
                d7cVar.readFully(lopVar3.a, 0, i2);
                if (nmkVar.f) {
                    return;
                }
                byte[] bArr = lopVar3.a;
                byte[] bArr2 = gs4.d;
                if (i2 < bArr2.length) {
                    return;
                }
                for (int i14 = 0; i14 < bArr2.length; i14++) {
                    if (bArr[i14] != bArr2[i14]) {
                        return;
                    }
                }
                lopVar3.J(0);
                return;
            }
            if (i == 16877) {
                nmkVar.h(i);
                mmk mmkVar2 = nmkVar.B;
                int i15 = mmkVar2.i;
                if (i15 != 1685485123 && i15 != 1685480259) {
                    d7cVar.H(i2);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                mmkVar2.P = bArr3;
                d7cVar.readFully(bArr3, 0, i2);
                return;
            }
            if (i == 16981) {
                nmkVar.h(i);
                byte[] bArr4 = new byte[i2];
                nmkVar.B.k = bArr4;
                d7cVar.readFully(bArr4, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                d7cVar.readFully(bArr5, 0, i2);
                nmkVar.h(i);
                nmkVar.B.l = new ibz(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(lopVar.a, (byte) 0);
                d7cVar.readFully(lopVar.a, 4 - i2, i2);
                lopVar.M(0);
                nmkVar.D = (int) lopVar.B();
                return;
            }
            if (i == 25506) {
                nmkVar.h(i);
                byte[] bArr6 = new byte[i2];
                nmkVar.B.m = bArr6;
                d7cVar.readFully(bArr6, 0, i2);
                return;
            }
            if (i != 30322) {
                throw ParserException.a("Unexpected id: " + i, null);
            }
            nmkVar.h(i);
            byte[] bArr7 = new byte[i2];
            nmkVar.B.y = bArr7;
            d7cVar.readFully(bArr7, 0, i2);
            return;
        }
        int i16 = 8;
        if (nmkVar.V == 0) {
            nmkVar.b0 = (int) dd20Var.b(d7cVar, false, true, 8);
            nmkVar.c0 = dd20Var.c;
            nmkVar.X = -9223372036854775807L;
            nmkVar.V = (byte) 1;
            lopVar2.J(0);
        }
        mmk mmkVar3 = (mmk) sparseArray.get(nmkVar.b0);
        if (mmkVar3 == null) {
            d7cVar.H(i2 - nmkVar.c0);
            nmkVar.V = (byte) 0;
            return;
        }
        mmkVar3.d0.getClass();
        if (nmkVar.V == 1) {
            nmkVar.n(d7cVar, 3);
            int i17 = (lopVar2.a[2] & 6) >> 1;
            if (i17 == 0) {
                nmkVar.Z = 1;
                int[] iArr2 = nmkVar.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length * 2, 1)];
                }
                nmkVar.a0 = iArr2;
                iArr2[0] = (i2 - nmkVar.c0) - 3;
            } else {
                nmkVar.n(d7cVar, 4);
                int i18 = (lopVar2.a[3] & 255) + 1;
                nmkVar.Z = i18;
                int[] iArr3 = nmkVar.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i18];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i18) {
                        iArr3 = new int[Math.max(iArr3.length * 2, i18)];
                    }
                }
                nmkVar.a0 = iArr3;
                if (i17 == 2) {
                    int i19 = (i2 - nmkVar.c0) - 4;
                    int i20 = nmkVar.Z;
                    Arrays.fill(iArr3, 0, i20, i19 / i20);
                } else {
                    if (i17 == 1) {
                        int i21 = 0;
                        int i22 = 0;
                        int i23 = i3;
                        while (true) {
                            i8 = nmkVar.Z - 1;
                            iArr = nmkVar.a0;
                            if (i21 >= i8) {
                                break;
                            }
                            iArr[i21] = 0;
                            while (true) {
                                i9 = i23 + 1;
                                nmkVar.n(d7cVar, i9);
                                int i24 = lopVar2.a[i23] & 255;
                                int[] iArr4 = nmkVar.a0;
                                i10 = iArr4[i21] + i24;
                                iArr4[i21] = i10;
                                if (i24 != 255) {
                                    break;
                                } else {
                                    i23 = i9;
                                }
                            }
                            i22 += i10;
                            i21++;
                            i23 = i9;
                        }
                        iArr[i8] = ((i2 - nmkVar.c0) - i23) - i22;
                    } else {
                        if (i17 != 3) {
                            throw ParserException.a("Unexpected lacing value: " + i17, null);
                        }
                        int i25 = 0;
                        int i26 = 0;
                        int i27 = i3;
                        while (true) {
                            int i28 = nmkVar.Z - 1;
                            int[] iArr5 = nmkVar.a0;
                            if (i25 >= i28) {
                                b = b3;
                                i4 = i12;
                                iArr5[i28] = ((i2 - nmkVar.c0) - i27) - i26;
                                break;
                            }
                            iArr5[i25] = i12;
                            int i29 = i27 + 1;
                            nmkVar.n(d7cVar, i29);
                            if (lopVar2.a[i27] == 0) {
                                throw ParserException.a("No valid varint length mask found", null);
                            }
                            int i30 = i12;
                            while (true) {
                                if (i30 >= i16) {
                                    i5 = i16;
                                    b2 = b3;
                                    i6 = i12;
                                    j = 0;
                                    i7 = i29;
                                    break;
                                }
                                i5 = i16;
                                int i31 = 1 << (7 - i30);
                                i6 = i12;
                                if ((lopVar2.a[i27] & i31) != 0) {
                                    i7 = i29 + i30;
                                    nmkVar.n(d7cVar, i7);
                                    b2 = b3;
                                    j = (~i31) & lopVar2.a[i27] & 255;
                                    while (i29 < i7) {
                                        j = (j << i5) | ((long) (lopVar2.a[i29] & 255));
                                        i29++;
                                    }
                                    if (i25 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i30 * 7) + 6)) - 1;
                                    break;
                                }
                                i30++;
                                i12 = i6;
                                i16 = i5;
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                throw ParserException.a("EBML lacing sample size out of range.", null);
                            }
                            int i32 = (int) j;
                            int[] iArr6 = nmkVar.a0;
                            if (i25 != 0) {
                                i32 += iArr6[i25 - 1];
                            }
                            iArr6[i25] = i32;
                            i26 += i32;
                            i25++;
                            i27 = i7;
                            i12 = i6;
                            i16 = i5;
                            b3 = b2;
                        }
                    }
                    byte[] bArr8 = lopVar2.a;
                    nmkVar.W = nmkVar.p((bArr8[1] & 255) | (bArr8[i4] << 8)) + nmkVar.T;
                    if (mmkVar3.f != 1 || (i == 163 && (lopVar2.a[b] & 128) == 128)) {
                        i11 = 1;
                    } else {
                        i11 = i4;
                    }
                    nmkVar.d0 = i11;
                    nmkVar.V = b;
                    nmkVar.Y = i4;
                }
            }
            b = 2;
            i4 = 0;
            byte[] bArr9 = lopVar2.a;
            nmkVar.W = nmkVar.p((bArr9[1] & 255) | (bArr9[i4] << 8)) + nmkVar.T;
            if (mmkVar3.f != 1) {
                i11 = 1;
            } else {
                i11 = 1;
            }
            nmkVar.d0 = i11;
            nmkVar.V = b;
            nmkVar.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i33 = nmkVar.Y;
                if (i33 >= nmkVar.Z) {
                    nmkVar.V = (byte) 0;
                    return;
                }
                nmkVar.i(mmkVar3, ((long) ((nmkVar.Y * mmkVar3.g) / 1000)) + nmkVar.W, nmkVar.d0, nmkVar.r(d7cVar, mmkVar3, nmkVar.a0[i33], false), 0);
                nmkVar.Y++;
            }
        } else {
            while (true) {
                int i34 = nmkVar.Y;
                if (i34 >= nmkVar.Z) {
                    return;
                }
                int[] iArr7 = nmkVar.a0;
                iArr7[i34] = nmkVar.r(d7cVar, mmkVar3, iArr7[i34], true);
                nmkVar.Y++;
            }
        }
    }

    @Override // defpackage.pyj
    public void d(MapIdentifier mapIdentifier) {
        if (mapIdentifier != null) {
            RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) this.c;
            cv5 cv5Var = RecordingDetailFragment.P;
            ln1.f0(vbh.B(recordingDetailFragment.getLifecycle()), null, null, new kbs(recordingDetailFragment, mapIdentifier, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object e(String str, yk6 yk6Var) {
        dcf dcfVar;
        if (yk6Var instanceof dcf) {
            dcfVar = (dcf) yk6Var;
            int i = dcfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                dcfVar.j = i - Level.ALL_INT;
            } else {
                dcfVar = new dcf(this, yk6Var);
            }
        } else {
            dcfVar = new dcf(this, yk6Var);
        }
        Object objA = dcfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dcfVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            pgf pgfVar = (pgf) this.c;
            dcfVar.j = 1;
            objA = pgfVar.a(str, dcfVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        a9f a9fVar = (a9f) ((lbt) objA).b;
        if (a9fVar != null) {
            return a9fVar.getId();
        }
        return null;
    }

    public void f(int i, long j) throws ParserException {
        nmk nmkVar = (nmk) this.c;
        if (i == 136) {
            nmkVar.h(i);
            nmkVar.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            nmkVar.k(i).e = j;
            return;
        }
        if (i == 145) {
            nmkVar.k(i).b = j;
            return;
        }
        if (i == 146) {
            nmkVar.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (nmkVar.C) {
                return;
            }
            nmkVar.g(i);
            if (nmkVar.K == -1) {
                nmkVar.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (nmkVar.C) {
                return;
            }
            nmkVar.g(i);
            if (nmkVar.J == -1) {
                nmkVar.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw ParserException.a("ContentEncodingOrder " + j + " not supported", null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw ParserException.a("ContentEncodingScope " + j + " not supported", null);
        }
        if (i == 29636) {
            nmkVar.k(i).a = j;
            return;
        }
        if (i == 29637) {
            nmkVar.h(i);
            nmkVar.B.e = j;
            return;
        }
        switch (i) {
            case 131:
                int i2 = (int) j;
                if (i2 == 1) {
                    nmkVar.h(i);
                    nmkVar.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    nmkVar.h(i);
                    nmkVar.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    nmkVar.h(i);
                    nmkVar.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    nmkVar.h(i);
                    nmkVar.B.f = -1;
                    return;
                } else {
                    nmkVar.h(i);
                    nmkVar.B.f = 5;
                    return;
                }
            case SyslogConstants.LOG_LOCAL3 /* 152 */:
                nmkVar.k(i).d = j == 1;
                return;
            case 155:
                nmkVar.X = nmkVar.p(j);
                return;
            case 159:
                nmkVar.h(i);
                nmkVar.B.Q = (int) j;
                return;
            case SyslogConstants.LOG_LOCAL6 /* 176 */:
                nmkVar.h(i);
                nmkVar.B.o = (int) j;
                return;
            case 179:
                if (nmkVar.C) {
                    return;
                }
                nmkVar.g(i);
                nmkVar.H = nmkVar.p(j);
                return;
            case 186:
                nmkVar.h(i);
                nmkVar.B.p = (int) j;
                return;
            case 215:
                nmkVar.h(i);
                nmkVar.B.d = (int) j;
                return;
            case 231:
                nmkVar.T = nmkVar.p(j);
                return;
            case 238:
                nmkVar.e0 = (int) j;
                return;
            case 247:
                if (nmkVar.C) {
                    return;
                }
                nmkVar.g(i);
                nmkVar.I = (int) j;
                return;
            case 251:
                nmkVar.f0 = true;
                return;
            case 16871:
                nmkVar.h(i);
                nmkVar.B.i = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw ParserException.a("ContentCompAlgo " + j + " not supported", null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw ParserException.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw ParserException.a("EBMLReadVersion " + j + " not supported", null);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw ParserException.a("ContentEncAlgo " + j + " not supported", null);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw ParserException.a("AESSettingsCipherMode " + j + " not supported", null);
            case 21420:
                nmkVar.E = j + nmkVar.u;
                return;
            case 21432:
                int i3 = (int) j;
                nmkVar.h(i);
                if (i3 == 0) {
                    nmkVar.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    nmkVar.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    nmkVar.B.z = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    nmkVar.B.z = 3;
                    return;
                }
            case 21680:
                nmkVar.h(i);
                nmkVar.B.r = (int) j;
                return;
            case 21682:
                nmkVar.h(i);
                nmkVar.B.t = (int) j;
                return;
            case 21690:
                nmkVar.h(i);
                nmkVar.B.s = (int) j;
                return;
            case 21930:
                nmkVar.h(i);
                nmkVar.B.a0 = j == 1;
                return;
            case 21938:
                nmkVar.h(i);
                nmkVar.B.q = (int) j;
                return;
            case 21998:
                nmkVar.h(i);
                nmkVar.B.h = (int) j;
                return;
            case 22186:
                nmkVar.h(i);
                nmkVar.B.U = j;
                return;
            case 22203:
                nmkVar.h(i);
                nmkVar.B.V = j;
                return;
            case 25188:
                nmkVar.h(i);
                nmkVar.B.R = (int) j;
                return;
            case 30114:
                nmkVar.g0 = j;
                return;
            case 30321:
                nmkVar.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    nmkVar.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    nmkVar.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    nmkVar.B.u = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    nmkVar.B.u = 3;
                    return;
                }
            case 2352003:
                nmkVar.h(i);
                nmkVar.B.g = (int) j;
                return;
            case 2807729:
                nmkVar.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        nmkVar.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            nmkVar.B.C = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            nmkVar.B.C = 1;
                            return;
                        }
                    case 21946:
                        nmkVar.h(i);
                        int iG = xz4.g((int) j);
                        if (iG != -1) {
                            nmkVar.B.B = iG;
                            return;
                        }
                        return;
                    case 21947:
                        nmkVar.h(i);
                        int iF = xz4.f((int) j);
                        if (iF != -1) {
                            nmkVar.B.A = iF;
                            return;
                        }
                        return;
                    case 21948:
                        nmkVar.h(i);
                        nmkVar.B.D = (int) j;
                        return;
                    case 21949:
                        nmkVar.h(i);
                        nmkVar.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public vo6 g(long j, Long l, boolean z, ihs ihsVar, dfs dfsVar, yk6 yk6Var) {
        vvv vvvVar;
        if (yk6Var instanceof vvv) {
            vvvVar = (vvv) yk6Var;
            int i = vvvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vvvVar.j = i - Level.ALL_INT;
            } else {
                vvvVar = new vvv(this, yk6Var);
            }
        } else {
            vvvVar = new vvv(this, yk6Var);
        }
        Object obj = vvvVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vvvVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            dfsVar.C6(oo3.S(h.b, new uds(this, j, null, (byte) 6)).m(), new gv6(Boolean.valueOf(z), (byte) 2));
            g1s g1sVar = dfsVar.y;
            zjp zjpVar = new zjp(ihsVar, l, (byte) 17);
            vvvVar.j = 1;
            if (g1sVar.b.collect(zjpVar, vvvVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object h(yk6 yk6Var) {
        udo udoVar;
        if (yk6Var instanceof udo) {
            udoVar = (udo) yk6Var;
            int i = udoVar.j;
            if ((i & Level.ALL_INT) != 0) {
                udoVar.j = i - Level.ALL_INT;
            } else {
                udoVar = new udo(this, yk6Var);
            }
        } else {
            udoVar = new udo(this, yk6Var);
        }
        Object objF = udoVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = udoVar.j;
        if (i2 == 0) {
            hzg.W(objF);
            udoVar.j = 1;
            objF = ((j6b) this.c).f(ddo.h, udoVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        return Boolean.valueOf(objF != feo.CONTROL);
    }

    @Override // defpackage.cm9
    public void i(String str) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 11:
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) obj;
                try {
                    ErrorDialog errorDialog = new ErrorDialog();
                    Bundle bundle = new Bundle();
                    bundle.putString("ERROR_MESSAGE", str);
                    errorDialog.setArguments(bundle);
                    errorDialog.b0(navigatorComposeFragment.getChildFragmentManager(), "ErrorDialog");
                } catch (IllegalStateException e) {
                    tfj.h(navigatorComposeFragment.getTelemetry().a(), "MapLayerMenuSheetFragment", rr4.l("Unable to display error: ", str), e, null, null, 24);
                    return;
                }
                break;
            default:
                tfj.i((tfj) obj, "TriggerSmartDownloadIfEligibleUseCaseImpl", rr4.l("Error when downloading ", str), null, 12);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    public ehh j(KeyEvent keyEvent) {
        ehh ehhVar;
        ehh ehhVar2;
        int i = nn1.m;
        int iL = j62.L(keyEvent);
        long jP = cd2.p(keyEvent.getKeyCode());
        if (xgh.a(jP, xgh.u)) {
            if (iL == 0 || iL == 8) {
                ehhVar = ehh.DELETE_PREV_CHAR;
            } else {
                int i2 = nn1.n;
                if (iL == 12) {
                    ehhVar = ehh.DELETE_PREV_CHAR;
                } else if (iL == 2 || iL == 10) {
                    ehhVar = ehh.DELETE_PREV_WORD;
                } else {
                    ehhVar = null;
                }
            }
        } else if ((xgh.a(jP, xgh.t) || xgh.a(jP, xgh.G)) && (iL == 0 || iL == 8 || iL == 2 || iL == 10)) {
            ehhVar = ehh.NEW_LINE;
        } else {
            ehhVar = null;
        }
        if (ehhVar != null) {
            return ehhVar;
        }
        int iL2 = j62.L(keyEvent);
        if (iL2 == 10) {
            long jP2 = cd2.p(keyEvent.getKeyCode());
            if (xgh.a(jP2, xgh.f) || xgh.a(jP2, xgh.L)) {
                ehhVar2 = ehh.SELECT_LEFT_WORD;
            } else if (xgh.a(jP2, xgh.g) || xgh.a(jP2, xgh.M)) {
                ehhVar2 = ehh.SELECT_RIGHT_WORD;
            } else if (xgh.a(jP2, xgh.d) || xgh.a(jP2, xgh.J)) {
                ehhVar2 = ehh.SELECT_PREV_PARAGRAPH;
            } else if (xgh.a(jP2, xgh.e) || xgh.a(jP2, xgh.K)) {
                ehhVar2 = ehh.SELECT_NEXT_PARAGRAPH;
            } else {
                ehhVar2 = null;
            }
        } else if (iL2 == 2) {
            long jP3 = cd2.p(keyEvent.getKeyCode());
            if (xgh.a(jP3, xgh.f) || xgh.a(jP3, xgh.L)) {
                ehhVar2 = ehh.LEFT_WORD;
            } else if (xgh.a(jP3, xgh.g) || xgh.a(jP3, xgh.M)) {
                ehhVar2 = ehh.RIGHT_WORD;
            } else if (xgh.a(jP3, xgh.d) || xgh.a(jP3, xgh.J)) {
                ehhVar2 = ehh.PREV_PARAGRAPH;
            } else if (xgh.a(jP3, xgh.e) || xgh.a(jP3, xgh.K)) {
                ehhVar2 = ehh.NEXT_PARAGRAPH;
            } else if (xgh.a(jP3, xgh.m)) {
                ehhVar2 = ehh.DELETE_PREV_CHAR;
            } else if (xgh.a(jP3, xgh.v)) {
                ehhVar2 = ehh.DELETE_NEXT_WORD;
            } else if (xgh.a(jP3, xgh.D)) {
                ehhVar2 = ehh.DESELECT;
            } else {
                ehhVar2 = null;
            }
        } else if (iL2 == 8) {
            long jP4 = cd2.p(keyEvent.getKeyCode());
            if (xgh.a(jP4, xgh.x) || xgh.a(jP4, xgh.N)) {
                ehhVar2 = ehh.SELECT_LINE_START;
            } else if (xgh.a(jP4, xgh.y) || xgh.a(jP4, xgh.O)) {
                ehhVar2 = ehh.SELECT_LINE_END;
            } else {
                ehhVar2 = null;
            }
        } else if (iL2 == 1 && xgh.a(cd2.p(keyEvent.getKeyCode()), xgh.v)) {
            ehhVar2 = ehh.DELETE_TO_LINE_END;
        } else {
            ehhVar2 = null;
        }
        if (ehhVar2 != null) {
            return ehhVar2;
        }
        int iL3 = j62.L(keyEvent);
        if (iL3 == 10) {
            if (xgh.a(cd2.p(keyEvent.getKeyCode()), xgh.q)) {
                return ehh.REDO;
            }
            return null;
        }
        if (iL3 == 2) {
            long jP5 = cd2.p(keyEvent.getKeyCode());
            if (xgh.a(jP5, xgh.l) || xgh.a(jP5, xgh.z) || xgh.a(jP5, xgh.R)) {
                return ehh.COPY;
            }
            if (xgh.a(jP5, xgh.n)) {
                return ehh.PASTE;
            }
            if (xgh.a(jP5, xgh.o)) {
                return ehh.CUT;
            }
            if (xgh.a(jP5, xgh.k)) {
                return ehh.SELECT_ALL;
            }
            if (xgh.a(jP5, xgh.p)) {
                return ehh.REDO;
            }
            if (xgh.a(jP5, xgh.q)) {
                return ehh.UNDO;
            }
            return null;
        }
        if (iL3 == 8) {
            long jP6 = cd2.p(keyEvent.getKeyCode());
            if (xgh.a(jP6, xgh.f) || xgh.a(jP6, xgh.L)) {
                return ehh.SELECT_LEFT_CHAR;
            }
            if (xgh.a(jP6, xgh.g) || xgh.a(jP6, xgh.M)) {
                return ehh.SELECT_RIGHT_CHAR;
            }
            if (xgh.a(jP6, xgh.d) || xgh.a(jP6, xgh.J)) {
                return ehh.SELECT_UP;
            }
            if (xgh.a(jP6, xgh.e) || xgh.a(jP6, xgh.K)) {
                return ehh.SELECT_DOWN;
            }
            if (xgh.a(jP6, xgh.E) || xgh.a(jP6, xgh.P)) {
                return ehh.SELECT_PAGE_UP;
            }
            if (xgh.a(jP6, xgh.F) || xgh.a(jP6, xgh.Q)) {
                return ehh.SELECT_PAGE_DOWN;
            }
            if (xgh.a(jP6, xgh.x) || xgh.a(jP6, xgh.N)) {
                return ehh.SELECT_LINE_START;
            }
            if (xgh.a(jP6, xgh.y) || xgh.a(jP6, xgh.O)) {
                return ehh.SELECT_LINE_END;
            }
            if (xgh.a(jP6, xgh.z) || xgh.a(jP6, xgh.R)) {
                return ehh.PASTE;
            }
            return null;
        }
        if (iL3 != 0) {
            return null;
        }
        long jP7 = cd2.p(keyEvent.getKeyCode());
        if (xgh.a(jP7, xgh.f) || xgh.a(jP7, xgh.L)) {
            return ehh.LEFT_CHAR;
        }
        if (xgh.a(jP7, xgh.g) || xgh.a(jP7, xgh.M)) {
            return ehh.RIGHT_CHAR;
        }
        if (xgh.a(jP7, xgh.d) || xgh.a(jP7, xgh.J)) {
            return ehh.UP;
        }
        if (xgh.a(jP7, xgh.e) || xgh.a(jP7, xgh.K)) {
            return ehh.DOWN;
        }
        if (xgh.a(jP7, xgh.h)) {
            return ehh.CENTER;
        }
        if (xgh.a(jP7, xgh.E) || xgh.a(jP7, xgh.P)) {
            return ehh.PAGE_UP;
        }
        if (xgh.a(jP7, xgh.F) || xgh.a(jP7, xgh.Q)) {
            return ehh.PAGE_DOWN;
        }
        if (xgh.a(jP7, xgh.x) || xgh.a(jP7, xgh.N)) {
            return ehh.LINE_START;
        }
        if (xgh.a(jP7, xgh.y) || xgh.a(jP7, xgh.O)) {
            return ehh.LINE_END;
        }
        if (xgh.a(jP7, xgh.t) || xgh.a(jP7, xgh.G)) {
            return ehh.NEW_LINE;
        }
        if (xgh.a(jP7, xgh.u)) {
            return ehh.DELETE_PREV_CHAR;
        }
        if (xgh.a(jP7, xgh.v)) {
            return ehh.DELETE_NEXT_CHAR;
        }
        if (xgh.a(jP7, xgh.C)) {
            return ehh.PASTE;
        }
        if (xgh.a(jP7, xgh.A)) {
            return ehh.CUT;
        }
        if (xgh.a(jP7, xgh.B)) {
            return ehh.COPY;
        }
        if (xgh.a(jP7, xgh.r)) {
            return ehh.TAB;
        }
        return null;
    }

    public nok k(qzg qzgVar, xn8 xn8Var, long j) {
        return ((suh) this.c).c(qzgVar, xn8Var, j);
    }

    public xdd l() {
        Continuation continuation = null;
        byte b = 1;
        return new xdd(new tr(new cgu(new ibd((p9b) this.c, continuation, (byte) 2)), HttpConstants.CR), new dwk(3, continuation, b), b);
    }

    public void m(int i) {
        Object next;
        pqr pqrVar;
        pgq.Companion.getClass();
        Iterator<E> it = pgq.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((pgq) next).getCode() != i);
        pgq pgqVar = (pgq) next;
        if (pgqVar == null) {
            pgqVar = pgq.GenericError;
        }
        for (xrr xrrVar : ((mgq) this.c).h) {
            pgq.Companion.getClass();
            pgqVar.getClass();
            switch (ngq.a[pgqVar.ordinal()]) {
                case 1:
                    pqrVar = pqr.GenericError;
                    break;
                case 2:
                    pqrVar = pqr.NetworkError;
                    break;
                case 3:
                    pqrVar = pqr.NotConnectedToStore;
                    break;
                case 4:
                    pqrVar = pqr.UserBillingError;
                    break;
                case 5:
                    pqrVar = pqr.ItemAlreadyOwned;
                    break;
                case 6:
                    pqrVar = pqr.OperationFailedItemNotOwned;
                    break;
                case 7:
                    pqrVar = pqr.StoreOperationNotAvailableOnDevice;
                    break;
                case 8:
                    pqrVar = pqr.ItemNotAvailableForPurchase;
                    break;
                case 9:
                    pqrVar = pqr.DeveloperError;
                    break;
                case 10:
                    pqrVar = pqr.UnableToFetchSubscriptionFromStore;
                    break;
                default:
                    k530.a();
                    return;
            }
            xrrVar.a(pqrVar);
        }
    }

    public URLConnection n() {
        return ((URL) this.c).openConnection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r1 != (-1)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.hu2 o(defpackage.ht2 r11, int r12) {
        /*
            r10 = this;
            hu2 r11 = r11.a
            java.lang.Object r10 = r10.c
            ykg r10 = (defpackage.ykg) r10
            java.lang.Object r0 = r11.a
            icg r0 = (defpackage.icg) r0
            java.lang.Object r10 = r10.c
            androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk r10 = (androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk) r10
            r1 = 0
            if (r10 != 0) goto L29
            kx50[] r10 = r0.k0()
            r10 = r10[r1]
            java.nio.ByteBuffer r10 = r10.h()
            int r0 = r10.capacity()
            byte[] r0 = new byte[r0]
            r10.rewind()
            r10.get(r0)
        L27:
            r2 = r0
            goto L84
        L29:
            kx50[] r10 = r0.k0()
            r10 = r10[r1]
            java.nio.ByteBuffer r10 = r10.h()
            int r0 = r10.capacity()
            byte[] r2 = new byte[r0]
            r10.rewind()
            r10.get(r2)
            r3 = 2
            r4 = r3
        L41:
            int r5 = r4 + 4
            r6 = -1
            if (r5 > r0) goto L68
            r5 = r2[r4]
            if (r5 == r6) goto L4b
            goto L68
        L4b:
            if (r5 != r6) goto L56
            int r5 = r4 + 1
            r5 = r2[r5]
            r6 = -38
            if (r5 != r6) goto L56
            goto L7b
        L56:
            int r5 = r4 + 2
            r5 = r2[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            int r6 = r4 + 3
            r6 = r2[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r5 = r5 | r6
            int r5 = r5 + r3
            int r4 = r4 + r5
            goto L41
        L68:
            int r1 = r3 + 1
            if (r1 <= r0) goto L6e
            r1 = r6
            goto L79
        L6e:
            r4 = r2[r3]
            if (r4 != r6) goto L9a
            r4 = r2[r1]
            r5 = -40
            if (r4 != r5) goto L9a
            r1 = r3
        L79:
            if (r1 == r6) goto L84
        L7b:
            int r10 = r10.limit()
            byte[] r0 = java.util.Arrays.copyOfRange(r2, r1, r10)
            goto L27
        L84:
            u0b r3 = r11.b
            java.util.Objects.requireNonNull(r3)
            android.util.Size r5 = r11.d
            android.graphics.Rect r6 = r11.e
            int r7 = r11.f
            android.graphics.Matrix r8 = r11.g
            b24 r9 = r11.h
            hu2 r1 = new hu2
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
        L9a:
            r4 = r12
            r3 = r1
            r12 = r4
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ecf.o(ht2, int):hu2");
    }

    @Override // defpackage.t8
    public boolean p(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.c;
        if (!swipeDismissBehavior.v(view)) {
            return false;
        }
        WeakHashMap weakHashMap = tj20.a;
        boolean z = view.getLayoutDirection() == 1;
        byte b = swipeDismissBehavior.d;
        view.offsetLeftAndRight((!(b == 0 && z) && (b != 1 || z)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        owm owmVar = swipeDismissBehavior.b;
        if (owmVar != null) {
            owmVar.i0(view);
        }
        return true;
    }

    @Override // com.mapbox.maps.FeatureStateOperationCallback
    public void run(Expected expected) {
        expected.getClass();
        d74 d74Var = (d74) this.c;
        ect ectVar = gct.c;
        d74Var.resumeWith(expected);
    }

    public void s(long j, int i, long j2) throws ParserException {
        nmk nmkVar = (nmk) this.c;
        nmkVar.q0.getClass();
        if (i == 128) {
            nmkVar.k(i).h = null;
            nmkVar.k(i).i = null;
            return;
        }
        if (i == 160) {
            nmkVar.f0 = false;
            nmkVar.g0 = 0L;
            return;
        }
        if (i == 174) {
            mmk mmkVar = new mmk();
            mmkVar.o = -1;
            mmkVar.p = -1;
            mmkVar.q = -1;
            mmkVar.r = -1;
            mmkVar.s = -1;
            mmkVar.t = 0;
            mmkVar.u = -1;
            mmkVar.v = 0.0f;
            mmkVar.w = 0.0f;
            mmkVar.x = 0.0f;
            mmkVar.y = null;
            mmkVar.z = -1;
            mmkVar.A = -1;
            mmkVar.B = -1;
            mmkVar.C = -1;
            mmkVar.D = 1000;
            mmkVar.E = 200;
            mmkVar.F = -1.0f;
            mmkVar.G = -1.0f;
            mmkVar.H = -1.0f;
            mmkVar.I = -1.0f;
            mmkVar.J = -1.0f;
            mmkVar.K = -1.0f;
            mmkVar.L = -1.0f;
            mmkVar.M = -1.0f;
            mmkVar.N = -1.0f;
            mmkVar.O = -1.0f;
            mmkVar.Q = 1;
            mmkVar.R = -1;
            mmkVar.S = -1;
            mmkVar.T = 8000;
            mmkVar.U = 0L;
            mmkVar.V = 0L;
            mmkVar.X = false;
            mmkVar.b0 = true;
            mmkVar.c0 = "eng";
            nmkVar.B = mmkVar;
            mmkVar.a = nmkVar.y;
            return;
        }
        if (i == 187) {
            if (nmkVar.C) {
                return;
            }
            nmkVar.g(i);
            nmkVar.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            nmkVar.D = -1;
            nmkVar.E = -1L;
            return;
        }
        if (i == 20533) {
            nmkVar.h(i);
            nmkVar.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = nmkVar.u;
            if (j3 != -1 && j3 != j) {
                throw ParserException.a("Multiple Segment elements not supported", null);
            }
            nmkVar.u = j;
            nmkVar.t = j2;
            return;
        }
        if (i == 475249515) {
            if (nmkVar.C) {
                return;
            }
            nmkVar.G = true;
            return;
        }
        if (i == 524531317) {
            if (nmkVar.P == -1 || nmkVar.S) {
                nmkVar.m();
                return;
            } else {
                nmkVar.Q = true;
                return;
            }
        }
        if (i == 182) {
            jmk jmkVar = new jmk();
            jmkVar.b = -9223372036854775807L;
            jmkVar.c = -9223372036854775807L;
            nmkVar.A = jmkVar;
            return;
        }
        if (i == 183 && !nmkVar.C) {
            nmkVar.g(i);
            nmkVar.I = -1;
            nmkVar.J = -1L;
            nmkVar.K = -1L;
        }
    }

    public void t(int i, String str) throws ParserException {
        nmk nmkVar = (nmk) this.c;
        if (i == 133) {
            nmkVar.k(i).h = str;
            return;
        }
        if (i == 134) {
            nmkVar.h(i);
            nmkVar.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                nmkVar.y = str.equals("webm");
                return;
            }
            throw ParserException.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            nmkVar.k(i).i = str;
            return;
        }
        if (i == 21358) {
            nmkVar.h(i);
            nmkVar.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            nmkVar.h(i);
            nmkVar.B.c0 = str;
        }
    }

    public String toString() {
        switch (this.b) {
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return ((URL) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        wgi wgiVar = (wgi) this.c;
        oo3.D("The result can only set once!", wgiVar.g == null);
        wgiVar.g = tw3Var;
        return "ListFuture[" + this + "]";
    }

    public long[] v() {
        pgl pglVar = (pgl) this.c;
        int i = pglVar.b;
        if (i == 0) {
            return null;
        }
        long[] jArr = new long[i];
        long[] jArr2 = pglVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            jArr[i2] = jArr2[i2];
        }
        return jArr;
    }

    @Override // defpackage.hu5
    public void e0() {
    }

    @Override // defpackage.hu5
    public void p0() {
    }

    public /* synthetic */ ecf(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public ecf(pgf pgfVar) {
        this.b = (byte) 0;
        pgfVar.getClass();
        this.c = pgfVar;
    }

    public ecf(xp30 xp30Var, mys mysVar) {
        this.b = (byte) 26;
        xp30Var.getClass();
        this.c = mysVar != null ? mysVar.i : null;
    }

    public ecf(Resources resources) {
        this.b = (byte) 20;
        resources.getClass();
        this.c = resources;
    }

    public ecf(j6b j6bVar) {
        this.b = (byte) 15;
        j6bVar.getClass();
        this.c = j6bVar;
    }

    public ecf(nv5 nv5Var, s0o s0oVar) {
        this.b = (byte) 16;
        s0oVar.getClass();
        this.c = s0oVar;
    }

    public ecf(id8 id8Var) {
        this.b = (byte) 7;
        id8Var.getClass();
        this.c = id8Var;
    }

    public ecf(ofy ofyVar) {
        this.b = (byte) 22;
        ofyVar.getClass();
        this.c = ofyVar;
    }

    public ecf() {
        this.b = (byte) 27;
        this.c = new AtomicInteger();
    }

    public ecf(jkh jkhVar) {
        this.b = (byte) 2;
        this.c = new ykg(jkhVar);
    }

    public ecf(tfj tfjVar) {
        this.b = (byte) 28;
        tfjVar.getClass();
        this.c = tfjVar;
    }

    public /* synthetic */ ecf(swf swfVar) {
        this.b = (byte) 18;
        this.c = (tl40) swfVar.c;
    }
}
