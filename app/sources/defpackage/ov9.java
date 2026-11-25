package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.content.ListId;
import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzcec;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import io.embrace.android.embracesdk.internal.instrumentation.crash.ndk.jni.JniDelegateImpl;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ov9 implements kox, kx30, llh, i6t, f560 {
    public static final byte[] i = {0, 7, 8, 15};
    public static final byte[] j = {0, 119, -120, -1};
    public static final byte[] k = {0, 17, HttpConstants.DOUBLE_QUOTE, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public static final byte[] l = {0, 7, 8, 15};
    public static final byte[] m = {0, 119, -120, -1};
    public static final byte[] n = {0, 17, HttpConstants.DOUBLE_QUOTE, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ov9(ArrayList arrayList, List list) {
        Object next;
        String str;
        String str2;
        String str3;
        boolean zE;
        list.getClass();
        Object obj = ev2.h;
        jaa jaaVar = jaa.b;
        y9a y9aVar = y9a.b;
        obj.getClass();
        jaaVar.getClass();
        y9aVar.getClass();
        this.b = list;
        this.c = obj;
        this.d = jaaVar;
        this.f = y9aVar;
        List listM0 = CollectionsKt.M0(CollectionsKt.P0(arrayList));
        this.g = listM0;
        this.h = new ib9((byte) 3);
        ScheduledExecutorService scheduledExecutorServiceD = doj.D();
        scheduledExecutorServiceD.getClass();
        this.e = scheduledExecutorServiceD;
        if (!obj.equals(obj)) {
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                if (((iq10) it.next()).f.e(mq10.c1)) {
                    k530.l("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
                    throw null;
                }
            }
        }
        List list2 = (List) this.f;
        Set set = (Set) this.d;
        if (set.isEmpty() && list2.isEmpty()) {
            return;
        }
        Set set2 = set;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, set2));
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((f8f) it2.next()).a());
        }
        for (cic cicVar : CollectionsKt.M0(CollectionsKt.P0(arrayList2))) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : set2) {
                if (((f8f) obj2).a() == cicVar) {
                    arrayList3.add(obj2);
                }
            }
            if (arrayList3.size() > 1) {
                bwm.s(arrayList3, "requiredFeatures has conflicting feature values: ");
                throw null;
            }
        }
        if (CollectionsKt.P(list2).size() != list2.size()) {
            i1f.g(41, "Duplicate values in preferredFeatures(", list2);
            throw null;
        }
        LinkedHashSet linkedHashSetY = CollectionsKt.Y(set2, list2);
        if (!linkedHashSetY.isEmpty()) {
            bwm.s(linkedHashSetY, "requiredFeatures and preferredFeatures have duplicate values: ");
            throw null;
        }
        for (iq10 iq10Var : (List) this.g) {
            uq10.Companion.getClass();
            if (sq10.a(iq10Var) == uq10.UNDEFINED) {
                cjd.g(iq10Var, " is not supported with feature group");
                throw null;
            }
            String str4 = iq10Var instanceof h4r ? "Preview" : iq10Var instanceof dbg ? "ImageCapture" : i54.y(iq10Var) ? "VideoCapture" : "UseCase";
            mq10 mq10Var = iq10Var.f;
            Iterator<E> it3 = cic.getEntries().iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                uq10.Companion.getClass();
                int i2 = rq10.b[((cic) next).ordinal()];
                if (i2 == 1) {
                    zE = mq10Var.e(tbg.A0);
                } else if (i2 == 2) {
                    zE = mq10Var.e(mq10.c1);
                } else if (i2 == 3) {
                    zE = mq10Var.e(mq10.h1) || mq10Var.e(mq10.j1);
                } else {
                    if (i2 != 4) {
                        k530.a();
                        throw null;
                    }
                    zE = mq10Var.e(ebg.g);
                }
            } while (!zE);
            cic cicVar2 = (cic) next;
            if (cicVar2 != null) {
                StringBuilder sb = new StringBuilder("A ");
                sb.append(cicVar2.name());
                sb.append(" value is set to ");
                sb.append(str4);
                sb.append(" despite using feature groups. Do not use APIs like ");
                sb.append(str4);
                sb.append(".Builder.");
                int[] iArr = fqv.a;
                int i3 = iArr[cicVar2.ordinal()];
                if (i3 == 1) {
                    str = "setDynamicRange";
                } else if (i3 == 2) {
                    str = "setTargetFrameRateRange";
                } else if (i3 == 3) {
                    str = i54.y(iq10Var) ? "setVideoStabilizationEnabled" : "setPreviewStabilizationEnabled";
                } else {
                    if (i3 != 4) {
                        k530.a();
                        throw null;
                    }
                    str = "setOutputFormat";
                }
                sb.append(str);
                sb.append(" while using feature groups. If ");
                int i4 = iArr[cicVar2.ordinal()];
                if (i4 == 1) {
                    str2 = "HDR";
                } else if (i4 == 2) {
                    str2 = "60 FPS";
                } else if (i4 == 3) {
                    str2 = "stabilization";
                } else {
                    if (i4 != 4) {
                        k530.a();
                        throw null;
                    }
                    str2 = "JPEG_R output format";
                }
                sb.append(str2);
                sb.append(" is required, instead set ");
                int i5 = iArr[cicVar2.ordinal()];
                if (i5 == 1) {
                    str3 = "GroupableFeature.HDR_HLG10";
                } else if (i5 == 2) {
                    str3 = "GroupableFeature.FPS_60";
                } else if (i5 == 3) {
                    str3 = "GroupableFeature.PREVIEW_STABILIZATION";
                } else {
                    if (i5 != 4) {
                        k530.a();
                        throw null;
                    }
                    str3 = "GroupableFeature.IMAGE_ULTRA_HDR";
                }
                wg3.l(u.p(sb, str3, " as either a required or preferred feature."));
                throw null;
            }
        }
        if (((List) this.b).isEmpty()) {
            return;
        }
        k530.l("Effects aren't supported with feature group yet");
        throw null;
    }

    public static int[] A() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (i2 < 8) {
                iArr[i2] = G(63, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) == 0 ? 0 : 255);
            } else {
                int i3 = i2 & SyslogConstants.LOG_LOCAL1;
                if (i3 == 0) {
                    iArr[i2] = G(255, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 8) {
                    iArr[i2] = G(ModuleDescriptor.MODULE_VERSION, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 128) {
                    iArr[i2] = G(255, ((i2 & 1) != 0 ? 43 : 0) + ModuleDescriptor.MODULE_VERSION + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ModuleDescriptor.MODULE_VERSION + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ModuleDescriptor.MODULE_VERSION + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i3 == 136) {
                    iArr[i2] = G(255, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static byte[] A0(int i2, int i3, xb4 xb4Var) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) xb4Var.v(i3);
        }
        return bArr;
    }

    public static int[] B0() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            int i3 = i2 & 4;
            int i4 = i2 & 2;
            int i5 = i2 & 1;
            if (i2 < 8) {
                iArr[i2] = w0(255, 1 != i5 ? 0 : 255, i4 != 0 ? 255 : 0, i3 != 0 ? 255 : 0);
            } else {
                int i6 = ModuleDescriptor.MODULE_VERSION;
                int i7 = 1 != i5 ? 0 : 127;
                int i8 = i4 != 0 ? 127 : 0;
                if (i3 == 0) {
                    i6 = 0;
                }
                iArr[i2] = w0(255, i7, i8, i6);
            }
        }
        return iArr;
    }

    public static int[] C0() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (i2 < 8) {
                iArr[i2] = w0(63, 1 != (i2 & 1) ? 0 : 255, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) == 0 ? 0 : 255);
            } else {
                int i3 = i2 & SyslogConstants.LOG_LOCAL1;
                if (i3 == 0) {
                    iArr[i2] = w0(255, (1 != (i2 & 1) ? 0 : 85) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 8) {
                    iArr[i2] = w0(ModuleDescriptor.MODULE_VERSION, (1 != (i2 & 1) ? 0 : 85) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 128) {
                    iArr[i2] = w0(255, (1 != (i2 & 1) ? 0 : 43) + ModuleDescriptor.MODULE_VERSION + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ModuleDescriptor.MODULE_VERSION + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ModuleDescriptor.MODULE_VERSION + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i3 == 136) {
                    iArr[i2] = w0(255, (1 != (i2 & 1) ? 0 : 43) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int G(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    public static Object V(ov9 ov9Var, long j2, mb20 mb20Var, lwx lwxVar, int i2) {
        boolean z = (i2 & 2) != 0;
        if ((i2 & 8) != 0) {
            mb20Var = null;
        }
        return ln1.K0((io6) ov9Var.g, new jqi(ov9Var, j2, z, mb20Var, null), lwxVar);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203 A[LOOP:3: B:87:0x0156->B:119:0x0203, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ff A[SYNTHETIC] */
    public static void Z(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] bArr2;
        char c;
        char c2;
        int iG;
        int iG2;
        boolean z;
        int iG3;
        int iG4;
        int iG5;
        int i5;
        int i6;
        boolean z2;
        int iG6;
        xb4 xb4Var = new xb4(bArr, bArr.length, (byte) 1);
        int i7 = i3;
        int i8 = i4;
        byte[] bArrD = null;
        byte[] bArrD2 = null;
        byte[] bArrD3 = null;
        while (xb4Var.b() != 0) {
            int i9 = 8;
            int iG7 = xb4Var.g(8);
            if (iG7 != 240) {
                int i10 = 3;
                int i11 = 2;
                int i12 = 4;
                switch (iG7) {
                    case 16:
                        if (i2 == 3) {
                            bArr2 = bArrD == null ? j : bArrD;
                        } else if (i2 == 2) {
                            bArr2 = bArrD3 == null ? i : bArrD3;
                        } else {
                            bArr2 = null;
                        }
                        boolean z3 = false;
                        while (true) {
                            int iG8 = xb4Var.g(2);
                            if (iG8 != 0) {
                                iG = iG8;
                                iG2 = 1;
                            } else {
                                if (xb4Var.f()) {
                                    int iG9 = xb4Var.g(3) + 3;
                                    iG = xb4Var.g(2);
                                    iG2 = iG9;
                                } else {
                                    if (xb4Var.f()) {
                                        iG2 = 1;
                                        c = '\b';
                                        c2 = 4;
                                    } else {
                                        int iG10 = xb4Var.g(2);
                                        if (iG10 == 0) {
                                            c = '\b';
                                            c2 = 4;
                                            z3 = true;
                                        } else if (iG10 == 1) {
                                            c = '\b';
                                            c2 = 4;
                                            iG2 = 2;
                                        } else if (iG10 == 2) {
                                            c = '\b';
                                            c2 = 4;
                                            iG2 = xb4Var.g(4) + 12;
                                            iG = xb4Var.g(2);
                                            z3 = z3;
                                        } else if (iG10 != 3) {
                                            z3 = z3;
                                            c = '\b';
                                            c2 = 4;
                                        } else {
                                            c = '\b';
                                            int iG11 = xb4Var.g(8) + 29;
                                            iG = xb4Var.g(2);
                                            z3 = z3;
                                            iG2 = iG11;
                                            c2 = 4;
                                        }
                                        iG = 0;
                                        iG2 = 0;
                                    }
                                    iG = 0;
                                }
                                if (iG2 == 0 && paint != null) {
                                    if (bArr2 != 0) {
                                        iG = bArr2[iG];
                                    }
                                    paint.setColor(iArr[iG]);
                                    canvas.drawRect(i7, i8, i7 + iG2, i8 + 1, paint);
                                }
                                i7 += iG2;
                                if (z3) {
                                    xb4Var.c();
                                } else {
                                    paint = paint;
                                    z3 = z3;
                                }
                            }
                            c = '\b';
                            c2 = 4;
                            if (iG2 == 0) {
                            }
                            i7 += iG2;
                            if (z3) {
                                xb4Var.c();
                            } else {
                                paint = paint;
                                z3 = z3;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr3 = i2 == 3 ? bArrD2 == null ? k : bArrD2 : null;
                        boolean z4 = false;
                        while (true) {
                            int iG12 = xb4Var.g(i12);
                            if (iG12 != 0) {
                                z = z4;
                                iG5 = iG12;
                                iG3 = 1;
                            } else if (xb4Var.f()) {
                                if (xb4Var.f()) {
                                    int iG13 = xb4Var.g(i11);
                                    if (iG13 == 0) {
                                        z = z4;
                                        iG3 = 1;
                                    } else if (iG13 != 1) {
                                        if (iG13 == i11) {
                                            iG3 = xb4Var.g(i12) + 9;
                                            iG4 = xb4Var.g(i12);
                                        } else if (iG13 != i10) {
                                            z = z4;
                                            iG3 = 0;
                                        } else {
                                            iG3 = xb4Var.g(i9) + 25;
                                            iG4 = xb4Var.g(i12);
                                        }
                                        iG5 = iG4;
                                    } else {
                                        z = z4;
                                        iG3 = i11;
                                    }
                                    iG5 = 0;
                                } else {
                                    iG3 = xb4Var.g(i11) + 4;
                                    iG5 = xb4Var.g(i12);
                                }
                                z = z4;
                            } else {
                                int iG14 = xb4Var.g(i10);
                                if (iG14 != 0) {
                                    iG3 = iG14 + 2;
                                    z = z4;
                                } else {
                                    z = true;
                                    iG3 = 0;
                                }
                                iG5 = 0;
                            }
                            if (iG3 == 0 || paint == 0) {
                                i5 = i10;
                                i6 = i11;
                            } else {
                                if (bArr3 != 0) {
                                    iG5 = bArr3[iG5];
                                }
                                paint.setColor(iArr[iG5]);
                                i5 = i10;
                                i6 = 2;
                                canvas.drawRect(i7, i8, i7 + iG3, i8 + 1, paint);
                            }
                            i7 += iG3;
                            if (z) {
                                xb4Var.c();
                            } else {
                                z4 = z;
                                i10 = i5;
                                i11 = i6;
                                i12 = 4;
                                i9 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        boolean z5 = false;
                        while (true) {
                            int iG15 = xb4Var.g(8);
                            if (iG15 != 0) {
                                z2 = z5;
                                iG6 = 1;
                            } else if (xb4Var.f()) {
                                z2 = z5;
                                iG6 = xb4Var.g(7);
                                iG15 = xb4Var.g(8);
                            } else {
                                int iG16 = xb4Var.g(7);
                                if (iG16 != 0) {
                                    z2 = z5;
                                    iG6 = iG16;
                                    iG15 = 0;
                                } else {
                                    z2 = true;
                                    iG15 = 0;
                                    iG6 = 0;
                                }
                            }
                            if (iG6 != 0 && paint != 0) {
                                paint.setColor(iArr[iG15]);
                                canvas.drawRect(i7, i8, i7 + iG6, i8 + 1, paint);
                            }
                            i7 += iG6;
                            if (!z2) {
                                z5 = z2;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iG7) {
                            case 32:
                                bArrD3 = d(4, 4, xb4Var);
                                break;
                            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                                bArrD = d(4, 8, xb4Var);
                                break;
                            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                                bArrD2 = d(16, 8, xb4Var);
                                break;
                        }
                        break;
                }
            } else {
                i8 += 2;
                i7 = i3;
            }
        }
    }

    public static gv9 a0(xb4 xb4Var, int i2) {
        int[] iArr;
        int iG;
        int i3;
        int iG2;
        int iG3;
        int iG4;
        int i4 = 8;
        int iG5 = xb4Var.g(8);
        xb4Var.o(8);
        int i5 = 2;
        int i6 = i2 - 2;
        int i7 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrZ = z();
        int[] iArrA = A();
        while (i6 > 0) {
            int iG6 = xb4Var.g(i4);
            int iG7 = xb4Var.g(i4);
            if ((iG7 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (iG7 & 64) != 0 ? iArrZ : iArrA;
            }
            if ((iG7 & 1) != 0) {
                iG3 = xb4Var.g(i4);
                iG4 = xb4Var.g(i4);
                iG = xb4Var.g(i4);
                iG2 = xb4Var.g(i4);
                i3 = i6 - 6;
            } else {
                int iG8 = xb4Var.g(6) << i5;
                int iG9 = xb4Var.g(4) << 4;
                iG = xb4Var.g(4) << 4;
                i3 = i6 - 4;
                iG2 = xb4Var.g(i5) << 6;
                iG3 = iG8;
                iG4 = iG9;
            }
            if (iG3 == 0) {
                iG4 = i7;
                iG = iG4;
                iG2 = 255;
            }
            double d = iG3;
            double d2 = iG4 - 128;
            double d3 = iG - 128;
            iArr[iG6] = G((byte) (255 - (iG2 & 255)), va20.j((int) ((1.402d * d2) + d), 0, 255), va20.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), va20.j((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i3;
            i7 = 0;
            iG5 = iG5;
            iArrA = iArrA;
            i4 = 8;
            i5 = 2;
        }
        return new gv9(iG5, iArr2, iArrZ, iArrA);
    }

    public static iv9 b0(xb4 xb4Var) {
        byte[] bArr;
        int iG = xb4Var.g(16);
        xb4Var.o(4);
        int iG2 = xb4Var.g(2);
        boolean zF = xb4Var.f();
        xb4Var.o(1);
        byte[] bArr2 = va20.b;
        if (iG2 != 1) {
            if (iG2 == 0) {
                int iG3 = xb4Var.g(16);
                int iG4 = xb4Var.g(16);
                if (iG3 > 0) {
                    bArr2 = new byte[iG3];
                    xb4Var.j(iG3, bArr2);
                }
                if (iG4 > 0) {
                    bArr = new byte[iG4];
                    xb4Var.j(iG4, bArr);
                }
            }
            return new iv9(iG, zF, bArr2, bArr);
        }
        xb4Var.o(xb4Var.g(8) * 16);
        bArr = bArr2;
        return new iv9(iG, zF, bArr2, bArr);
    }

    public static byte[] d(int i2, int i3, xb4 xb4Var) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) xb4Var.g(i3);
        }
        return bArr;
    }

    public static JSONObject l0(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, Charsets.UTF_8));
            try {
                JSONObject jSONObject = new JSONObject(doy.a(bufferedReader));
                bufferedReader.close();
                fileInputStream.close();
                return jSONObject;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                vbh.o(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static gtp r0(ebx ebxVar) {
        vsx vsxVar = ebxVar.d;
        String str = ebxVar.i;
        String str2 = ebxVar.h;
        if (vsxVar != vsx.SESSION) {
            return null;
        }
        if (str2.length() <= 0 && str.length() <= 0) {
            return null;
        }
        return new gtp(str2, str);
    }

    public static void t(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    t(file2);
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
    }

    public static int w0(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    public static mx30 x0(xb4 xb4Var, int i2) {
        int[] iArr;
        int iV;
        int iV2;
        int iV3;
        int iV4;
        int i3 = 8;
        int iV5 = xb4Var.v(8);
        xb4Var.K(8);
        int i4 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrB0 = B0();
        int[] iArrC0 = C0();
        int i5 = i2 - 2;
        while (i5 > 0) {
            int iV6 = xb4Var.v(i3);
            int iV7 = xb4Var.v(i3);
            if ((iV7 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (iV7 & 64) != 0 ? iArrB0 : iArrC0;
            }
            if ((iV7 & 1) != 0) {
                iV3 = xb4Var.v(i3);
                iV4 = xb4Var.v(i3);
                iV = xb4Var.v(i3);
                iV2 = xb4Var.v(i3);
                i5 -= 6;
            } else {
                int iV8 = xb4Var.v(6) << 2;
                int iV9 = xb4Var.v(4) << 4;
                i5 -= 4;
                iV = xb4Var.v(4) << 4;
                iV2 = xb4Var.v(2) << 6;
                iV3 = iV8;
                iV4 = iV9;
            }
            if (iV3 == 0) {
                iV2 = 255;
            }
            if (iV3 == 0) {
                iV = i4;
            }
            if (iV3 == 0) {
                iV4 = i4;
            }
            double d = iV3;
            int i6 = vi50.a;
            double d2 = iV4 - 128;
            double d3 = iV - 128;
            iArr[iV6] = w0((byte) (255 - (iV2 & 255)), Math.max(0, Math.min((int) ((1.402d * d2) + d), 255)), Math.max(0, Math.min((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 255)), Math.max(0, Math.min((int) ((d3 * 1.772d) + d), 255)));
            i4 = 0;
            iV5 = iV5;
            iArrC0 = iArrC0;
            i3 = 8;
        }
        return new mx30(iV5, iArr2, iArrB0, iArrC0);
    }

    public static /* synthetic */ Object y(ov9 ov9Var, long j2, yk6 yk6Var, int i2) {
        if ((i2 & 1) != 0) {
            j2 = 3000;
        }
        return ov9Var.x(j2, (i2 & 2) != 0, yk6Var);
    }

    public static nx30 y0(xb4 xb4Var) {
        byte[] bArr;
        int iV = xb4Var.v(16);
        xb4Var.K(4);
        int iV2 = xb4Var.v(2);
        boolean zM = xb4Var.M();
        xb4Var.K(1);
        byte[] bArr2 = vi50.f;
        if (iV2 != 1) {
            if (iV2 == 0) {
                int iV3 = xb4Var.v(16);
                int iV4 = xb4Var.v(16);
                if (iV3 > 0) {
                    bArr2 = new byte[iV3];
                    i150.f(xb4Var.d == 0);
                    System.arraycopy(xb4Var.b, xb4Var.c, bArr2, 0, iV3);
                    xb4Var.c += iV3;
                    xb4Var.N();
                }
                if (iV4 > 0) {
                    bArr = new byte[iV4];
                    i150.f(xb4Var.d == 0);
                    System.arraycopy(xb4Var.b, xb4Var.c, bArr, 0, iV4);
                    xb4Var.c += iV4;
                    xb4Var.N();
                }
            }
            return new nx30(iV, zM, bArr2, bArr);
        }
        xb4Var.K(xb4Var.v(8) * 16);
        bArr = bArr2;
        return new nx30(iV, zM, bArr2, bArr);
    }

    public static int[] z() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = G(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                int i3 = i2 & 1;
                int i4 = ModuleDescriptor.MODULE_VERSION;
                int i5 = i3 != 0 ? 127 : 0;
                int i6 = (i2 & 2) != 0 ? 127 : 0;
                if ((i2 & 4) == 0) {
                    i4 = 0;
                }
                iArr[i2] = G(255, i5, i6, i4);
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:121:0x0209 A[LOOP:3: B:89:0x0169->B:121:0x0209, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0200 A[SYNTHETIC] */
    public static void z0(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        int i5;
        int iV;
        int iV2;
        int iV3;
        int i6;
        int iV4;
        int iV5;
        int i7;
        int i8;
        int iV6;
        int i9;
        Paint paint2 = paint;
        int i10 = 4;
        xb4 xb4Var = new xb4(bArr, bArr.length, (byte) 4);
        int i11 = i3;
        int i12 = i4;
        byte[] bArrA0 = null;
        byte[] bArrA1 = null;
        byte[] bArrA2 = null;
        while (xb4Var.q() != 0) {
            int iV7 = xb4Var.v(8);
            if (iV7 != 240) {
                int i13 = 1;
                int i14 = 2;
                switch (iV7) {
                    case 16:
                        if (i2 == 3) {
                            if (bArrA0 == null) {
                                bArr3 = m;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArrA0;
                            }
                        } else if (i2 != 2) {
                            bArr2 = null;
                        } else if (bArrA2 == null) {
                            bArr3 = l;
                            bArr2 = bArr3;
                        } else {
                            bArr2 = bArrA2;
                        }
                        boolean z = false;
                        while (true) {
                            int iV8 = xb4Var.v(2);
                            if (iV8 != 0) {
                                iV2 = 1;
                                iV = iV8;
                            } else {
                                if (xb4Var.M()) {
                                    iV3 = xb4Var.v(3) + 3;
                                    iV = xb4Var.v(2);
                                } else {
                                    if (xb4Var.M()) {
                                        iV2 = 1;
                                        iV = 0;
                                    } else {
                                        int iV9 = xb4Var.v(2);
                                        if (iV9 == 0) {
                                            i5 = 4;
                                            z = true;
                                            iV = 0;
                                            iV2 = 0;
                                        } else if (iV9 == 1) {
                                            i5 = 4;
                                            z = z;
                                            iV2 = 2;
                                            iV = 0;
                                        } else if (iV9 == 2) {
                                            i5 = 4;
                                            z = z;
                                            iV2 = xb4Var.v(4) + 12;
                                            iV = xb4Var.v(2);
                                        } else if (iV9 != 3) {
                                            iV = 0;
                                            iV2 = 0;
                                        } else {
                                            iV3 = xb4Var.v(8) + 29;
                                            iV = xb4Var.v(2);
                                        }
                                        if (iV2 == 0 && paint2 != null) {
                                            int i15 = i12 + 1;
                                            float f = i12;
                                            if (bArr2 != 0) {
                                                iV = bArr2[iV];
                                            }
                                            paint2.setColor(iArr[iV]);
                                            canvas.drawRect(i11, f, i11 + iV2, i15, paint2);
                                        }
                                        i11 += iV2;
                                        if (z) {
                                            xb4Var.z();
                                            paint2 = paint;
                                            i10 = i5;
                                        } else {
                                            paint2 = paint;
                                            z = z;
                                        }
                                    }
                                    i5 = 4;
                                    if (iV2 == 0) {
                                    }
                                    i11 += iV2;
                                    if (z) {
                                        xb4Var.z();
                                        paint2 = paint;
                                        i10 = i5;
                                    } else {
                                        paint2 = paint;
                                        z = z;
                                    }
                                }
                                iV2 = iV3;
                            }
                            i5 = 4;
                            if (iV2 == 0) {
                            }
                            i11 += iV2;
                            if (z) {
                                xb4Var.z();
                                paint2 = paint;
                                i10 = i5;
                            } else {
                                paint2 = paint;
                                z = z;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr4 = i2 == 3 ? bArrA1 == null ? n : bArrA1 : null;
                        boolean z2 = false;
                        while (true) {
                            int iV10 = xb4Var.v(i10);
                            if (iV10 != 0) {
                                i6 = 1;
                                z2 = z2;
                            } else if (xb4Var.M()) {
                                if (xb4Var.M()) {
                                    int iV11 = xb4Var.v(i14);
                                    if (iV11 == 0) {
                                        i6 = 1;
                                    } else if (iV11 == 1) {
                                        i6 = i14;
                                    } else if (iV11 == i14) {
                                        iV4 = xb4Var.v(i10) + 9;
                                        iV5 = xb4Var.v(i10);
                                    } else if (iV11 != 3) {
                                        z2 = z2;
                                        iV10 = 0;
                                        i6 = 0;
                                    } else {
                                        iV4 = xb4Var.v(8) + 25;
                                        iV5 = xb4Var.v(i10);
                                    }
                                    iV10 = 0;
                                } else {
                                    iV4 = xb4Var.v(i14) + i10;
                                    iV5 = xb4Var.v(i10);
                                }
                                i6 = iV4;
                                z2 = z2;
                                iV10 = iV5;
                            } else {
                                int iV12 = xb4Var.v(3);
                                if (iV12 != 0) {
                                    i6 = iV12 + 2;
                                    iV10 = 0;
                                } else {
                                    z2 = true;
                                    iV10 = 0;
                                    i6 = 0;
                                }
                            }
                            if (i6 == 0 || paint2 == null) {
                                i7 = i14;
                            } else {
                                int i16 = i12 + 1;
                                float f2 = i12;
                                if (bArr4 != 0) {
                                    iV10 = bArr4[iV10];
                                }
                                paint2.setColor(iArr[iV10]);
                                i7 = 2;
                                canvas.drawRect(i11, f2, i11 + i6, i16, paint2);
                            }
                            i11 += i6;
                            if (z2) {
                                xb4Var.z();
                                i10 = 4;
                            } else {
                                i14 = i7;
                                z2 = z2;
                                i10 = 4;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i17 = i11;
                        int i18 = 0;
                        while (true) {
                            int iV13 = xb4Var.v(8);
                            if (iV13 != 0) {
                                i8 = i18;
                                iV6 = i13;
                            } else if (xb4Var.M()) {
                                i8 = i18;
                                iV6 = xb4Var.v(7);
                                iV13 = xb4Var.v(8);
                            } else {
                                int iV14 = xb4Var.v(7);
                                if (iV14 != 0) {
                                    i8 = i18;
                                    iV6 = iV14;
                                    iV13 = 0;
                                } else {
                                    i8 = i13;
                                    iV13 = 0;
                                    iV6 = 0;
                                }
                            }
                            if (iV6 == 0 || paint2 == null) {
                                i9 = i13;
                            } else {
                                paint2.setColor(iArr[iV13]);
                                i9 = i13;
                                canvas.drawRect(i17, i12, i17 + iV6, i12 + 1, paint2);
                            }
                            i17 += iV6;
                            if (i8 != 0) {
                                i11 = i17;
                            } else {
                                i13 = i9;
                                i18 = i8;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iV7) {
                            case 32:
                                bArrA2 = A0(i10, i10, xb4Var);
                                break;
                            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                                bArrA0 = A0(i10, 8, xb4Var);
                                break;
                            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                                bArrA1 = A0(16, 8, xb4Var);
                                break;
                        }
                        break;
                }
            } else {
                i12 += 2;
                i11 = i3;
                paint2 = paint;
            }
        }
    }

    @Override // defpackage.llh
    public void B(ckl cklVar, Object obj) {
        Object objR = e3o.r(obj, (aal) ((xh) this.b).e);
        if (objR == null) {
            objR = yqk.r("Unsupported annotation argument: " + cklVar);
        }
        ((HashMap) this.c).put(cklVar, objR);
    }

    public Object C(final String str, final String str2, String str3, final pb2 pb2Var) {
        final byte b = 1;
        if (str2 != null && str3 != null) {
            return ((Map) ((Map) ((ConcurrentHashMap) this.f).computeIfAbsent(str, new wc2(b))).computeIfAbsent(str2, new wc2((byte) 2))).computeIfAbsent(str3, new Function() { // from class: vg5
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String str4 = (String) obj;
                    int i2 = ut2.e;
                    pb2 pb2Var2 = pb2Var;
                    if (pb2Var2 == null) {
                        pb2Var2 = o42.e;
                    }
                    return this.a.e(ut2.a(str, str2, str4, pb2Var2));
                }
            });
        }
        if (str2 == null) {
            return str3 != null ? ((Map) ((ConcurrentHashMap) this.d).computeIfAbsent(str, new wc2((byte) 4))).computeIfAbsent(str3, new Function(this) { // from class: wg5
                public final /* synthetic */ ov9 b;

                {
                    this.b = this;
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    byte b2 = b;
                    pb2 pb2Var2 = pb2Var;
                    String str4 = str;
                    ov9 ov9Var = this.b;
                    String str5 = (String) obj;
                    switch (b2) {
                        case 0:
                            int i2 = ut2.e;
                            if (pb2Var2 == null) {
                                pb2Var2 = o42.e;
                            }
                            return ov9Var.e(ut2.a(str4, str5, null, pb2Var2));
                        default:
                            int i3 = ut2.e;
                            if (pb2Var2 == null) {
                                pb2Var2 = o42.e;
                            }
                            return ov9Var.e(ut2.a(str4, null, str5, pb2Var2));
                    }
                }
            }) : ((ConcurrentHashMap) this.b).computeIfAbsent(str, new Function() { // from class: xg5
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String str4 = (String) obj;
                    int i2 = ut2.e;
                    pb2 pb2Var2 = pb2Var;
                    if (pb2Var2 == null) {
                        pb2Var2 = o42.e;
                    }
                    return this.a.e(ut2.a(str4, null, null, pb2Var2));
                }
            });
        }
        final byte b2 = 0;
        return ((Map) ((ConcurrentHashMap) this.c).computeIfAbsent(str, new wc2((byte) 3))).computeIfAbsent(str2, new Function(this) { // from class: wg5
            public final /* synthetic */ ov9 b;

            {
                this.b = this;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                byte b3 = b2;
                pb2 pb2Var2 = pb2Var;
                String str4 = str;
                ov9 ov9Var = this.b;
                String str5 = (String) obj;
                switch (b3) {
                    case 0:
                        int i2 = ut2.e;
                        if (pb2Var2 == null) {
                            pb2Var2 = o42.e;
                        }
                        return ov9Var.e(ut2.a(str4, str5, null, pb2Var2));
                    default:
                        int i3 = ut2.e;
                        if (pb2Var2 == null) {
                            pb2Var2 = o42.e;
                        }
                        return ov9Var.e(ut2.a(str4, null, str5, pb2Var2));
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object D(yk6 yk6Var) {
        uhp uhpVar;
        Object fctVar;
        if (yk6Var instanceof uhp) {
            uhpVar = (uhp) yk6Var;
            int i2 = uhpVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                uhpVar.j = i2 - Level.ALL_INT;
            } else {
                uhpVar = new uhp(this, yk6Var);
            }
        } else {
            uhpVar = new uhp(this, yk6Var);
        }
        Object objZ0 = uhpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = uhpVar.j;
        byte b = 1;
        try {
            if (i3 == 0) {
                hzg.W(objZ0);
                ect ectVar = gct.c;
                dc8 dc8Var = (dc8) this.d;
                uhpVar.j = 1;
                objZ0 = khg.z0(dc8Var.a, true, true, new tb8(dc8Var, b), uhpVar);
                if (objZ0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i3 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objZ0);
            }
            Iterable iterable = (Iterable) objZ0;
            ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(nw4.F((f8h) it.next()));
            }
            ect ectVar2 = gct.c;
            fctVar = arrayList;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        l0x l0xVar = l0x.a;
        if (thB == null) {
            List list = (List) fctVar;
            return !list.isEmpty() ? new m0x(list) : l0xVar;
        }
        tfj.k(((ofy) this.g).a(), "ParkPassportRepositoryImpl", "failed to retrieve locally cached park stamps", thB, null, null, 24);
        return l0xVar;
    }

    @Override // defpackage.llh
    public mlh E(ckl cklVar) {
        return new n640((xh) this.b, cklVar, this);
    }

    @Override // defpackage.llh
    public llh F(jn4 jn4Var, ckl cklVar) {
        ArrayList arrayList = new ArrayList();
        return new xs4(((xh) this.b).B(jn4Var, ysw.P0, arrayList), this, cklVar, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        if (r10 == r2) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object H(defpackage.yk6 r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.b
            l720 r0 = (defpackage.l720) r0
            boolean r1 = r10 instanceof defpackage.q720
            if (r1 == 0) goto L17
            r1 = r10
            q720 r1 = (defpackage.q720) r1
            int r2 = r1.k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.k = r2
            goto L1c
        L17:
            q720 r1 = new q720
            r1.<init>(r9, r10)
        L1c:
            java.lang.Object r10 = r1.i
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.k
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L4e
            if (r3 == r7) goto L46
            if (r3 == r6) goto L40
            if (r3 != r5) goto L3a
            d820 r0 = r1.h
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            defpackage.hzg.W(r10)
            gct r10 = (defpackage.gct) r10
            java.lang.Object r10 = r10.b
            goto L87
        L3a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r4
        L40:
            d820 r0 = r1.h
            defpackage.hzg.W(r10)
            goto L79
        L46:
            defpackage.hzg.W(r10)
            gct r10 = (defpackage.gct) r10
            java.lang.Object r10 = r10.b
            goto L65
        L4e:
            defpackage.hzg.W(r10)
            java.lang.Object r10 = r9.f
            yza r10 = (defpackage.yza) r10
            hp2 r3 = new hp2
            r8 = 23
            r3.<init>(r9, r4, r8)
            r1.k = r7
            java.lang.Object r10 = r10.b(r3, r1)
            if (r10 != r2) goto L65
            goto L86
        L65:
            java.lang.Throwable r3 = defpackage.gct.b(r10)
            if (r3 != 0) goto L7c
            d820 r10 = (defpackage.d820) r10
            r1.h = r10
            r1.k = r6
            java.lang.Object r0 = r0.d(r10, r1)
            if (r0 != r2) goto L78
            goto L86
        L78:
            r0 = r10
        L79:
            ect r10 = defpackage.gct.c
            goto L88
        L7c:
            r1.h = r4
            r1.k = r5
            java.lang.Object r10 = r0.b(r1)
            if (r10 != r2) goto L87
        L86:
            return r2
        L87:
            r0 = r10
        L88:
            ect r10 = defpackage.gct.c
            boolean r10 = r0 instanceof defpackage.fct
            if (r10 != 0) goto La2
            d820 r0 = (defpackage.d820) r0     // Catch: java.lang.Throwable -> L99
            java.lang.Object r9 = r9.g     // Catch: java.lang.Throwable -> L99
            ofy r9 = (defpackage.ofy) r9     // Catch: java.lang.Throwable -> L99
            c720 r9 = defpackage.qej.V(r0, r9)     // Catch: java.lang.Throwable -> L99
            return r9
        L99:
            r9 = move-exception
            ect r10 = defpackage.gct.c
            fct r10 = new fct
            r10.<init>(r9)
            return r10
        La2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov9.H(yk6):java.lang.Object");
    }

    public qhn I(qoc qocVar, String str, Boolean bool) {
        return ln1.I(((tab) this.e).t(), cn1.j(((rlc) this.g).getAllFeedItemVersionsQueryParamsFlow(), ((to6) this.h).getCoroutineContext())).s(new k8c(new ai((Object) bool, (Object) this, (Object) qocVar, (Object) str, (byte) 17), (byte) 6), Integer.MAX_VALUE).E((q0b) this.f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object J(yk6 yk6Var) {
        vhp vhpVar;
        Object fctVar;
        if (yk6Var instanceof vhp) {
            vhpVar = (vhp) yk6Var;
            int i2 = vhpVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                vhpVar.j = i2 - Level.ALL_INT;
            } else {
                vhpVar = new vhp(this, yk6Var);
            }
        } else {
            vhpVar = new vhp(this, yk6Var);
        }
        Object objZ0 = vhpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = vhpVar.j;
        try {
            if (i3 == 0) {
                hzg.W(objZ0);
                ect ectVar = gct.c;
                dc8 dc8Var = (dc8) this.d;
                vhpVar.j = 1;
                objZ0 = khg.z0(dc8Var.a, true, false, new xb8((byte) 6), vhpVar);
                if (objZ0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i3 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objZ0);
            }
            fctVar = (List) objZ0;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return new skl(nw4.I((List) fctVar));
        }
        tfj.k(((ofy) this.g).a(), "ParkPassportRepositoryImpl", "error occurred while fetching local national park bounds", thB, null, null, 24);
        return new rkl(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object K(long j2, yk6 yk6Var) {
        yhp yhpVar;
        if (yk6Var instanceof yhp) {
            yhpVar = (yhp) yk6Var;
            int i2 = yhpVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                yhpVar.j = i2 - Level.ALL_INT;
            } else {
                yhpVar = new yhp(this, yk6Var);
            }
        } else {
            yhpVar = new yhp(this, yk6Var);
        }
        Object objZ0 = yhpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = yhpVar.j;
        if (i3 == 0) {
            hzg.W(objZ0);
            dc8 dc8Var = (dc8) this.d;
            yhpVar.j = 1;
            objZ0 = khg.z0(dc8Var.a, true, false, new ub8(j2, (byte) 0), yhpVar);
            if (objZ0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objZ0);
        }
        Iterable<ora> iterable = (Iterable) objZ0;
        ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
        for (ora oraVar : iterable) {
            oraVar.getClass();
            long j3 = oraVar.b;
            String str = oraVar.d;
            String str2 = oraVar.e;
            String str3 = oraVar.f;
            String str4 = oraVar.g;
            arrayList.add(new vkl(str, j3, str2, str3, str4 != null ? new n6p(str4) : null));
        }
        return CollectionsKt.firstOrNull(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object L(yk6 yk6Var) {
        zhp zhpVar;
        Object objA;
        Throwable th;
        List list;
        skl sklVar;
        if (yk6Var instanceof zhp) {
            zhpVar = (zhp) yk6Var;
            int i2 = zhpVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                zhpVar.k = i2 - Level.ALL_INT;
            } else {
                zhpVar = new zhp(this, yk6Var);
            }
        } else {
            zhpVar = new zhp(this, yk6Var);
        }
        Object objJ = zhpVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = zhpVar.k;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i4 = 2;
        if (i3 == 0) {
            hzg.W(objJ);
            yza yzaVar = (yza) this.c;
            sxn sxnVar = new sxn(1, (qha) this.b, qha.class, "getNationalParkBounds", "getNationalParkBounds(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 21);
            lpn lpnVar = new lpn(i4, objArr == true ? 1 : 0, (byte) 5);
            zhpVar.k = 1;
            objA = yzaVar.a(sxnVar, lpnVar, zhpVar);
            if (objA != obj) {
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                list = (List) zhpVar.h;
                hzg.W(objJ);
                thp thpVar = (thp) this.f;
                ((duy) ((g4y) this.h)).getClass();
                thpVar.a.setValue(thpVar, thp.b[0], Long.valueOf(System.currentTimeMillis()));
                return new skl(nw4.I(list));
            }
            if (i3 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            th = (Throwable) zhpVar.h;
            hzg.W(objJ);
            sklVar = objJ instanceof skl ? (skl) objJ : null;
            if (sklVar != null) {
                return sklVar;
            }
            return new rkl(th);
        }
        hzg.W(objJ);
        objA = ((gct) objJ).b;
        Throwable thB = gct.b(objA);
        if (thB == null) {
            List list2 = (List) objA;
            dc8 dc8Var = (dc8) this.d;
            zhpVar.h = list2;
            zhpVar.k = 2;
            Object objY0 = khg.y0(dc8Var.a, new g60(dc8Var, list2, objArr2 == true ? 1 : 0, (byte) 15), zhpVar);
            if (objY0 != obj) {
                objY0 = Unit.a;
            }
            if (objY0 != obj) {
                list = list2;
                thp thpVar2 = (thp) this.f;
                ((duy) ((g4y) this.h)).getClass();
                thpVar2.a.setValue(thpVar2, thp.b[0], Long.valueOf(System.currentTimeMillis()));
                return new skl(nw4.I(list));
            }
        } else {
            tfj.k(((ofy) this.g).a(), "ParkPassportRepositoryImpl", "error occurred while fetching network national park bounds", thB, null, null, 24);
            zhpVar.h = thB;
            zhpVar.k = 3;
            objJ = J(zhpVar);
            if (objJ != obj) {
                th = thB;
                if (objJ instanceof skl) {
                }
                if (sklVar != null) {
                    return sklVar;
                }
                return new rkl(th);
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object M(String str, yk6 yk6Var) {
        fqc fqcVar;
        ov9 ov9Var;
        coc cocVar;
        ov9 ov9Var2;
        cmc cmcVar;
        if (yk6Var instanceof fqc) {
            fqcVar = (fqc) yk6Var;
            int i2 = fqcVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                fqcVar.m = i2 - Level.ALL_INT;
            } else {
                fqcVar = new fqc(this, yk6Var);
            }
        } else {
            fqcVar = new fqc(this, yk6Var);
        }
        Object singlePostByUrl = fqcVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = fqcVar.m;
        if (i3 == 0) {
            hzg.W(singlePostByUrl);
            coc cocVar2 = (coc) this.b;
            fqcVar.h = this;
            fqcVar.i = cocVar2;
            fqcVar.j = str;
            fqcVar.m = 1;
            Object objO = cn3.O(((rlc) this.g).getAllFeedItemVersionsQueryParamsFlow(), fqcVar);
            if (objO != vo6Var) {
                ov9Var = this;
                cocVar = cocVar2;
                singlePostByUrl = objO;
            }
            return vo6Var;
        }
        if (i3 == 1) {
            str = fqcVar.j;
            cocVar = fqcVar.i;
            ov9Var = fqcVar.h;
            hzg.W(singlePostByUrl);
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ov9Var2 = fqcVar.h;
            hzg.W(singlePostByUrl);
        }
        ov9Var2.getClass();
        Object obj = ((lbt) singlePostByUrl).b;
        obj.getClass();
        Object domain = fmc.toDomain((dmc) obj);
        hzg.W(domain);
        cmcVar = (cmc) domain;
        if (cmcVar.getSections().isEmpty()) {
            return null;
        }
        return cmcVar.getSections().get(0);
        fqcVar.h = ov9Var;
        fqcVar.i = null;
        fqcVar.j = null;
        fqcVar.m = 2;
        singlePostByUrl = cocVar.getSinglePostByUrl(str, (Map) singlePostByUrl, fqcVar);
        if (singlePostByUrl != vo6Var) {
            ov9Var2 = ov9Var;
            ov9Var2.getClass();
            Object obj2 = ((lbt) singlePostByUrl).b;
            obj2.getClass();
            Object domain2 = fmc.toDomain((dmc) obj2);
            hzg.W(domain2);
            cmcVar = (cmc) domain2;
            if (cmcVar.getSections().isEmpty()) {
                return cmcVar.getSections().get(0);
            }
            return null;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object N(long j2, mb20 mb20Var, yk6 yk6Var) {
        r720 r720Var;
        if (yk6Var instanceof r720) {
            r720Var = (r720) yk6Var;
            int i2 = r720Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                r720Var.j = i2 - Level.ALL_INT;
            } else {
                r720Var = new r720(this, yk6Var);
            }
        } else {
            r720Var = new r720(this, yk6Var);
        }
        r720 r720Var2 = r720Var;
        Object obj = r720Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = r720Var2.j;
        Continuation continuation = null;
        if (i3 != 0) {
            if (i3 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.f;
        yye yyeVar = new yye(this, j2, mb20Var, null, (byte) 8);
        lpn lpnVar = new lpn(2, continuation, (byte) 24);
        r720Var2.j = 1;
        Object objA = yzaVar.a(yyeVar, lpnVar, r720Var2);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
    
        if (r0 == r8) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object O(long r14, defpackage.yk6 r16) {
        /*
            r13 = this;
            r0 = r16
            java.lang.Object r2 = r13.b
            r6 = r2
            l720 r6 = (defpackage.l720) r6
            boolean r2 = r0 instanceof defpackage.s720
            if (r2 == 0) goto L1b
            r2 = r0
            s720 r2 = (defpackage.s720) r2
            int r3 = r2.l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.l = r3
        L19:
            r7 = r2
            goto L21
        L1b:
            s720 r2 = new s720
            r2.<init>(r13, r0)
            goto L19
        L21:
            java.lang.Object r0 = r7.j
            vo6 r8 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r7.l
            r4 = 0
            r9 = 3
            r10 = 2
            r11 = 1
            if (r2 == 0) goto L57
            if (r2 == r11) goto L4d
            if (r2 == r10) goto L47
            if (r2 != r9) goto L40
            d820 r2 = r7.i
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            defpackage.hzg.W(r0)
            gct r0 = (defpackage.gct) r0
            java.lang.Object r0 = r0.b
            goto La8
        L40:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            r0 = 0
            return r0
        L47:
            d820 r2 = r7.i
            defpackage.hzg.W(r0)
            goto L97
        L4d:
            long r2 = r7.h
            defpackage.hzg.W(r0)
            gct r0 = (defpackage.gct) r0
            java.lang.Object r0 = r0.b
            goto L73
        L57:
            defpackage.hzg.W(r0)
            java.lang.Object r0 = r13.f
            r12 = r0
            yza r12 = (defpackage.yza) r12
            t720 r0 = new t720
            r5 = 0
            r1 = r13
            r2 = r14
            r0.<init>(r1, r2, r4, r5)
            r7.h = r14
            r7.l = r11
            java.lang.Object r0 = r12.b(r0, r7)
            if (r0 != r8) goto L72
            goto La7
        L72:
            r2 = r14
        L73:
            java.lang.Throwable r5 = defpackage.gct.b(r0)
            if (r5 != 0) goto L9b
            d820 r0 = (defpackage.d820) r0
            java.lang.Object r4 = r13.d
            hm2 r4 = (defpackage.hm2) r4
            ws10 r4 = r4.k
            long r4 = r4.p()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L98
            r7.i = r0
            r7.h = r2
            r7.l = r10
            java.lang.Object r2 = r6.f(r0, r7)
            if (r2 != r8) goto L96
            goto La7
        L96:
            r2 = r0
        L97:
            r0 = r2
        L98:
            ect r2 = defpackage.gct.c
            goto La8
        L9b:
            r7.i = r4
            r7.h = r2
            r7.l = r9
            java.lang.Object r0 = r6.c(r7)
            if (r0 != r8) goto La8
        La7:
            return r8
        La8:
            ect r2 = defpackage.gct.c
            boolean r2 = r0 instanceof defpackage.fct
            if (r2 != 0) goto Lc2
            d820 r0 = (defpackage.d820) r0     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r1 = r13.g     // Catch: java.lang.Throwable -> Lb9
            ofy r1 = (defpackage.ofy) r1     // Catch: java.lang.Throwable -> Lb9
            c720 r0 = defpackage.qej.V(r0, r1)     // Catch: java.lang.Throwable -> Lb9
            return r0
        Lb9:
            r0 = move-exception
            ect r1 = defpackage.gct.c
            fct r1 = new fct
            r1.<init>(r0)
            return r1
        Lc2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov9.O(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object P(yk6 yk6Var) {
        aip aipVar;
        if (yk6Var instanceof aip) {
            aipVar = (aip) yk6Var;
            int i2 = aipVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                aipVar.j = i2 - Level.ALL_INT;
            } else {
                aipVar = new aip(this, yk6Var);
            }
        } else {
            aipVar = new aip(this, yk6Var);
        }
        Object objD = aipVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = aipVar.j;
        if (i3 == 0) {
            hzg.W(objD);
            aipVar.j = 1;
            objD = D(aipVar);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        m0x m0xVar = objD instanceof m0x ? (m0x) objD : null;
        if (m0xVar != null) {
            List list = m0xVar.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((k0x) obj2).e) {
                    arrayList.add(obj2);
                }
            }
            List listB0 = CollectionsKt.B0(arrayList, new y0o((byte) 2));
            if (listB0 != null) {
                return listB0;
            }
        }
        return y9a.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object Q(long j2, long j3, yk6 yk6Var) {
        bip bipVar;
        if (yk6Var instanceof bip) {
            bipVar = (bip) yk6Var;
            int i2 = bipVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                bipVar.j = i2 - Level.ALL_INT;
            } else {
                bipVar = new bip(this, yk6Var);
            }
        } else {
            bipVar = new bip(this, yk6Var);
        }
        Object objZ0 = bipVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = bipVar.j;
        if (i3 == 0) {
            hzg.W(objZ0);
            dc8 dc8Var = (dc8) this.d;
            bipVar.j = 1;
            objZ0 = khg.z0(dc8Var.a, true, false, new lb8((byte) 0, j2, j3), bipVar);
            if (objZ0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objZ0);
        }
        return new Integer(((List) objZ0).size());
    }

    public void R(InputStream inputStream) throws IOException {
        boolean zIsEmpty;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        String strConcat = "";
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            strConcat = strConcat.concat(line);
            if (line.contains("}")) {
                int iIndexOf = strConcat.indexOf(123);
                int iLastIndexOf = strConcat.lastIndexOf(125);
                strConcat = (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : strConcat.substring(iIndexOf, iLastIndexOf + 1);
                if (strConcat.isEmpty()) {
                    continue;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(strConcat);
                        if (jSONObject.has("featureDisabled") && jSONObject.getBoolean("featureDisabled")) {
                            rs5 rs5Var = (rs5) this.g;
                            new FirebaseRemoteConfigServerException("The server is temporarily unavailable. Try again in a few minutes.");
                            rs5Var.a();
                            break;
                        }
                        synchronized (this) {
                            zIsEmpty = ((LinkedHashSet) this.b).isEmpty();
                        }
                        if (zIsEmpty) {
                            break;
                        }
                        if (jSONObject.has("latestTemplateVersionNumber")) {
                            long j2 = ((yr5) ((dr5) this.d).g).a.getLong("last_template_version", 0L);
                            long j3 = jSONObject.getLong("latestTemplateVersionNumber");
                            if (j3 > j2) {
                                a(3, j3);
                            }
                        }
                        strConcat = "";
                    } catch (JSONException e) {
                        new FirebaseRemoteConfigClientException("Unable to parse config update message.", e.getCause());
                        j0();
                        Log.e("FirebaseRemoteConfig", "Unable to parse latest config update message.", e);
                    }
                }
            }
        }
        bufferedReader.close();
        inputStream.close();
    }

    public ycd S(qzi qziVar) {
        qziVar.getClass();
        Long lN = szi.N(qziVar);
        Continuation continuation = null;
        if (lN != null) {
            if (lN.longValue() <= 0) {
                lN = null;
            }
            if (lN != null) {
                long jLongValue = lN.longValue();
                jpi jpiVar = (jpi) this.b;
                ws10 ws10Var = ((s9) this.c).a.k;
                ws10Var.getClass();
                ycd ycdVarG = p45.G(ued.c(cn1.i(jpiVar.g0(jLongValue, ws10Var.p(), false)), new fo7(continuation, this, (byte) 4)), (io6) this.h);
                if (ycdVarG != null) {
                    return ycdVarG;
                }
            }
        }
        tfj.c(((ofy) this.e).a(), "GetListDownloadStatusUseCase", "invoke(): default not downloaded", null, 12);
        return new gv6(dgi.a, (byte) 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
    
        if (r10 == r3) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object T(long r8, defpackage.yk6 r10) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov9.T(long, yk6):java.lang.Object");
    }

    public void U() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.c;
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            R(inputStream);
            inputStream.close();
        } catch (IOException e) {
            Log.d("FirebaseRemoteConfig", "Stream was cancelled due to an exception. Retrying the connection...", e);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public Object W(long j2, mb20 mb20Var, yk6 yk6Var) {
        u720 u720Var;
        mb20 mb20Var2;
        mb20 mb20Var3;
        long j3;
        Object objB;
        Object objD;
        wv wvVar = (wv) this.e;
        v720 v720Var = (v720) this.c;
        if (yk6Var instanceof u720) {
            u720Var = (u720) yk6Var;
            int i2 = u720Var.l;
            if ((i2 & Level.ALL_INT) != 0) {
                u720Var.l = i2 - Level.ALL_INT;
            } else {
                u720Var = new u720(this, yk6Var);
            }
        } else {
            u720Var = new u720(this, yk6Var);
        }
        Object objB2 = u720Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = u720Var.l;
        if (i3 == 0) {
            hzg.W(objB2);
            if (mb20Var == null) {
                s9 s9Var = (s9) this.h;
                s9Var.getClass();
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                mb20 mb20VarQ = ws10Var.q();
                z30 z30Var = mb20VarQ != null ? new z30(mb20VarQ) : null;
                if (!ws10Var.r(j2)) {
                    z30Var = null;
                }
                mb20 mb20Var4 = z30Var != null ? z30Var.a : null;
                z30 z30Var2 = mb20Var4 != null ? new z30(mb20Var4) : null;
                mb20Var2 = z30Var2 != null ? z30Var2.a : null;
                if (mb20Var2 == null) {
                    u720Var.h = j2;
                    u720Var.l = 1;
                    Object objB3 = v720Var.b(j2, u720Var);
                    if (objB3 != vo6Var) {
                        return objB3;
                    }
                }
                return vo6Var;
            }
            mb20Var2 = mb20Var;
            u720Var.i = mb20Var2;
            u720Var.h = j2;
            u720Var.l = 2;
            if (wvVar.a(u720Var) != vo6Var) {
                mb20Var3 = mb20Var2;
                j3 = j2;
            }
            return vo6Var;
        }
        if (i3 == 1) {
            hzg.W(objB2);
            return objB2;
        }
        if (i3 == 2) {
            j3 = u720Var.h;
            mb20Var3 = u720Var.i;
            hzg.W(objB2);
        } else {
            if (i3 != 3) {
                if (i3 == 4) {
                    hzg.W(objB2);
                    return objB2;
                }
                if (i3 == 5) {
                    hzg.W(objB2);
                    return objB2;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = u720Var.h;
            mb20Var3 = u720Var.i;
            hzg.W(objB2);
        }
        if (((Boolean) objB2).booleanValue()) {
            u720Var.i = null;
            u720Var.h = j3;
            u720Var.l = 4;
            objD = v720Var.d(mb20Var3, u720Var);
            if (objD == vo6Var) {
                return objD;
            }
        } else {
            u720Var.i = null;
            u720Var.h = j3;
            u720Var.l = 5;
            objB = v720Var.b(j3, u720Var);
            if (objB == vo6Var) {
                return objB;
            }
        }
        return vo6Var;
        u720Var.i = mb20Var3;
        u720Var.h = j3;
        u720Var.l = 3;
        objB2 = wvVar.a.b(ggc.UserUuidsApi, u720Var);
        if (objB2 != vo6Var) {
            if (((Boolean) objB2).booleanValue()) {
                u720Var.i = null;
                u720Var.h = j3;
                u720Var.l = 4;
                objD = v720Var.d(mb20Var3, u720Var);
                if (objD == vo6Var) {
                    return objD;
                }
            } else {
                u720Var.i = null;
                u720Var.h = j3;
                u720Var.l = 5;
                objB = v720Var.b(j3, u720Var);
                if (objB == vo6Var) {
                    return objB;
                }
            }
        }
        return vo6Var;
    }

    public jc9 X(File file) {
        Map mapB;
        Map mapB2;
        Map mapB3;
        List list;
        Collection collection;
        hc9 hc9VarK;
        zgj zgjVar = (zgj) this.d;
        File file2 = new File(file, "tags.json");
        if (file2.exists()) {
            try {
                JSONObject jSONObjectL0 = l0(file2);
                bqj bqjVar = new bqj();
                Iterator<String> itKeys = jSONObjectL0.keys();
                itKeys.getClass();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    next.getClass();
                    String string = jSONObjectL0.getString(next);
                    string.getClass();
                    bqjVar.put(next, string);
                }
                mapB = bqjVar.b();
            } catch (Exception e) {
                zgjVar.error("DiagnosticsStorage: Failed to load tags: " + e.getMessage());
                mapB = aaa.b;
                mapB.getClass();
            }
        } else {
            mapB = aaa.b;
            mapB.getClass();
        }
        Map map = mapB;
        File file3 = new File(file, "counters.json");
        if (file3.exists()) {
            try {
                JSONObject jSONObjectL1 = l0(file3);
                bqj bqjVar2 = new bqj();
                Iterator<String> itKeys2 = jSONObjectL1.keys();
                itKeys2.getClass();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    next2.getClass();
                    bqjVar2.put(next2, Long.valueOf(jSONObjectL1.getLong(next2)));
                }
                mapB2 = bqjVar2.b();
            } catch (Exception e2) {
                zgjVar.error("DiagnosticsStorage: Failed to load counters: " + e2.getMessage());
                mapB2 = aaa.b;
                mapB2.getClass();
            }
        } else {
            mapB2 = aaa.b;
            mapB2.getClass();
        }
        Map map2 = mapB2;
        File file4 = new File(file, "histograms.json");
        if (file4.exists()) {
            try {
                JSONObject jSONObjectL2 = l0(file4);
                bqj bqjVar3 = new bqj();
                Iterator<String> itKeys3 = jSONObjectL2.keys();
                itKeys3.getClass();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    next3.getClass();
                    JSONObject jSONObject = jSONObjectL2.getJSONObject(next3);
                    jSONObject.getClass();
                    bqjVar3.put(next3, new suf(jSONObject.getLong("count"), jSONObject.getDouble("min"), jSONObject.getDouble("max"), jSONObject.getDouble("sum")));
                    jSONObjectL2 = jSONObjectL2;
                }
                mapB3 = bqjVar3.b();
            } catch (Exception e3) {
                zgjVar.error("DiagnosticsStorage: Failed to load histograms: " + e3.getMessage());
                mapB3 = aaa.b;
                mapB3.getClass();
            }
        } else {
            mapB3 = aaa.b;
            mapB3.getClass();
        }
        Map map3 = mapB3;
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new kc9((byte) 0));
            List<File> listP = fileArrListFiles != null ? w52.P(fileArrListFiles, new ms7((byte) 7)) : y9a.b;
            if (listP.isEmpty()) {
                list = y9a.b;
            } else {
                ArrayList arrayList = new ArrayList();
                for (File file5 : listP) {
                    file5.getClass();
                    if (file5.exists()) {
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            FileInputStream fileInputStream = new FileInputStream(file5);
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, Charsets.UTF_8));
                                while (true) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        if (!StringsKt.T(line)) {
                                            try {
                                                hc9VarK = nat.K(new JSONObject(line));
                                            } catch (Exception unused) {
                                                hc9VarK = null;
                                            }
                                            if (hc9VarK != null) {
                                                try {
                                                    arrayList2.add(hc9VarK);
                                                } catch (JSONException e4) {
                                                    zgjVar.error("DiagnosticsStorage: Failed to parse event: " + e4.getMessage());
                                                }
                                            } else {
                                                zgjVar.error("DiagnosticsStorage: Skipping invalid event payload");
                                            }
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            vbh.o(bufferedReader, th);
                                            throw th2;
                                        }
                                    }
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        vbh.o(fileInputStream, th);
                                        throw th3;
                                    }
                                }
                                Unit unit = Unit.a;
                                bufferedReader.close();
                                fileInputStream.close();
                                collection = arrayList2;
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        } catch (Exception e5) {
                            zgjVar.error("DiagnosticsStorage: Failed to load events: " + e5.getMessage());
                            collection = y9a.b;
                        }
                    } else {
                        collection = y9a.b;
                    }
                    arrayList.addAll(collection);
                }
                list = arrayList;
            }
        } else {
            list = y9a.b;
        }
        if (map2.isEmpty() && map3.isEmpty() && list.isEmpty()) {
            return null;
        }
        return new jc9(map, map2, map3, list);
    }

    public ycd Y() {
        dc8 dc8Var = (dc8) this.d;
        return p45.G(new dbe(mwr.F(dc8Var.a, true, new String[]{"table_park_stamp_activity", "table_park_stamp"}, new tb8(dc8Var, (byte) 3)), (byte) 5), (io6) this.e);
    }

    public void a(int i2, long j2) {
        if (i2 == 0) {
            new FirebaseRemoteConfigServerException("Unable to fetch the latest version of the template.");
            j0();
        } else {
            ((ScheduledExecutorService) this.h).schedule(new nq5((byte) 0, i2, j2, this), ((Random) this.e).nextInt(4), TimeUnit.SECONDS);
        }
    }

    @Override // defpackage.f560, defpackage.c060
    /* JADX INFO: renamed from: b */
    public lpi mo550b() throws zzcec {
        u4u u4uVar = g470.A.d;
        Context context = (Context) this.b;
        cu40 cu40Var = new cu40(0, 0, 0);
        x340 x340Var = (x340) this.c;
        cg50 cg50Var = (cg50) this.g;
        g620 g620Var = (g620) this.f;
        gt40 gt40VarF = u4u.f(context, cu40Var, "", false, false, x340Var, null, (VersionInfoParcel) this.d, null, g620Var, new i840(), null, null, cg50Var, (eq50) this.h);
        e840 e840Var = new e840(gt40VarF);
        gt40VarF.W().h = new yg20(e840Var, (byte) 10);
        gt40VarF.loadUrl((String) this.e);
        return e840Var;
    }

    public ev2 c() {
        String strConcat = ((Size) this.b) == null ? " resolution" : "";
        if (((Size) this.c) == null) {
            strConcat = strConcat.concat(" originalConfiguredResolution");
        }
        if (((cx9) this.d) == null) {
            strConcat = strConcat.concat(" dynamicRange");
        }
        if (((Integer) this.f) == null) {
            strConcat = strConcat.concat(" sessionType");
        }
        if (((Range) this.g) == null) {
            strConcat = strConcat.concat(" expectedFrameRateRange");
        }
        if (((Boolean) this.e) == null) {
            strConcat = strConcat.concat(" zslDisabled");
        }
        if (strConcat.isEmpty()) {
            return new ev2((Size) this.b, (Size) this.c, (cx9) this.d, ((Integer) this.f).intValue(), (Range) this.g, (lq5) this.h, ((Boolean) this.e).booleanValue());
        }
        k530.f("Missing required properties:".concat(strConcat));
        return null;
    }

    public void c0(Map map, File file) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
        }
        v0(new File(file, "counters.json"), jSONObject);
    }

    public void d0(File file, List list) throws IOException {
        File file2 = new File(file, "events.log");
        if (!file2.exists()) {
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            file2.createNewFile();
        } else if (file2.length() >= 262144) {
            if (file2.renameTo(new File(file, d6e.j(System.currentTimeMillis(), "events-", ".log")))) {
                file2.createNewFile();
            } else {
                ((zgj) this.d).warn("DiagnosticsStorage: Failed to rotate events log");
            }
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file2, true);
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, Charsets.UTF_8));
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String string = ((hc9) it.next()).a().toString();
                    string.getClass();
                    bufferedWriter.write(string);
                    bufferedWriter.newLine();
                }
                Unit unit = Unit.a;
                bufferedWriter.close();
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(bufferedWriter, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                vbh.o(fileOutputStream, th3);
                throw th4;
            }
        }
    }

    public Object e(ut2 ut2Var) {
        Object objApply = ((Function) this.e).apply(ut2Var);
        synchronized (this.g) {
            ((Set) this.h).add(objApply);
        }
        return objApply;
    }

    public void e0(Map map, File file) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            suf sufVar = (suf) entry.getValue();
            sufVar.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("count", sufVar.a);
            jSONObject2.put("min", sufVar.b);
            jSONObject2.put("max", sufVar.c);
            jSONObject2.put("sum", sufVar.d);
            jSONObject.put(str, jSONObject2);
        }
        v0(new File(file, "histograms.json"), jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object f(yk6 yk6Var, pau pauVar, List list, List list2) {
        p7u p7uVar;
        if (yk6Var instanceof p7u) {
            p7uVar = (p7u) yk6Var;
            int i2 = p7uVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                p7uVar.k = i2 - Level.ALL_INT;
            } else {
                p7uVar = new p7u(this, yk6Var);
            }
        } else {
            p7uVar = new p7u(this, yk6Var);
        }
        Object objB = p7uVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = p7uVar.k;
        if (i3 == 0) {
            hzg.W(objB);
            vge vgeVar = (vge) this.e;
            p7uVar.h = list;
            p7uVar.k = 1;
            objB = vgeVar.B(p7uVar, pauVar, list, list2);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = p7uVar.h;
            hzg.W(objB);
        }
        n7u n7uVar = (n7u) objB;
        return new wt7(n7uVar.a, n7uVar.b, list.size(), false, null, null, SyslogConstants.LOG_CLOCK);
    }

    public void f0(jc9 jc9Var, File file) throws JSONException {
        zgj zgjVar = (zgj) this.d;
        Map map = jc9Var.a;
        if (map != null) {
            try {
                g0(map, file);
            } catch (IOException e) {
                zgjVar.error("DiagnosticsStorage: Failed to write tags: " + e.getMessage());
            }
        }
        Map map2 = jc9Var.b;
        if (map2 != null) {
            try {
                c0(map2, file);
            } catch (IOException e2) {
                zgjVar.error("DiagnosticsStorage: Failed to write counters: " + e2.getMessage());
            }
        }
        Map map3 = jc9Var.c;
        if (map3 != null) {
            try {
                e0(map3, file);
            } catch (IOException e3) {
                zgjVar.error("DiagnosticsStorage: Failed to write histograms: " + e3.getMessage());
            }
        }
        List list = jc9Var.d;
        if (list != null) {
            try {
                d0(file, list);
            } catch (IOException e4) {
                zgjVar.error("DiagnosticsStorage: Failed to write events: " + e4.getMessage());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0070  */
    @Override // defpackage.kx30
    public void g(int i2, int i3, v42 v42Var, byte[] bArr) {
        cx30 cx30Var;
        float f;
        SparseArray sparseArray;
        px30 px30Var;
        SparseArray sparseArray2;
        int i4;
        Paint paint;
        int i5;
        px30 px30Var2;
        int i6;
        int iV;
        int i7;
        int i8;
        ov9 ov9Var = this;
        Paint paint2 = (Paint) ov9Var.c;
        Canvas canvas = (Canvas) ov9Var.d;
        nv9 nv9Var = (nv9) ov9Var.h;
        SparseArray sparseArray3 = nv9Var.f;
        SparseArray sparseArray4 = nv9Var.g;
        int i9 = nv9Var.b;
        SparseArray sparseArray5 = nv9Var.c;
        SparseArray sparseArray6 = nv9Var.d;
        SparseArray sparseArray7 = nv9Var.e;
        int i10 = nv9Var.a;
        xb4 xb4Var = new xb4(bArr, i2 + i3, (byte) 4);
        xb4Var.I(i2);
        while (xb4Var.q() >= 48 && xb4Var.v(8) == 15) {
            int iV2 = xb4Var.v(8);
            int iV3 = xb4Var.v(16);
            int iV4 = xb4Var.v(16);
            int iS = xb4Var.s() + iV4;
            if (iV4 * 8 > xb4Var.q()) {
                uwm.T("DvbParser", "Data field length exceeds limit");
                xb4Var.K(xb4Var.q());
            } else {
                switch (iV2) {
                    case 16:
                        sparseArray2 = sparseArray4;
                        i4 = i9;
                        paint = paint2;
                        if (iV3 != i10) {
                            i5 = i10;
                        } else {
                            jv9 jv9Var = (jv9) nv9Var.i;
                            int i11 = 8;
                            xb4Var.v(8);
                            int iV5 = xb4Var.v(4);
                            int iV6 = xb4Var.v(2);
                            xb4Var.K(2);
                            int i12 = iV4 - 2;
                            SparseArray sparseArray8 = new SparseArray();
                            while (i12 > 0) {
                                int iV7 = xb4Var.v(i11);
                                xb4Var.K(i11);
                                sparseArray8.put(iV7, new ox30(xb4Var.v(16), xb4Var.v(16)));
                                i12 -= 6;
                                i10 = i10;
                                i11 = 8;
                            }
                            i5 = i10;
                            jv9 jv9Var2 = new jv9(iV5, iV6, sparseArray8);
                            if (iV6 != 0) {
                                nv9Var.i = jv9Var2;
                                sparseArray5.clear();
                                sparseArray6.clear();
                                sparseArray7.clear();
                            } else if (jv9Var != null && jv9Var.a != iV5) {
                                nv9Var.i = jv9Var2;
                            }
                        }
                        break;
                    case 17:
                        jv9 jv9Var3 = (jv9) nv9Var.i;
                        if (iV3 != i10 || jv9Var3 == null) {
                            sparseArray2 = sparseArray4;
                            i4 = i9;
                            paint = paint2;
                        } else {
                            int iV8 = xb4Var.v(8);
                            xb4Var.K(4);
                            boolean zM = xb4Var.M();
                            xb4Var.K(3);
                            int iV9 = xb4Var.v(16);
                            int iV10 = xb4Var.v(16);
                            xb4Var.v(3);
                            int iV11 = xb4Var.v(3);
                            int i13 = 2;
                            xb4Var.K(2);
                            int iV12 = xb4Var.v(8);
                            int iV13 = xb4Var.v(8);
                            int iV14 = xb4Var.v(4);
                            int iV15 = xb4Var.v(2);
                            xb4Var.K(2);
                            int i14 = iV4 - 10;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i14 > 0) {
                                int i15 = i14;
                                int i16 = i9;
                                int iV16 = xb4Var.v(16);
                                int iV17 = xb4Var.v(i13);
                                xb4Var.v(i13);
                                Paint paint3 = paint2;
                                int iV18 = xb4Var.v(12);
                                SparseArray sparseArray10 = sparseArray4;
                                xb4Var.K(4);
                                int iV19 = xb4Var.v(12);
                                int i17 = i15 - 6;
                                if (iV17 == 1 || iV17 == 2) {
                                    xb4Var.v(8);
                                    xb4Var.v(8);
                                    i14 = i15 - 8;
                                } else {
                                    i14 = i17;
                                }
                                sparseArray9.put(iV16, new qx30(iV18, iV19));
                                i9 = i16;
                                paint2 = paint3;
                                sparseArray4 = sparseArray10;
                                i13 = 2;
                            }
                            sparseArray2 = sparseArray4;
                            i4 = i9;
                            paint = paint2;
                            px30 px30Var3 = new px30(iV8, zM, iV9, iV10, iV11, iV12, iV13, iV14, iV15, sparseArray9);
                            if (jv9Var3.b == 0 && (px30Var2 = (px30) sparseArray5.get(iV8)) != null) {
                                int i18 = 0;
                                while (true) {
                                    SparseArray sparseArray11 = px30Var2.j;
                                    if (i18 < sparseArray11.size()) {
                                        px30Var3.j.put(sparseArray11.keyAt(i18), (qx30) sparseArray11.valueAt(i18));
                                        i18++;
                                    }
                                }
                            }
                            sparseArray5.put(px30Var3.a, px30Var3);
                        }
                        i5 = i10;
                        break;
                    case 18:
                        if (iV3 == i10) {
                            mx30 mx30VarX0 = x0(xb4Var, iV4);
                            sparseArray6.put(mx30VarX0.a, mx30VarX0);
                        } else if (iV3 == i9) {
                            mx30 mx30VarX1 = x0(xb4Var, iV4);
                            sparseArray3.put(mx30VarX1.a, mx30VarX1);
                        }
                        sparseArray2 = sparseArray4;
                        i4 = i9;
                        paint = paint2;
                        i5 = i10;
                        break;
                    case 19:
                        if (iV3 == i10) {
                            nx30 nx30VarY0 = y0(xb4Var);
                            sparseArray7.put(nx30VarY0.a, nx30VarY0);
                        } else if (iV3 == i9) {
                            nx30 nx30VarY1 = y0(xb4Var);
                            sparseArray4.put(nx30VarY1.a, nx30VarY1);
                        }
                        sparseArray2 = sparseArray4;
                        i4 = i9;
                        paint = paint2;
                        i5 = i10;
                        break;
                    case 20:
                        if (iV3 == i10) {
                            xb4Var.K(4);
                            boolean zM2 = xb4Var.M();
                            xb4Var.K(3);
                            int iV20 = xb4Var.v(16);
                            int iV21 = xb4Var.v(16);
                            if (zM2) {
                                int iV22 = xb4Var.v(16);
                                int iV23 = xb4Var.v(16);
                                int iV24 = xb4Var.v(16);
                                i6 = iV23;
                                iV = xb4Var.v(16);
                                i8 = iV24;
                                i7 = iV22;
                            } else {
                                i6 = iV20;
                                iV = iV21;
                                i7 = 0;
                                i8 = 0;
                            }
                            nv9Var.h = new hv9(iV20, iV21, i7, i6, i8, iV);
                        }
                        sparseArray2 = sparseArray4;
                        i4 = i9;
                        paint = paint2;
                        i5 = i10;
                        break;
                    default:
                        sparseArray2 = sparseArray4;
                        i4 = i9;
                        paint = paint2;
                        i5 = i10;
                        break;
                }
                xb4Var.L(iS - xb4Var.s());
                i10 = i5;
                i9 = i4;
                paint2 = paint;
                sparseArray4 = sparseArray2;
            }
        }
        SparseArray sparseArray12 = sparseArray4;
        Paint paint4 = paint2;
        jv9 jv9Var4 = (jv9) nv9Var.i;
        if (jv9Var4 == null) {
            m160 m160Var = o160.c;
            cx30Var = new cx30(-9223372036854775807L, -9223372036854775807L, g260.f);
        } else {
            hv9 hv9Var = (hv9) nv9Var.h;
            if (hv9Var == null) {
                hv9Var = (hv9) ov9Var.f;
            }
            int i19 = hv9Var.b;
            int i20 = hv9Var.a;
            Bitmap bitmap = (Bitmap) ov9Var.e;
            if (bitmap == null || i20 + 1 != bitmap.getWidth() || i19 + 1 != ((Bitmap) ov9Var.e).getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i20 + 1, i19 + 1, Bitmap.Config.ARGB_8888);
                ov9Var.e = bitmapCreateBitmap;
                canvas.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray13 = jv9Var4.c;
            int i21 = 0;
            while (i21 < sparseArray13.size()) {
                canvas.save();
                ox30 ox30Var = (ox30) sparseArray13.valueAt(i21);
                px30 px30Var4 = (px30) sparseArray5.get(sparseArray13.keyAt(i21));
                int i22 = ox30Var.a + hv9Var.c;
                int i23 = ox30Var.b + hv9Var.e;
                int i24 = px30Var4.c;
                int i25 = px30Var4.f;
                SparseArray sparseArray14 = sparseArray13;
                int i26 = px30Var4.d;
                int i27 = i19;
                int i28 = i20;
                int i29 = i23 + i26;
                SparseArray sparseArray15 = sparseArray5;
                canvas.clipRect(i22, i23, Math.min(i22 + i24, hv9Var.d), Math.min(i29, hv9Var.f));
                mx30 mx30Var = (mx30) sparseArray6.get(i25);
                if (mx30Var == null && (mx30Var = (mx30) sparseArray3.get(i25)) == null) {
                    mx30Var = (mx30) ov9Var.g;
                }
                int[] iArr = mx30Var.b;
                int[] iArr2 = mx30Var.c;
                int[] iArr3 = mx30Var.d;
                hv9 hv9Var2 = hv9Var;
                SparseArray sparseArray16 = px30Var4.j;
                SparseArray sparseArray17 = sparseArray3;
                int i30 = 0;
                while (i30 < sparseArray16.size()) {
                    int iKeyAt = sparseArray16.keyAt(i30);
                    SparseArray sparseArray18 = sparseArray16;
                    qx30 qx30Var = (qx30) sparseArray16.valueAt(i30);
                    nx30 nx30Var = (nx30) sparseArray7.get(iKeyAt);
                    if (nx30Var == null) {
                        sparseArray12 = sparseArray12;
                        nx30Var = (nx30) sparseArray12.get(iKeyAt);
                    } else {
                        sparseArray12 = sparseArray12;
                    }
                    nx30 nx30Var2 = nx30Var;
                    if (nx30Var2 != null) {
                        Paint paint5 = nx30Var2.b ? null : (Paint) ov9Var.b;
                        px30 px30Var5 = px30Var4;
                        int i31 = px30Var5.e;
                        int i32 = qx30Var.a + i22;
                        int i33 = qx30Var.b + i23;
                        int[] iArr4 = i31 == 3 ? iArr3 : i31 == 2 ? iArr2 : iArr;
                        px30Var = px30Var5;
                        z0(nx30Var2.c, iArr4, i31, i32, i33, paint5, canvas);
                        z0(nx30Var2.d, iArr4, i31, i32, i33 + 1, paint5, canvas);
                    } else {
                        sparseArray7 = sparseArray7;
                        px30Var = px30Var4;
                    }
                    ov9Var = this;
                    i24 = i24;
                    i23 = i23;
                    i22 = i22;
                    px30Var4 = px30Var;
                    i30++;
                    i26 = i26;
                    iArr2 = iArr2;
                    sparseArray16 = sparseArray18;
                    sparseArray7 = sparseArray7;
                }
                int i34 = i26;
                SparseArray sparseArray19 = sparseArray7;
                int i35 = i23;
                px30 px30Var6 = px30Var4;
                int i36 = i22;
                int i37 = i24;
                int[] iArr5 = iArr2;
                float f2 = i35;
                float f3 = i36;
                if (px30Var6.b) {
                    int i38 = px30Var6.e;
                    paint4.setColor(i38 == 3 ? iArr3[px30Var6.g] : i38 == 2 ? iArr5[px30Var6.h] : iArr[px30Var6.i]);
                    float f4 = i29;
                    f = f2;
                    sparseArray = sparseArray6;
                    canvas.drawRect(f3, f, i36 + i37, f4, paint4);
                } else {
                    f = f2;
                    paint4 = paint4;
                    sparseArray = sparseArray6;
                }
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) this.e, i36, i35, i37, i34);
                float f5 = i28;
                float f6 = i27;
                arrayList.add(new yx40(null, null, null, bitmapCreateBitmap2, f / f6, 0, 0, f3 / f5, 0, Level.ALL_INT, -3.4028235E38f, i37 / f5, i34 / f6, Level.ALL_INT, 0.0f));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                paint4 = paint4;
                sparseArray6 = sparseArray;
                i19 = i27;
                i20 = i28;
                arrayList = arrayList;
                sparseArray13 = sparseArray14;
                sparseArray5 = sparseArray15;
                hv9Var = hv9Var2;
                sparseArray7 = sparseArray19;
                i21++;
                ov9Var = this;
                sparseArray3 = sparseArray17;
            }
            cx30Var = new cx30(-9223372036854775807L, -9223372036854775807L, arrayList);
        }
        v42Var.mo566a(cx30Var);
    }

    public void g0(Map map, File file) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        v0(new File(file, "tags.json"), jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:175:0x0579  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public Object h(int i2, yk6 yk6Var, pau pauVar, List list) {
        q7u q7uVar;
        Object obj;
        int i3;
        Object objW;
        a1u a1uVar;
        y0u y0uVar;
        x0u x0uVar;
        a1u a1uVar2;
        y0u y0uVar2;
        y0u y0uVar3;
        int i4;
        List list2;
        a1u a1uVar3;
        int size;
        int i5;
        if (yk6Var instanceof q7u) {
            q7uVar = (q7u) yk6Var;
            int i6 = q7uVar.l;
            if ((i6 & Level.ALL_INT) != 0) {
                q7uVar.l = i6 - Level.ALL_INT;
            } else {
                q7uVar = new q7u(this, yk6Var);
            }
        } else {
            q7uVar = new q7u(this, yk6Var);
        }
        Object n7uVar = q7uVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i7 = q7uVar.l;
        if (i7 == 0) {
            hzg.W(n7uVar);
            mpd mpdVar = (mpd) this.d;
            q7uVar.h = list;
            q7uVar.i = i2;
            q7uVar.l = 1;
            b1u b1uVarB = ((vr7) list.get(i2)).b();
            if (b1uVarB != null) {
                obj = null;
                i3 = 0;
                if (b1uVarB instanceof a1u) {
                    vei veiVarB = a.b();
                    int size2 = list.size();
                    if (size2 != 0) {
                        if (size2 != 1) {
                            int i8 = i2 + 1;
                            tr7 tr7Var = vr7.a;
                            b1u b1uVarB2 = ((vr7) list.get(i8)).b();
                            uos uosVar = tos.a;
                            ceh cehVarB = uosVar.b(a1u.class);
                            if (cehVarB.equals(uosVar.b(w0u.class))) {
                                a1uVar3 = (a1u) new w0u(b1uVarB2.c());
                            } else if (cehVarB.equals(uosVar.b(x0u.class))) {
                                a1uVar3 = (a1u) new x0u(b1uVarB2.c());
                            } else if (cehVarB.equals(uosVar.b(a1u.class))) {
                                a1uVar3 = new a1u(b1uVarB2.c());
                            } else if (cehVarB.equals(uosVar.b(y0u.class))) {
                                a1uVar3 = (a1u) new y0u(b1uVarB2.c());
                            } else {
                                if (!cehVarB.equals(uosVar.b(z0u.class))) {
                                    k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(a1u.class).A()));
                                    return null;
                                }
                                a1uVar3 = (a1u) new z0u(b1uVarB2.c());
                            }
                            y9a y9aVar = y9a.b;
                            ur7 ur7Var = ur7.Empty;
                            tr7Var.getClass();
                            veiVarB.add(new d7u(i8, tr7.a(a1uVar3, y9aVar, ur7Var)));
                            veiVarB.add(new b7u(i2));
                        } else {
                            veiVarB.add(new b7u(i2));
                        }
                    }
                    n7uVar = new n7u(a.a(veiVarB), y9a.b);
                } else if (b1uVarB instanceof y0u) {
                    vei veiVarB2 = a.b();
                    int size3 = list.size();
                    if (size3 < 0 || size3 >= 2) {
                        if (size3 == 2) {
                            veiVarB2.add(new b7u(i2));
                        } else {
                            int i9 = i2 - 1;
                            b1u b1uVarB3 = ((vr7) list.get(i9)).b();
                            uos uosVar2 = tos.a;
                            ceh cehVarB2 = uosVar2.b(y0u.class);
                            if (cehVarB2.equals(uosVar2.b(w0u.class))) {
                                y0uVar3 = (y0u) new w0u(b1uVarB3.c());
                            } else if (cehVarB2.equals(uosVar2.b(x0u.class))) {
                                y0uVar3 = (y0u) new x0u(b1uVarB3.c());
                            } else if (cehVarB2.equals(uosVar2.b(a1u.class))) {
                                y0uVar3 = (y0u) new a1u(b1uVarB3.c());
                            } else if (cehVarB2.equals(uosVar2.b(y0u.class))) {
                                y0uVar3 = new y0u(b1uVarB3.c());
                            } else {
                                if (!cehVarB2.equals(uosVar2.b(z0u.class))) {
                                    k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(y0u.class).A()));
                                    return null;
                                }
                                y0uVar3 = (y0u) new z0u(b1uVarB3.c());
                            }
                            veiVarB2.add(new c7u(i9, y0uVar3));
                            veiVarB2.add(new b7u(i2));
                        }
                    }
                    n7uVar = new n7u(a.a(veiVarB2), y9a.b);
                } else if ((b1uVarB instanceof w0u) || (b1uVarB instanceof x0u)) {
                    if (i2 == 0) {
                        vei veiVarB3 = a.b();
                        tr7 tr7Var2 = vr7.a;
                        b1u b1uVarB4 = ((vr7) list.get(1)).b();
                        uos uosVar3 = tos.a;
                        ceh cehVarB3 = uosVar3.b(a1u.class);
                        if (cehVarB3.equals(uosVar3.b(w0u.class))) {
                            a1uVar = (a1u) new w0u(b1uVarB4.c());
                        } else if (cehVarB3.equals(uosVar3.b(x0u.class))) {
                            a1uVar = (a1u) new x0u(b1uVarB4.c());
                        } else if (cehVarB3.equals(uosVar3.b(a1u.class))) {
                            a1uVar = new a1u(b1uVarB4.c());
                        } else if (cehVarB3.equals(uosVar3.b(y0u.class))) {
                            a1uVar = (a1u) new y0u(b1uVarB4.c());
                        } else {
                            if (!cehVarB3.equals(uosVar3.b(z0u.class))) {
                                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar3.b(a1u.class).A()));
                                return null;
                            }
                            a1uVar = (a1u) new z0u(b1uVarB4.c());
                        }
                        y9a y9aVar2 = y9a.b;
                        ur7 ur7Var2 = ur7.Empty;
                        tr7Var2.getClass();
                        veiVarB3.add(new d7u(1, tr7.a(a1uVar, y9aVar2, ur7Var2)));
                        if (list.size() > 3) {
                            int size4 = list.size() - 2;
                            b1u b1uVarB5 = ((vr7) list.get(list.size() - 2)).b();
                            ceh cehVarB4 = uosVar3.b(x0u.class);
                            if (cehVarB4.equals(uosVar3.b(w0u.class))) {
                                x0uVar = (x0u) new w0u(b1uVarB5.c());
                            } else if (cehVarB4.equals(uosVar3.b(x0u.class))) {
                                x0uVar = new x0u(b1uVarB5.c());
                            } else if (cehVarB4.equals(uosVar3.b(a1u.class))) {
                                x0uVar = (x0u) new a1u(b1uVarB5.c());
                            } else if (cehVarB4.equals(uosVar3.b(y0u.class))) {
                                x0uVar = (x0u) new y0u(b1uVarB5.c());
                            } else {
                                if (!cehVarB4.equals(uosVar3.b(z0u.class))) {
                                    k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar3.b(x0u.class).A()));
                                    return null;
                                }
                                x0uVar = (x0u) new z0u(b1uVarB5.c());
                            }
                            veiVarB3.add(new c7u(size4, x0uVar));
                        }
                        int size5 = list.size() - 1;
                        b1u b1uVarB6 = ((vr7) CollectionsKt.d0(list)).b();
                        ceh cehVarB5 = uosVar3.b(y0u.class);
                        if (cehVarB5.equals(uosVar3.b(w0u.class))) {
                            y0uVar = (y0u) new w0u(b1uVarB6.c());
                        } else if (cehVarB5.equals(uosVar3.b(x0u.class))) {
                            y0uVar = (y0u) new x0u(b1uVarB6.c());
                        } else if (cehVarB5.equals(uosVar3.b(a1u.class))) {
                            y0uVar = (y0u) new a1u(b1uVarB6.c());
                        } else if (cehVarB5.equals(uosVar3.b(y0u.class))) {
                            y0uVar = new y0u(b1uVarB6.c());
                        } else {
                            if (!cehVarB5.equals(uosVar3.b(z0u.class))) {
                                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar3.b(y0u.class).A()));
                                return null;
                            }
                            y0uVar = (y0u) new z0u(b1uVarB6.c());
                        }
                        veiVarB3.add(new c7u(size5, y0uVar));
                        veiVarB3.add(new b7u(i2));
                        n7uVar = new n7u(a.a(veiVarB3), y9aVar2);
                    } else {
                        vr7 vr7Var = (vr7) list.get(i2 + 1);
                        if (((vr7) CollectionsKt.d0(list)).b() instanceof z0u) {
                            objW = mpdVar.t(i2, q7uVar, pauVar, list);
                        } else if (vr7Var.getType() == ur7.SmartTap) {
                            objW = mpdVar.w(i2, q7uVar, pauVar, list);
                        } else {
                            n7uVar = new n7u(mpd.x(i2, list), y9a.b);
                        }
                        n7uVar = objW;
                    }
                } else if (b1uVarB instanceof z0u) {
                    int i10 = i2 - 1;
                    b1u b1uVarB7 = ((vr7) CollectionsKt.U(list)).b();
                    uos uosVar4 = tos.a;
                    ceh cehVarB6 = uosVar4.b(a1u.class);
                    if (cehVarB6.equals(uosVar4.b(w0u.class))) {
                        a1uVar2 = (a1u) new w0u(b1uVarB7.c());
                    } else if (cehVarB6.equals(uosVar4.b(x0u.class))) {
                        a1uVar2 = (a1u) new x0u(b1uVarB7.c());
                    } else if (cehVarB6.equals(uosVar4.b(a1u.class))) {
                        a1uVar2 = new a1u(b1uVarB7.c());
                    } else if (cehVarB6.equals(uosVar4.b(y0u.class))) {
                        a1uVar2 = (a1u) new y0u(b1uVarB7.c());
                    } else {
                        if (!cehVarB6.equals(uosVar4.b(z0u.class))) {
                            k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar4.b(a1u.class).A()));
                            return null;
                        }
                        a1uVar2 = (a1u) new z0u(b1uVarB7.c());
                    }
                    f7u f7uVar = new f7u(a1uVar2);
                    b1u b1uVarB8 = ((vr7) list.get(i10)).b();
                    ceh cehVarB7 = uosVar4.b(y0u.class);
                    if (cehVarB7.equals(uosVar4.b(w0u.class))) {
                        y0uVar2 = (y0u) new w0u(b1uVarB8.c());
                    } else if (cehVarB7.equals(uosVar4.b(x0u.class))) {
                        y0uVar2 = (y0u) new x0u(b1uVarB8.c());
                    } else if (cehVarB7.equals(uosVar4.b(a1u.class))) {
                        y0uVar2 = (y0u) new a1u(b1uVarB8.c());
                    } else if (cehVarB7.equals(uosVar4.b(y0u.class))) {
                        y0uVar2 = new y0u(b1uVarB8.c());
                    } else {
                        if (!cehVarB7.equals(uosVar4.b(z0u.class))) {
                            k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar4.b(y0u.class).A()));
                            return null;
                        }
                        y0uVar2 = (y0u) new z0u(b1uVarB8.c());
                    }
                    n7uVar = new n7u(iz4.j(f7uVar, new c7u(i10, y0uVar2), new b7u(i2)), y9a.b);
                }
                if (n7uVar == vo6Var) {
                    return vo6Var;
                }
                i4 = i2;
                list2 = list;
            } else {
                obj = null;
            }
            k530.a();
            return obj;
        }
        if (i7 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i4 = q7uVar.i;
        list2 = q7uVar.h;
        hzg.W(n7uVar);
        i3 = 0;
        n7u n7uVar2 = (n7u) n7uVar;
        if (((vr7) CollectionsKt.d0(list2)).b() instanceof z0u) {
            i5 = i3;
        } else {
            if (i4 != 0) {
                size = list2.size() - 2;
            } else if (list2.size() == 1) {
                size = -1;
            } else {
                i5 = i3;
            }
            i5 = size;
        }
        return new wt7(n7uVar2.a, n7uVar2.b, i5, false, null, null, SyslogConstants.LOG_CLOCK);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0280 A[LOOP:5: B:99:0x027a->B:101:0x0280, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x028e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0293  */
    /* JADX WARN: Code duplicated, block: B:107:0x0296  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:118:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:128:0x02fa A[LOOP:15: B:122:0x02de->B:128:0x02fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:133:0x030b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0320  */
    /* JADX WARN: Code duplicated, block: B:145:0x034c A[Catch: all -> 0x036e, TRY_ENTER, TryCatch #10 {all -> 0x036e, blocks: (B:140:0x0321, B:145:0x034c, B:150:0x035d), top: B:282:0x0321 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0358  */
    /* JADX WARN: Code duplicated, block: B:148:0x035a  */
    /* JADX WARN: Code duplicated, block: B:153:0x036c  */
    /* JADX WARN: Code duplicated, block: B:169:0x039d  */
    /* JADX WARN: Code duplicated, block: B:173:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:176:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:181:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:184:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:190:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:194:0x040d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0439  */
    /* JADX WARN: Code duplicated, block: B:208:0x0447  */
    /* JADX WARN: Code duplicated, block: B:210:0x044a  */
    /* JADX WARN: Code duplicated, block: B:211:0x044e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0451  */
    /* JADX WARN: Code duplicated, block: B:214:0x0455  */
    /* JADX WARN: Code duplicated, block: B:218:0x0460  */
    /* JADX WARN: Code duplicated, block: B:237:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:241:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:245:0x0514 A[LOOP:11: B:243:0x050e->B:245:0x0514, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:249:0x0532  */
    /* JADX WARN: Code duplicated, block: B:255:0x054d A[LOOP:13: B:253:0x0547->B:255:0x054d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:259:0x056d A[LOOP:14: B:257:0x0567->B:259:0x056d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:272:0x043e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x0410 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x0407 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x03ae A[EDGE_INSN: B:319:0x03ae->B:171:0x03ae BREAK  A[LOOP:7: B:131:0x0304->B:170:0x03a5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x03f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x053f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x052c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x02f6 A[EDGE_INSN: B:342:0x02f6->B:127:0x02f6 BREAK  A[LOOP:15: B:122:0x02de->B:128:0x02fa], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x010f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0229  */
    public void h0(u0v u0vVar, n620 n620Var) {
        qll qllVar;
        Map linkedHashMap;
        Map map;
        LinkedHashSet linkedHashSet;
        Iterator it;
        m620 m620Var;
        LinkedHashSet linkedHashSet2;
        ebx ebxVar;
        Iterator it2;
        qll qllVar2;
        ArrayList arrayList;
        Iterator it3;
        Iterator it4;
        ArrayList<pll> arrayList2;
        uy2 uy2Var;
        Iterator it5;
        Iterator it6;
        Object next;
        ebx ebxVar2;
        isa isaVar;
        nsa nsaVar;
        lsa lsaVar;
        BufferedInputStream bufferedInputStreamH;
        GZIPInputStream gZIPInputStream;
        Object fctVar;
        ebx ebxVar3;
        String str;
        ebx ebxVar4;
        ebx ebxVar5;
        qll qllVar3;
        Object fctVar2;
        Throwable thB;
        LinkedHashSet linkedHashSet3;
        boolean z;
        qll qllVar4;
        n620 n620Var2;
        Iterator it7;
        Object next2;
        long j2;
        Object next3;
        Iterator it8;
        long j3;
        ebx ebxVar6;
        Iterable iterable;
        ov9 ov9Var;
        qll qllVar5;
        xxg xxgVar;
        pll pllVar;
        Iterator it9;
        Long l2;
        char c;
        char c2;
        zk60 zk60Var = (zk60) this.f;
        uy2 uy2Var2 = (uy2) zk60Var.d;
        xxg xxgVar2 = (xxg) this.g;
        qll qllVar6 = (qll) u0vVar.invoke();
        zxm zxmVar = (zxm) this.d;
        List listE = zxmVar.E();
        ArrayList<ebx> arrayList3 = new ArrayList();
        for (Object obj : listE) {
            if (((ebx) obj).d != vsx.CRASH) {
                arrayList3.add(obj);
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySetG = ((uy2) ((zxm) this.c).d).g();
        copyOnWriteArraySetG.getClass();
        List listB0 = CollectionsKt.B0(new ArrayList(copyOnWriteArraySetG), uwm.i);
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        Iterator it10 = listB0.iterator();
        while (it10.hasNext()) {
            gtp gtpVarR0 = r0((ebx) it10.next());
            if (gtpVarR0 != null) {
                linkedHashSet4.add(gtpVarR0);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (ebx ebxVar7 : arrayList3) {
            gtp gtpVarR1 = r0(ebxVar7);
            long j4 = ebxVar7.a;
            if (gtpVarR1 != null && ((l2 = (Long) linkedHashMap2.get(gtpVarR1)) == null || j4 > l2.longValue())) {
                linkedHashMap2.put(gtpVarR1, Long.valueOf(j4));
            }
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        Iterator it11 = arrayList3.iterator();
        while (it11.hasNext()) {
            ebx ebxVar8 = (ebx) it11.next();
            gtp gtpVarR2 = r0(ebxVar8);
            if (gtpVarR2 == null) {
                arrayList4.add(ebxVar8);
            } else {
                if (linkedHashSet4.contains(gtpVarR2)) {
                    arrayList5.add(ebxVar8);
                } else {
                    it9 = it11;
                    if (linkedHashSet5.contains(gtpVarR2)) {
                        arrayList5.add(ebxVar8);
                    } else {
                        long j5 = ebxVar8.a;
                        Long l3 = (Long) linkedHashMap2.get(gtpVarR2);
                        if (l3 != null && j5 == l3.longValue()) {
                            arrayList4.add(ebxVar8);
                            linkedHashSet5.add(gtpVarR2);
                        } else {
                            arrayList5.add(ebxVar8);
                        }
                    }
                }
                it11 = it9;
            }
            it9 = it11;
            it11 = it9;
        }
        if (qllVar6 != null) {
            ov9 ov9Var2 = qllVar6.i;
            xxg xxgVar3 = (xxg) ov9Var2.g;
            if (((AtomicBoolean) ((fe2) ov9Var2.b).b).get()) {
                CopyOnWriteArraySet copyOnWriteArraySetG2 = ((uy2) ov9Var2.e).g();
                copyOnWriteArraySetG2.getClass();
                ArrayList arrayList6 = new ArrayList(copyOnWriteArraySetG2);
                ArrayList<File> arrayList7 = new ArrayList(jz4.q(10, arrayList6));
                Iterator it12 = arrayList6.iterator();
                while (it12.hasNext()) {
                    arrayList7.add(new File((File) ((v2y) ov9Var2.f).getValue(), ((ebx) it12.next()).j));
                }
                ArrayList arrayList8 = new ArrayList();
                for (File file : arrayList7) {
                    try {
                        JniDelegateImpl jniDelegateImpl = (JniDelegateImpl) ov9Var2.c;
                        String path = file.getPath();
                        path.getClass();
                        String crashReport = jniDelegateImpl.getCrashReport(path);
                        if (crashReport != null) {
                            try {
                                t7a t7aVar = (t7a) ov9Var2.h;
                                qllVar5 = qllVar6;
                                try {
                                    egh eghVarSerializer = pll.Companion.serializer();
                                    t7aVar.getClass();
                                    eghVarSerializer.getClass();
                                    Object objB = c7a.a().b(eghVarSerializer, crashReport);
                                    ((pll) objB).f = (Map) ov9Var2.d;
                                    pllVar = (pll) objB;
                                    ov9Var = ov9Var2;
                                    xxgVar = xxgVar3;
                                } catch (Throwable th) {
                                    th = th;
                                    ov9Var = ov9Var2;
                                    xxgVar = xxgVar3;
                                    file.delete();
                                    ((zxg) xxgVar).c(ywg.d, new RuntimeException(d6e.B("Failed to read native crash file {crashFilePath=", file.getAbsolutePath(), "}."), th));
                                    pllVar = null;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                qllVar5 = qllVar6;
                            }
                            if (pllVar != null) {
                                arrayList8.add(pllVar);
                            }
                            ov9Var2 = ov9Var;
                            qllVar6 = qllVar5;
                            xxgVar3 = xxgVar;
                        } else {
                            qllVar5 = qllVar6;
                            ywg ywgVar = ywg.d;
                            String path2 = file.getPath();
                            ov9Var = ov9Var2;
                            try {
                                StringBuilder sb = new StringBuilder();
                                xxgVar = xxgVar3;
                                try {
                                    sb.append("Failed to load crash report at ");
                                    sb.append(path2);
                                    ((zxg) xxgVar).c(ywgVar, new FileNotFoundException(sb.toString()));
                                } catch (Throwable th3) {
                                    th = th3;
                                    file.delete();
                                    ((zxg) xxgVar).c(ywg.d, new RuntimeException(d6e.B("Failed to read native crash file {crashFilePath=", file.getAbsolutePath(), "}."), th));
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                xxgVar = xxgVar3;
                            }
                            pllVar = null;
                            if (pllVar != null) {
                                arrayList8.add(pllVar);
                            }
                            ov9Var2 = ov9Var;
                            qllVar6 = qllVar5;
                            xxgVar3 = xxgVar;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        ov9Var = ov9Var2;
                        qllVar5 = qllVar6;
                    }
                    xxgVar = xxgVar3;
                    file.delete();
                    ((zxg) xxgVar).c(ywg.d, new RuntimeException(d6e.B("Failed to read native crash file {crashFilePath=", file.getAbsolutePath(), "}."), th));
                    pllVar = null;
                    if (pllVar != null) {
                        arrayList8.add(pllVar);
                    }
                    ov9Var2 = ov9Var;
                    qllVar6 = qllVar5;
                    xxgVar3 = xxgVar;
                }
                iterable = arrayList8;
            } else {
                iterable = y9a.b;
            }
            qllVar = qllVar6;
            if (iterable != null) {
                Iterable iterable2 = iterable;
                int iA = rjk.a(jz4.q(10, iterable2));
                if (iA < 16) {
                    iA = 16;
                }
                linkedHashMap = new LinkedHashMap(iA);
                for (Object obj2 : iterable2) {
                    linkedHashMap.put(((pll) obj2).b, obj2);
                }
            }
            map = linkedHashMap;
            linkedHashSet = new LinkedHashSet();
            it = arrayList5.iterator();
            while (it.hasNext()) {
                szi.E(zxmVar, (ebx) it.next());
            }
            if (n620Var instanceof m620) {
                m620Var = (m620) n620Var;
            } else {
                m620Var = null;
            }
            if (m620Var != null) {
                String str2 = m620Var.a;
                ArrayList arrayList9 = new ArrayList();
                for (Object obj3 : arrayList4) {
                    ebxVar6 = (ebx) obj3;
                    if (ebxVar6.d != vsx.SESSION && Intrinsics.f(ebxVar6.h, str2)) {
                        arrayList9.add(obj3);
                    }
                }
                it7 = arrayList9.iterator();
                if (it7.hasNext()) {
                    next2 = it7.next();
                    if (it7.hasNext()) {
                        j2 = ((ebx) next2).a;
                        while (true) {
                            next3 = it7.next();
                            it8 = it7;
                            linkedHashSet2 = linkedHashSet;
                            j3 = ((ebx) next3).a;
                            if (j2 < j3) {
                                j2 = j3;
                                next2 = next3;
                            }
                            if (!it8.hasNext()) {
                                break;
                            }
                            linkedHashSet = linkedHashSet2;
                            it7 = it8;
                        }
                    } else {
                        linkedHashSet2 = linkedHashSet;
                    }
                } else {
                    linkedHashSet2 = linkedHashSet;
                    next2 = null;
                }
                ebxVar = (ebx) next2;
            } else {
                linkedHashSet2 = linkedHashSet;
                ebxVar = null;
            }
            it2 = arrayList4.iterator();
            while (true) {
                c2 = 1;
                c = 1;
                if (it2.hasNext()) {
                    break;
                }
                ebxVar3 = (ebx) it2.next();
                if (ebxVar != null || m620Var == null) {
                    str = null;
                } else {
                    String str3 = m620Var.c;
                    if (Intrinsics.f(ebxVar3, ebxVar)) {
                        str = str3;
                    } else {
                        str = null;
                    }
                }
                try {
                    ect ectVar = gct.c;
                    sxn sxnVar = new sxn(1, map, Map.class, "get", "get(Ljava/lang/Object;)Ljava/lang/Object;", 0, (byte) 23);
                    linkedHashSet3 = linkedHashSet2;
                    try {
                        ux4 ux4Var = new ux4(1, linkedHashSet3, Set.class, "add", "add(Ljava/lang/Object;)Z", 8, (byte) 12);
                        if (n620Var == null) {
                            if (Intrinsics.f(n620Var.a(), ebxVar3.h)) {
                                n620Var2 = n620Var;
                            } else {
                                n620Var2 = null;
                            }
                            z = n620Var2 == null && n620Var2.b();
                        }
                        ebxVar4 = ebxVar;
                        qllVar4 = qllVar;
                        try {
                            i0(ebxVar3, qllVar4, sxnVar, ux4Var, str, z);
                            ebxVar5 = ebxVar3;
                            qllVar3 = qllVar4;
                            try {
                                fctVar2 = Unit.a;
                            } catch (Throwable th6) {
                                th = th6;
                                ect ectVar2 = gct.c;
                                fctVar2 = new fct(th);
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            ebxVar5 = ebxVar3;
                            qllVar3 = qllVar4;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        linkedHashSet2 = linkedHashSet3;
                        ebxVar4 = ebxVar;
                        ebxVar5 = ebxVar3;
                        qllVar3 = qllVar;
                        ect ectVar3 = gct.c;
                        fctVar2 = new fct(th);
                        thB = gct.b(fctVar2);
                        if (thB != null) {
                            ((zxg) xxgVar2).c(fxg.d, thB);
                        }
                        szi.E(zxmVar, ebxVar5);
                        qllVar = qllVar3;
                        ebxVar = ebxVar4;
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
                thB = gct.b(fctVar2);
                if (thB != null) {
                    ((zxg) xxgVar2).c(fxg.d, thB);
                }
                szi.E(zxmVar, ebxVar5);
                qllVar = qllVar3;
                ebxVar = ebxVar4;
            }
            qllVar2 = qllVar;
            if (qllVar2 != null) {
                Collection collectionValues = map.values();
                arrayList2 = new ArrayList();
                for (Object obj4 : collectionValues) {
                    if (!linkedHashSet2.contains((pll) obj4)) {
                        arrayList2.add(obj4);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    it6 = listE.iterator();
                    do {
                        if (it6.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it6.next();
                    } while (((ebx) next).d != vsx.CRASH);
                    ebxVar2 = (ebx) next;
                    if (ebxVar2 == null) {
                        isaVar = null;
                    } else {
                        bufferedInputStreamH = ((uy2) zxmVar.d).h(ebxVar2);
                        if (bufferedInputStreamH != null) {
                            try {
                                gZIPInputStream = new GZIPInputStream(bufferedInputStreamH);
                            } catch (ZipException unused) {
                                gZIPInputStream = null;
                            }
                        } else {
                            gZIPInputStream = null;
                        }
                        if (gZIPInputStream != null) {
                            try {
                                ect ectVar4 = gct.c;
                                fctVar = (isa) ((t7a) this.h).a(gZIPInputStream, isa.Companion.serializer(uej.Companion.serializer()));
                            } catch (Throwable th10) {
                                ect ectVar5 = gct.c;
                                fctVar = new fct(th10);
                            }
                            if (fctVar instanceof fct) {
                                fctVar = null;
                            }
                            isaVar = (isa) fctVar;
                            if (isaVar != null) {
                                try {
                                    szi.E(zxmVar, ebxVar2);
                                    Unit unit = Unit.a;
                                } catch (Throwable unused2) {
                                    ect ectVar6 = gct.c;
                                }
                            } else {
                                isaVar = null;
                            }
                        } else {
                            isaVar = null;
                        }
                    }
                    if (isaVar != null) {
                        nsaVar = isaVar.a;
                    } else {
                        nsaVar = null;
                    }
                    if (isaVar != null) {
                        lsaVar = isaVar.b;
                    } else {
                        lsaVar = null;
                    }
                    for (pll pllVar2 : arrayList2) {
                        if (nsaVar != null || lsaVar == null) {
                            ((zxg) xxgVar2).c(zwg.d, new IllegalStateException("Cached native crash envelope data not found"));
                        } else {
                            String str4 = pllVar2.b;
                            String str5 = pllVar2.c;
                            try {
                                uy2Var2.o(new ebx(0L, str4 == null ? "none" : str4, "none", vsx.CRASH, false, otp.NATIVE_CRASH, str5 == null ? "" : str5, str4 == null ? "" : str4, 80), new lr((Object) zk60Var, (Object) nsaVar, (Object) lsaVar, (byte) 12));
                            } catch (Throwable th11) {
                                ((zxg) ((xxg) uy2Var2.c)).c(gxg.d, th11);
                            }
                        }
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        Map mapW = d6e.w("emb.state", lbr.BACKGROUND.getDescription());
                        pllVar2.getClass();
                        mapW.getClass();
                        hvo.r(qllVar2, null, new wbl(qllVar2, pllVar2, mapW, aaaVar, (byte) 1), 3);
                    }
                    if (arrayList2.size() > 1) {
                        ((zxg) xxgVar2).c(zwg.d, new IllegalStateException("Multiple sessionless native crashes found."));
                    }
                }
                uy2Var = (uy2) qllVar2.i.e;
                CopyOnWriteArraySet copyOnWriteArraySetG3 = uy2Var.g();
                copyOnWriteArraySetG3.getClass();
                it5 = new ArrayList(copyOnWriteArraySetG3).iterator();
                while (it5.hasNext()) {
                    uy2Var.d((ebx) it5.next(), new bwc(c == true ? 1 : 0));
                }
            }
            arrayList = new ArrayList();
            for (Object obj5 : listE) {
                if (((ebx) obj5).d == vsx.CRASH) {
                    arrayList.add(obj5);
                }
            }
            it3 = arrayList.iterator();
            while (it3.hasNext()) {
                szi.E(zxmVar, (ebx) it3.next());
            }
            CopyOnWriteArraySet copyOnWriteArraySetG4 = uy2Var2.g();
            copyOnWriteArraySetG4.getClass();
            it4 = new ArrayList(copyOnWriteArraySetG4).iterator();
            while (it4.hasNext()) {
                uy2Var2.d((ebx) it4.next(), new bwc(c2 == true ? 1 : 0));
            }
        }
        qllVar = qllVar6;
        linkedHashMap = aaa.b;
        linkedHashMap.getClass();
        map = linkedHashMap;
        linkedHashSet = new LinkedHashSet();
        it = arrayList5.iterator();
        while (it.hasNext()) {
            szi.E(zxmVar, (ebx) it.next());
        }
        if (n620Var instanceof m620) {
            m620Var = (m620) n620Var;
        } else {
            m620Var = null;
        }
        if (m620Var != null) {
            String str6 = m620Var.a;
            ArrayList arrayList10 = new ArrayList();
            while (r3.hasNext()) {
                ebxVar6 = (ebx) obj3;
                if (ebxVar6.d != vsx.SESSION) {
                }
            }
            it7 = arrayList10.iterator();
            if (it7.hasNext()) {
                linkedHashSet2 = linkedHashSet;
                next2 = null;
            } else {
                next2 = it7.next();
                if (it7.hasNext()) {
                    linkedHashSet2 = linkedHashSet;
                } else {
                    j2 = ((ebx) next2).a;
                    while (true) {
                        next3 = it7.next();
                        it8 = it7;
                        linkedHashSet2 = linkedHashSet;
                        j3 = ((ebx) next3).a;
                        if (j2 < j3) {
                            j2 = j3;
                            next2 = next3;
                        }
                        if (!it8.hasNext()) {
                            break;
                            break;
                        } else {
                            linkedHashSet = linkedHashSet2;
                            it7 = it8;
                        }
                    }
                }
            }
            ebxVar = (ebx) next2;
        } else {
            linkedHashSet2 = linkedHashSet;
            ebxVar = null;
        }
        it2 = arrayList4.iterator();
        while (true) {
            c2 = 1;
            c = 1;
            if (it2.hasNext()) {
                break;
                break;
            }
            ebxVar3 = (ebx) it2.next();
            if (ebxVar != null) {
                str = null;
            } else {
                str = null;
            }
            ect ectVar7 = gct.c;
            sxn sxnVar2 = new sxn(1, map, Map.class, "get", "get(Ljava/lang/Object;)Ljava/lang/Object;", 0, (byte) 23);
            linkedHashSet3 = linkedHashSet2;
            ux4 ux4Var2 = new ux4(1, linkedHashSet3, Set.class, "add", "add(Ljava/lang/Object;)Z", 8, (byte) 12);
            if (n620Var == null) {
                if (Intrinsics.f(n620Var.a(), ebxVar3.h)) {
                    n620Var2 = n620Var;
                } else {
                    n620Var2 = null;
                }
                if (n620Var2 == null) {
                }
            }
            ebxVar4 = ebxVar;
            qllVar4 = qllVar;
            i0(ebxVar3, qllVar4, sxnVar2, ux4Var2, str, z);
            ebxVar5 = ebxVar3;
            qllVar3 = qllVar4;
            fctVar2 = Unit.a;
            thB = gct.b(fctVar2);
            if (thB != null) {
                ((zxg) xxgVar2).c(fxg.d, thB);
            }
            szi.E(zxmVar, ebxVar5);
            qllVar = qllVar3;
            ebxVar = ebxVar4;
        }
        qllVar2 = qllVar;
        if (qllVar2 != null) {
            Collection collectionValues2 = map.values();
            arrayList2 = new ArrayList();
            while (r0.hasNext()) {
                if (!linkedHashSet2.contains((pll) obj4)) {
                    arrayList2.add(obj4);
                }
            }
            if (!arrayList2.isEmpty()) {
                it6 = listE.iterator();
                do {
                    if (it6.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it6.next();
                } while (((ebx) next).d != vsx.CRASH);
                ebxVar2 = (ebx) next;
                if (ebxVar2 == null) {
                    isaVar = null;
                } else {
                    bufferedInputStreamH = ((uy2) zxmVar.d).h(ebxVar2);
                    if (bufferedInputStreamH != null) {
                        gZIPInputStream = new GZIPInputStream(bufferedInputStreamH);
                    } else {
                        gZIPInputStream = null;
                    }
                    if (gZIPInputStream != null) {
                        ect ectVar8 = gct.c;
                        fctVar = (isa) ((t7a) this.h).a(gZIPInputStream, isa.Companion.serializer(uej.Companion.serializer()));
                        if (fctVar instanceof fct) {
                            fctVar = null;
                        }
                        isaVar = (isa) fctVar;
                        if (isaVar != null) {
                            szi.E(zxmVar, ebxVar2);
                            Unit unit2 = Unit.a;
                        } else {
                            isaVar = null;
                        }
                    } else {
                        isaVar = null;
                    }
                }
                if (isaVar != null) {
                    nsaVar = isaVar.a;
                } else {
                    nsaVar = null;
                }
                if (isaVar != null) {
                    lsaVar = isaVar.b;
                } else {
                    lsaVar = null;
                }
                while (r16.hasNext()) {
                    if (nsaVar != null) {
                        ((zxg) xxgVar2).c(zwg.d, new IllegalStateException("Cached native crash envelope data not found"));
                    } else {
                        ((zxg) xxgVar2).c(zwg.d, new IllegalStateException("Cached native crash envelope data not found"));
                    }
                    aaa aaaVar2 = aaa.b;
                    aaaVar2.getClass();
                    Map mapW2 = d6e.w("emb.state", lbr.BACKGROUND.getDescription());
                    pllVar2.getClass();
                    mapW2.getClass();
                    hvo.r(qllVar2, null, new wbl(qllVar2, pllVar2, mapW2, aaaVar2, (byte) 1), 3);
                }
                if (arrayList2.size() > 1) {
                    ((zxg) xxgVar2).c(zwg.d, new IllegalStateException("Multiple sessionless native crashes found."));
                }
            }
            uy2Var = (uy2) qllVar2.i.e;
            CopyOnWriteArraySet copyOnWriteArraySetG5 = uy2Var.g();
            copyOnWriteArraySetG5.getClass();
            it5 = new ArrayList(copyOnWriteArraySetG5).iterator();
            while (it5.hasNext()) {
                uy2Var.d((ebx) it5.next(), new bwc(c == true ? 1 : 0));
            }
        }
        arrayList = new ArrayList();
        while (r1.hasNext()) {
            if (((ebx) obj5).d == vsx.CRASH) {
                arrayList.add(obj5);
            }
        }
        it3 = arrayList.iterator();
        while (it3.hasNext()) {
            szi.E(zxmVar, (ebx) it3.next());
        }
        CopyOnWriteArraySet copyOnWriteArraySetG6 = uy2Var2.g();
        copyOnWriteArraySetG6.getClass();
        it4 = new ArrayList(copyOnWriteArraySetG6).iterator();
        while (it4.hasNext()) {
            uy2Var2.d((ebx) it4.next(), new bwc(c2 == true ? 1 : 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(yk6 yk6Var, pau pauVar, List list) {
        r7u r7uVar;
        if (yk6Var instanceof r7u) {
            r7uVar = (r7u) yk6Var;
            int i2 = r7uVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                r7uVar.k = i2 - Level.ALL_INT;
            } else {
                r7uVar = new r7u(this, yk6Var);
            }
        } else {
            r7uVar = new r7u(this, yk6Var);
        }
        Object objH0 = r7uVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = r7uVar.k;
        if (i3 == 0) {
            hzg.W(objH0);
            owm owmVar = (owm) this.f;
            r7uVar.h = list;
            r7uVar.k = 1;
            objH0 = owmVar.h0(r7uVar, pauVar, list);
            if (objH0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = r7uVar.h;
            hzg.W(objH0);
        }
        n7u n7uVar = (n7u) objH0;
        return new wt7(n7uVar.a, n7uVar.b, (list.size() * 2) - 2, false, null, null, SyslogConstants.LOG_CLOCK);
    }

    /* JADX WARN: Code duplicated, block: B:177:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [y9a] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r52v0, types: [ux4] */
    public void i0(ebx ebxVar, qll qllVar, sxn sxnVar, ux4 ux4Var, String str, boolean z) throws ExecutionException, InterruptedException {
        isa isaVar;
        GZIPInputStream gZIPInputStream;
        int i2;
        pll pllVar;
        Set setQ0;
        ?? arrayList;
        isa isaVarA;
        String strA;
        Long lP0;
        pll pllVar2;
        int i3;
        Map linkedHashMap;
        Object objE;
        List list;
        List list2;
        vsx vsxVar = ebxVar.d;
        String str2 = ebxVar.c;
        if (htp.a[vsxVar.ordinal()] != 1) {
            isaVar = null;
        } else {
            BufferedInputStream bufferedInputStreamH = ((uy2) ((zxm) this.d).d).h(ebxVar);
            if (bufferedInputStreamH != null) {
                try {
                    gZIPInputStream = new GZIPInputStream(bufferedInputStreamH);
                } catch (ZipException unused) {
                    gZIPInputStream = null;
                }
            } else {
                gZIPInputStream = null;
            }
            if (gZIPInputStream != null) {
                isa isaVar2 = (isa) ((t7a) this.h).a(gZIPInputStream, isa.Companion.serializer(vsv.Companion.serializer()));
                xtw xtwVarY = oie.y(isaVar2);
                String strA2 = (xtwVarY == null || (list2 = xtwVarY.i) == null) ? null : v6a.a("emb.session_part_id", list2);
                String strA3 = (xtwVarY == null || (list = xtwVarY.i) == null) ? null : v6a.a("emb.state", list);
                if (qllVar == null || strA2 == null || (pllVar2 = (pll) sxnVar.invoke(strA2)) == null) {
                    i2 = 10;
                    pllVar = null;
                } else {
                    String str3 = pllVar2.c;
                    String str4 = str2 == null ? "none" : str2;
                    vsx vsxVar2 = vsx.CRASH;
                    otp otpVar = otp.NATIVE_CRASH;
                    if (str3 == null) {
                        str3 = "";
                    }
                    ebx ebxVar2 = new ebx(0L, strA2, str4, vsxVar2, false, otpVar, str3, strA2, 80);
                    zk60 zk60Var = (zk60) this.f;
                    nsa nsaVar = isaVar2.a;
                    if (nsaVar == null) {
                        nsaVar = new nsa(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073741823);
                    }
                    lsa lsaVar = isaVar2.b;
                    if (lsaVar == null) {
                        lsaVar = new lsa(null, null, null, null, null, null);
                    }
                    uy2 uy2Var = (uy2) zk60Var.d;
                    try {
                        uy2Var.o(ebxVar2, new lr((Object) zk60Var, (Object) nsaVar, (Object) lsaVar, (byte) 12));
                    } catch (Throwable th) {
                        ((zxg) ((xxg) uy2Var.c)).c(gxg.d, th);
                    }
                    xtw xtwVarY2 = oie.y(isaVar2);
                    if (xtwVarY2 != null) {
                        List list3 = xtwVarY2.i;
                        if (list3 != null) {
                            ArrayList<ka2> arrayList2 = new ArrayList();
                            for (Object obj : list3) {
                                ka2 ka2Var = (ka2) obj;
                                String str5 = ka2Var.a;
                                if (str5 != null && c.t(str5, "emb.properties.", false) && ka2Var.b != null) {
                                    arrayList2.add(obj);
                                }
                            }
                            i3 = 10;
                            int iA = rjk.a(jz4.q(10, arrayList2));
                            if (iA < 16) {
                                iA = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iA);
                            for (ka2 ka2Var2 : arrayList2) {
                                linkedHashMap.put(ka2Var2.a, ka2Var2.b);
                            }
                        } else {
                            i3 = 10;
                            linkedHashMap = null;
                        }
                        linkedHashMap.getClass();
                    } else {
                        i3 = 10;
                        linkedHashMap = aaa.b;
                        linkedHashMap.getClass();
                    }
                    if (strA3 != null) {
                        objE = sjk.e(new Pair("emb.state", strA3), new Pair("emb.process_identifier", str2));
                    } else {
                        objE = aaa.b;
                        objE.getClass();
                    }
                    i2 = i3;
                    hvo.r(qllVar, null, new wbl(qllVar, pllVar2, objE, linkedHashMap, (byte) 1), 3);
                    ux4Var.invoke(pllVar2);
                    pllVar = pllVar2;
                }
                vsv vsvVar = (vsv) isaVar2.e;
                List list4 = vsvVar.a;
                if (list4 != null) {
                    List list5 = list4;
                    ArrayList arrayList3 = new ArrayList(jz4.q(i2, list5));
                    Iterator it = list5.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((xtw) it.next()).b);
                    }
                    setQ0 = CollectionsKt.Q0(arrayList3);
                    if (setQ0 == null) {
                        setQ0 = jaa.b;
                    }
                } else {
                    setQ0 = jaa.b;
                }
                List list6 = vsvVar.b;
                if (list6 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : list6) {
                        if (!setQ0.contains(((xtw) obj2).b)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList = new ArrayList(jz4.q(i2, arrayList4));
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        xtw xtwVar = (xtw) it2.next();
                        xtw xtwVarY3 = oie.y(isaVar2);
                        long jMax = 0;
                        if (xtwVarY3 != null) {
                            Long l2 = xtwVarY3.f;
                            long jLongValue = l2 != null ? l2.longValue() : 0L;
                            List list7 = xtwVarY3.i;
                            if (list7 != null && (strA = v6a.a("emb.heartbeat_time_unix_nano", list7)) != null && (lP0 = StringsKt.p0(i2, strA)) != null) {
                                jMax = lP0.longValue();
                            }
                            jMax = Math.max(jLongValue, jMax) / 1000000;
                        }
                        long j2 = jMax;
                        xtwVar.getClass();
                        boolean zI = e9j.I(xtwVar, z4a.c);
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        Iterator it3 = it2;
                        linkedHashMap2.put("emb.error_code", "failure");
                        if (zI) {
                            linkedHashMap2.put("emb.termination_cause", "crash");
                        }
                        long nanos = TimeUnit.MILLISECONDS.toNanos(j2);
                        String str6 = xtwVar.c;
                        if (str6 == null) {
                            str6 = "0000000000000000";
                        }
                        String str7 = str6;
                        utw utwVar = utw.ERROR;
                        ArrayList arrayList5 = new ArrayList(linkedHashMap2.size());
                        for (Map.Entry entry : linkedHashMap2.entrySet()) {
                            arrayList5.add(new ka2((String) entry.getKey(), (String) entry.getValue()));
                            nanos = nanos;
                        }
                        long j3 = nanos;
                        List list8 = xtwVar.i;
                        arrayList.add(xtw.a(xtwVar, str7, Long.valueOf(j3), utwVar, CollectionsKt.s0(arrayList5, list8 != null ? list8 : y9a.b), 667));
                        it2 = it3;
                        i2 = 10;
                    }
                } else {
                    arrayList = y9a.b;
                }
                Collection collection = vsvVar.a;
                if (collection == null) {
                    collection = y9a.b;
                }
                ArrayList arrayListS0 = CollectionsKt.s0(collection, (Iterable) arrayList);
                Iterator it4 = arrayListS0.iterator();
                Object obj3 = null;
                boolean z2 = false;
                while (true) {
                    if (!it4.hasNext()) {
                        if (z2) {
                            break;
                        } else {
                            break;
                        }
                    } else {
                        Object next = it4.next();
                        if (e9j.I((xtw) next, z4a.c)) {
                            if (!z2) {
                                obj3 = next;
                                z2 = true;
                            }
                        }
                    }
                    obj3 = null;
                    break;
                }
                xtw xtwVar2 = (xtw) obj3;
                if (xtwVar2 == null) {
                    isaVarA = null;
                } else {
                    List list9 = xtwVar2.i;
                    vei veiVarB = a.b();
                    if (z) {
                        veiVarB.addAll((list9 == null || v6a.b("emb.is_background_only_part", list9)) ? y9a.b : a.c(new ka2("emb.is_background_only_part", "1")));
                    }
                    if (str != null) {
                        veiVarB.addAll((list9 == null || v6a.b("emb.is_final_session_part", list9)) ? y9a.b : iz4.j(new ka2("emb.is_final_session_part", "1"), new ka2("emb.user_session_termination_reason", str)));
                    }
                    if (pllVar != null) {
                        String strA4 = list9 != null ? v6a.a("emb.session_part_id", list9) : null;
                        veiVarB.addAll((strA4 == null || !strA4.equals(pllVar.b)) ? y9a.b : a.c(new ka2("emb.crash_id", pllVar.a)));
                    }
                    vei veiVarA = a.a(veiVarB);
                    if (!veiVarA.isEmpty()) {
                        if (list9 == null) {
                            list9 = y9a.b;
                        }
                        arrayListS0 = CollectionsKt.t0(CollectionsKt.o0(xtwVar2, arrayListS0), xtw.a(xtwVar2, null, null, null, CollectionsKt.s0(list9, veiVarA), 767));
                    }
                    isaVarA = isa.a(isaVar2, new vsv(arrayListS0, y9a.b, vsvVar.c));
                }
                if (isaVarA == null) {
                    k530.l("Session resurrection failed. Payload does not contain exactly one session part span.");
                    return;
                }
                isaVar = isaVarA;
            } else {
                isaVar = null;
            }
        }
        if (isaVar != null) {
            yug yugVar = (yug) this.b;
            long j4 = ebxVar.a;
            String str8 = ebxVar.b;
            vsx vsxVar3 = ebxVar.d;
            otp otpVar2 = ebxVar.f;
            String str9 = ebxVar.g;
            String str10 = ebxVar.h;
            String str11 = ebxVar.i;
            str8.getClass();
            str2.getClass();
            vsxVar3.getClass();
            otpVar2.getClass();
            str9.getClass();
            str10.getClass();
            str11.getClass();
            try {
                yugVar.c(isaVar, new ebx(j4, str8, str2, vsxVar3, true, otpVar2, str9, str10, str11), ebxVar).get(5L, TimeUnit.SECONDS);
            } catch (TimeoutException e) {
                ((zxg) ((xxg) this.g)).c(uwg.d, e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public Object j(pau pauVar, int i2, vie vieVar, List list, int i3, zdi zdiVar, yk6 yk6Var) {
        s7u s7uVar;
        zdi zdiVar2;
        pau pauVar2;
        int i4;
        vie vieVar2;
        Object obj;
        int i5;
        n7u n7uVar;
        zdi zdiVar3;
        n7u n7uVar2;
        int size;
        int i6;
        n7u n7uVar3;
        List list2;
        List list3;
        List list4;
        tab tabVar = (tab) this.c;
        if (yk6Var instanceof s7u) {
            s7uVar = (s7u) yk6Var;
            int i7 = s7uVar.p;
            if ((i7 & Level.ALL_INT) != 0) {
                s7uVar.p = i7 - Level.ALL_INT;
            } else {
                s7uVar = new s7u(this, yk6Var);
            }
        } else {
            s7uVar = new s7u(this, yk6Var);
        }
        s7u s7uVar2 = s7uVar;
        Object obj2 = s7uVar2.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i8 = s7uVar2.p;
        aei aeiVar = null;
        if (i8 == 0) {
            hzg.W(obj2);
            s7uVar2.h = pauVar;
            s7uVar2.i = vieVar;
            zdiVar2 = zdiVar;
            s7uVar2.j = zdiVar2;
            s7uVar2.l = i2;
            s7uVar2.m = i3;
            s7uVar2.p = 1;
            Object objA = tabVar.A(pauVar, i2, i3, vieVar, list, s7uVar2);
            if (objA != vo6Var) {
                pauVar2 = pauVar;
                i4 = i2;
                vieVar2 = vieVar;
                obj = objA;
                i5 = i3;
            }
            return vo6Var;
        }
        if (i8 == 1) {
            i5 = s7uVar2.m;
            i4 = s7uVar2.l;
            zdi zdiVar4 = s7uVar2.j;
            vieVar2 = s7uVar2.i;
            pauVar2 = s7uVar2.h;
            hzg.W(obj2);
            obj = obj2;
            zdiVar2 = zdiVar4;
        } else {
            if (i8 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i6 = s7uVar2.m;
            n7uVar3 = s7uVar2.k;
            zdiVar3 = s7uVar2.j;
            hzg.W(obj2);
        }
        n7uVar2 = (n7u) obj2;
        n7uVar = n7uVar3;
        i5 = i6;
        if (n7uVar2 != null && (list4 = n7uVar2.a) != null) {
            aeiVar = new aei(list4, zdiVar3);
        }
        List list5 = n7uVar.a;
        List list6 = n7uVar.b;
        if (n7uVar2 != null || (list3 = n7uVar2.b) == null) {
            list2 = y9a.b;
        } else {
            list2 = list3;
        }
        return new wt7(list5, CollectionsKt.s0(list6, list2), i5, false, null, aeiVar, 24);
        n7uVar = (n7u) obj;
        if (zdiVar2 != null) {
            ArrayList arrayList = zdiVar2.c;
            int i9 = o7u.a[zdiVar2.b.ordinal()];
            if (i9 == 1) {
                size = 0;
            } else {
                if (i9 != 2) {
                    k530.a();
                    return null;
                }
                size = arrayList.size() - 1;
            }
            s7uVar2.h = null;
            s7uVar2.i = null;
            s7uVar2.j = zdiVar2;
            s7uVar2.k = n7uVar;
            s7uVar2.l = i4;
            s7uVar2.m = i5;
            s7uVar2.p = 2;
            Object objA2 = tabVar.A(pauVar2, size, size, vieVar2, arrayList, s7uVar2);
            if (objA2 != vo6Var) {
                zdiVar3 = zdiVar2;
                obj2 = objA2;
                i6 = i5;
                n7uVar3 = n7uVar;
                n7uVar2 = (n7u) obj2;
                n7uVar = n7uVar3;
                i5 = i6;
            }
            return vo6Var;
        }
        zdiVar3 = zdiVar2;
        n7uVar2 = null;
        if (n7uVar2 != null) {
            aeiVar = new aei(list4, zdiVar3);
        }
        List list7 = n7uVar.a;
        List list8 = n7uVar.b;
        if (n7uVar2 != null) {
            list2 = y9a.b;
        } else {
            list2 = y9a.b;
        }
        return new wt7(list7, CollectionsKt.s0(list8, list2), i5, false, null, aeiVar, 24);
    }

    public synchronized void j0() {
        Iterator it = ((LinkedHashSet) this.b).iterator();
        while (it.hasNext()) {
            ((rs5) it.next()).a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x02ac  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object k(List list, List list2, br7 br7Var, List list3, ur7 ur7Var, pau pauVar, yk6 yk6Var) {
        t7u t7uVar;
        Object objB;
        b1u b1uVar;
        a1u a1uVar;
        y0u y0uVar;
        a1u a1uVar2;
        List list4;
        br7 br7Var2;
        List list5;
        tfg tfgVar;
        b1u b1uVar2;
        int i2;
        int i3;
        if (yk6Var instanceof t7u) {
            t7uVar = (t7u) yk6Var;
            int i4 = t7uVar.o;
            if ((i4 & Level.ALL_INT) != 0) {
                t7uVar.o = i4 - Level.ALL_INT;
            } else {
                t7uVar = new t7u(this, yk6Var);
            }
        } else {
            t7uVar = new t7u(this, yk6Var);
        }
        t7u t7uVar2 = t7uVar;
        Object obj = t7uVar2.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i5 = t7uVar2.o;
        if (i5 == 0) {
            hzg.W(obj);
            b1u b1uVar3 = (b1u) CollectionsKt.W(br7Var.b, br7Var.a);
            tfg tfgVar2 = br7Var.a;
            anc ancVar = (anc) this.b;
            int size = tfgVar2.b.size();
            int i6 = br7Var.b;
            t7uVar2.h = list2;
            t7uVar2.i = br7Var;
            t7uVar2.j = list3;
            t7uVar2.k = b1uVar3;
            t7uVar2.l = tfgVar2;
            t7uVar2.o = 1;
            if (list.isEmpty()) {
                tfj.b((tfj) ancVar.c, "GetRouteUpdatesForNewLineUseCase", "line is empty, returning empty custom route segment list", null, 12);
                objB = y9a.b;
            } else {
                if (list.size() < 2 && b1uVar3 == null) {
                    tr7 tr7Var = vr7.a;
                    vie vieVar = (vie) CollectionsKt.U(list);
                    y9a y9aVar = y9a.b;
                    vieVar.getClass();
                    uos uosVar = tos.a;
                    ceh cehVarB = uosVar.b(a1u.class);
                    if (cehVarB.equals(uosVar.b(w0u.class))) {
                        a1uVar2 = (a1u) new w0u(vieVar);
                    } else if (cehVarB.equals(uosVar.b(x0u.class))) {
                        a1uVar2 = (a1u) new x0u(vieVar);
                    } else if (cehVarB.equals(uosVar.b(a1u.class))) {
                        a1uVar2 = new a1u(vieVar);
                    } else if (cehVarB.equals(uosVar.b(y0u.class))) {
                        a1uVar2 = (a1u) new y0u(vieVar);
                    } else {
                        if (!cehVarB.equals(uosVar.b(z0u.class))) {
                            k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(a1u.class).A()));
                            return null;
                        }
                        a1uVar2 = (a1u) new z0u(vieVar);
                    }
                    y9aVar.getClass();
                    tr7Var.getClass();
                    objB = a.c(new z6u(new sr7(a1uVar2, tr7.b, y9aVar, ur7Var)));
                } else if (b1uVar3 == null) {
                    tr7 tr7Var2 = vr7.a;
                    vie vieVar2 = (vie) CollectionsKt.U(list);
                    y9a y9aVar2 = y9a.b;
                    vieVar2.getClass();
                    uos uosVar2 = tos.a;
                    ceh cehVarB2 = uosVar2.b(a1u.class);
                    b1uVar = b1uVar3;
                    if (cehVarB2.equals(uosVar2.b(w0u.class))) {
                        a1uVar = (a1u) new w0u(vieVar2);
                    } else if (cehVarB2.equals(uosVar2.b(x0u.class))) {
                        a1uVar = (a1u) new x0u(vieVar2);
                    } else if (cehVarB2.equals(uosVar2.b(a1u.class))) {
                        a1uVar = new a1u(vieVar2);
                    } else if (cehVarB2.equals(uosVar2.b(y0u.class))) {
                        a1uVar = (a1u) new y0u(vieVar2);
                    } else {
                        if (!cehVarB2.equals(uosVar2.b(z0u.class))) {
                            k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(a1u.class).A()));
                            return null;
                        }
                        a1uVar = (a1u) new z0u(vieVar2);
                    }
                    y9aVar2.getClass();
                    tr7Var2.getClass();
                    cuq cuqVar = tr7.b;
                    z6u z6uVar = new z6u(new sr7(a1uVar, cuqVar, y9aVar2, ur7Var));
                    vie vieVar3 = (vie) CollectionsKt.d0(list);
                    vieVar3.getClass();
                    ceh cehVarB3 = uosVar2.b(y0u.class);
                    if (cehVarB3.equals(uosVar2.b(w0u.class))) {
                        y0uVar = (y0u) new w0u(vieVar3);
                    } else if (cehVarB3.equals(uosVar2.b(x0u.class))) {
                        y0uVar = (y0u) new x0u(vieVar3);
                    } else if (cehVarB3.equals(uosVar2.b(a1u.class))) {
                        y0uVar = (y0u) new a1u(vieVar3);
                    } else if (cehVarB3.equals(uosVar2.b(y0u.class))) {
                        y0uVar = new y0u(vieVar3);
                    } else {
                        if (!cehVarB3.equals(uosVar2.b(z0u.class))) {
                            k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(y0u.class).A()));
                            return null;
                        }
                        y0uVar = (y0u) new z0u(vieVar3);
                    }
                    if (!list.isEmpty()) {
                        List list6 = ur7Var == ur7.FreeDraw ? list : null;
                        double[][] dArrM0 = x2j.m0(list6 != null ? x2j.a0(list6) : list);
                        List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
                        Double dValueOf = Double.valueOf(100000.0d);
                        cuqVar = new cuq(dArrM0, new guq(listJ, iz4.j(dValueOf, dValueOf)));
                    }
                    objB = iz4.j(z6uVar, new z6u(new sr7(y0uVar, cuqVar, list, ur7Var)));
                } else {
                    objB = ancVar.b(list, ur7Var, b1uVar3, size, i6, pauVar, t7uVar2);
                    b1uVar = b1uVar3;
                }
                obj = objB;
                if (obj == vo6Var) {
                    return vo6Var;
                }
                list4 = list2;
                br7Var2 = br7Var;
                list5 = list3;
                tfgVar = tfgVar2;
                b1uVar2 = b1uVar;
            }
            b1uVar = b1uVar3;
            obj = objB;
            if (obj == vo6Var) {
                return vo6Var;
            }
            list4 = list2;
            br7Var2 = br7Var;
            list5 = list3;
            tfgVar = tfgVar2;
            b1uVar2 = b1uVar;
        } else {
            if (i5 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tfgVar = t7uVar2.l;
            b1uVar2 = t7uVar2.k;
            list5 = t7uVar2.j;
            br7Var2 = t7uVar2.i;
            list4 = t7uVar2.h;
            hzg.W(obj);
        }
        List list7 = (List) obj;
        if (list5.isEmpty() && list7.size() == 2) {
            i3 = 1;
            i2 = 1;
        } else {
            if (b1uVar2 instanceof a1u) {
                i2 = 1;
                if (tfgVar.b.size() > 1) {
                    i3 = 0;
                }
            } else {
                i2 = 1;
            }
            i3 = br7Var2.b + i2;
        }
        return new wt7(list7, list4, i3, ((b1uVar2 instanceof y0u) || ((b1uVar2 instanceof a1u) && br7Var2.a.b.size() == i2)) ? i2 : 0, null, null, SyslogConstants.LOG_ALERT);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0306  */
    /* JADX WARN: Code duplicated, block: B:106:0x032d  */
    /* JADX WARN: Code duplicated, block: B:109:0x036c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0381  */
    /* JADX WARN: Code duplicated, block: B:116:0x039c  */
    /* JADX WARN: Code duplicated, block: B:118:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:123:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:128:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:133:0x0437  */
    /* JADX WARN: Code duplicated, block: B:136:0x0468  */
    /* JADX WARN: Code duplicated, block: B:141:0x0485  */
    /* JADX WARN: Code duplicated, block: B:142:0x0488  */
    /* JADX WARN: Code duplicated, block: B:145:0x0493  */
    /* JADX WARN: Code duplicated, block: B:148:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:153:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:156:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:163:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:164:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:166:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:167:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:169:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:171:0x050b  */
    /* JADX WARN: Code duplicated, block: B:172:0x050e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0520  */
    /* JADX WARN: Code duplicated, block: B:181:0x0540 A[LOOP:10: B:179:0x053a->B:181:0x0540, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x058b  */
    /* JADX WARN: Code duplicated, block: B:188:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:194:0x05c6 A[LOOP:13: B:192:0x05c0->B:194:0x05c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:204:0x060d A[LOOP:15: B:202:0x0607->B:204:0x060d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:208:0x0628  */
    /* JADX WARN: Code duplicated, block: B:214:0x064d  */
    /* JADX WARN: Code duplicated, block: B:220:0x0682  */
    /* JADX WARN: Code duplicated, block: B:223:0x06a3 A[LOOP:19: B:221:0x069d->B:223:0x06a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:228:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:235:0x070a  */
    /* JADX WARN: Code duplicated, block: B:238:0x072b  */
    /* JADX WARN: Code duplicated, block: B:244:0x074b  */
    /* JADX WARN: Code duplicated, block: B:250:0x077f A[LOOP:24: B:248:0x0779->B:250:0x077f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x0791  */
    /* JADX WARN: Code duplicated, block: B:254:0x0794  */
    /* JADX WARN: Code duplicated, block: B:257:0x079f  */
    /* JADX WARN: Code duplicated, block: B:269:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:284:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x0316 A[EDGE_INSN: B:288:0x0316->B:103:0x0316 BREAK  A[LOOP:1: B:97:0x02d8->B:102:0x030e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x030e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x03b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x03c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0477 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0462 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x04d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x05b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x059a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x05f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x05df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0632 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x0622 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0657 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0647 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x06d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x06bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x0738 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x0725 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0760 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0745 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0814 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:? A[LOOP:26: B:267:0x07dd->B:369:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x013e  */
    /* JADX WARN: Code duplicated, block: B:49:0x015c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0163  */
    /* JADX WARN: Code duplicated, block: B:56:0x017d A[LOOP:27: B:54:0x0177->B:56:0x017d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:70:0x020d  */
    /* JADX WARN: Code duplicated, block: B:73:0x021d  */
    /* JADX WARN: Code duplicated, block: B:76:0x023c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0260 A[Catch: all -> 0x0289, TryCatch #0 {all -> 0x0289, blocks: (B:78:0x0246, B:79:0x025a, B:81:0x0260, B:86:0x0285, B:84:0x027e), top: B:281:0x0246 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x027c  */
    /* JADX WARN: Code duplicated, block: B:84:0x027e A[Catch: all -> 0x0289, TryCatch #0 {all -> 0x0289, blocks: (B:78:0x0246, B:79:0x025a, B:81:0x0260, B:86:0x0285, B:84:0x027e), top: B:281:0x0246 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0297  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e2  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x013e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01c7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x021d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x0297, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v54 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r10v57 */
    /* JADX WARN: Type inference failed for: r10v61 */
    /* JADX WARN: Type inference failed for: r10v62 */
    /* JADX WARN: Type inference failed for: r10v64, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v65 */
    /* JADX WARN: Type inference failed for: r10v77 */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r46v0 */
    /* JADX WARN: Type inference failed for: r46v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r46v2 */
    /* JADX WARN: Type inference failed for: r47v0 */
    /* JADX WARN: Type inference failed for: r47v1, types: [kfx] */
    /* JADX WARN: Type inference failed for: r47v2 */
    /* JADX WARN: Type inference failed for: r48v0, types: [nfx] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v55, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v65 */
    /* JADX WARN: Type inference failed for: r6v8, types: [fct] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v41, types: [nfx] */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v62 */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean] */
    public Object k0(yk6 yk6Var) {
        iex iexVar;
        List list;
        List list2;
        Object obj;
        Throwable thB;
        dty dtyVar;
        dty dtyVar2;
        ArrayList arrayList;
        Iterator it;
        Object objK0;
        dty dtyVar3;
        List list3;
        Object obj2;
        Throwable thB2;
        aaa aaaVar;
        Map map;
        Object objK1;
        Map map2;
        List list4;
        List list5;
        Object obj3;
        Throwable thB3;
        y9a y9aVar;
        ?? fctVar;
        Throwable thB4;
        y9a y9aVar2;
        boolean z;
        ?? r6;
        List list6;
        Map map3;
        LinkedHashMap linkedHashMap;
        Iterator it2;
        char c;
        List<cpp> list7;
        ArrayList arrayList2;
        byte b;
        char c2;
        ?? r16;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Iterator it3;
        ArrayList arrayList5;
        ArrayList arrayList6;
        Iterator it4;
        ?? r19;
        ?? intOrNull;
        String str;
        ?? r9;
        String strQ;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        Iterator it5;
        Iterator it6;
        int i2;
        ArrayList arrayList10;
        ArrayList arrayList11;
        Iterator it7;
        ArrayList arrayList12;
        ArrayList arrayList13;
        Iterator it8;
        ArrayList arrayList14;
        Iterator it9;
        ArrayList arrayList15;
        Iterator it10;
        ArrayList arrayList16;
        Iterator it11;
        ArrayList arrayList17;
        ArrayList arrayList18;
        Iterator it12;
        Integer num;
        Integer num2;
        String strK0;
        ArrayList arrayList19;
        Iterator it13;
        ?? next;
        int iOrdinal;
        Object next2;
        int iOrdinal2;
        rex rexVar;
        ?? r46;
        ?? r47;
        ?? B;
        tex texVar;
        Iterator it14;
        ?? next3;
        String str2;
        String str3;
        ArrayList arrayList20;
        ArrayList arrayList21;
        Iterator it15;
        ArrayList arrayList22;
        Iterator it16;
        List list8;
        String str4;
        Object next4;
        String strK1;
        Object arrayList23;
        String str5;
        String str6;
        String strD;
        u3b u3bVar;
        io6 io6Var = (io6) this.c;
        io6 io6Var2 = (io6) this.b;
        if (yk6Var instanceof iex) {
            iexVar = (iex) yk6Var;
            int i3 = iexVar.n;
            if ((i3 & Level.ALL_INT) != 0) {
                iexVar.n = i3 - Level.ALL_INT;
            } else {
                iexVar = new iex(this, yk6Var);
            }
        } else {
            iexVar = new iex(this, yk6Var);
        }
        Object obj4 = iexVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = iexVar.n;
        byte b2 = 0;
        byte b3 = 1;
        Continuation continuation = null;
        if (i4 == 0) {
            ArrayList arrayListY = rr4.y(obj4);
            jex jexVar = new jex(this, continuation, b3);
            iexVar.h = arrayListY;
            iexVar.n = 1;
            Object objK2 = ln1.K0(io6Var2, jexVar, iexVar);
            if (objK2 != vo6Var) {
                list = arrayListY;
                obj4 = objK2;
            }
            return vo6Var;
        }
        if (i4 == 1) {
            list = iexVar.h;
            hzg.W(obj4);
        } else {
            if (i4 == 2) {
                list2 = iexVar.i;
                list = iexVar.h;
                hzg.W(obj4);
                obj = ((gct) obj4).b;
                thB = gct.b(obj);
                if (thB != null) {
                    list.add("Tile store probe failed: " + thB.getMessage());
                }
                dtyVar = dty.d;
                if (obj instanceof fct) {
                    obj = dtyVar;
                }
                dtyVar2 = (dty) obj;
                if (!dtyVar2.a) {
                    list.add("Tile store tileset directory not found — per-tileset sizes are not measured.");
                }
                arrayList = new ArrayList();
                it = list2.iterator();
                while (it.hasNext()) {
                    oz4.w(arrayList, ((cpp) it.next()).b.a());
                }
                n4l n4lVar = new n4l((Object) this, (Object) CollectionsKt.s0(arrayList, dtyVar2.c.keySet()), continuation, (byte) 28);
                iexVar.h = list;
                iexVar.i = list2;
                iexVar.j = dtyVar2;
                iexVar.n = 3;
                objK0 = ln1.K0(io6Var, n4lVar, iexVar);
                if (objK0 != vo6Var) {
                    List list9 = list2;
                    dtyVar3 = dtyVar2;
                    obj4 = objK0;
                    list3 = list9;
                    obj2 = ((gct) obj4).b;
                    thB2 = gct.b(obj2);
                    if (thB2 != null) {
                        list.add("Tileset zoom caps unavailable: " + thB2.getMessage());
                    }
                    aaaVar = aaa.b;
                    aaaVar.getClass();
                    if (obj2 instanceof fct) {
                        obj2 = aaaVar;
                    }
                    map = (Map) obj2;
                    mtv mtvVar = new mtv(this, continuation, (byte) 18);
                    iexVar.h = list;
                    iexVar.i = list3;
                    iexVar.j = dtyVar3;
                    iexVar.k = map;
                    iexVar.n = 4;
                    objK1 = ln1.K0(io6Var, mtvVar, iexVar);
                    if (objK1 != vo6Var) {
                        map2 = map;
                        obj4 = objK1;
                        list4 = list;
                        list5 = list3;
                    }
                }
                return vo6Var;
            }
            if (i4 == 3) {
                dtyVar3 = iexVar.j;
                List list10 = iexVar.i;
                List list11 = iexVar.h;
                hzg.W(obj4);
                list3 = list10;
                list = list11;
                obj2 = ((gct) obj4).b;
                thB2 = gct.b(obj2);
                if (thB2 != null) {
                    list.add("Tileset zoom caps unavailable: " + thB2.getMessage());
                }
                aaaVar = aaa.b;
                aaaVar.getClass();
                if (obj2 instanceof fct) {
                    obj2 = aaaVar;
                }
                map = (Map) obj2;
                mtv mtvVar2 = new mtv(this, continuation, (byte) 18);
                iexVar.h = list;
                iexVar.i = list3;
                iexVar.j = dtyVar3;
                iexVar.k = map;
                iexVar.n = 4;
                objK1 = ln1.K0(io6Var, mtvVar2, iexVar);
                if (objK1 != vo6Var) {
                    map2 = map;
                    obj4 = objK1;
                    list4 = list;
                    list5 = list3;
                }
                return vo6Var;
            }
            if (i4 != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map2 = iexVar.k;
            dtyVar3 = iexVar.j;
            list5 = iexVar.i;
            List list12 = iexVar.h;
            hzg.W(obj4);
            list4 = list12;
        }
        obj3 = ((gct) obj4).b;
        thB3 = gct.b(obj3);
        if (thB3 != null) {
            list4.add("Style packs unavailable: " + thB3.getMessage());
        }
        y9aVar = y9a.b;
        if (obj3 instanceof fct) {
            obj3 = y9aVar;
        }
        List list13 = (List) obj3;
        Instant instantNow = Instant.now();
        instantNow.getClass();
        try {
            swe.q0.getClass();
            Map map4 = rwe.b;
            fctVar = new ArrayList();
            for (Map.Entry entry : map4.entrySet()) {
                str5 = (String) entry.getKey();
                str6 = (String) entry.getValue();
                strD = ((kx50) this.e).d(str5);
                if (strD == null) {
                    u3bVar = null;
                } else {
                    u3bVar = new u3b(str5, strD, str6);
                }
                if (u3bVar != null) {
                    fctVar.add(u3bVar);
                }
            }
            while (true) {
                c = '/';
                if (it2.hasNext()) {
                    break;
                }
                pzr pzrVar = (pzr) it2.next();
                String str7 = pzrVar.a;
                List list14 = djk.a;
                str7.getClass();
                String strU0 = StringsKt.u0(StringsKt.m0('?', str7, str7), '/');
                strK1 = StringsKt.k0('/', strU0, strU0);
                arrayList23 = linkedHashMap.get(strK1);
                if (arrayList23 == null) {
                    arrayList23 = new ArrayList();
                    linkedHashMap.put(strK1, arrayList23);
                }
                ((List) arrayList23).add(pzrVar.a);
            }
        } catch (Throwable th) {
            ect ectVar = gct.c;
            fctVar = new fct(th);
        }
        thB4 = gct.b(fctVar);
        if (thB4 != null) {
            list4.add("Expected style ids unavailable: " + thB4.getMessage());
        }
        y9aVar2 = y9a.b;
        z = fctVar instanceof fct;
        r6 = fctVar;
        if (z) {
            r6 = y9aVar2;
        }
        list6 = (List) r6;
        list5.getClass();
        list13.getClass();
        list6.getClass();
        dtyVar3.getClass();
        map3 = dtyVar3.c;
        map2.getClass();
        list4.getClass();
        List<pzr> list15 = list13;
        linkedHashMap = new LinkedHashMap();
        it2 = list15.iterator();
        list7 = list5;
        arrayList2 = new ArrayList(jz4.q(10, list7));
        for (cpp cppVar : list7) {
            str2 = (String) djk.a(cppVar.a.b).b;
            Continuation continuation2 = continuation;
            ozr ozrVar = cppVar.a;
            byte b4 = b2;
            kfx kfxVar = ozrVar.a;
            char c3 = c;
            str3 = ozrVar.b;
            String str8 = ozrVar.c;
            Long l2 = ozrVar.d;
            Instant instant = ozrVar.e;
            String str9 = (String) djk.a(str3).c;
            arrayList20 = new ArrayList();
            for (Object obj5 : list7) {
                List list16 = list7;
                List list17 = list6;
                if (!Intrinsics.f(((cpp) obj5).a.b, str3)) {
                    arrayList20.add(obj5);
                }
                list7 = list16;
                list6 = list17;
            }
            List list18 = list7;
            List list19 = list6;
            arrayList21 = new ArrayList();
            it15 = arrayList20.iterator();
            while (it15.hasNext()) {
                next4 = it15.next();
                Iterator it17 = it15;
                if (Intrinsics.f(djk.a(((cpp) next4).a.b).b, str2)) {
                    arrayList21.add(next4);
                }
                it15 = it17;
            }
            arrayList22 = new ArrayList();
            it16 = arrayList21.iterator();
            while (it16.hasNext()) {
                str4 = (String) djk.a(((cpp) it16.next()).a.b).c;
                if (str4 != null) {
                    arrayList22.add(str4);
                }
            }
            bpp bppVar = cppVar.b;
            String str10 = cppVar.c;
            list8 = (List) linkedHashMap.get(str3);
            if (list8 == null) {
                list8 = y9a.b;
            }
            arrayList2.add(new rex(kfxVar, str3, str8, l2, instant, str9, arrayList22, bppVar, str10, list8));
            c = c3;
            continuation = continuation2;
            b2 = b4;
            list7 = list18;
            list6 = list19;
        }
        List list20 = list6;
        b = b2;
        c2 = c;
        r16 = continuation;
        arrayList3 = new ArrayList(jz4.q(10, list15));
        for (pzr pzrVar2 : list15) {
            String str11 = pzrVar2.a;
            List list21 = djk.a;
            str11.getClass();
            String strM0 = StringsKt.m0('?', str11, str11);
            char[] cArr = new char[1];
            cArr[b] = c2;
            String strU1 = StringsKt.u0(strM0, cArr);
            strK0 = StringsKt.k0(c2, strU1, strU1);
            arrayList19 = new ArrayList();
            for (Object obj6 : arrayList2) {
                if (Intrinsics.f(((rex) obj6).b, strK0)) {
                    arrayList19.add(obj6);
                }
            }
            it13 = arrayList19.iterator();
            if (it13.hasNext()) {
                next = it13.next();
                if (it13.hasNext()) {
                    iOrdinal = ((rex) next).a.ordinal();
                    do {
                        next2 = it13.next();
                        iOrdinal2 = ((rex) next2).a.ordinal();
                        next = next;
                        if (iOrdinal > iOrdinal2) {
                            next = next2;
                            iOrdinal = iOrdinal2;
                        }
                    } while (it13.hasNext());
                }
            } else {
                next = r16;
            }
            rexVar = (rex) next;
            if (rexVar == null) {
                it14 = arrayList2.iterator();
                do {
                    if (it14.hasNext()) {
                        next3 = r16;
                        break;
                    }
                    next3 = it14.next();
                } while (!Intrinsics.f(((rex) next3).b, strK0));
                rexVar = (rex) next3;
            }
            String str12 = pzrVar2.a;
            String str13 = pzrVar2.g;
            String str14 = pzrVar2.b;
            long j2 = pzrVar2.c;
            long j3 = pzrVar2.d;
            long j4 = pzrVar2.e;
            Instant instant2 = pzrVar2.f;
            if (rexVar != null) {
                r46 = rexVar.b;
            } else {
                r46 = r16;
            }
            if (rexVar != null) {
                r47 = rexVar.a;
            } else {
                r47 = r16;
            }
            if (rexVar == null) {
                B = djk.b(strK0);
            } else {
                texVar = (tex) CollectionsKt.firstOrNull(rexVar.b());
                if (texVar != null) {
                    B = texVar.b;
                } else {
                    B = r16;
                }
                if (B == 0) {
                    B = djk.b(strK0);
                }
            }
            arrayList3.add(new lfx(str12, strK0, str13, str14, j2, j3, j4, instant2, r46, r47, B));
            c2 = '/';
        }
        arrayList4 = new ArrayList();
        it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            oz4.w(arrayList4, ((rex) it3.next()).h.a());
        }
        List<String> listA0 = CollectionsKt.A0(CollectionsKt.M0(CollectionsKt.P0(CollectionsKt.s0(CollectionsKt.M0(CollectionsKt.P0(arrayList4)), map3.keySet()))));
        arrayList5 = new ArrayList(jz4.q(10, listA0));
        for (String str15 : listA0) {
            arrayList10 = new ArrayList();
            for (Object obj7 : arrayList2) {
                if (((rex) obj7).h.a().contains(str15)) {
                    arrayList10.add(obj7);
                }
            }
            arrayList11 = new ArrayList();
            it7 = arrayList10.iterator();
            while (it7.hasNext()) {
                oz4.w(arrayList11, ((rex) it7.next()).h.n);
            }
            arrayList12 = new ArrayList();
            for (Object obj8 : arrayList11) {
                if (((zop) obj8).d.contains(str15)) {
                    arrayList12.add(obj8);
                }
            }
            arrayList13 = new ArrayList(jz4.q(10, arrayList10));
            it8 = arrayList10.iterator();
            while (it8.hasNext()) {
                arrayList13.add(((rex) it8.next()).b);
            }
            arrayList14 = new ArrayList();
            it9 = arrayList12.iterator();
            while (it9.hasNext()) {
                num2 = ((zop) it9.next()).f;
                if (num2 != null) {
                    arrayList14.add(num2);
                }
            }
            Integer num3 = (Integer) CollectionsKt.k0(arrayList14);
            arrayList15 = new ArrayList();
            it10 = arrayList12.iterator();
            while (it10.hasNext()) {
                num = ((zop) it10.next()).g;
                if (num != null) {
                    arrayList15.add(num);
                }
            }
            Integer num4 = (Integer) CollectionsKt.g0(arrayList15);
            Integer num5 = (Integer) map2.get(str15);
            cty ctyVar = (cty) map3.get(str15);
            arrayList16 = new ArrayList();
            it11 = arrayList10.iterator();
            while (it11.hasNext()) {
                List list22 = ((rex) it11.next()).h.s;
                arrayList18 = new ArrayList(jz4.q(10, list22));
                it12 = list22.iterator();
                while (it12.hasNext()) {
                    arrayList18.add(((app) it12.next()).a);
                }
                oz4.w(arrayList16, arrayList18);
            }
            arrayList17 = new ArrayList();
            for (Object obj9 : arrayList16) {
                if (Intrinsics.f((String) obj9, StringsKt.i0(CoreConstants.DOT, str15, str15))) {
                    arrayList17.add(obj9);
                }
            }
            arrayList5.add(new ety(str15, arrayList13, num3, num4, num5, ctyVar, CollectionsKt.M0(CollectionsKt.P0(arrayList17))));
        }
        List<u3b> list23 = list20;
        arrayList6 = new ArrayList(jz4.q(10, list23));
        for (u3b u3bVar2 : list23) {
            r9 = b;
            strQ = c.q(u3bVar2.b, "/", "_", r9);
            arrayList7 = new ArrayList();
            for (Object obj10 : arrayList2) {
                if (((rex) obj10).a == kfx.CachedStyle) {
                    arrayList7.add(obj10);
                }
            }
            arrayList8 = new ArrayList();
            for (Object obj11 : arrayList7) {
                if (Intrinsics.f(djk.a(((rex) obj11).b).b, strQ)) {
                    arrayList8.add(obj11);
                }
            }
            String str16 = u3bVar2.a;
            String str17 = u3bVar2.b;
            String str18 = u3bVar2.c;
            arrayList9 = new ArrayList(jz4.q(10, arrayList8));
            it5 = arrayList8.iterator();
            while (it5.hasNext()) {
                arrayList9.add(((rex) it5.next()).b);
            }
            if (arrayList3.isEmpty()) {
                i2 = r9 == true ? 1 : 0;
            } else {
                it6 = arrayList3.iterator();
                int i5 = r9 == true ? 1 : 0;
                while (it6.hasNext()) {
                    if (!Intrinsics.f(djk.a(((lfx) it6.next()).b).b, strQ) && (i5 = i5 + 1) < 0) {
                        iz4.o();
                        throw r16;
                    }
                }
                i2 = i5;
            }
            arrayList6.add(new t3b(str16, str17, str18, strQ, arrayList9, i2));
            b = 0;
        }
        it4 = list15.iterator();
        while (it4.hasNext()) {
            String str19 = ((pzr) it4.next()).a;
            List list24 = djk.a;
            str19.getClass();
            alk alkVarB = Regex.b(new Regex(":(\\d+)/style/"), str19);
            intOrNull = (alkVarB != null || (str = (String) CollectionsKt.W(1, alkVarB.b())) == null) ? r16 : StringsKt.toIntOrNull(str);
            if (intOrNull != 0) {
                r19 = intOrNull;
                return new kex(instantNow, arrayList2, arrayList5, arrayList3, arrayList6, r19, list4);
            }
        }
        r19 = r16;
        return new kex(instantNow, arrayList2, arrayList5, arrayList3, arrayList6, r19, list4);
        Object obj12 = ((gct) obj4).b;
        Throwable thB5 = gct.b(obj12);
        if (thB5 != null) {
            list.add("Style files unavailable: " + thB5.getMessage());
        }
        y9a y9aVar3 = y9a.b;
        if (obj12 instanceof fct) {
            obj12 = y9aVar3;
        }
        List<cpp> list25 = (List) obj12;
        if (!new File(((fn3) this.d).b.getFilesDir(), "baseLayerStyles").isDirectory()) {
            list.add("Style cache directory does not exist yet — no style has been fetched on this install.");
        }
        for (cpp cppVar2 : list25) {
            String str20 = cppVar2.c;
            if (str20 != null) {
                list.add(cppVar2.a.b + ": " + str20);
            }
        }
        jex jexVar2 = new jex(this, continuation, b2);
        iexVar.h = list;
        iexVar.i = list25;
        iexVar.n = 2;
        Object objK3 = ln1.K0(io6Var2, jexVar2, iexVar);
        if (objK3 != vo6Var) {
            list2 = list25;
            obj4 = objK3;
            obj = ((gct) obj4).b;
            thB = gct.b(obj);
            if (thB != null) {
                list.add("Tile store probe failed: " + thB.getMessage());
            }
            dtyVar = dty.d;
            if (obj instanceof fct) {
                obj = dtyVar;
            }
            dtyVar2 = (dty) obj;
            if (!dtyVar2.a) {
                list.add("Tile store tileset directory not found — per-tileset sizes are not measured.");
            }
            arrayList = new ArrayList();
            it = list2.iterator();
            while (it.hasNext()) {
                oz4.w(arrayList, ((cpp) it.next()).b.a());
            }
            n4l n4lVar2 = new n4l((Object) this, (Object) CollectionsKt.s0(arrayList, dtyVar2.c.keySet()), continuation, (byte) 28);
            iexVar.h = list;
            iexVar.i = list2;
            iexVar.j = dtyVar2;
            iexVar.n = 3;
            objK0 = ln1.K0(io6Var, n4lVar2, iexVar);
            if (objK0 != vo6Var) {
                List list26 = list2;
                dtyVar3 = dtyVar2;
                obj4 = objK0;
                list3 = list26;
                obj2 = ((gct) obj4).b;
                thB2 = gct.b(obj2);
                if (thB2 != null) {
                    list.add("Tileset zoom caps unavailable: " + thB2.getMessage());
                }
                aaaVar = aaa.b;
                aaaVar.getClass();
                if (obj2 instanceof fct) {
                    obj2 = aaaVar;
                }
                map = (Map) obj2;
                mtv mtvVar3 = new mtv(this, continuation, (byte) 18);
                iexVar.h = list;
                iexVar.i = list3;
                iexVar.j = dtyVar3;
                iexVar.k = map;
                iexVar.n = 4;
                objK1 = ln1.K0(io6Var, mtvVar3, iexVar);
                if (objK1 != vo6Var) {
                    map2 = map;
                    obj4 = objK1;
                    list4 = list;
                    list5 = list3;
                    obj3 = ((gct) obj4).b;
                    thB3 = gct.b(obj3);
                    if (thB3 != null) {
                        list4.add("Style packs unavailable: " + thB3.getMessage());
                    }
                    y9aVar = y9a.b;
                    if (obj3 instanceof fct) {
                        obj3 = y9aVar;
                    }
                    List list110 = (List) obj3;
                    Instant instantNow2 = Instant.now();
                    instantNow2.getClass();
                    swe.q0.getClass();
                    Map map5 = rwe.b;
                    fctVar = new ArrayList();
                    while (r4.hasNext()) {
                        str5 = (String) entry.getKey();
                        str6 = (String) entry.getValue();
                        strD = ((kx50) this.e).d(str5);
                        if (strD == null) {
                            u3bVar = null;
                        } else {
                            u3bVar = new u3b(str5, strD, str6);
                        }
                        if (u3bVar != null) {
                            fctVar.add(u3bVar);
                        }
                    }
                    thB4 = gct.b(fctVar);
                    if (thB4 != null) {
                        list4.add("Expected style ids unavailable: " + thB4.getMessage());
                    }
                    y9aVar2 = y9a.b;
                    z = fctVar instanceof fct;
                    r6 = fctVar;
                    if (z) {
                        r6 = y9aVar2;
                    }
                    list6 = (List) r6;
                    list5.getClass();
                    list110.getClass();
                    list6.getClass();
                    dtyVar3.getClass();
                    map3 = dtyVar3.c;
                    map2.getClass();
                    list4.getClass();
                    List<pzr> list111 = list110;
                    linkedHashMap = new LinkedHashMap();
                    it2 = list111.iterator();
                    while (true) {
                        c = '/';
                        if (it2.hasNext()) {
                            break;
                            break;
                        }
                        pzr pzrVar3 = (pzr) it2.next();
                        String str21 = pzrVar3.a;
                        List list112 = djk.a;
                        str21.getClass();
                        String strU2 = StringsKt.u0(StringsKt.m0('?', str21, str21), '/');
                        strK1 = StringsKt.k0('/', strU2, strU2);
                        arrayList23 = linkedHashMap.get(strK1);
                        if (arrayList23 == null) {
                            arrayList23 = new ArrayList();
                            linkedHashMap.put(strK1, arrayList23);
                        }
                        ((List) arrayList23).add(pzrVar3.a);
                    }
                    list7 = list5;
                    arrayList2 = new ArrayList(jz4.q(10, list7));
                    while (r8.hasNext()) {
                        str2 = (String) djk.a(cppVar.a.b).b;
                        Continuation continuation3 = continuation;
                        ozr ozrVar2 = cppVar.a;
                        byte b5 = b2;
                        kfx kfxVar2 = ozrVar2.a;
                        char c4 = c;
                        str3 = ozrVar2.b;
                        String str22 = ozrVar2.c;
                        Long l3 = ozrVar2.d;
                        Instant instant3 = ozrVar2.e;
                        String str23 = (String) djk.a(str3).c;
                        arrayList20 = new ArrayList();
                        while (r21.hasNext()) {
                            List list113 = list7;
                            List list114 = list6;
                            if (!Intrinsics.f(((cpp) obj5).a.b, str3)) {
                                arrayList20.add(obj5);
                            }
                            list7 = list113;
                            list6 = list114;
                        }
                        List list115 = list7;
                        List list116 = list6;
                        arrayList21 = new ArrayList();
                        it15 = arrayList20.iterator();
                        while (it15.hasNext()) {
                            next4 = it15.next();
                            Iterator it18 = it15;
                            if (Intrinsics.f(djk.a(((cpp) next4).a.b).b, str2)) {
                                arrayList21.add(next4);
                            }
                            it15 = it18;
                        }
                        arrayList22 = new ArrayList();
                        it16 = arrayList21.iterator();
                        while (it16.hasNext()) {
                            str4 = (String) djk.a(((cpp) it16.next()).a.b).c;
                            if (str4 != null) {
                                arrayList22.add(str4);
                            }
                        }
                        bpp bppVar2 = cppVar.b;
                        String str110 = cppVar.c;
                        list8 = (List) linkedHashMap.get(str3);
                        if (list8 == null) {
                            list8 = y9a.b;
                        }
                        arrayList2.add(new rex(kfxVar2, str3, str22, l3, instant3, str23, arrayList22, bppVar2, str110, list8));
                        c = c4;
                        continuation = continuation3;
                        b2 = b5;
                        list7 = list115;
                        list6 = list116;
                    }
                    List list27 = list6;
                    b = b2;
                    c2 = c;
                    r16 = continuation;
                    arrayList3 = new ArrayList(jz4.q(10, list111));
                    while (r4.hasNext()) {
                        String str111 = pzrVar2.a;
                        List list28 = djk.a;
                        str111.getClass();
                        String strM1 = StringsKt.m0('?', str111, str111);
                        char[] cArr2 = new char[1];
                        cArr2[b] = c2;
                        String strU3 = StringsKt.u0(strM1, cArr2);
                        strK0 = StringsKt.k0(c2, strU3, strU3);
                        arrayList19 = new ArrayList();
                        while (r10.hasNext()) {
                            if (Intrinsics.f(((rex) obj6).b, strK0)) {
                                arrayList19.add(obj6);
                            }
                        }
                        it13 = arrayList19.iterator();
                        if (it13.hasNext()) {
                            next = r16;
                        } else {
                            next = it13.next();
                            if (it13.hasNext()) {
                                iOrdinal = ((rex) next).a.ordinal();
                                do {
                                    next2 = it13.next();
                                    iOrdinal2 = ((rex) next2).a.ordinal();
                                    next = next;
                                    if (iOrdinal > iOrdinal2) {
                                        next = next2;
                                        iOrdinal = iOrdinal2;
                                    }
                                } while (it13.hasNext());
                            }
                        }
                        rexVar = (rex) next;
                        if (rexVar == null) {
                            it14 = arrayList2.iterator();
                            do {
                                if (it14.hasNext()) {
                                    next3 = r16;
                                    break;
                                }
                                next3 = it14.next();
                            } while (!Intrinsics.f(((rex) next3).b, strK0));
                            rexVar = (rex) next3;
                        }
                        String str112 = pzrVar2.a;
                        String str113 = pzrVar2.g;
                        String str114 = pzrVar2.b;
                        long j5 = pzrVar2.c;
                        long j6 = pzrVar2.d;
                        long j7 = pzrVar2.e;
                        Instant instant4 = pzrVar2.f;
                        if (rexVar != null) {
                            r46 = rexVar.b;
                        } else {
                            r46 = r16;
                        }
                        if (rexVar != null) {
                            r47 = rexVar.a;
                        } else {
                            r47 = r16;
                        }
                        if (rexVar == null) {
                            B = djk.b(strK0);
                        } else {
                            texVar = (tex) CollectionsKt.firstOrNull(rexVar.b());
                            if (texVar != null) {
                                B = texVar.b;
                            } else {
                                B = r16;
                            }
                            if (B == 0) {
                                B = djk.b(strK0);
                            }
                        }
                        arrayList3.add(new lfx(str112, strK0, str113, str114, j5, j6, j7, instant4, r46, r47, B));
                        c2 = '/';
                    }
                    arrayList4 = new ArrayList();
                    it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        oz4.w(arrayList4, ((rex) it3.next()).h.a());
                    }
                    List<String> listA1 = CollectionsKt.A0(CollectionsKt.M0(CollectionsKt.P0(CollectionsKt.s0(CollectionsKt.M0(CollectionsKt.P0(arrayList4)), map3.keySet()))));
                    arrayList5 = new ArrayList(jz4.q(10, listA1));
                    while (r4.hasNext()) {
                        arrayList10 = new ArrayList();
                        while (r8.hasNext()) {
                            if (((rex) obj7).h.a().contains(str15)) {
                                arrayList10.add(obj7);
                            }
                        }
                        arrayList11 = new ArrayList();
                        it7 = arrayList10.iterator();
                        while (it7.hasNext()) {
                            oz4.w(arrayList11, ((rex) it7.next()).h.n);
                        }
                        arrayList12 = new ArrayList();
                        while (r8.hasNext()) {
                            if (((zop) obj8).d.contains(str15)) {
                                arrayList12.add(obj8);
                            }
                        }
                        arrayList13 = new ArrayList(jz4.q(10, arrayList10));
                        it8 = arrayList10.iterator();
                        while (it8.hasNext()) {
                            arrayList13.add(((rex) it8.next()).b);
                        }
                        arrayList14 = new ArrayList();
                        it9 = arrayList12.iterator();
                        while (it9.hasNext()) {
                            num2 = ((zop) it9.next()).f;
                            if (num2 != null) {
                                arrayList14.add(num2);
                            }
                        }
                        Integer num6 = (Integer) CollectionsKt.k0(arrayList14);
                        arrayList15 = new ArrayList();
                        it10 = arrayList12.iterator();
                        while (it10.hasNext()) {
                            num = ((zop) it10.next()).g;
                            if (num != null) {
                                arrayList15.add(num);
                            }
                        }
                        Integer num7 = (Integer) CollectionsKt.g0(arrayList15);
                        Integer num8 = (Integer) map2.get(str15);
                        cty ctyVar2 = (cty) map3.get(str15);
                        arrayList16 = new ArrayList();
                        it11 = arrayList10.iterator();
                        while (it11.hasNext()) {
                            List list29 = ((rex) it11.next()).h.s;
                            arrayList18 = new ArrayList(jz4.q(10, list29));
                            it12 = list29.iterator();
                            while (it12.hasNext()) {
                                arrayList18.add(((app) it12.next()).a);
                            }
                            oz4.w(arrayList16, arrayList18);
                        }
                        arrayList17 = new ArrayList();
                        while (r9.hasNext()) {
                            if (Intrinsics.f((String) obj9, StringsKt.i0(CoreConstants.DOT, str15, str15))) {
                                arrayList17.add(obj9);
                            }
                        }
                        arrayList5.add(new ety(str15, arrayList13, num6, num7, num8, ctyVar2, CollectionsKt.M0(CollectionsKt.P0(arrayList17))));
                    }
                    List<u3b> list210 = list27;
                    arrayList6 = new ArrayList(jz4.q(10, list210));
                    while (r2.hasNext()) {
                        r9 = b;
                        strQ = c.q(u3bVar2.b, "/", "_", r9);
                        arrayList7 = new ArrayList();
                        while (r8.hasNext()) {
                            if (((rex) obj10).a == kfx.CachedStyle) {
                                arrayList7.add(obj10);
                            }
                        }
                        arrayList8 = new ArrayList();
                        while (r7.hasNext()) {
                            if (Intrinsics.f(djk.a(((rex) obj11).b).b, strQ)) {
                                arrayList8.add(obj11);
                            }
                        }
                        String str115 = u3bVar2.a;
                        String str116 = u3bVar2.b;
                        String str117 = u3bVar2.c;
                        arrayList9 = new ArrayList(jz4.q(10, arrayList8));
                        it5 = arrayList8.iterator();
                        while (it5.hasNext()) {
                            arrayList9.add(((rex) it5.next()).b);
                        }
                        if (arrayList3.isEmpty()) {
                            i2 = r9 == true ? 1 : 0;
                        } else {
                            it6 = arrayList3.iterator();
                            int i6 = r9 == true ? 1 : 0;
                            while (it6.hasNext()) {
                                if (!Intrinsics.f(djk.a(((lfx) it6.next()).b).b, strQ)) {
                                }
                            }
                            i2 = i6;
                        }
                        arrayList6.add(new t3b(str115, str116, str117, strQ, arrayList9, i2));
                        b = 0;
                    }
                    it4 = list111.iterator();
                    while (it4.hasNext()) {
                        String str118 = ((pzr) it4.next()).a;
                        List list211 = djk.a;
                        str118.getClass();
                        alk alkVarB2 = Regex.b(new Regex(":(\\d+)/style/"), str118);
                        if (alkVarB2 != null) {
                        }
                        if (intOrNull != 0) {
                            r19 = intOrNull;
                            return new kex(instantNow2, arrayList2, arrayList5, arrayList3, arrayList6, r19, list4);
                        }
                    }
                    r19 = r16;
                    return new kex(instantNow2, arrayList2, arrayList5, arrayList3, arrayList6, r19, list4);
                }
            }
        }
        return vo6Var;
    }

    @Override // defpackage.llh
    public void l() {
        xh xhVar = (xh) this.d;
        jn4 jn4Var = (jn4) this.g;
        HashMap map = (HashMap) this.c;
        boolean zA = false;
        if (jn4Var.equals(uww.b)) {
            Object obj = map.get(ckl.e("value"));
            oeh oehVar = obj instanceof oeh ? (oeh) obj : null;
            if (oehVar != null) {
                Object obj2 = oehVar.a;
                meh mehVar = obj2 instanceof meh ? (meh) obj2 : null;
                if (mehVar != null) {
                    zA = xhVar.A(mehVar.a.a);
                }
            }
        }
        if (zA || xhVar.A(jn4Var)) {
            return;
        }
        ((List) this.h).add(new ig1(((x9l) this.f).H(), map, (ysw) this.e));
    }

    @Override // defpackage.llh
    public void m(ckl cklVar, mn4 mn4Var) {
        ((HashMap) this.c).put(cklVar, new oeh(new meh(mn4Var)));
    }

    /* JADX WARN: Code duplicated, block: B:94:0x01d8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v7, types: [y9a] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    public ArrayList m0() throws IOException {
        ?? arrayList;
        Iterable iterable;
        Object fctVar;
        Object fctVar2;
        gct gctVar;
        bpp bppVar;
        Throwable thB;
        Object fctVar3;
        ecf ecfVar = (ecf) this.f;
        Context context = ((fn3) this.d).b;
        String[] list = context.getAssets().list("mapboxBaseLayerStyles");
        if (list != null) {
            arrayList = new ArrayList();
            for (String str : list) {
                str.getClass();
                if (c.m(str, ".json", false)) {
                    arrayList.add(str);
                }
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = y9a.b;
        }
        List<String> listA0 = CollectionsKt.A0((Iterable) arrayList);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, listA0));
        for (String str2 : listA0) {
            String strL = rr4.l("mapboxBaseLayerStyles/", str2);
            try {
                ect ectVar = gct.c;
                InputStream inputStreamOpen = context.getAssets().open(strL);
                inputStreamOpen.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                try {
                    fctVar3 = doy.a(bufferedReader);
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                ect ectVar2 = gct.c;
                fctVar3 = new fct(th3);
            }
            kfx kfxVar = kfx.BundledAsset;
            str2.getClass();
            String strConcat = "file://android_asset/".concat(strL);
            boolean z = fctVar3 instanceof fct;
            String str3 = (String) (z ? null : fctVar3);
            Long lValueOf = str3 != null ? Long.valueOf(str3.length()) : null;
            String str4 = (String) (z ? null : fctVar3);
            Throwable thB2 = gct.b(fctVar3);
            arrayList2.add(new ozr(kfxVar, str2, strConcat, lValueOf, null, str4, thB2 != null ? thB2.getMessage() : null));
        }
        File file = new File(context.getFilesDir(), "baseLayerStyles");
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            ArrayList arrayList3 = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList3.add(file2);
                }
            }
            List<File> listB0 = CollectionsKt.B0(arrayList3, new lsw((byte) 2));
            ArrayList arrayList4 = new ArrayList(jz4.q(10, listB0));
            for (File file3 : listB0) {
                try {
                    ect ectVar3 = gct.c;
                    file3.getClass();
                    fctVar = zxc.c(file3);
                } catch (Throwable th4) {
                    ect ectVar4 = gct.c;
                    fctVar = new fct(th4);
                }
                kfx kfxVar2 = kfx.CachedStyle;
                String name = file3.getName();
                name.getClass();
                String absolutePath = file3.getAbsolutePath();
                absolutePath.getClass();
                Long lValueOf2 = Long.valueOf(file3.length());
                Instant instantOfEpochMilli = Instant.ofEpochMilli(file3.lastModified());
                String str5 = (String) (fctVar instanceof fct ? null : fctVar);
                Throwable thB3 = gct.b(fctVar);
                arrayList4.add(new ozr(kfxVar2, name, absolutePath, lValueOf2, instantOfEpochMilli, str5, thB3 != null ? thB3.getMessage() : null));
            }
            iterable = arrayList4;
        } else {
            iterable = y9a.b;
        }
        ArrayList<ozr> arrayListS0 = CollectionsKt.s0(arrayList2, iterable);
        ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayListS0));
        for (ozr ozrVar : arrayListS0) {
            String str6 = ozrVar.f;
            if (str6 != null) {
                try {
                    ect ectVar5 = gct.c;
                    fctVar2 = ((ykg) ecfVar.c).i(str6);
                } catch (Throwable th5) {
                    ect ectVar6 = gct.c;
                    fctVar2 = new fct(th5);
                }
                gctVar = new gct(fctVar2);
            } else {
                gctVar = null;
            }
            if (gctVar != null) {
                Object obj = gctVar.b;
                if (obj instanceof fct) {
                    obj = null;
                }
                bppVar = (bpp) obj;
                if (bppVar == null) {
                    bppVar = bpp.t;
                }
            } else {
                bppVar = bpp.t;
            }
            String strL2 = ozrVar.g;
            if (strL2 == null) {
                strL2 = (gctVar == null || (thB = gct.b(gctVar.b)) == null) ? null : rr4.l("unreadable style JSON: ", thB.getMessage());
            }
            arrayList5.add(new cpp(ozrVar, bppVar, strL2));
        }
        return arrayList5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object n(int i2, yk6 yk6Var, pau pauVar, List list) {
        u7u u7uVar;
        if (yk6Var instanceof u7u) {
            u7uVar = (u7u) yk6Var;
            int i3 = u7uVar.k;
            if ((i3 & Level.ALL_INT) != 0) {
                u7uVar.k = i3 - Level.ALL_INT;
            } else {
                u7uVar = new u7u(this, yk6Var);
            }
        } else {
            u7uVar = new u7u(this, yk6Var);
        }
        Object objM = u7uVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = u7uVar.k;
        if (i4 == 0) {
            hzg.W(objM);
            n030 n030Var = (n030) this.g;
            u7uVar.h = i2;
            u7uVar.k = 1;
            objM = n030Var.m(u7uVar, pauVar, list);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = u7uVar.h;
            hzg.W(objM);
        }
        n7u n7uVar = (n7u) objM;
        return new wt7(n7uVar.a, n7uVar.b, i2, false, null, null, SyslogConstants.LOG_CLOCK);
    }

    public void n0() {
        File file = new File(new File(new File((File) this.b, "com.amplitude.diagnostics"), (String) this.h), (String) this.c);
        if (file.exists()) {
            new File(file, "counters.json").delete();
            new File(file, "counters.json.tmp").delete();
            new File(file, "histograms.json").delete();
            new File(file, "histograms.json.tmp").delete();
            new File(file, "events.log").delete();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    name.getClass();
                    if (c.t(name, "events-", false) && c.m(name, ".log", false)) {
                        file2.delete();
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0079  */
    @Override // defpackage.kox
    public void o(byte[] bArr, int i2, int i3, jox joxVar, q96 q96Var) {
        u17 u17Var;
        int i4;
        Canvas canvas;
        lv9 lv9Var;
        SparseArray sparseArray;
        int i5;
        Paint paint;
        int i6;
        lv9 lv9Var2;
        int i7;
        int iG;
        int i8;
        int i9;
        Paint paint2 = (Paint) this.c;
        xb4 xb4Var = new xb4(bArr, i2 + i3, (byte) 1);
        xb4Var.m(i2);
        Canvas canvas2 = (Canvas) this.d;
        nv9 nv9Var = (nv9) this.h;
        SparseArray sparseArray2 = nv9Var.f;
        SparseArray sparseArray3 = nv9Var.g;
        int i10 = nv9Var.b;
        SparseArray sparseArray4 = nv9Var.c;
        SparseArray sparseArray5 = nv9Var.d;
        SparseArray sparseArray6 = nv9Var.e;
        int i11 = nv9Var.a;
        while (xb4Var.b() >= 48 && xb4Var.g(8) == 15) {
            int iG2 = xb4Var.g(8);
            int iG3 = xb4Var.g(16);
            int iG4 = xb4Var.g(16);
            int iD = xb4Var.d() + iG4;
            if (iG4 * 8 > xb4Var.b()) {
                sm30.I("DvbParser", "Data field length exceeds limit");
                xb4Var.o(xb4Var.b());
                sparseArray = sparseArray3;
                i5 = i10;
                paint = paint2;
                i6 = i11;
            } else {
                switch (iG2) {
                    case 16:
                        sparseArray = sparseArray3;
                        i5 = i10;
                        paint = paint2;
                        if (iG3 == i11) {
                            jv9 jv9Var = (jv9) nv9Var.i;
                            int i12 = 8;
                            xb4Var.g(8);
                            int iG5 = xb4Var.g(4);
                            int iG6 = xb4Var.g(2);
                            xb4Var.o(2);
                            int i13 = iG4 - 2;
                            SparseArray sparseArray7 = new SparseArray();
                            while (i13 > 0) {
                                int iG7 = xb4Var.g(i12);
                                xb4Var.o(i12);
                                sparseArray7.put(iG7, new kv9(xb4Var.g(16), xb4Var.g(16)));
                                i13 -= 6;
                                i11 = i11;
                                i12 = 8;
                            }
                            i6 = i11;
                            jv9 jv9Var2 = new jv9(iG5, iG6, sparseArray7);
                            if (iG6 != 0) {
                                nv9Var.i = jv9Var2;
                                sparseArray4.clear();
                                sparseArray5.clear();
                                sparseArray6.clear();
                            } else if (jv9Var != null && jv9Var.a != iG5) {
                                nv9Var.i = jv9Var2;
                            }
                        } else {
                            i6 = i11;
                        }
                        break;
                    case 17:
                        jv9 jv9Var3 = (jv9) nv9Var.i;
                        if (iG3 != i11 || jv9Var3 == null) {
                            sparseArray = sparseArray3;
                            i5 = i10;
                            paint = paint2;
                        } else {
                            int iG8 = xb4Var.g(8);
                            xb4Var.o(4);
                            boolean zF = xb4Var.f();
                            xb4Var.o(3);
                            int iG9 = xb4Var.g(16);
                            int iG10 = xb4Var.g(16);
                            xb4Var.g(3);
                            int iG11 = xb4Var.g(3);
                            int i14 = 2;
                            xb4Var.o(2);
                            int iG12 = xb4Var.g(8);
                            int iG13 = xb4Var.g(8);
                            int iG14 = xb4Var.g(4);
                            int iG15 = xb4Var.g(2);
                            xb4Var.o(2);
                            int i15 = iG4 - 10;
                            SparseArray sparseArray8 = new SparseArray();
                            while (i15 > 0) {
                                int i16 = i10;
                                int i17 = i15;
                                int iG16 = xb4Var.g(16);
                                int iG17 = xb4Var.g(i14);
                                xb4Var.g(i14);
                                Paint paint3 = paint2;
                                int iG18 = xb4Var.g(12);
                                SparseArray sparseArray9 = sparseArray3;
                                xb4Var.o(4);
                                int iG19 = xb4Var.g(12);
                                int i18 = i17 - 6;
                                if (iG17 == 1 || iG17 == 2) {
                                    xb4Var.g(8);
                                    xb4Var.g(8);
                                    i18 = i17 - 8;
                                }
                                sparseArray8.put(iG16, new mv9(iG18, iG19));
                                i15 = i18;
                                i10 = i16;
                                paint2 = paint3;
                                sparseArray3 = sparseArray9;
                                i14 = 2;
                            }
                            sparseArray = sparseArray3;
                            i5 = i10;
                            paint = paint2;
                            lv9 lv9Var3 = new lv9(iG8, zF, iG9, iG10, iG11, iG12, iG13, iG14, iG15, sparseArray8);
                            if (jv9Var3.b == 0 && (lv9Var2 = (lv9) sparseArray4.get(iG8)) != null) {
                                SparseArray sparseArray10 = lv9Var2.j;
                                for (int i19 = 0; i19 < sparseArray10.size(); i19++) {
                                    lv9Var3.j.put(sparseArray10.keyAt(i19), (mv9) sparseArray10.valueAt(i19));
                                }
                            }
                            sparseArray4.put(lv9Var3.a, lv9Var3);
                        }
                        i6 = i11;
                        break;
                    case 18:
                        if (iG3 == i11) {
                            gv9 gv9VarA0 = a0(xb4Var, iG4);
                            sparseArray5.put(gv9VarA0.a, gv9VarA0);
                        } else if (iG3 == i10) {
                            gv9 gv9VarA1 = a0(xb4Var, iG4);
                            sparseArray2.put(gv9VarA1.a, gv9VarA1);
                        }
                        sparseArray = sparseArray3;
                        i5 = i10;
                        paint = paint2;
                        i6 = i11;
                        break;
                    case 19:
                        if (iG3 == i11) {
                            iv9 iv9VarB0 = b0(xb4Var);
                            sparseArray6.put(iv9VarB0.a, iv9VarB0);
                        } else if (iG3 == i10) {
                            iv9 iv9VarB1 = b0(xb4Var);
                            sparseArray3.put(iv9VarB1.a, iv9VarB1);
                        }
                        sparseArray = sparseArray3;
                        i5 = i10;
                        paint = paint2;
                        i6 = i11;
                        break;
                    case 20:
                        if (iG3 == i11) {
                            xb4Var.o(4);
                            boolean zF2 = xb4Var.f();
                            xb4Var.o(3);
                            int iG20 = xb4Var.g(16);
                            int iG21 = xb4Var.g(16);
                            if (zF2) {
                                int iG22 = xb4Var.g(16);
                                int iG23 = xb4Var.g(16);
                                int iG24 = xb4Var.g(16);
                                i8 = iG22;
                                iG = xb4Var.g(16);
                                i7 = iG23;
                                i9 = iG24;
                            } else {
                                i7 = iG20;
                                iG = iG21;
                                i8 = 0;
                                i9 = 0;
                            }
                            nv9Var.h = new hv9(iG20, iG21, i8, i7, i9, iG);
                        }
                        sparseArray = sparseArray3;
                        i5 = i10;
                        paint = paint2;
                        i6 = i11;
                        break;
                    default:
                        sparseArray = sparseArray3;
                        i5 = i10;
                        paint = paint2;
                        i6 = i11;
                        break;
                }
                xb4Var.p(iD - xb4Var.d());
            }
            i11 = i6;
            i10 = i5;
            paint2 = paint;
            sparseArray3 = sparseArray;
        }
        SparseArray sparseArray11 = sparseArray3;
        Paint paint4 = paint2;
        jv9 jv9Var4 = (jv9) nv9Var.i;
        if (jv9Var4 == null) {
            ofg ofgVar = sfg.c;
            u17Var = new u17(-9223372036854775807L, -9223372036854775807L, cqs.f);
        } else {
            hv9 hv9Var = (hv9) nv9Var.h;
            if (hv9Var == null) {
                hv9Var = (hv9) this.f;
            }
            int i20 = hv9Var.b;
            int i21 = hv9Var.a;
            Bitmap bitmap = (Bitmap) this.e;
            if (bitmap == null || i21 + 1 != bitmap.getWidth() || i20 + 1 != ((Bitmap) this.e).getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i21 + 1, i20 + 1, Bitmap.Config.ARGB_8888);
                this.e = bitmapCreateBitmap;
                canvas2.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray12 = jv9Var4.c;
            int i22 = 0;
            while (i22 < sparseArray12.size()) {
                canvas2.save();
                kv9 kv9Var = (kv9) sparseArray12.valueAt(i22);
                lv9 lv9Var4 = (lv9) sparseArray4.get(sparseArray12.keyAt(i22));
                int i23 = kv9Var.a + hv9Var.c;
                int i24 = kv9Var.b + hv9Var.e;
                int i25 = lv9Var4.c;
                int i26 = lv9Var4.f;
                SparseArray sparseArray13 = sparseArray12;
                int i27 = lv9Var4.d;
                int i28 = i21;
                int i29 = i23 + i25;
                int i30 = i22;
                SparseArray sparseArray14 = sparseArray4;
                int i31 = i24 + i27;
                int i32 = i25;
                canvas2.clipRect(i23, i24, Math.min(i29, hv9Var.d), Math.min(i31, hv9Var.f));
                gv9 gv9Var = (gv9) sparseArray5.get(i26);
                if (gv9Var == null && (gv9Var = (gv9) sparseArray2.get(i26)) == null) {
                    gv9Var = (gv9) this.g;
                }
                int[] iArr = gv9Var.b;
                int[] iArr2 = gv9Var.c;
                int[] iArr3 = gv9Var.d;
                hv9 hv9Var2 = hv9Var;
                SparseArray sparseArray15 = lv9Var4.j;
                Canvas canvas3 = canvas2;
                SparseArray sparseArray16 = sparseArray2;
                int i33 = 0;
                while (i33 < sparseArray15.size()) {
                    int iKeyAt = sparseArray15.keyAt(i33);
                    SparseArray sparseArray17 = sparseArray15;
                    mv9 mv9Var = (mv9) sparseArray15.valueAt(i33);
                    iv9 iv9Var = (iv9) sparseArray6.get(iKeyAt);
                    int i34 = i33;
                    sparseArray11 = sparseArray11;
                    if (iv9Var == null) {
                        iv9Var = (iv9) sparseArray11.get(iKeyAt);
                    }
                    iv9 iv9Var2 = iv9Var;
                    if (iv9Var2 != null) {
                        Paint paint5 = iv9Var2.b ? null : (Paint) this.b;
                        lv9 lv9Var5 = lv9Var4;
                        int i35 = lv9Var5.e;
                        int i36 = mv9Var.a + i23;
                        int i37 = mv9Var.b + i24;
                        int[] iArr4 = i35 == 3 ? iArr3 : i35 == 2 ? iArr2 : iArr;
                        i4 = i32;
                        canvas = canvas3;
                        lv9Var = lv9Var5;
                        Z(iv9Var2.c, iArr4, i35, i36, i37, paint5, canvas);
                        Z(iv9Var2.d, iArr4, i35, i36, i37 + 1, paint5, canvas);
                    } else {
                        i4 = i32;
                        canvas = canvas3;
                        sparseArray5 = sparseArray5;
                        lv9Var = lv9Var4;
                    }
                    i32 = i4;
                    i20 = i20;
                    sparseArray6 = sparseArray6;
                    i23 = i23;
                    lv9Var4 = lv9Var;
                    i33 = i34 + 1;
                    canvas3 = canvas;
                    iArr = iArr;
                    sparseArray15 = sparseArray17;
                    iArr2 = iArr2;
                    i27 = i27;
                    sparseArray5 = sparseArray5;
                }
                int i38 = i32;
                int i39 = i20;
                Canvas canvas4 = canvas3;
                int i40 = i27;
                SparseArray sparseArray18 = sparseArray5;
                SparseArray sparseArray19 = sparseArray6;
                lv9 lv9Var6 = lv9Var4;
                int i41 = i23;
                int[] iArr5 = iArr;
                int[] iArr6 = iArr2;
                if (lv9Var6.b) {
                    int i42 = lv9Var6.e;
                    paint4.setColor(i42 == 3 ? iArr3[lv9Var6.g] : i42 == 2 ? iArr6[lv9Var6.h] : iArr5[lv9Var6.i]);
                    paint4 = paint4;
                    canvas2 = canvas4;
                    canvas2.drawRect(i41, i24, i29, i31, paint4);
                } else {
                    canvas2 = canvas4;
                }
                float f = i28;
                float f2 = i39;
                arrayList.add(new yz6(null, null, null, Bitmap.createBitmap((Bitmap) this.e, i41, i24, i38, i40), i24 / f2, 0, 0, i41 / f, 0, Level.ALL_INT, -3.4028235E38f, i38 / f, i40 / f2, false, -16777216, Level.ALL_INT, 0.0f, 0));
                canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas2.restore();
                i20 = i39;
                i21 = i28;
                arrayList = arrayList;
                sparseArray12 = sparseArray13;
                sparseArray4 = sparseArray14;
                sparseArray2 = sparseArray16;
                sparseArray5 = sparseArray18;
                sparseArray6 = sparseArray19;
                i22 = i30 + 1;
                hv9Var = hv9Var2;
            }
            u17Var = new u17(-9223372036854775807L, -9223372036854775807L, arrayList);
        }
        q96Var.accept(u17Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object o0(long j2, yk6 yk6Var) {
        e37 e37Var;
        if (yk6Var instanceof e37) {
            e37Var = (e37) yk6Var;
            int i2 = e37Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                e37Var.j = i2 - Level.ALL_INT;
            } else {
                e37Var = new e37(this, yk6Var);
            }
        } else {
            e37Var = new e37(this, yk6Var);
        }
        Object objK0 = e37Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = e37Var.j;
        if (i3 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.d;
            c37 c37Var = new c37((byte) 1, j2, this, null);
            e37Var.j = 1;
            objK0 = ln1.K0(io6Var, c37Var, e37Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object p(pau pauVar, List list, int i2, uz uzVar, yk6 yk6Var) {
        v7u v7uVar;
        if (yk6Var instanceof v7u) {
            v7uVar = (v7u) yk6Var;
            int i3 = v7uVar.l;
            if ((i3 & Level.ALL_INT) != 0) {
                v7uVar.l = i3 - Level.ALL_INT;
            } else {
                v7uVar = new v7u(this, yk6Var);
            }
        } else {
            v7uVar = new v7u(this, yk6Var);
        }
        Object objG = v7uVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = v7uVar.l;
        if (i4 == 0) {
            hzg.W(objG);
            p9b p9bVar = (p9b) this.h;
            v7uVar.h = uzVar;
            v7uVar.i = i2;
            v7uVar.l = 1;
            objG = p9bVar.g(v7uVar, pauVar, list);
            if (objG == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = v7uVar.i;
            uzVar = v7uVar.h;
            hzg.W(objG);
        }
        n7u n7uVar = (n7u) objG;
        return new wt7(n7uVar.a, n7uVar.b, i2, false, uzVar, null, SyslogConstants.LOG_AUDIT);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0130  */
    /* JADX WARN: Code duplicated, block: B:35:0x015f  */
    /* JADX WARN: Code duplicated, block: B:37:0x018d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0190  */
    /* JADX WARN: Code duplicated, block: B:41:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:43:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:45:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:58:0x021a  */
    /* JADX WARN: Code duplicated, block: B:59:0x021c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public Object p0(long j2, boolean z, yk6 yk6Var) {
        kqi kqiVar;
        long j3;
        boolean z2;
        List list;
        boolean z3;
        h220 h220Var;
        List<b40> maps;
        Object objN;
        List list2;
        h220 h220Var2;
        List<b40> list3;
        int iIntValue;
        int iIntValue2;
        boolean z4;
        b40 b40Var;
        Long l2;
        ArrayList arrayList;
        fy10 fy10Var;
        boolean z5;
        doi doiVar;
        jpi jpiVar = (jpi) this.b;
        Resources resources = (Resources) this.f;
        if (yk6Var instanceof kqi) {
            kqiVar = (kqi) yk6Var;
            int i2 = kqiVar.o;
            if ((i2 & Level.ALL_INT) != 0) {
                kqiVar.o = i2 - Level.ALL_INT;
            } else {
                kqiVar = new kqi(this, yk6Var);
            }
        } else {
            kqiVar = new kqi(this, yk6Var);
        }
        kqi kqiVar2 = kqiVar;
        Object objN2 = kqiVar2.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = kqiVar2.o;
        byte b = 2;
        byte b2 = 0;
        if (i3 == 0) {
            hzg.W(objN2);
            ArrayList arrayList2 = new ArrayList();
            jpiVar.getClass();
            ljn ljnVarA = new qin(new vf3(new uoi(1000L, jpiVar, j2), b), new qni(new y5i((byte) 22), (byte) 25), b2).A();
            kqiVar2.j = arrayList2;
            j3 = j2;
            kqiVar2.h = j3;
            z2 = z;
            kqiVar2.i = z2;
            kqiVar2.o = 1;
            objN2 = p45.n(ljnVarA, kqiVar2);
            if (objN2 != vo6Var) {
                list = arrayList2;
            }
            return vo6Var;
        }
        if (i3 == 1) {
            z2 = kqiVar2.i;
            j3 = kqiVar2.h;
            list = kqiVar2.j;
            hzg.W(objN2);
        } else {
            if (i3 == 2) {
                z3 = kqiVar2.i;
                long j4 = kqiVar2.h;
                h220 h220Var3 = kqiVar2.k;
                List list4 = kqiVar2.j;
                hzg.W(objN2);
                h220Var = h220Var3;
                list = list4;
                j3 = j4;
                maps = ((MapCollectionResponse) objN2).getMaps();
                jpiVar.getClass();
                ljn ljnVarA2 = new vf3(new toi(j3, jpiVar), b).E(jpiVar.z).A();
                kqiVar2.j = list;
                kqiVar2.k = h220Var;
                kqiVar2.l = maps;
                kqiVar2.h = j3;
                kqiVar2.i = z3;
                kqiVar2.o = 3;
                objN = p45.n(ljnVarA2, kqiVar2);
                if (objN != vo6Var) {
                    objN2 = objN;
                    list2 = list;
                    h220Var2 = h220Var;
                    list3 = maps;
                }
                return vo6Var;
            }
            if (i3 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = kqiVar2.i;
            list3 = kqiVar2.l;
            h220Var2 = kqiVar2.k;
            list2 = kqiVar2.j;
            hzg.W(objN2);
        }
        List<h220> list5 = (List) objN2;
        Integer numValueOf = Integer.valueOf(R.string.favorites);
        Integer numValueOf2 = Integer.valueOf(R.string.custom_routes_list_item_title);
        iIntValue = numValueOf.intValue();
        iIntValue2 = numValueOf2.intValue();
        if (z3 || !h220Var2.b.isEmpty()) {
            list3.getClass();
            h220Var2.getClass();
            String strA = mqi.a(list3, resources, h220Var2, false);
            ListId listId = new ListId(h220Var2.a.getRemoteId(), h220Var2.a.getLocalId());
            String string = resources.getString(iIntValue);
            string.getClass();
            if (ug6.a(h220Var2).size() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            list2.add(new foi(listId, string, strA, z4, false, pm9.c));
        }
        if (z3) {
            list3.getClass();
            String strB = mqi.b(list3, resources);
            String string2 = resources.getString(iIntValue2);
            string2.getClass();
            boolean zIsEmpty = list3.isEmpty();
            b40Var = (b40) CollectionsKt.firstOrNull(list3);
            if (b40Var != null) {
                l2 = new Long(b40Var.getRemoteId());
            } else {
                l2 = null;
            }
            list2.add(new eoi(string2, strB, zIsEmpty, l2));
        } else {
            list3.getClass();
            if (!list3.isEmpty()) {
                list3.getClass();
                String strB2 = mqi.b(list3, resources);
                String string3 = resources.getString(iIntValue2);
                string3.getClass();
                boolean zIsEmpty2 = list3.isEmpty();
                b40Var = (b40) CollectionsKt.firstOrNull(list3);
                if (b40Var != null) {
                    l2 = new Long(b40Var.getRemoteId());
                } else {
                    l2 = null;
                }
                list2.add(new eoi(string3, strB2, zIsEmpty2, l2));
            }
        }
        list5.getClass();
        arrayList = new ArrayList();
        for (h220 h220Var4 : list5) {
            fy10Var = h220Var4.a;
            if (!z3 || fy10Var.getItemCount() > 0) {
                String strA2 = mqi.a(list3, resources, h220Var4, true);
                ListId listId2 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                String name = fy10Var.getName();
                if (fy10Var.getItemCount() == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                doiVar = new doi(listId2, name, strA2, Boolean.valueOf(z5), fy10Var, fy10Var.getIsCollaborative());
            } else {
                doiVar = null;
            }
            if (doiVar != null) {
                arrayList.add(doiVar);
            }
        }
        list2.addAll(arrayList);
        return list2;
        h220 h220Var5 = (h220) objN2;
        sfk sfkVar = (sfk) this.d;
        long jN = ((hm2) this.c).k.n();
        sfkVar.getClass();
        ljn ljnVarA3 = new vf3(new z5e((Object) b40.PRESENTATION_TYPE_MAP, (Object) sfkVar, jN, (byte) 6), b).A();
        kqiVar2.j = list;
        kqiVar2.k = h220Var5;
        kqiVar2.h = j3;
        kqiVar2.i = z2;
        kqiVar2.o = 2;
        Object objN3 = p45.n(ljnVarA3, kqiVar2);
        if (objN3 != vo6Var) {
            objN2 = objN3;
            z3 = z2;
            h220Var = h220Var5;
            maps = ((MapCollectionResponse) objN2).getMaps();
            jpiVar.getClass();
            ljn ljnVarA4 = new vf3(new toi(j3, jpiVar), b).E(jpiVar.z).A();
            kqiVar2.j = list;
            kqiVar2.k = h220Var;
            kqiVar2.l = maps;
            kqiVar2.h = j3;
            kqiVar2.i = z3;
            kqiVar2.o = 3;
            objN = p45.n(ljnVarA4, kqiVar2);
            if (objN != vo6Var) {
                objN2 = objN;
                list2 = list;
                h220Var2 = h220Var;
                list3 = maps;
                List<h220> list6 = (List) objN2;
                Integer numValueOf3 = Integer.valueOf(R.string.favorites);
                Integer numValueOf4 = Integer.valueOf(R.string.custom_routes_list_item_title);
                iIntValue = numValueOf3.intValue();
                iIntValue2 = numValueOf4.intValue();
                if (z3) {
                    list3.getClass();
                    h220Var2.getClass();
                    String strA3 = mqi.a(list3, resources, h220Var2, false);
                    ListId listId3 = new ListId(h220Var2.a.getRemoteId(), h220Var2.a.getLocalId());
                    String string4 = resources.getString(iIntValue);
                    string4.getClass();
                    if (ug6.a(h220Var2).size() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    list2.add(new foi(listId3, string4, strA3, z4, false, pm9.c));
                } else {
                    list3.getClass();
                    h220Var2.getClass();
                    String strA4 = mqi.a(list3, resources, h220Var2, false);
                    ListId listId4 = new ListId(h220Var2.a.getRemoteId(), h220Var2.a.getLocalId());
                    String string5 = resources.getString(iIntValue);
                    string5.getClass();
                    if (ug6.a(h220Var2).size() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    list2.add(new foi(listId4, string5, strA4, z4, false, pm9.c));
                }
                if (z3) {
                    list3.getClass();
                    if (!list3.isEmpty()) {
                        list3.getClass();
                        String strB3 = mqi.b(list3, resources);
                        String string6 = resources.getString(iIntValue2);
                        string6.getClass();
                        boolean zIsEmpty3 = list3.isEmpty();
                        b40Var = (b40) CollectionsKt.firstOrNull(list3);
                        if (b40Var != null) {
                            l2 = new Long(b40Var.getRemoteId());
                        } else {
                            l2 = null;
                        }
                        list2.add(new eoi(string6, strB3, zIsEmpty3, l2));
                    }
                } else {
                    list3.getClass();
                    String strB4 = mqi.b(list3, resources);
                    String string7 = resources.getString(iIntValue2);
                    string7.getClass();
                    boolean zIsEmpty4 = list3.isEmpty();
                    b40Var = (b40) CollectionsKt.firstOrNull(list3);
                    if (b40Var != null) {
                        l2 = new Long(b40Var.getRemoteId());
                    } else {
                        l2 = null;
                    }
                    list2.add(new eoi(string7, strB4, zIsEmpty4, l2));
                }
                list6.getClass();
                arrayList = new ArrayList();
                while (r3.hasNext()) {
                    fy10Var = h220Var4.a;
                    if (z3) {
                        String strA5 = mqi.a(list3, resources, h220Var4, true);
                        ListId listId5 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                        String name2 = fy10Var.getName();
                        if (fy10Var.getItemCount() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        doiVar = new doi(listId5, name2, strA5, Boolean.valueOf(z5), fy10Var, fy10Var.getIsCollaborative());
                    } else {
                        String strA6 = mqi.a(list3, resources, h220Var4, true);
                        ListId listId6 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                        String name3 = fy10Var.getName();
                        if (fy10Var.getItemCount() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        doiVar = new doi(listId6, name3, strA6, Boolean.valueOf(z5), fy10Var, fy10Var.getIsCollaborative());
                    }
                    if (doiVar != null) {
                        arrayList.add(doiVar);
                    }
                }
                list2.addAll(arrayList);
                return list2;
            }
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object q(long j2, yk6 yk6Var) {
        z27 z27Var;
        if (yk6Var instanceof z27) {
            z27Var = (z27) yk6Var;
            int i2 = z27Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                z27Var.j = i2 - Level.ALL_INT;
            } else {
                z27Var = new z27(this, yk6Var);
            }
        } else {
            z27Var = new z27(this, yk6Var);
        }
        Object objK0 = z27Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = z27Var.j;
        if (i3 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.d;
            c37 c37Var = new c37((byte) 0, j2, this, null);
            z27Var.j = 1;
            objK0 = ln1.K0(io6Var, c37Var, z27Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00da  */
    /* JADX WARN: Code duplicated, block: B:38:0x00de  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    /* JADX WARN: Code duplicated, block: B:48:0x0107  */
    /* JADX WARN: Code duplicated, block: B:51:0x0132  */
    /* JADX WARN: Code duplicated, block: B:56:0x014a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0162  */
    /* JADX WARN: Code duplicated, block: B:63:0x0176  */
    /* JADX WARN: Code duplicated, block: B:65:0x0182  */
    /* JADX WARN: Code duplicated, block: B:69:0x018c  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:83:0x0222  */
    /* JADX WARN: Code duplicated, block: B:84:0x022c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0170 A[SYNTHETIC] */
    public Object q0(long j2, mb20 mb20Var, boolean z, yk6 yk6Var) {
        lqi lqiVar;
        long j3;
        boolean z2;
        List list;
        z30 z30Var;
        List list2;
        z30 z30Var2;
        List list3;
        mb20 mb20Var2;
        long j4;
        List list4;
        ArrayList<fy10> arrayList;
        ArrayList arrayList2;
        Long l2;
        Object objN;
        Object obj;
        List list5;
        String description;
        doi doiVar;
        List<b40> maps;
        b40 b40Var;
        Long l3;
        Resources resources = (Resources) this.f;
        wv wvVar = (wv) this.h;
        if (yk6Var instanceof lqi) {
            lqiVar = (lqi) yk6Var;
            int i2 = lqiVar.n;
            if ((i2 & Level.ALL_INT) != 0) {
                lqiVar.n = i2 - Level.ALL_INT;
            } else {
                lqiVar = new lqi(this, yk6Var);
            }
        } else {
            lqiVar = new lqi(this, yk6Var);
        }
        Object objB = lqiVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = lqiVar.n;
        byte b = 2;
        if (i3 == 0) {
            ArrayList arrayListY = rr4.y(objB);
            if (mb20Var != null) {
                z30Var = new z30(mb20Var);
                lqiVar.i = arrayListY;
                lqiVar.j = z30Var;
                j3 = j2;
                lqiVar.h = j3;
                z2 = z;
                lqiVar.k = z2;
                lqiVar.n = 1;
                if (wvVar.a(lqiVar) != vo6Var) {
                    list2 = arrayListY;
                }
            } else {
                j3 = j2;
                z2 = z;
                list = arrayListY;
                mb20Var2 = null;
                if (mb20Var2 != null) {
                    yuf yufVar = (yuf) this.e;
                    lqiVar.i = list;
                    lqiVar.j = null;
                    lqiVar.h = j3;
                    lqiVar.k = z2;
                    lqiVar.n = 3;
                    objB = yufVar.x(mb20Var2, lqiVar);
                    if (objB != vo6Var) {
                        j4 = j3;
                        list4 = (List) objB;
                        long j5 = j4;
                        list4.getClass();
                        arrayList = new ArrayList();
                        for (Object obj2 : list4) {
                            if (!zz.a.contains(new Long(((fy10) obj2).getRemoteId()))) {
                                arrayList.add(obj2);
                            }
                        }
                        arrayList2 = new ArrayList();
                        for (fy10 fy10Var : arrayList) {
                            if (z2) {
                                description = fy10Var.getDescription();
                                ListId listId = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                                String name = fy10Var.getName();
                                if (description == null) {
                                    description = "";
                                }
                                doiVar = new doi(listId, name, description, null, fy10Var, fy10Var.getIsCollaborative());
                            } else {
                                description = fy10Var.getDescription();
                                ListId listId2 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                                String name2 = fy10Var.getName();
                                if (description == null) {
                                    description = "";
                                }
                                doiVar = new doi(listId2, name2, description, null, fy10Var, fy10Var.getIsCollaborative());
                            }
                            if (doiVar != null) {
                                arrayList2.add(doiVar);
                            }
                        }
                        list.addAll(arrayList2);
                        ljn ljnVarA = sfk.m0((sfk) this.d, j5, b40.PRESENTATION_TYPE_MAP, null, null, 24).A();
                        lqiVar.i = list;
                        l2 = null;
                        lqiVar.j = null;
                        lqiVar.h = j5;
                        lqiVar.k = z2;
                        lqiVar.n = 5;
                        objN = p45.n(ljnVarA, lqiVar);
                        if (objN != vo6Var) {
                            obj = objN;
                            list5 = list;
                            maps = ((MapCollectionResponse) obj).getMaps();
                            maps.getClass();
                            if (!maps.isEmpty()) {
                                int iIntValue = Integer.valueOf(R.string.custom_routes_list_item_title).intValue();
                                String strB = mqi.b(maps, resources);
                                String string = resources.getString(iIntValue);
                                string.getClass();
                                boolean zIsEmpty = maps.isEmpty();
                                b40Var = (b40) CollectionsKt.firstOrNull(maps);
                                if (b40Var != null) {
                                    l3 = new Long(b40Var.getRemoteId());
                                } else {
                                    l3 = l2;
                                }
                                list5.add(new eoi(string, strB, zIsEmpty, l3));
                            }
                            return list5;
                        }
                    }
                } else {
                    jpi jpiVar = (jpi) this.b;
                    jpiVar.getClass();
                    ljn ljnVarA2 = new vf3(new toi(jpiVar, j3, (byte) 6), b).A();
                    lqiVar.i = list;
                    lqiVar.j = null;
                    lqiVar.h = j3;
                    lqiVar.k = z2;
                    lqiVar.n = 4;
                    objB = p45.n(ljnVarA2, lqiVar);
                    if (objB != vo6Var) {
                        j4 = j3;
                        list4 = (List) objB;
                        long j6 = j4;
                        list4.getClass();
                        arrayList = new ArrayList();
                        while (r2.hasNext()) {
                            if (!zz.a.contains(new Long(((fy10) obj2).getRemoteId()))) {
                                arrayList.add(obj2);
                            }
                        }
                        arrayList2 = new ArrayList();
                        while (r7.hasNext()) {
                            if (z2) {
                                description = fy10Var.getDescription();
                                ListId listId3 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                                String name3 = fy10Var.getName();
                                if (description == null) {
                                    description = "";
                                }
                                doiVar = new doi(listId3, name3, description, null, fy10Var, fy10Var.getIsCollaborative());
                            } else {
                                description = fy10Var.getDescription();
                                ListId listId4 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                                String name4 = fy10Var.getName();
                                if (description == null) {
                                    description = "";
                                }
                                doiVar = new doi(listId4, name4, description, null, fy10Var, fy10Var.getIsCollaborative());
                            }
                            if (doiVar != null) {
                                arrayList2.add(doiVar);
                            }
                        }
                        list.addAll(arrayList2);
                        ljn ljnVarA3 = sfk.m0((sfk) this.d, j6, b40.PRESENTATION_TYPE_MAP, null, null, 24).A();
                        lqiVar.i = list;
                        l2 = null;
                        lqiVar.j = null;
                        lqiVar.h = j6;
                        lqiVar.k = z2;
                        lqiVar.n = 5;
                        objN = p45.n(ljnVarA3, lqiVar);
                        if (objN != vo6Var) {
                            obj = objN;
                            list5 = list;
                            maps = ((MapCollectionResponse) obj).getMaps();
                            maps.getClass();
                            if (!maps.isEmpty()) {
                                int iIntValue2 = Integer.valueOf(R.string.custom_routes_list_item_title).intValue();
                                String strB2 = mqi.b(maps, resources);
                                String string2 = resources.getString(iIntValue2);
                                string2.getClass();
                                boolean zIsEmpty2 = maps.isEmpty();
                                b40Var = (b40) CollectionsKt.firstOrNull(maps);
                                if (b40Var != null) {
                                    l3 = new Long(b40Var.getRemoteId());
                                } else {
                                    l3 = l2;
                                }
                                list5.add(new eoi(string2, strB2, zIsEmpty2, l3));
                            }
                            return list5;
                        }
                    }
                }
            }
            return vo6Var;
        }
        if (i3 == 1) {
            z2 = lqiVar.k;
            j3 = lqiVar.h;
            z30Var = lqiVar.j;
            list2 = lqiVar.i;
            hzg.W(objB);
        } else {
            if (i3 == 2) {
                z2 = lqiVar.k;
                j3 = lqiVar.h;
                z30Var2 = lqiVar.j;
                list3 = lqiVar.i;
                hzg.W(objB);
                if (!((Boolean) objB).booleanValue()) {
                    z30Var2 = null;
                }
                if (z30Var2 != null) {
                    mb20Var2 = z30Var2.a;
                    list = list3;
                } else {
                    list = list3;
                    mb20Var2 = null;
                }
                if (mb20Var2 != null) {
                    yuf yufVar2 = (yuf) this.e;
                    lqiVar.i = list;
                    lqiVar.j = null;
                    lqiVar.h = j3;
                    lqiVar.k = z2;
                    lqiVar.n = 3;
                    objB = yufVar2.x(mb20Var2, lqiVar);
                    if (objB != vo6Var) {
                        j4 = j3;
                        list4 = (List) objB;
                        long j7 = j4;
                        list4.getClass();
                        arrayList = new ArrayList();
                        while (r2.hasNext()) {
                            if (!zz.a.contains(new Long(((fy10) obj2).getRemoteId()))) {
                                arrayList.add(obj2);
                            }
                        }
                        arrayList2 = new ArrayList();
                        while (r7.hasNext()) {
                            if (z2) {
                                description = fy10Var.getDescription();
                                ListId listId5 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                                String name5 = fy10Var.getName();
                                if (description == null) {
                                    description = "";
                                }
                                doiVar = new doi(listId5, name5, description, null, fy10Var, fy10Var.getIsCollaborative());
                            } else {
                                description = fy10Var.getDescription();
                                ListId listId6 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                                String name6 = fy10Var.getName();
                                if (description == null) {
                                    description = "";
                                }
                                doiVar = new doi(listId6, name6, description, null, fy10Var, fy10Var.getIsCollaborative());
                            }
                            if (doiVar != null) {
                                arrayList2.add(doiVar);
                            }
                        }
                        list.addAll(arrayList2);
                        ljn ljnVarA4 = sfk.m0((sfk) this.d, j7, b40.PRESENTATION_TYPE_MAP, null, null, 24).A();
                        lqiVar.i = list;
                        l2 = null;
                        lqiVar.j = null;
                        lqiVar.h = j7;
                        lqiVar.k = z2;
                        lqiVar.n = 5;
                        objN = p45.n(ljnVarA4, lqiVar);
                        if (objN != vo6Var) {
                            obj = objN;
                            list5 = list;
                        }
                    }
                } else {
                    jpi jpiVar2 = (jpi) this.b;
                    jpiVar2.getClass();
                    ljn ljnVarA5 = new vf3(new toi(jpiVar2, j3, (byte) 6), b).A();
                    lqiVar.i = list;
                    lqiVar.j = null;
                    lqiVar.h = j3;
                    lqiVar.k = z2;
                    lqiVar.n = 4;
                    objB = p45.n(ljnVarA5, lqiVar);
                    if (objB != vo6Var) {
                        j4 = j3;
                        list4 = (List) objB;
                        long j8 = j4;
                        list4.getClass();
                        arrayList = new ArrayList();
                        while (r2.hasNext()) {
                            if (!zz.a.contains(new Long(((fy10) obj2).getRemoteId()))) {
                                arrayList.add(obj2);
                            }
                        }
                        arrayList2 = new ArrayList();
                        while (r7.hasNext()) {
                            if (z2) {
                                description = fy10Var.getDescription();
                                ListId listId7 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                                String name7 = fy10Var.getName();
                                if (description == null) {
                                    description = "";
                                }
                                doiVar = new doi(listId7, name7, description, null, fy10Var, fy10Var.getIsCollaborative());
                            } else {
                                description = fy10Var.getDescription();
                                ListId listId8 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                                String name8 = fy10Var.getName();
                                if (description == null) {
                                    description = "";
                                }
                                doiVar = new doi(listId8, name8, description, null, fy10Var, fy10Var.getIsCollaborative());
                            }
                            if (doiVar != null) {
                                arrayList2.add(doiVar);
                            }
                        }
                        list.addAll(arrayList2);
                        ljn ljnVarA6 = sfk.m0((sfk) this.d, j8, b40.PRESENTATION_TYPE_MAP, null, null, 24).A();
                        lqiVar.i = list;
                        l2 = null;
                        lqiVar.j = null;
                        lqiVar.h = j8;
                        lqiVar.k = z2;
                        lqiVar.n = 5;
                        objN = p45.n(ljnVarA6, lqiVar);
                        if (objN != vo6Var) {
                            obj = objN;
                            list5 = list;
                        }
                    }
                }
                return vo6Var;
            }
            if (i3 == 3) {
                z2 = lqiVar.k;
                j4 = lqiVar.h;
                list = lqiVar.i;
                hzg.W(objB);
                list4 = (List) objB;
                long j9 = j4;
                list4.getClass();
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    if (!zz.a.contains(new Long(((fy10) obj2).getRemoteId()))) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = new ArrayList();
                while (r7.hasNext()) {
                    if (z2) {
                        description = fy10Var.getDescription();
                        ListId listId9 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                        String name9 = fy10Var.getName();
                        if (description == null) {
                            description = "";
                        }
                        doiVar = new doi(listId9, name9, description, null, fy10Var, fy10Var.getIsCollaborative());
                    } else {
                        description = fy10Var.getDescription();
                        ListId listId10 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                        String name10 = fy10Var.getName();
                        if (description == null) {
                            description = "";
                        }
                        doiVar = new doi(listId10, name10, description, null, fy10Var, fy10Var.getIsCollaborative());
                    }
                    if (doiVar != null) {
                        arrayList2.add(doiVar);
                    }
                }
                list.addAll(arrayList2);
                ljn ljnVarA7 = sfk.m0((sfk) this.d, j9, b40.PRESENTATION_TYPE_MAP, null, null, 24).A();
                lqiVar.i = list;
                l2 = null;
                lqiVar.j = null;
                lqiVar.h = j9;
                lqiVar.k = z2;
                lqiVar.n = 5;
                objN = p45.n(ljnVarA7, lqiVar);
                if (objN != vo6Var) {
                    obj = objN;
                    list5 = list;
                }
                return vo6Var;
            }
            if (i3 == 4) {
                z2 = lqiVar.k;
                j4 = lqiVar.h;
                list = lqiVar.i;
                hzg.W(objB);
                list4 = (List) objB;
                long j10 = j4;
                list4.getClass();
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    if (!zz.a.contains(new Long(((fy10) obj2).getRemoteId()))) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = new ArrayList();
                while (r7.hasNext()) {
                    if (z2 || fy10Var.getItemCount() > 0) {
                        description = fy10Var.getDescription();
                        ListId listId11 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                        String name11 = fy10Var.getName();
                        if (description == null) {
                            description = "";
                        }
                        doiVar = new doi(listId11, name11, description, null, fy10Var, fy10Var.getIsCollaborative());
                    } else {
                        doiVar = null;
                    }
                    if (doiVar != null) {
                        arrayList2.add(doiVar);
                    }
                }
                list.addAll(arrayList2);
                ljn ljnVarA8 = sfk.m0((sfk) this.d, j10, b40.PRESENTATION_TYPE_MAP, null, null, 24).A();
                lqiVar.i = list;
                l2 = null;
                lqiVar.j = null;
                lqiVar.h = j10;
                lqiVar.k = z2;
                lqiVar.n = 5;
                objN = p45.n(ljnVarA8, lqiVar);
                if (objN != vo6Var) {
                    obj = objN;
                    list5 = list;
                }
                return vo6Var;
            }
            if (i3 != 5) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list5 = lqiVar.i;
            hzg.W(objB);
            obj = objB;
            l2 = null;
        }
        maps = ((MapCollectionResponse) obj).getMaps();
        maps.getClass();
        if (!maps.isEmpty()) {
            int iIntValue3 = Integer.valueOf(R.string.custom_routes_list_item_title).intValue();
            String strB3 = mqi.b(maps, resources);
            String string3 = resources.getString(iIntValue3);
            string3.getClass();
            boolean zIsEmpty3 = maps.isEmpty();
            b40Var = (b40) CollectionsKt.firstOrNull(maps);
            if (b40Var != null) {
                l3 = new Long(b40Var.getRemoteId());
            } else {
                l3 = l2;
            }
            list5.add(new eoi(string3, strB3, zIsEmpty3, l3));
        }
        return list5;
        lqiVar.i = list2;
        lqiVar.j = z30Var;
        lqiVar.h = j3;
        lqiVar.k = z2;
        lqiVar.n = 2;
        objB = wvVar.a.b(ggc.UserUuidsApi, lqiVar);
        if (objB != vo6Var) {
            z30Var2 = z30Var;
            list3 = list2;
            if (!((Boolean) objB).booleanValue()) {
                z30Var2 = null;
            }
            if (z30Var2 != null) {
                mb20Var2 = z30Var2.a;
                list = list3;
            } else {
                list = list3;
                mb20Var2 = null;
            }
            if (mb20Var2 != null) {
                yuf yufVar3 = (yuf) this.e;
                lqiVar.i = list;
                lqiVar.j = null;
                lqiVar.h = j3;
                lqiVar.k = z2;
                lqiVar.n = 3;
                objB = yufVar3.x(mb20Var2, lqiVar);
                if (objB != vo6Var) {
                    j4 = j3;
                    list4 = (List) objB;
                    long j11 = j4;
                    list4.getClass();
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        if (!zz.a.contains(new Long(((fy10) obj2).getRemoteId()))) {
                            arrayList.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList();
                    while (r7.hasNext()) {
                        if (z2) {
                            description = fy10Var.getDescription();
                            ListId listId12 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                            String name12 = fy10Var.getName();
                            if (description == null) {
                                description = "";
                            }
                            doiVar = new doi(listId12, name12, description, null, fy10Var, fy10Var.getIsCollaborative());
                        } else {
                            description = fy10Var.getDescription();
                            ListId listId13 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                            String name13 = fy10Var.getName();
                            if (description == null) {
                                description = "";
                            }
                            doiVar = new doi(listId13, name13, description, null, fy10Var, fy10Var.getIsCollaborative());
                        }
                        if (doiVar != null) {
                            arrayList2.add(doiVar);
                        }
                    }
                    list.addAll(arrayList2);
                    ljn ljnVarA9 = sfk.m0((sfk) this.d, j11, b40.PRESENTATION_TYPE_MAP, null, null, 24).A();
                    lqiVar.i = list;
                    l2 = null;
                    lqiVar.j = null;
                    lqiVar.h = j11;
                    lqiVar.k = z2;
                    lqiVar.n = 5;
                    objN = p45.n(ljnVarA9, lqiVar);
                    if (objN != vo6Var) {
                        obj = objN;
                        list5 = list;
                        maps = ((MapCollectionResponse) obj).getMaps();
                        maps.getClass();
                        if (!maps.isEmpty()) {
                            int iIntValue4 = Integer.valueOf(R.string.custom_routes_list_item_title).intValue();
                            String strB4 = mqi.b(maps, resources);
                            String string4 = resources.getString(iIntValue4);
                            string4.getClass();
                            boolean zIsEmpty4 = maps.isEmpty();
                            b40Var = (b40) CollectionsKt.firstOrNull(maps);
                            if (b40Var != null) {
                                l3 = new Long(b40Var.getRemoteId());
                            } else {
                                l3 = l2;
                            }
                            list5.add(new eoi(string4, strB4, zIsEmpty4, l3));
                        }
                        return list5;
                    }
                }
            } else {
                jpi jpiVar3 = (jpi) this.b;
                jpiVar3.getClass();
                ljn ljnVarA10 = new vf3(new toi(jpiVar3, j3, (byte) 6), b).A();
                lqiVar.i = list;
                lqiVar.j = null;
                lqiVar.h = j3;
                lqiVar.k = z2;
                lqiVar.n = 4;
                objB = p45.n(ljnVarA10, lqiVar);
                if (objB != vo6Var) {
                    j4 = j3;
                    list4 = (List) objB;
                    long j12 = j4;
                    list4.getClass();
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        if (!zz.a.contains(new Long(((fy10) obj2).getRemoteId()))) {
                            arrayList.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList();
                    while (r7.hasNext()) {
                        if (z2) {
                            description = fy10Var.getDescription();
                            ListId listId14 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                            String name14 = fy10Var.getName();
                            if (description == null) {
                                description = "";
                            }
                            doiVar = new doi(listId14, name14, description, null, fy10Var, fy10Var.getIsCollaborative());
                        } else {
                            description = fy10Var.getDescription();
                            ListId listId15 = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                            String name15 = fy10Var.getName();
                            if (description == null) {
                                description = "";
                            }
                            doiVar = new doi(listId15, name15, description, null, fy10Var, fy10Var.getIsCollaborative());
                        }
                        if (doiVar != null) {
                            arrayList2.add(doiVar);
                        }
                    }
                    list.addAll(arrayList2);
                    ljn ljnVarA11 = sfk.m0((sfk) this.d, j12, b40.PRESENTATION_TYPE_MAP, null, null, 24).A();
                    lqiVar.i = list;
                    l2 = null;
                    lqiVar.j = null;
                    lqiVar.h = j12;
                    lqiVar.k = z2;
                    lqiVar.n = 5;
                    objN = p45.n(ljnVarA11, lqiVar);
                    if (objN != vo6Var) {
                        obj = objN;
                        list5 = list;
                        maps = ((MapCollectionResponse) obj).getMaps();
                        maps.getClass();
                        if (!maps.isEmpty()) {
                            int iIntValue5 = Integer.valueOf(R.string.custom_routes_list_item_title).intValue();
                            String strB5 = mqi.b(maps, resources);
                            String string5 = resources.getString(iIntValue5);
                            string5.getClass();
                            boolean zIsEmpty5 = maps.isEmpty();
                            b40Var = (b40) CollectionsKt.firstOrNull(maps);
                            if (b40Var != null) {
                                l3 = new Long(b40Var.getRemoteId());
                            } else {
                                l3 = l2;
                            }
                            list5.add(new eoi(string5, strB5, zIsEmpty5, l3));
                        }
                        return list5;
                    }
                }
            }
        }
        return vo6Var;
    }

    @Override // defpackage.kox
    public void reset() {
        nv9 nv9Var = (nv9) this.h;
        nv9Var.c.clear();
        nv9Var.d.clear();
        nv9Var.e.clear();
        nv9Var.f.clear();
        nv9Var.g.clear();
        nv9Var.h = null;
        nv9Var.i = null;
    }

    public m45 s(kzi kziVar) {
        kziVar.getClass();
        Object obj = ((eor) this.b).get();
        obj.getClass();
        hm2 hm2Var = (hm2) obj;
        Object obj2 = ((eor) this.c).get();
        obj2.getClass();
        jpi jpiVar = (jpi) obj2;
        Object obj3 = ((eor) this.d).get();
        obj3.getClass();
        o0j o0jVar = (o0j) obj3;
        Object obj4 = ((eor) this.f).get();
        obj4.getClass();
        return new m45(kziVar, hm2Var, jpiVar, o0jVar, (c0j) obj4, (io6) this.g, (ofy) this.h, (o220) this.e);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object s0(long j2, UUID uuid, yk6 yk6Var) {
        h6t h6tVar;
        if (yk6Var instanceof h6t) {
            h6tVar = (h6t) yk6Var;
            int i2 = h6tVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                h6tVar.j = i2 - Level.ALL_INT;
            } else {
                h6tVar = new h6t(this, yk6Var);
            }
        } else {
            h6tVar = new h6t(this, yk6Var);
        }
        Object obj = h6tVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = h6tVar.j;
        if (i3 == 0) {
            hzg.W(obj);
            io6 io6Var = (io6) this.d;
            fn fnVar = new fn((Object) this, j2, (Object) uuid, (Continuation) null, (byte) 6);
            h6tVar.j = 1;
            if (ln1.K0(io6Var, fnVar, h6tVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    public Object t0(long j2, e12 e12Var, m12 m12Var) {
        Object objK0 = ln1.K0((io6) this.d, new b22((Object) e12Var, (Object) this, j2, (Continuation) null, (byte) 10), m12Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public List u(String str) {
        str.getClass();
        return ((evg) this.c).L(str);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u0(z820 z820Var, yk6 yk6Var) {
        f37 f37Var;
        Object next;
        Object next2;
        if (yk6Var instanceof f37) {
            f37Var = (f37) yk6Var;
            int i2 = f37Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                f37Var.k = i2 - Level.ALL_INT;
            } else {
                f37Var = new f37(this, yk6Var);
            }
        } else {
            f37Var = new f37(this, yk6Var);
        }
        Object objF = f37Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = f37Var.k;
        boolean z = true;
        rkx rkxVarA = null;
        if (i3 == 0) {
            hzg.W(objF);
            ykg ykgVar = (ykg) this.g;
            f37Var.h = z820Var;
            f37Var.k = 1;
            objF = ((mgq) ykgVar.c).f(f37Var);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z820Var = f37Var.h;
            hzg.W(objF);
        }
        rkx rkxVarA2 = z820Var.a;
        rkx rkxVar = z820Var.b;
        List list = (List) objF;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((yd) next).c.equals(rkxVarA2.b));
        yd ydVar = (yd) next;
        if (ydVar != null) {
            if (!ydVar.b) {
                qkx qkxVar = rkxVarA2.c;
                if (qkxVar == null) {
                    z = false;
                } else if (!(qkxVar instanceof pkx)) {
                    if (qkxVar instanceof kkx) {
                        z = ((kkx) qkxVar).a;
                    } else {
                        z = false;
                    }
                }
                rkxVarA2 = rkx.a(rkxVarA2, new kkx(z), null, 1019);
                z = false;
            }
            rkxVarA2 = rkx.a(rkxVarA2, null, ydVar.a, 1007);
        }
        if (z && rkxVar != null) {
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!((yd) next2).c.equals(rkxVar.b));
            yd ydVar2 = (yd) next2;
            rkxVarA = rkx.a(rkxVar, null, ydVar2 != null ? ydVar2.a : null, 1007);
        }
        rkxVarA2.getClass();
        return new z820(rkxVarA2, rkxVarA);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object v(yk6 yk6Var) {
        nj4 nj4Var;
        long j2;
        int i2;
        wq10 wq10Var;
        int photos;
        int maps;
        int tracks;
        ofy ofyVar = (ofy) this.e;
        if (yk6Var instanceof nj4) {
            nj4Var = (nj4) yk6Var;
            int i3 = nj4Var.l;
            if ((i3 & Level.ALL_INT) != 0) {
                nj4Var.l = i3 - Level.ALL_INT;
            } else {
                nj4Var = new nj4(this, yk6Var);
            }
        } else {
            nj4Var = new nj4(this, yk6Var);
        }
        Object objE = nj4Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = nj4Var.l;
        if (i4 == 0) {
            hzg.W(objE);
            s9 s9Var = (s9) this.h;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            long jP = ws10Var.p();
            b7j b7jVar = (b7j) this.f;
            nj4Var.h = jP;
            nj4Var.l = 1;
            objE = b7jVar.e(jP, nj4Var);
            if (objE != vo6Var) {
                j2 = jP;
            }
            return vo6Var;
        }
        if (i4 == 1) {
            j2 = nj4Var.h;
            hzg.W(objE);
        } else {
            if (i4 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = nj4Var.i;
            hzg.W(objE);
        }
        wq10Var = (wq10) objE;
        if (wq10Var != null) {
            photos = wq10Var.getPhotos();
        } else {
            photos = 0;
        }
        if (wq10Var != null) {
            maps = wq10Var.getMaps();
        } else {
            maps = 0;
        }
        if (wq10Var != null) {
            tracks = wq10Var.getTracks();
        } else {
            tracks = 0;
        }
        Integer num = new Integer(i2 + photos + maps + tracks + (wq10Var != null ? wq10Var.getLists() : 0));
        tfj.i(ofyVar.a(), "CheckFor1pProfileContent", fbu.f(num.intValue(), "Fallback total content count: "), null, 12);
        return num;
        int iIntValue = ((Number) objE).intValue();
        tfj.i(ofyVar.a(), "CheckFor1pProfileContent", fbu.f(iIntValue, "User reviews count: "), null, 12);
        ba20 ba20Var = (ba20) this.g;
        nj4Var.h = j2;
        nj4Var.i = iIntValue;
        nj4Var.l = 2;
        Object objD0 = ba20Var.d0(j2, nj4Var);
        if (objD0 != vo6Var) {
            objE = objD0;
            i2 = iIntValue;
            wq10Var = (wq10) objE;
            if (wq10Var != null) {
                photos = wq10Var.getPhotos();
            } else {
                photos = 0;
            }
            if (wq10Var != null) {
                maps = wq10Var.getMaps();
            } else {
                maps = 0;
            }
            if (wq10Var != null) {
                tracks = wq10Var.getTracks();
            } else {
                tracks = 0;
            }
            Integer num2 = new Integer(i2 + photos + maps + tracks + (wq10Var != null ? wq10Var.getLists() : 0));
            tfj.i(ofyVar.a(), "CheckFor1pProfileContent", fbu.f(num2.intValue(), "Fallback total content count: "), null, 12);
            return num2;
        }
        return vo6Var;
    }

    public void v0(File file, JSONObject jSONObject) {
        File file2 = new File(file.getParentFile(), file.getName() + DiskFileUpload.postfix);
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, Charsets.UTF_8));
                    try {
                        bufferedWriter.write(jSONObject.toString());
                        Unit unit = Unit.a;
                        bufferedWriter.close();
                        fileOutputStream.close();
                        if (!file2.renameTo(file)) {
                            byc.g(file2, file);
                        }
                        file2.delete();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(bufferedWriter, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        vbh.o(fileOutputStream, th3);
                        throw th4;
                    }
                }
            } catch (IOException e) {
                ((zgj) this.d).error("DiagnosticsStorage: Failed to write JSON to file: " + file.getAbsolutePath() + ": " + e.getMessage());
                throw e;
            }
        } catch (Throwable th5) {
            file2.delete();
            throw th5;
        }
    }

    @Override // defpackage.llh
    public void w(ckl cklVar, jn4 jn4Var, ckl cklVar2) {
        ((HashMap) this.c).put(cklVar, new fsa(jn4Var, cklVar2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
    
        if (r14 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object x(long r11, boolean r13, defpackage.yk6 r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof defpackage.d37
            if (r0 == 0) goto L13
            r0 = r14
            d37 r0 = (defpackage.d37) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            d37 r0 = new d37
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r14)
            goto L85
        L2a:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L31:
            boolean r13 = r0.i
            long r11 = r0.h
            defpackage.hzg.W(r14)
        L38:
            r6 = r11
            goto L4e
        L3a:
            defpackage.hzg.W(r14)
            java.lang.Object r14 = r10.e
            m920 r14 = (defpackage.m920) r14
            r0.h = r11
            r0.i = r13
            r0.l = r4
            java.lang.Object r14 = r14.c(r0)
            if (r14 != r1) goto L38
            goto L84
        L4e:
            j920 r14 = (defpackage.j920) r14
            r8 = 0
            if (r14 == 0) goto L6d
            if (r13 != 0) goto L56
            goto L57
        L56:
            r14 = r8
        L57:
            if (r14 == 0) goto L6d
            java.lang.Object r10 = r10.h
            ofy r10 = (defpackage.ofy) r10
            tfj r10 = r10.a()
            java.lang.String r11 = "Got cached UserSubscriptionData"
            r12 = 12
            java.lang.String r13 = "SubscriptionManagementRepositoryImpl"
            defpackage.tfj.i(r10, r13, r11, r8, r12)
            ect r10 = defpackage.gct.c
            return r14
        L6d:
            java.lang.Object r11 = r10.d
            io6 r11 = (defpackage.io6) r11
            ji1 r4 = new ji1
            r9 = 4
            r5 = r10
            r4.<init>(r5, r6, r8, r9)
            r0.h = r6
            r0.i = r13
            r0.l = r3
            java.lang.Object r14 = defpackage.ln1.K0(r11, r4, r0)
            if (r14 != r1) goto L85
        L84:
            return r1
        L85:
            gct r14 = (defpackage.gct) r14
            java.lang.Object r10 = r14.b
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov9.x(long, boolean, yk6):java.lang.Object");
    }

    public /* synthetic */ ov9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
        this.g = obj5;
        this.h = obj6;
        this.e = str;
    }

    public ov9() {
        this.h = new obw(0);
        this.e = new obw(0);
    }

    public ov9(tq1 tq1Var, yif yifVar, s0o s0oVar, ene eneVar, czj czjVar, plw plwVar, hz0 hz0Var) {
        yifVar.getClass();
        s0oVar.getClass();
        eneVar.getClass();
        hz0Var.getClass();
        this.b = tq1Var;
        this.c = yifVar;
        this.d = s0oVar;
        this.f = eneVar;
        this.g = czjVar;
        this.h = plwVar;
        this.e = hz0Var;
    }

    public ov9(coc cocVar, cdr cdrVar, hm2 hm2Var, q0b q0bVar, rlc rlcVar, to6 to6Var, tab tabVar) {
        cocVar.getClass();
        to6Var.getClass();
        this.b = cocVar;
        this.c = cdrVar;
        this.d = hm2Var;
        this.f = q0bVar;
        this.g = rlcVar;
        this.h = to6Var;
        this.e = tabVar;
    }

    public ov9(jpi jpiVar, hm2 hm2Var, sfk sfkVar, pw5 pw5Var, Resources resources, io6 io6Var, wv wvVar, yuf yufVar) {
        jpiVar.getClass();
        hm2Var.getClass();
        sfkVar.getClass();
        resources.getClass();
        io6Var.getClass();
        this.b = jpiVar;
        this.c = hm2Var;
        this.d = sfkVar;
        this.f = resources;
        this.g = io6Var;
        this.h = wvVar;
        this.e = yufVar;
    }

    public ov9(Function function) {
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.g = new Object();
        this.h = Collections.newSetFromMap(new IdentityHashMap());
        this.e = function;
    }

    public ov9(lc8 lc8Var, evg evgVar, io6 io6Var, ofy ofyVar, anc ancVar, sb60 sb60Var, gme gmeVar, xme xmeVar) {
        io6Var.getClass();
        ofyVar.getClass();
        this.b = lc8Var;
        this.c = evgVar;
        this.d = io6Var;
        this.f = ofyVar;
        this.g = sb60Var;
        this.h = gmeVar;
        this.e = xmeVar;
    }

    public ov9(HttpURLConnection httpURLConnection, dr5 dr5Var, rq5 rq5Var, LinkedHashSet linkedHashSet, rs5 rs5Var, ScheduledExecutorService scheduledExecutorService) {
        this.c = httpURLConnection;
        this.d = dr5Var;
        this.f = rq5Var;
        this.b = linkedHashSet;
        this.g = rs5Var;
        this.h = scheduledExecutorService;
        this.e = new Random();
    }

    public ov9(xs5 xs5Var, zkg zkgVar, a9o a9oVar, ka30 ka30Var, n640 n640Var, qua quaVar) {
        Long l2;
        xs5Var.getClass();
        zkgVar.getClass();
        a9oVar.getClass();
        ka30Var.getClass();
        n640Var.getClass();
        quaVar.getClass();
        yv8 yv8Var = new yv8(a9oVar, (byte) 0);
        ym6 ym6Var = new ym6(n640Var, (byte) 1);
        ym6 ym6Var2 = new ym6(n640Var, (byte) 2);
        ConcurrentHashMap concurrentHashMap = ka30Var.c;
        ea30 ea30Var = ea30.b;
        Object w5rVar = concurrentHashMap.get(ea30Var);
        if (w5rVar == null) {
            w5rVar = new w5r(ka30Var.b(ea30Var));
            concurrentHashMap.put(ea30Var, w5rVar);
        }
        w5r w5rVar2 = (w5r) w5rVar;
        hax haxVar = hax.PAYLOAD;
        blg blgVar = (blg) zkgVar;
        xxg xxgVar = blgVar.a;
        zxm zxmVar = new zxm(l3j.x(haxVar, xxgVar, ym6Var, ym6Var2), w5rVar2, yv8Var, xxgVar, blgVar.b);
        this.b = zxmVar;
        hax haxVar2 = hax.CACHE;
        blg blgVar2 = (blg) zkgVar;
        xxg xxgVar2 = blgVar2.a;
        zxm zxmVar2 = new zxm(l3j.x(haxVar2, xxgVar2, ym6Var, ym6Var2), w5rVar2, yv8Var, xxgVar2, blgVar2.b);
        this.c = zxmVar2;
        String str = ((zs5) xs5Var).x;
        if (str != null) {
            blg blgVar3 = (blg) zkgVar;
            String data = blgVar3.h.getBaseUrls().getData();
            h3o h3oVar = new h3o(blgVar3.i, u.j(data == null ? d6e.B("https://a-", str, ".data.emb-api.com") : data, "/", lba.SESSIONS.getVersion(), "/"), myh.b(new af7(xs5Var, xs5.class, "deviceId", "getDeviceId()Ljava/lang/String;", 0, (byte) 1)), str, blgVar3.a);
            vy2 vy2VarA = ka30Var.a(da30.b);
            vy2 vy2VarA2 = ka30Var.a(da30.c);
            blg blgVar4 = (blg) zkgVar;
            xxg xxgVar3 = blgVar4.a;
            cr4 cr4Var = blgVar4.b;
            hwu hwuVar = new hwu(zxmVar, h3oVar, vy2VarA, vy2VarA2, cr4Var, xxgVar3);
            this.d = hwuVar;
            yug yugVar = new yug(hwuVar, zxmVar, zxmVar2, xxgVar3, blgVar4.b(), w5rVar2);
            this.f = yugVar;
            rua ruaVar = (rua) quaVar;
            ltp ltpVar = new ltp(yugVar, cr4Var, yv8Var, blgVar4.d, new ui7(0, ruaVar.e, zrv.class, "getActiveSessionIds", "getActiveSessionIds()Lio/embrace/android/embracesdk/internal/session/id/SessionIdsSnapshot;", 0, (byte) 23));
            this.g = ltpVar;
            vy2 vy2VarA3 = ka30Var.a(da30.g);
            v88 v88Var = (v88) ((zs5) xs5Var).w.e;
            this.h = new hsp(new tvp(vy2VarA3, xxgVar3, (v88Var == null || (l2 = v88Var.g) == null) ? 2000L : ixr.f(l2.longValue(), 2000L, 120000L)), cr4Var, ruaVar.e, ltpVar);
            this.e = new zk60(l3j.x(hax.ENVELOPE, xxgVar3, ym6Var, ym6Var2), w5rVar2, xxgVar3, blgVar4.b(), cr4Var);
            return;
        }
        k530.f("Required value was null.");
        throw null;
    }

    public ov9(List list, byte b) {
        switch (b) {
            case 1:
                rd50 rd50Var = new rd50((byte[]) list.get(0));
                int iX = rd50Var.x();
                int iX2 = rd50Var.x();
                Paint paint = new Paint();
                this.b = paint;
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                paint.setPathEffect(null);
                Paint paint2 = new Paint();
                this.c = paint2;
                paint2.setStyle(Paint.Style.FILL);
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                paint2.setPathEffect(null);
                this.d = new Canvas();
                int i2 = 719;
                this.f = new hv9(i2, 575, 0, i2, 0, 575);
                this.g = new mx30(0, new int[]{0, -1, -16777216, -8421505}, B0(), C0());
                this.h = new nv9(iX, iX2, (byte) 1);
                break;
            default:
                lop lopVar = new lop((byte[]) list.get(0));
                int iG = lopVar.G();
                int iG2 = lopVar.G();
                Paint paint3 = new Paint();
                this.b = paint3;
                paint3.setStyle(Paint.Style.FILL_AND_STROKE);
                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                paint3.setPathEffect(null);
                Paint paint4 = new Paint();
                this.c = paint4;
                paint4.setStyle(Paint.Style.FILL);
                paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                paint4.setPathEffect(null);
                this.d = new Canvas();
                this.f = new hv9(719, 575, 0, 719, 0, 575);
                this.g = new gv9(0, new int[]{0, -1, -16777216, -8421505}, z(), A());
                this.h = new nv9(iG, iG2, (byte) 0);
                break;
        }
    }

    public ov9(usu usuVar, ybp ybpVar, zt9 zt9Var, vhi vhiVar, i550 i550Var, ofy ofyVar, io6 io6Var) {
        ybpVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.b = usuVar;
        this.c = ybpVar;
        this.d = zt9Var;
        this.f = vhiVar;
        this.g = i550Var;
        this.h = ofyVar;
        this.e = io6Var;
    }

    public ov9(eor eorVar, eor eorVar2, eor eorVar3, eor eorVar4, io6 io6Var, ofy ofyVar, o220 o220Var) {
        eorVar.getClass();
        eorVar2.getClass();
        eorVar3.getClass();
        eorVar4.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        o220Var.getClass();
        this.b = eorVar;
        this.c = eorVar2;
        this.d = eorVar3;
        this.f = eorVar4;
        this.g = io6Var;
        this.h = ofyVar;
        this.e = o220Var;
    }

    public ov9(xh xhVar, x9l x9lVar, jn4 jn4Var, List list, ysw yswVar) {
        this.d = xhVar;
        this.f = x9lVar;
        this.g = jn4Var;
        this.h = list;
        this.e = yswVar;
        this.b = xhVar;
        this.c = new HashMap();
    }
}
