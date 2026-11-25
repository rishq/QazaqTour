package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Path;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.common.logger.LogPriority;
import io.ktor.util.date.GMTDateParser;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class syi {
    public static a3o a;
    public static final /* synthetic */ int b = 0;
    public static final /* synthetic */ int c = 0;

    public static final void A(bjy bjyVar, final Context context, final boolean z, final CharSequence charSequence, final long j) {
        if (tny.c(j) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        List list = (List) oy2.h.invoke(context);
        if (list.isEmpty()) {
            return;
        }
        bjyVar.a();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            bjyVar.a.a(new ljy(new pbr(i), resolveInfo.loadLabel(packageManager).toString(), 0, new Function1() { // from class: qbr
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    oy2.i.invoke(context, resolveInfo, Boolean.valueOf(z), charSequence, new tny(j));
                    ((qjy) obj).close();
                    return Unit.a;
                }
            }));
        }
        bjyVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0063 -> B:25:0x0066). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object B(defpackage.k1f[] r9, defpackage.yk6 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.ux20
            if (r0 == 0) goto L13
            r0 = r10
            ux20 r0 = (defpackage.ux20) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ux20 r0 = new ux20
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L32
            int r9 = r0.k
            int r2 = r0.j
            k1f r5 = r0.i
            k1f[] r6 = r0.h
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L30
            goto L66
        L30:
            r9 = move-exception
            goto L6b
        L32:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            r9 = 0
            return r9
        L39:
            defpackage.hzg.W(r10)
            int r10 = r9.length
            r2 = r10
            r10 = r9
            r9 = r2
            r2 = r3
        L41:
            if (r2 >= r9) goto L9c
            r5 = r10[r2]
            com.google.android.gms.common.GoogleApiAvailability r6 = com.google.android.gms.common.GoogleApiAvailability.getInstance()     // Catch: java.lang.Throwable -> L30
            k1f[] r7 = new defpackage.k1f[r3]     // Catch: java.lang.Throwable -> L30
            com.google.android.gms.tasks.Task r6 = r6.checkApiAvailability(r5, r7)     // Catch: java.lang.Throwable -> L30
            r6.getClass()     // Catch: java.lang.Throwable -> L30
            r0.h = r10     // Catch: java.lang.Throwable -> L30
            r0.i = r5     // Catch: java.lang.Throwable -> L30
            r0.j = r2     // Catch: java.lang.Throwable -> L30
            r0.k = r9     // Catch: java.lang.Throwable -> L30
            r0.m = r4     // Catch: java.lang.Throwable -> L30
            java.lang.Object r6 = defpackage.yg8.k(r6, r0)     // Catch: java.lang.Throwable -> L30
            if (r6 != r1) goto L63
            return r1
        L63:
            r8 = r6
            r6 = r10
            r10 = r8
        L66:
            java.lang.Void r10 = (java.lang.Void) r10     // Catch: java.lang.Throwable -> L30
            int r2 = r2 + r4
            r10 = r6
            goto L41
        L6b:
            boolean r10 = r9 instanceof com.google.android.gms.common.api.ApiException
            java.lang.String r0 = "WearableApiAvailability"
            if (r10 == 0) goto L72
            goto L76
        L72:
            boolean r10 = r9 instanceof com.google.android.gms.common.api.AvailabilityException
            if (r10 == 0) goto L88
        L76:
            java.lang.Class r9 = r5.getClass()
            java.lang.String r9 = r9.getSimpleName()
            java.lang.String r10 = " API is not available in this device"
            java.lang.String r9 = r9.concat(r10)
            defpackage.y.a(r0, r9)
            goto L99
        L88:
            java.lang.Class r10 = r5.getClass()
            java.lang.String r10 = r10.getSimpleName()
            java.lang.String r1 = " API failed to open communication"
            java.lang.String r10 = r10.concat(r1)
            defpackage.y.i(r0, r10, r9)
        L99:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L9c:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.syi.B(k1f[], yk6):java.lang.Object");
    }

    public static c71 C(Handler handler) {
        return new c71(handler, (byte) 3);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad A[Catch: NumberFormatException -> 0x00bb, TryCatch #2 {NumberFormatException -> 0x00bb, blocks: (B:26:0x0072, B:28:0x0078, B:32:0x0084, B:45:0x00a8, B:47:0x00ad, B:52:0x00c1, B:56:0x00ca, B:57:0x00d4, B:58:0x00d9, B:59:0x00da, B:60:0x00df), top: B:83:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00bf A[SYNTHETIC] */
    public static Path D(String str) {
        String strTrim;
        float[] fArr;
        Path path;
        Path path2 = new Path();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 1;
        while (i2 < str.length()) {
            while (i2 < str.length()) {
                char cCharAt = str.charAt(i2);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i, i2).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(0) != 'z' || strTrim.charAt(0) == 'Z') {
                                fArr = new float[0];
                            } else {
                                try {
                                    int length = strTrim.length();
                                    float[] fArr2 = new float[length];
                                    int length2 = strTrim.length();
                                    int i3 = 0;
                                    int i4 = 1;
                                    while (i4 < length2) {
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        boolean z4 = false;
                                        path = null;
                                        for (int i5 = i4; i5 < strTrim.length(); i5++) {
                                            try {
                                                char cCharAt2 = strTrim.charAt(i5);
                                                if (cCharAt2 == ' ') {
                                                    z = false;
                                                    z3 = true;
                                                } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                    switch (cCharAt2) {
                                                        case ',':
                                                            z = false;
                                                            z3 = true;
                                                            break;
                                                        case '-':
                                                            if (i5 == i4 || z) {
                                                                z = false;
                                                            } else {
                                                                z = false;
                                                                z3 = true;
                                                                z4 = true;
                                                            }
                                                            break;
                                                        case '.':
                                                            if (z2) {
                                                                z = false;
                                                                z3 = true;
                                                                z4 = true;
                                                            } else {
                                                                z = false;
                                                                z2 = true;
                                                            }
                                                            break;
                                                        default:
                                                            z = false;
                                                            break;
                                                    }
                                                } else {
                                                    z = true;
                                                }
                                                if (z3) {
                                                    if (i4 < i5) {
                                                        fArr2[i3] = Float.parseFloat(strTrim.substring(i4, i5));
                                                        i3++;
                                                    }
                                                    i4 = z4 ? i5 : i5 + 1;
                                                }
                                            } catch (NumberFormatException e) {
                                                e = e;
                                                rbc.i(d6e.B("error in parsing \"", strTrim, "\""), e);
                                                return path;
                                            }
                                        }
                                        if (i4 < i5) {
                                            fArr2[i3] = Float.parseFloat(strTrim.substring(i4, i5));
                                            i3++;
                                        }
                                        if (z4) {
                                        }
                                    }
                                    if (i3 < 0) {
                                        throw new IllegalArgumentException();
                                    }
                                    if (length < 0) {
                                        throw new ArrayIndexOutOfBoundsException();
                                    }
                                    int iMin = Math.min(i3, length);
                                    fArr = new float[i3];
                                    System.arraycopy(fArr2, 0, fArr, 0, iMin);
                                } catch (NumberFormatException e2) {
                                    e = e2;
                                    path = null;
                                }
                            }
                            arrayList.add(new trp(strTrim.charAt(0), fArr));
                        }
                        i = i2;
                        i2++;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i2++;
            }
            strTrim = str.substring(i, i2).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(0) != 'z') {
                    fArr = new float[0];
                } else {
                    fArr = new float[0];
                }
                arrayList.add(new trp(strTrim.charAt(0), fArr));
            }
            i = i2;
            i2++;
        }
        if (i2 - i == 1 && i < str.length()) {
            arrayList.add(new trp(str.charAt(i), new float[0]));
        }
        try {
            M((trp[]) arrayList.toArray(new trp[0]), path2);
            return path2;
        } catch (RuntimeException e3) {
            rbc.i("Error in parsing ".concat(str), e3);
            return null;
        }
    }

    public static final boolean E(long j, long j2) {
        return j == j2;
    }

    public static final int F(ufu ufuVar, String str) {
        ufuVar.getClass();
        return rzi.E(ufuVar, str);
    }

    public static final int G(ufu ufuVar, String str) {
        ufuVar.getClass();
        int iE = rzi.E(ufuVar, str);
        if (iE >= 0) {
            return iE;
        }
        int columnCount = ufuVar.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(ufuVar.getColumnName(i));
        }
        wg3.p("Column '", str, "' does not exist. Available columns: [", CollectionsKt.b0(arrayList, null, null, null, null, 63), 93);
        return 0;
    }

    public static d7s H() {
        return d7s.h;
    }

    public static final ufx I(nnx nnxVar) {
        nnxVar.getClass();
        if (Intrinsics.f(nnxVar, lnx.INSTANCE)) {
            mx8 mx8Var = zfx.a;
            return i29.d;
        }
        if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
            mx8 mx8Var2 = zfx.a;
            return k29.d;
        }
        k530.a();
        return null;
    }

    public static boolean J(String str, zgj zgjVar) {
        Class<?> cls;
        try {
            cls = Class.forName(str);
        } catch (ClassNotFoundException e) {
            if (zgjVar != null) {
                zgjVar.debug("Class not available:" + str + ": " + e);
            }
            cls = null;
        } catch (UnsatisfiedLinkError e2) {
            if (zgjVar != null) {
                zgjVar.error("Failed to load (UnsatisfiedLinkError) " + str + ": " + e2);
            }
            cls = null;
        } catch (Throwable th) {
            if (zgjVar != null) {
                zgjVar.error("Failed to initialize " + str + ": " + th);
            }
            cls = null;
        }
        return cls != null;
    }

    public static String K(String str) {
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    public static List L(ekw ekwVar, int i, ekw ekwVar2, boolean z, boolean z2, boolean z3) {
        List list;
        boolean z4;
        int iX = ekwVar.x(i);
        int i2 = i + iX;
        int iF = ekwVar.f(ekwVar.u(i), ekwVar.b);
        int iF2 = ekwVar.f(ekwVar.u(i2), ekwVar.b);
        int i3 = iF2 - iF;
        boolean z5 = i >= 0 && (ekwVar.b[(ekwVar.u(i) * 5) + 1] & 201326592) != 0;
        ekwVar2.A(iX);
        ekwVar2.B(i3, ekwVar2.t);
        if (ekwVar.g < i2) {
            ekwVar.F(i2);
        }
        if (ekwVar.k < iF2) {
            ekwVar.G(iF2, i2);
        }
        int[] iArr = ekwVar2.b;
        int i4 = ekwVar2.t;
        int i5 = i4 * 5;
        t52.f(ekwVar.b, i5, i * 5, iArr, i2 * 5);
        Object[] objArr = ekwVar2.c;
        int i6 = ekwVar2.i;
        System.arraycopy(ekwVar.c, iF, objArr, i6, i3);
        int i7 = ekwVar2.v;
        iArr[i5 + 2] = i7;
        int i8 = i4 - i;
        int i9 = i4 + iX;
        int iF3 = i6 - ekwVar2.f(i4, iArr);
        int i10 = ekwVar2.m;
        int i11 = ekwVar2.l;
        int length = objArr.length;
        boolean z6 = z5;
        int i12 = i10;
        int i13 = i4;
        while (i13 < i9) {
            if (i13 != i4) {
                int i14 = (i13 * 5) + 2;
                iArr[i14] = iArr[i14] + i8;
            }
            int[] iArr2 = iArr;
            iArr2[(i13 * 5) + 4] = ekw.h(ekwVar2.f(i13, iArr) + iF3, i12 < i13 ? 0 : ekwVar2.k, i11, length);
            if (i13 == i12) {
                i12++;
            }
            i13++;
            i4 = i4;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        ekwVar2.m = i12;
        int iB = dkw.b(ekwVar.d, i, ekwVar.s());
        int iB2 = dkw.b(ekwVar.d, i2, ekwVar.s());
        if (iB < iB2) {
            ArrayList arrayList = ekwVar.d;
            ArrayList arrayList2 = new ArrayList(iB2 - iB);
            for (int i15 = iB; i15 < iB2; i15++) {
                rce rceVar = (rce) arrayList.get(i15);
                rceVar.a += i8;
                arrayList2.add(rceVar);
            }
            ekwVar2.d.addAll(dkw.b(ekwVar2.d, ekwVar2.t, ekwVar2.s()), arrayList2);
            arrayList.subList(iB, iB2).clear();
            list = arrayList2;
        } else {
            list = y9a.b;
        }
        List list2 = list;
        if (!list2.isEmpty()) {
            HashMap map = ekwVar.e;
            HashMap map2 = ekwVar2.e;
            if (map != null && map2 != null) {
                int size = list2.size();
                for (int i16 = 0; i16 < size; i16++) {
                }
            }
        }
        int i17 = ekwVar2.v;
        ekwVar2.W(i7);
        int iL = ekwVar.L(i, ekwVar.b);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iL >= 0;
            if (z7) {
                ekwVar.X();
                ekwVar.a(iL - ekwVar.t);
                ekwVar.X();
            }
            ekwVar.a(i - ekwVar.t);
            boolean zO = ekwVar.O();
            if (z7) {
                ekwVar.T();
                ekwVar.i();
                ekwVar.T();
                ekwVar.i();
            }
            z4 = zO;
        } else {
            boolean zP = ekwVar.P(i, iX);
            ekwVar.Q(iF, i3, i - 1);
            z4 = zP;
        }
        if (z4) {
            wk5.a("Unexpectedly removed anchors");
        }
        int i18 = ekwVar2.o;
        int i19 = iArr3[i5 + 1];
        ekwVar2.o = i18 + ((1073741824 & i19) != 0 ? 1 : i19 & 67108863);
        if (z2) {
            ekwVar2.t = i9;
            ekwVar2.i = i6 + i3;
        }
        if (z6) {
            ekwVar2.d0(i7);
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void M(trp[] trpVarArr, Path path) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        trp[] trpVarArr2 = trpVarArr;
        float[] fArr = new float[6];
        int length = trpVarArr2.length;
        int i2 = 0;
        int i3 = 0;
        char c2 = GMTDateParser.MINUTES;
        while (i3 < length) {
            trp trpVar = trpVarArr2[i3];
            char c3 = trpVar.a;
            float[] fArr2 = trpVar.b;
            float f11 = fArr[i2];
            float f12 = fArr[1];
            float f13 = fArr[2];
            float f14 = fArr[3];
            float f15 = fArr[4];
            int i4 = i2;
            float f16 = fArr[5];
            switch (c3) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case LogPriority.NONE /* 99 */:
                    i = 6;
                    break;
                case SyslogConstants.LOG_CRON /* 72 */:
                case 'V':
                case SyslogConstants.LOG_AUDIT /* 104 */:
                case 'v':
                    i = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f15, f16);
                    f11 = f15;
                    f13 = f11;
                    f12 = f16;
                    f14 = f12;
                default:
                    i = 2;
                    break;
            }
            float f17 = f15;
            float f18 = f16;
            float f19 = f11;
            float f20 = f12;
            int i5 = i4;
            while (i5 < fArr2.length) {
                if (c3 == 'A') {
                    fArr2 = fArr2;
                    i5 = i5;
                    trpVar = trpVar;
                    float f21 = f20;
                    i3 = i3;
                    int i6 = i5 + 5;
                    int i7 = i5 + 6;
                    trp.a(path, f19, f21, fArr2[i6], fArr2[i7], fArr2[i5], fArr2[i5 + 1], fArr2[i5 + 2], fArr2[i5 + 3] != 0.0f ? 1 : i4, fArr2[i5 + 4] != 0.0f ? 1 : i4);
                    f13 = fArr2[i6];
                    f = fArr2[i7];
                    f14 = f;
                    f2 = f13;
                } else if (c3 == 'C') {
                    fArr2 = fArr2;
                    i5 = i5;
                    i3 = i3;
                    trpVar = trpVar;
                    int i8 = i5 + 2;
                    int i9 = i5 + 3;
                    int i10 = i5 + 4;
                    int i11 = i5 + 5;
                    path.cubicTo(fArr2[i5], fArr2[i5 + 1], fArr2[i8], fArr2[i9], fArr2[i10], fArr2[i11]);
                    float f22 = fArr2[i10];
                    float f23 = fArr2[i11];
                    f13 = fArr2[i8];
                    f14 = fArr2[i9];
                    f = f23;
                    f2 = f22;
                } else if (c3 == 'H') {
                    fArr2 = fArr2;
                    i5 = i5;
                    trpVar = trpVar;
                    f = f20;
                    i3 = i3;
                    path.lineTo(fArr2[i5], f);
                    f2 = fArr2[i5];
                } else if (c3 == 'Q') {
                    fArr2 = fArr2;
                    i5 = i5;
                    i3 = i3;
                    trpVar = trpVar;
                    int i12 = i5 + 1;
                    int i13 = i5 + 2;
                    int i14 = i5 + 3;
                    path.quadTo(fArr2[i5], fArr2[i12], fArr2[i13], fArr2[i14]);
                    float f24 = fArr2[i5];
                    float f25 = fArr2[i12];
                    float f26 = fArr2[i13];
                    float f27 = fArr2[i14];
                    f13 = f24;
                    f14 = f25;
                    f2 = f26;
                    f = f27;
                } else if (c3 == 'V') {
                    fArr2 = fArr2;
                    i5 = i5;
                    i3 = i3;
                    trpVar = trpVar;
                    f2 = f19;
                    path.lineTo(f2, fArr2[i5]);
                    f = fArr2[i5];
                } else if (c3 != 'a') {
                    if (c3 == 'c') {
                        fArr2 = fArr2;
                        i5 = i5;
                        int i15 = i5 + 2;
                        int i16 = i5 + 3;
                        int i17 = i5 + 4;
                        int i18 = i5 + 5;
                        path.rCubicTo(fArr2[i5], fArr2[i5 + 1], fArr2[i15], fArr2[i16], fArr2[i17], fArr2[i18]);
                        float f28 = fArr2[i15] + f19;
                        float f29 = fArr2[i16] + f20;
                        f19 += fArr2[i17];
                        f20 += fArr2[i18];
                        f13 = f28;
                        f14 = f29;
                    } else if (c3 != 'h') {
                        if (c3 != 'q') {
                            if (c3 != 'v') {
                                if (c3 == 'L') {
                                    fArr2 = fArr2;
                                    i5 = i5;
                                    int i19 = i5 + 1;
                                    path.lineTo(fArr2[i5], fArr2[i19]);
                                    f2 = fArr2[i5];
                                    f = fArr2[i19];
                                } else if (c3 == 'M') {
                                    fArr2 = fArr2;
                                    i5 = i5;
                                    f2 = fArr2[i5];
                                    f = fArr2[i5 + 1];
                                    if (i5 > 0) {
                                        path.lineTo(f2, f);
                                    } else {
                                        path.moveTo(f2, f);
                                        f17 = f2;
                                        f18 = f;
                                    }
                                } else if (c3 == 'S') {
                                    fArr2 = fArr2;
                                    i5 = i5;
                                    if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                        f19 = (f19 * 2.0f) - f13;
                                        f20 = (f20 * 2.0f) - f14;
                                    }
                                    float f30 = f19;
                                    float f31 = f20;
                                    int i20 = i5 + 1;
                                    int i21 = i5 + 2;
                                    int i22 = i5 + 3;
                                    path.cubicTo(f30, f31, fArr2[i5], fArr2[i20], fArr2[i21], fArr2[i22]);
                                    f13 = fArr2[i5];
                                    f14 = fArr2[i20];
                                    f2 = fArr2[i21];
                                    f = fArr2[i22];
                                } else if (c3 == 'T') {
                                    fArr2 = fArr2;
                                    i5 = i5;
                                    if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                        f19 = (f19 * 2.0f) - f13;
                                        f20 = (f20 * 2.0f) - f14;
                                    }
                                    int i23 = i5 + 1;
                                    path.quadTo(f19, f20, fArr2[i5], fArr2[i23]);
                                    f2 = fArr2[i5];
                                    f = fArr2[i23];
                                    trpVar = trpVar;
                                    f13 = f19;
                                    f14 = f20;
                                } else if (c3 == 'l') {
                                    fArr2 = fArr2;
                                    i5 = i5;
                                    int i24 = i5 + 1;
                                    path.rLineTo(fArr2[i5], fArr2[i24]);
                                    f19 += fArr2[i5];
                                    f6 = fArr2[i24];
                                } else if (c3 == 'm') {
                                    fArr2 = fArr2;
                                    i5 = i5;
                                    float f32 = fArr2[i5];
                                    f19 += f32;
                                    float f33 = fArr2[i5 + 1];
                                    f20 += f33;
                                    if (i5 > 0) {
                                        path.rLineTo(f32, f33);
                                    } else {
                                        path.rMoveTo(f32, f33);
                                        trpVar = trpVar;
                                        f2 = f19;
                                        f17 = f2;
                                        f = f20;
                                        f18 = f;
                                    }
                                } else if (c3 != 's') {
                                    if (c3 != 't') {
                                        f2 = f19;
                                    } else {
                                        if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                            f9 = f19 - f13;
                                            f10 = f20 - f14;
                                        } else {
                                            f10 = 0.0f;
                                            f9 = 0.0f;
                                        }
                                        int i25 = i5 + 1;
                                        path.rQuadTo(f9, f10, fArr2[i5], fArr2[i25]);
                                        float f34 = f9 + f19;
                                        float f35 = f10 + f20;
                                        float f36 = f19 + fArr2[i5];
                                        f20 += fArr2[i25];
                                        f14 = f35;
                                        f2 = f36;
                                        f13 = f34;
                                    }
                                    f = f20;
                                } else {
                                    if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                        f7 = f20 - f14;
                                        f8 = f19 - f13;
                                    } else {
                                        f8 = 0.0f;
                                        f7 = 0.0f;
                                    }
                                    int i26 = i5;
                                    int i27 = i26 + 1;
                                    int i28 = i26 + 2;
                                    int i29 = i26 + 3;
                                    fArr2 = fArr2;
                                    i5 = i26;
                                    path.rCubicTo(f8, f7, fArr2[i26], fArr2[i27], fArr2[i28], fArr2[i29]);
                                    f3 = fArr2[i5] + f19;
                                    f4 = fArr2[i27] + f20;
                                    f19 += fArr2[i28];
                                    f5 = fArr2[i29];
                                }
                                trpVar = trpVar;
                            } else {
                                fArr2 = fArr2;
                                i5 = i5;
                                path.rLineTo(0.0f, fArr2[i5]);
                                f6 = fArr2[i5];
                            }
                            f20 += f6;
                        } else {
                            fArr2 = fArr2;
                            i5 = i5;
                            int i30 = i5 + 1;
                            int i31 = i5 + 2;
                            int i32 = i5 + 3;
                            path.rQuadTo(fArr2[i5], fArr2[i30], fArr2[i31], fArr2[i32]);
                            f3 = fArr2[i5] + f19;
                            f4 = fArr2[i30] + f20;
                            f19 += fArr2[i31];
                            f5 = fArr2[i32];
                        }
                        f20 += f5;
                        f13 = f3;
                        f14 = f4;
                    } else {
                        fArr2 = fArr2;
                        i5 = i5;
                        path.rLineTo(fArr2[i5], 0.0f);
                        f19 += fArr2[i5];
                    }
                    trpVar = trpVar;
                    f2 = f19;
                    f = f20;
                } else {
                    fArr2 = fArr2;
                    i5 = i5;
                    int i33 = i5 + 5;
                    float f37 = fArr2[i33] + f19;
                    int i34 = i5 + 6;
                    float f38 = fArr2[i34] + f20;
                    trpVar = trpVar;
                    float f39 = f19;
                    float f40 = f20;
                    i3 = i3;
                    trp.a(path, f39, f40, f37, f38, fArr2[i5], fArr2[i5 + 1], fArr2[i5 + 2], fArr2[i5 + 3] != 0.0f ? 1 : i4, fArr2[i5 + 4] != 0.0f ? 1 : i4);
                    f2 = f39 + fArr2[i33];
                    f = f40 + fArr2[i34];
                    f13 = f2;
                    f14 = f;
                }
                i5 += i;
                path = path;
                trpVar = trpVar;
                c3 = c3;
                i3 = i3;
                f19 = f2;
                f20 = f;
                c2 = c3;
                fArr2 = fArr2;
            }
            fArr[i4] = f19;
            fArr[1] = f20;
            fArr[2] = f13;
            fArr[3] = f14;
            fArr[4] = f17;
            fArr[5] = f18;
            c2 = trpVar.a;
            i3++;
            trpVarArr2 = trpVarArr;
            i2 = i4;
        }
    }

    public static String N(String str) {
        return K(str).trim();
    }

    public static final void O(MenuItem menuItem, Context context) {
        SpannableStringBuilder spannableStringBuilder;
        menuItem.getClass();
        context.getClass();
        CharSequence title = menuItem.getTitle();
        if (title != null) {
            spannableStringBuilder = new SpannableStringBuilder(menuItem.getTitle());
            spannableStringBuilder.setSpan(new ForegroundColorSpan(new m05(R.attr.denaliColorTextError).a(context)), 0, title.length(), 17);
        } else {
            spannableStringBuilder = null;
        }
        menuItem.setTitle(spannableStringBuilder);
    }

    public static final String P(x9l x9lVar, String str) {
        String str2 = v6h.a;
        jn4 jn4VarG = v6h.g(y69.g(x9lVar).a);
        return d6e.e(CoreConstants.DOT, jn4VarG != null ? wbh.b(jn4VarG) : b0f.h(x9lVar, e0t.w), str);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0063  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8 A[SYNTHETIC] */
    public static final ArrayList Q(iqj iqjVar) {
        gqa gqaVar;
        gqa gqaVar2;
        String lowerCase;
        int iHashCode;
        fqa fqaVar;
        fqa fqaVar2;
        iqj iqjVar2 = iqjVar;
        iqjVar2.getClass();
        List list = iqjVar2.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            hqa hqaVar = null;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            iak iakVar = (iak) next;
            long j = iqjVar2.a;
            iakVar.getClass();
            String str = iakVar.f;
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            if (lowerCase2.equals("ascent")) {
                gqaVar2 = gqa.Ascent;
            } else {
                if (lowerCase2.equals("descent")) {
                    gqaVar2 = gqa.Descent;
                } else {
                    gqaVar = null;
                }
                lowerCase = iakVar.c.toLowerCase(locale);
                lowerCase.getClass();
                iHashCode = lowerCase.hashCode();
                if (iHashCode != -618857213) {
                    if (iHashCode != 77144454) {
                        if (iHashCode == 109760975 && lowerCase.equals("steep")) {
                            fqaVar = fqa.Steep;
                            fqaVar2 = fqaVar;
                        } else {
                            fqaVar2 = null;
                        }
                    } else if (lowerCase.equals("very_steep")) {
                        fqaVar = fqa.VerySteep;
                        fqaVar2 = fqaVar;
                    } else {
                        fqaVar2 = null;
                    }
                } else if (lowerCase.equals("moderate")) {
                    fqaVar = fqa.Moderate;
                    fqaVar2 = fqaVar;
                } else {
                    fqaVar2 = null;
                }
                if (gqaVar == null && fqaVar2 != null) {
                    hqaVar = new hqa(String.valueOf(i), j, gqaVar, fqaVar2, iakVar.d, iakVar.e, iakVar.a.b, iakVar.b.b);
                }
                if (hqaVar != null) {
                    arrayList.add(hqaVar);
                }
                iqjVar2 = iqjVar;
                it = it;
                i = i2;
            }
            gqaVar = gqaVar2;
            lowerCase = iakVar.c.toLowerCase(locale);
            lowerCase.getClass();
            iHashCode = lowerCase.hashCode();
            if (iHashCode != -618857213) {
                if (iHashCode != 77144454) {
                    if (iHashCode == 109760975) {
                        fqaVar = fqa.Steep;
                        fqaVar2 = fqaVar;
                    }
                    fqaVar2 = null;
                } else if (lowerCase.equals("very_steep")) {
                    fqaVar2 = null;
                } else {
                    fqaVar = fqa.VerySteep;
                    fqaVar2 = fqaVar;
                }
            } else if (lowerCase.equals("moderate")) {
                fqaVar2 = null;
            } else {
                fqaVar = fqa.Moderate;
                fqaVar2 = fqaVar;
            }
            if (gqaVar == null) {
            }
            if (hqaVar != null) {
                arrayList.add(hqaVar);
            }
            iqjVar2 = iqjVar;
            it = it;
            i = i2;
        }
        return arrayList;
    }

    public static d0r R(String str) {
        return new d0r(str.concat("}upsell_cooloff_timestamp_key"));
    }

    public static final void a(ivz ivzVar, boolean z, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2077194340);
        int i4 = (wceVar.h(ivzVar) ? 4 : 2) | i;
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (wceVar.h(o7lVar) ? 256 : 128);
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVar3 = i5 != 0 ? l7l.b : o7lVar;
            float f = ivzVar.b;
            o7l o7lVarG = phw.g(phw.e(o7lVar3, 1.0f), ivzVar.a);
            boolean z2 = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new lqw((Object) ivzVar, (byte) 25);
                wceVar.R0(objO0);
            }
            b0f.e(o7lVarG, f, (Function1) objO0, z, wceVar, 3072, 0);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ce1(ivzVar, z, o7lVar2, i, i2);
        }
    }

    public static final void b(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(736900360);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i & 48;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            String strH = cy3.h(R.string.trail_details_cell_service_callout_title, 0, wceVar);
            String strH2 = cy3.h(R.string.trail_details_cell_service_callout_subtitle, 0, wceVar);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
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
            ja3 ja3Var = jy9.m;
            o7l o7lVarC = b.c(phw.e(l7lVar, 1.0f), false, null, null, function0, 15);
            boolean zH = wceVar.h(strH) | wceVar.h(strH2);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new uf(strH, strH2, (byte) 5);
                wceVar.R0(objO0);
            }
            o7l o7lVarB = yhv.b(o7lVarC, (Function1) objO0);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarB, 0.0f, y29.E, 1);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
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
            o7l o7lVarN = yg8.n(phw.n(l7lVar, 36.0f), vy8.d.d(wceVar), pwt.a);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarN);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            ofj ofjVar = ofj.p;
            ofjVar.g(new l8g(R.drawable.cell_signal_none), null, null, m8g.Small, null, wceVar, 3120, 20);
            wceVar.w(true);
            o7l o7lVarH1 = ut3.H0(new uvh(1.0f, true), y29.D, 0.0f, 2);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarH1);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.trail_details_cell_service_callout_title);
            uiy uiyVar = uiy.Size200;
            l29 l29Var = l29.d;
            vlfVar.I(bpyVar, null, null, l29Var, uiyVar, 2, 2, null, null, null, wceVar, 1794048, 0, 902);
            vlfVar.I(jwo.g(l7lVar, 2.0f, wceVar, R.string.trail_details_cell_service_callout_subtitle), null, null, o29.d, uiy.Size100, 2, 2, null, null, null, wceVar, 1794048, 0, 902);
            wceVar = wceVar;
            wceVar.w(true);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.z, null, null, m8g.Medium, l29Var, wceVar, 3120, 4);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i);
        }
    }

    public static final void c(Map map, float f, guh guhVar, y3e y3eVar, rk5 rk5Var, int i) {
        map.getClass();
        y3eVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-903782004);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? wceVar.h(map) : wceVar.j(map) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.e(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(guhVar) : wceVar.j(guhVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(y3eVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            int iG0 = (int) ln1.G0(4.0f, wceVar);
            int i3 = (int) f;
            for (Iterator it = map.entrySet().iterator(); it.hasNext(); it = it) {
                Map.Entry entry = (Map.Entry) it.next();
                pai paiVar = (pai) entry.getKey();
                long j = ((z1o) entry.getValue()).a;
                Object label = paiVar.getLabel();
                if (label != null) {
                    wceVar.F0(1383833775);
                    o7l o7lVarW = phw.w(l7l.b, 3);
                    boolean zG = wceVar.g(j);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zG || objO0 == pk5Var) {
                        objO0 = new jc8(j, (byte) 23);
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarO0 = ln1.o0(o7lVarW, (Function1) objO0);
                    boolean zF = wceVar.f(i3) | ((i2 & 896) == 256 || ((i2 & 512) != 0 && wceVar.j(guhVar))) | wceVar.f(iG0);
                    Object objO1 = wceVar.o0();
                    if (zF || objO1 == pk5Var) {
                        objO1 = new okk(guhVar, i3, iG0);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarS = vbh.S(o7lVarO0, (y3e) objO1);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarS);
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
                    y3eVar.invoke(label, wceVar, Integer.valueOf((i2 >> 6) & SyslogConstants.LOG_ALERT));
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1385382907);
                    wceVar.w(false);
                }
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1((Object) map, f, (Object) guhVar, (Object) y3eVar, i, (byte) 4);
        }
    }

    public static final void d(wkg wkgVar, boolean z, Function1 function1, rk5 rk5Var, int i) {
        wkgVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1631941482);
        int i2 = i | (wceVar.h(wkgVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = wkgVar instanceof pkg;
            o7l o7lVarH0 = l7l.b;
            if (z2) {
                wceVar.F0(632706903);
                if (((pkg) wkgVar).a) {
                    wceVar.F0(-909899264);
                    wceVar.F0(-1989261746);
                    o7lVarH0 = ut3.H0(o7lVarH0, yg8.w(wceVar, R.dimen.space_300), 0.0f, 2);
                    wceVar.w(false);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-909878525);
                    wceVar.w(false);
                }
                aij.h(6, 0, wceVar, o7lVarH0, false);
                wceVar.w(false);
            } else if (wkgVar instanceof qkg) {
                wceVar.F0(-1860643981);
                egc egcVar = egc.h;
                qkg qkgVar = (qkg) wkgVar;
                apy apyVar = new apy(qkgVar.a);
                gh5 gh5VarK = szr.K(-1768156811, wceVar, new b4p(wkgVar, function1, b2));
                boolean z3 = qkgVar.c;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                egcVar.q(apyVar, null, gh5VarK, z3, new p9(), z, ut3.H0(o7lVarH0, yg8.w(wceVar, R.dimen.space_300), 0.0f, 2), wceVar, ((i2 << 12) & 458752) | 432);
                wceVar.w(false);
            } else if (wkgVar instanceof vkg) {
                wceVar.F0(-1859695815);
                vlf.u.I(new apy(((vkg) wkgVar).a), ut3.G0(o7lVarH0, yg8.w(wceVar, R.dimen.space_300), yg8.w(wceVar, R.dimen.space_200)), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                if (!(wkgVar instanceof rkg) && !(wkgVar instanceof skg) && !(wkgVar instanceof tkg) && !(wkgVar instanceof okg) && !(wkgVar instanceof ukg)) {
                    throw yjx.p(wceVar, 632706788, false);
                }
                wceVar.F0(632761966);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) wkgVar, z, (Object) function1, i, (byte) 26);
        }
    }

    public static final void e(m8q m8qVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1353994556);
        int i2 = i | (wceVar.h(m8qVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO0;
            l7l l7lVar = l7l.b;
            o7l o7lVarB = b.b(phw.r(l7lVar, 156.0f), lglVar, null, false, null, null, function0, 28);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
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
            long j = m8qVar.c;
            String str = m8qVar.a;
            iyi.d(iyi.E(j, wceVar), str, szi.U(m8qVar.d, wceVar, 0), lglVar, null, wceVar, 3072);
            j42 j42Var = new j42(y29.A, true, new b31((byte) 25));
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, y29.D, 0.0f, 0.0f, 13);
            x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
            vlf vlfVar = vlf.u;
            vlfVar.y(new apy(str), null, null, null, riy.Size200, null, null, 2, 1, null, wceVar, 113270784, 0, 622);
            wceVar = wceVar;
            String str2 = m8qVar.b;
            if (str2 == null || StringsKt.T(str2)) {
                wceVar.F0(-665576326);
                wceVar.w(false);
            } else {
                apy apyVarD = jg3.d(wceVar, -665873709, str2);
                tiy tiyVar = tiy.Size100;
                mx8 mx8Var = zfx.a;
                vlfVar.C(apyVarD, tiyVar, null, null, null, o29.d, 2, 1, null, wceVar, 14155824, 0, 796);
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) m8qVar, (Object) function0, (Object) o7lVar2, i, (byte) 1);
        }
    }

    public static final void f(int i, rk5 rk5Var, tfg tfgVar, o7l o7lVar, Function1 function1) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1834613630);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            cso csoVarM = ut3.M(2, y29.G, 0.0f);
            j42 j42Var = new j42(y29.F, true, new b31((byte) 25));
            boolean z = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new kl(tfgVar, function1, (byte) 3);
                wceVar.R0(objO0);
            }
            p45.f(o7lVar, null, csoVarM, j42Var, null, null, false, null, (Function1) objO0, wceVar, (i2 >> 6) & 14, 490);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) tfgVar, (Object) function1, (Object) o7lVar, i, (byte) 0);
        }
    }

    public static final void g(Function0 function0, z7g z7gVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1697610623);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(z7gVar) : wceVar.j(z7gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            String strD0 = uq50.d0(wceVar, R.string.play_icon_content_description);
            int i3 = i2;
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            vlfVar.G(ex8.q, strD0, strD0, o7lVar, false, a8g.SMALL, null, z7gVar, function0, wceVar, ((i3 << 3) & 7168) | android.R.style.Animation | ((i3 << 18) & 29360128) | ((i3 << 24) & 234881024), 80);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(function0, z7gVar, o7lVar, i, (byte) 1);
        }
    }

    public static final void h(upt uptVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        ejs ejsVar = bb20.k;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-787394706);
        int i2 = (wceVar.h(uptVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z = uptVar instanceof tpt;
            o7lVar2 = l7l.b;
            if (z) {
                wceVar.F0(1835843927);
                String str = ((tpt) uptVar).c;
                String strD0 = uq50.d0(wceVar, R.string.trail_thumbnail_content_description);
                yh6 yh6Var = ofj.g;
                o7l o7lVarD = phw.d(o7lVar2, 1.0f);
                mx8 mx8Var = zfx.a;
                p45.c(str, strD0, yg8.n(o7lVarD, ry8.d.d(wceVar), ejsVar), null, yh6Var, wceVar, 1572864, 4024);
                wceVar.w(false);
            } else {
                if (!(uptVar instanceof spt)) {
                    throw yjx.p(wceVar, -772064286, false);
                }
                wceVar.F0(1836231644);
                ka3 ka3Var = jy9.g;
                o7l o7lVarD2 = phw.d(o7lVar2, 1.0f);
                mx8 mx8Var2 = zfx.a;
                o7l o7lVarN = yg8.n(o7lVarD2, wy8.d.d(wceVar), ejsVar);
                mok mokVarC = rj3.c(ka3Var, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
                ofj.p.o(((spt) uptVar).c, null, null, m8g.Medium, l29.d, wceVar, 3120, 4);
                wceVar = wceVar;
                wceVar.w(true);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(uptVar, o7lVar2, i, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x0127  */
    /* JADX WARN: Code duplicated, block: B:58:0x012b  */
    /* JADX WARN: Code duplicated, block: B:60:0x016a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0175  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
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
    public static final void i(Function0 function0, String str, gh5 gh5Var, gh5 gh5Var2, rk5 rk5Var, int i, int i2) {
        int i3;
        String str2;
        boolean z;
        gh5 gh5Var3;
        String str3;
        f6s f6sVarE;
        String str4;
        vuh vuhVar;
        int i4;
        int i5;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-331525194);
        if ((i & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i & 48;
        l7l l7lVar = l7l.b;
        if (i6 == 0) {
            i3 |= wceVar.h(l7lVar) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i3 |= wceVar.h(str2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (wceVar.j(gh5Var)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (wceVar.j(gh5Var2)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i3 |= i4;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i7 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                ja3 ja3Var = jy9.m;
                o7l o7lVarC = b.c(phw.e(l7lVar, 1.0f), false, str4, null, function0, 13);
                zfx.b.getClass();
                float f = y29.G;
                float f2 = y29.E;
                o7l o7lVarG0 = ut3.G0(o7lVarC, f, f2);
                idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarG0);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                o7l o7lVarN = yg8.n(phw.n(l7lVar, 48.0f), ry8.d.d(wceVar), pwt.b(8.0f));
                int i8 = i3 & 7168;
                mok mokVarC = rj3.c(jy9.c, false);
                String str5 = str4;
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
                wceVar.J0();
                int i9 = i3;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                gh5Var.invoke(fk3.a, wceVar, Integer.valueOf(((i8 >> 6) & SyslogConstants.LOG_ALERT) | 6));
                wceVar.w(true);
                e78.d(wceVar, phw.r(l7lVar, f2));
                gh5Var3 = gh5Var2;
                gh5Var3.invoke(kdu.a, wceVar, Integer.valueOf(6 | ((i9 >> 9) & SyslogConstants.LOG_ALERT)));
                wceVar.w(true);
                str3 = str5;
            } else {
                gh5Var3 = gh5Var2;
                wceVar.w0();
                str3 = str2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq4(function0, str3, gh5Var, gh5Var3, i, i2);
            }
        }
        i3 |= 384;
        str2 = str;
        if ((i & 3072) == 0) {
            if (wceVar.j(gh5Var)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i & 24576) == 0) {
            if (wceVar.j(gh5Var2)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i3 |= i4;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i7 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            ja3 ja3Var2 = jy9.m;
            o7l o7lVarC2 = b.c(phw.e(l7lVar, 1.0f), false, str4, null, function0, 13);
            zfx.b.getClass();
            float f3 = y29.G;
            float f4 = y29.E;
            o7l o7lVarG1 = ut3.G0(o7lVarC2, f3, f4);
            idu iduVarA2 = hdu.a(al6.b, ja3Var2, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarG1);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, iduVarA2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF3, wa1Var8);
            o7l o7lVarN2 = yg8.n(phw.n(l7lVar, 48.0f), ry8.d.d(wceVar), pwt.b(8.0f));
            int i10 = i3 & 7168;
            mok mokVarC2 = rj3.c(jy9.c, false);
            String str6 = str4;
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarN2);
            wceVar.J0();
            int i11 = i3;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var5);
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            gh5Var.invoke(fk3.a, wceVar, Integer.valueOf(((i10 >> 6) & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
            e78.d(wceVar, phw.r(l7lVar, f4));
            gh5Var3 = gh5Var2;
            gh5Var3.invoke(kdu.a, wceVar, Integer.valueOf(6 | ((i11 >> 9) & SyslogConstants.LOG_ALERT)));
            wceVar.w(true);
            str3 = str6;
        } else {
            gh5Var3 = gh5Var2;
            wceVar.w0();
            str3 = str2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4(function0, str3, gh5Var, gh5Var3, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0115  */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:66:0x012e  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static final void j(Object obj, o7l o7lVar, boolean z, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        o7l o7lVar3;
        boolean z4;
        f6s f6sVarE;
        vuh vuhVar;
        int i6;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1050421558);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(obj) : wceVar.j(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i3 |= i6;
                }
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i3 & 1, z3)) {
                    if (i7 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    int i8 = i3 >> 3;
                    idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVar3);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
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
                    gh5Var.invoke(kdu.a, obj, wceVar, Integer.valueOf(((i3 << 3) & SyslogConstants.LOG_ALERT) | ((i3 & 8) << 3) | 6 | (i8 & 896)));
                    if (z4) {
                        wceVar.F0(-1018432510);
                        ofj ofjVar = ofj.p;
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        ofjVar.o(bx8.u, "Expand dropdown", null, m8g.Small, null, wceVar, 3120, 20);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1018243844);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    z4 = z2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new gk3(obj, o7lVar3, z4, gh5Var, i, i2);
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i & 3072) == 0) {
                if (wceVar.j(gh5Var)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                if (i7 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i4 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                int i9 = i3 >> 3;
                idu iduVarA2 = hdu.a(al6.h, jy9.m, wceVar, 54);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVar3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                gh5Var.invoke(kdu.a, obj, wceVar, Integer.valueOf(((i3 << 3) & SyslogConstants.LOG_ALERT) | ((i3 & 8) << 3) | 6 | (i9 & 896)));
                if (z4) {
                    wceVar.F0(-1018432510);
                    ofj ofjVar2 = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    ofjVar2.o(bx8.u, "Expand dropdown", null, m8g.Small, null, wceVar, 3120, 20);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1018243844);
                    wceVar.w(false);
                }
                wceVar.w(true);
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk3(obj, o7lVar3, z4, gh5Var, i, i2);
            }
        }
        i3 |= 48;
        o7lVar2 = o7lVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (wceVar.i(z2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if (wceVar.j(gh5Var)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                if (i7 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i4 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                int i10 = i3 >> 3;
                idu iduVarA3 = hdu.a(al6.h, jy9.m, wceVar, 54);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVar3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA3, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                gh5Var.invoke(kdu.a, obj, wceVar, Integer.valueOf(((i3 << 3) & SyslogConstants.LOG_ALERT) | ((i3 & 8) << 3) | 6 | (i10 & 896)));
                if (z4) {
                    wceVar.F0(-1018432510);
                    ofj ofjVar3 = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    ofjVar3.o(bx8.u, "Expand dropdown", null, m8g.Small, null, wceVar, 3120, 20);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1018243844);
                    wceVar.w(false);
                }
                wceVar.w(true);
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk3(obj, o7lVar3, z4, gh5Var, i, i2);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if (wceVar.j(gh5Var)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i3 |= i6;
        }
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            if (i7 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i4 != 0) {
                z4 = false;
            } else {
                z4 = z2;
            }
            int i11 = i3 >> 3;
            idu iduVarA4 = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVar3);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA4, ik5.g);
            h7z.f(wceVar, q2qVarP4, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF4, ik5.d);
            gh5Var.invoke(kdu.a, obj, wceVar, Integer.valueOf(((i3 << 3) & SyslogConstants.LOG_ALERT) | ((i3 & 8) << 3) | 6 | (i11 & 896)));
            if (z4) {
                wceVar.F0(-1018432510);
                ofj ofjVar4 = ofj.p;
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                ofjVar4.o(bx8.u, "Expand dropdown", null, m8g.Small, null, wceVar, 3120, 20);
                wceVar.w(false);
            } else {
                wceVar.F0(-1018243844);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk3(obj, o7lVar3, z4, gh5Var, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:56:0x012f  */
    /* JADX WARN: Code duplicated, block: B:59:0x014c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0175  */
    /* JADX WARN: Code duplicated, block: B:63:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x018e  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x020a  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void k(List list, Object obj, Function1 function1, o7l o7lVar, cpy cpyVar, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        cpy cpyVar2;
        int i4;
        int i5;
        int i6;
        boolean z;
        o7l o7lVar3;
        cpy cpyVar3;
        f6s f6sVarE;
        l7l l7lVar;
        vuh vuhVar;
        wa1 wa1Var;
        qa0 qa0Var;
        wa1 wa1Var2;
        qa0 qa0Var2;
        wa1 wa1Var3;
        boolean z2;
        wa1 wa1Var4;
        wce wceVar;
        vuh vuhVar2;
        Object objO0;
        pk5 pk5Var;
        uhl uhlVar;
        Object objO1;
        list.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2002505363);
        int i7 = (wceVar2.h(list) ? 4 : 2) | i | (wceVar2.h(obj) ? 32 : 16);
        if ((i & 384) == 0) {
            i7 |= wceVar2.j(function1) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                o7lVar2 = o7lVar;
                i7 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i3 = i2 & 16;
            if (i3 != 0) {
                i5 = i7 | 24576;
                cpyVar2 = cpyVar;
            } else {
                cpyVar2 = cpyVar;
                if (wceVar2.h(cpyVar2)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i5 = i7 | i4;
            }
            i6 = i5;
            if ((i6 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i6 & 1, z)) {
                l7lVar = l7l.b;
                if (i8 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i3 != 0) {
                    cpyVar2 = null;
                }
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, l7lVar);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar2, x05VarA, wa1Var);
                wa1 wa1Var5 = ik5.f;
                h7z.f(wceVar2, q2qVarP, wa1Var5);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var6 = ik5.j;
                h7z.b(wceVar2, numValueOf, wa1Var6);
                qa0Var = ik5.k;
                h7z.e(wceVar2, qa0Var);
                wa1Var2 = ik5.d;
                h7z.f(wceVar2, o7lVarF, wa1Var2);
                if (cpyVar2 != null) {
                    wceVar2.F0(2099917846);
                    vuhVar2 = vuhVar;
                    wa1Var4 = wa1Var;
                    qa0Var2 = qa0Var;
                    wa1Var3 = wa1Var2;
                    z2 = false;
                    vlf.u.J(cpyVar2, null, null, null, viy.Size300, 0, 0, null, null, null, wceVar2, ((i6 >> 12) & 14) | 24576, 1006);
                    wceVar = wceVar2;
                    jwo.t(l7lVar, y29.A, wceVar, false);
                } else {
                    qa0Var2 = qa0Var;
                    wa1Var3 = wa1Var2;
                    z2 = false;
                    wa1Var4 = wa1Var;
                    wceVar = wceVar2;
                    vuhVar2 = vuhVar;
                    wceVar.F0(2100122539);
                    wceVar.w(false);
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                    wceVar.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                mok mokVarC = rj3.c(jy9.c, z2);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, l7lVar);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, wa1Var4);
                h7z.f(wceVar, q2qVarP2, wa1Var5);
                u.A(iHashCode2, wceVar, wa1Var6, wceVar, qa0Var2);
                h7z.f(wceVar, o7lVarF2, wa1Var3);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new kmt(uhlVar, (byte) 21);
                    wceVar.R0(objO1);
                }
                o7l o7lVar4 = o7lVar2;
                o7l o7lVarC = b.c(o7lVar4, false, null, null, (Function0) objO1, 15);
                o7lVar3 = o7lVar4;
                mx8 mx8Var = zfx.a;
                wceVar2 = wceVar;
                j(obj, ut3.F0(yg8.n(o7lVarC, ry8.d.d(wceVar), bb20.k), y29.D), true, gh5Var, wceVar2, ((i6 >> 3) & 14) | 3456, 0);
                b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1778039168, wceVar2, new s6p(i6, gh5Var, o7lVar3, uhlVar, list, function1)), wceVar2, 3072, 6);
                wceVar2.w(true);
                wceVar2.w(true);
                cpyVar3 = cpyVar2;
            } else {
                wceVar2.w0();
                o7lVar3 = o7lVar2;
                cpyVar3 = cpyVar2;
            }
            f6sVarE = wceVar2.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(list, obj, function1, o7lVar3, cpyVar3, gh5Var, i, i2, (byte) 10);
            }
        }
        i7 |= 3072;
        o7lVar2 = o7lVar;
        i3 = i2 & 16;
        if (i3 != 0) {
            i5 = i7 | 24576;
            cpyVar2 = cpyVar;
        } else {
            cpyVar2 = cpyVar;
            if (wceVar2.h(cpyVar2)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i5 = i7 | i4;
        }
        i6 = i5;
        if ((i6 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i6 & 1, z)) {
            l7lVar = l7l.b;
            if (i8 != 0) {
                o7lVar2 = l7lVar;
            }
            if (i3 != 0) {
                cpyVar2 = null;
            }
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, l7lVar);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA2, wa1Var);
            wa1 wa1Var7 = ik5.f;
            h7z.f(wceVar2, q2qVarP3, wa1Var7);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var8 = ik5.j;
            h7z.b(wceVar2, numValueOf2, wa1Var8);
            qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1Var2 = ik5.d;
            h7z.f(wceVar2, o7lVarF3, wa1Var2);
            if (cpyVar2 != null) {
                wceVar2.F0(2099917846);
                vuhVar2 = vuhVar;
                wa1Var4 = wa1Var;
                qa0Var2 = qa0Var;
                wa1Var3 = wa1Var2;
                z2 = false;
                vlf.u.J(cpyVar2, null, null, null, viy.Size300, 0, 0, null, null, null, wceVar2, ((i6 >> 12) & 14) | 24576, 1006);
                wceVar = wceVar2;
                jwo.t(l7lVar, y29.A, wceVar, false);
            } else {
                qa0Var2 = qa0Var;
                wa1Var3 = wa1Var2;
                z2 = false;
                wa1Var4 = wa1Var;
                wceVar = wceVar2;
                vuhVar2 = vuhVar;
                wceVar.F0(2100122539);
                wceVar.w(false);
            }
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            mok mokVarC2 = rj3.c(jy9.c, z2);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var4);
            h7z.f(wceVar, q2qVarP4, wa1Var7);
            u.A(iHashCode4, wceVar, wa1Var8, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF4, wa1Var3);
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new kmt(uhlVar, (byte) 21);
                wceVar.R0(objO1);
            }
            o7l o7lVar5 = o7lVar2;
            o7l o7lVarC2 = b.c(o7lVar5, false, null, null, (Function0) objO1, 15);
            o7lVar3 = o7lVar5;
            mx8 mx8Var2 = zfx.a;
            wceVar2 = wceVar;
            j(obj, ut3.F0(yg8.n(o7lVarC2, ry8.d.d(wceVar), bb20.k), y29.D), true, gh5Var, wceVar2, ((i6 >> 3) & 14) | 3456, 0);
            b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1778039168, wceVar2, new s6p(i6, gh5Var, o7lVar3, uhlVar, list, function1)), wceVar2, 3072, 6);
            wceVar2.w(true);
            wceVar2.w(true);
            cpyVar3 = cpyVar2;
        } else {
            wceVar2.w0();
            o7lVar3 = o7lVar2;
            cpyVar3 = cpyVar2;
        }
        f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(list, obj, function1, o7lVar3, cpyVar3, gh5Var, i, i2, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:55:0x014f  */
    /* JADX WARN: Code duplicated, block: B:57:0x015a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0181  */
    /* JADX WARN: Code duplicated, block: B:61:0x0195  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public static final void l(final apy apyVar, riy riyVar, boolean z, boolean z2, final gh5 gh5Var, rk5 rk5Var, final int i, final int i2) {
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        final riy riyVar2;
        final boolean z6;
        final boolean z7;
        f6s f6sVarE;
        Object objO0;
        pk5 pk5Var;
        uhl uhlVar;
        l7l l7lVar;
        float f;
        l7l l7lVar2;
        Object objO1;
        vuh vuhVar;
        bx8 bx8Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1857340367);
        int i5 = (wceVar.h(apyVar) ? 4 : 2) | i;
        int i6 = i5 | 48;
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                z3 = z;
                i6 |= wceVar.i(z3) ? 256 : 128;
            }
            i3 = i2 & 8;
            if (i3 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (wceVar.i(z4)) {
                        i4 = 2048;
                    } else {
                        i4 = 1024;
                    }
                    i6 |= i4;
                }
                if ((i6 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i6 & 1, z5)) {
                    riy riyVar3 = riy.Size300;
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i3 != 0) {
                        z4 = true;
                    }
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = androidx.compose.runtime.b.d(Boolean.valueOf(z3), vlf.t);
                        wceVar.R0(objO0);
                    }
                    uhlVar = (uhl) objO0;
                    l7lVar = l7l.b;
                    if (z4) {
                        wceVar.F0(-36452474);
                        f = 1.0f;
                        l7lVar2 = l7lVar;
                        jy9.t.C(phw.e(l7lVar, 1.0f), null, 0.0f, wceVar, 6, 6);
                        wceVar.w(false);
                    } else {
                        f = 1.0f;
                        l7lVar2 = l7lVar;
                        wceVar.F0(-36347725);
                        wceVar.w(false);
                    }
                    o7l o7lVarE = phw.e(l7lVar2, f);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new kmt(uhlVar, (byte) 22);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarV = a930.v(o7lVarE, null, (Function0) objO1, 3);
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarV);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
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
                    vlf.u.y(apyVar, null, null, null, riyVar3, null, null, 0, 0, null, wceVar, (i6 & 14) | 24576, 0, 1006);
                    ofj ofjVar = ofj.p;
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        bx8Var = bx8.u;
                    } else {
                        zfx.a.getClass();
                        mx8 mx8Var2 = mx8.a;
                        bx8Var = bx8.w;
                    }
                    ofjVar.o(bx8Var, "", null, null, null, wceVar, 48, 28);
                    wceVar = wceVar;
                    wceVar.w(true);
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        wceVar.F0(-35758694);
                        gh5Var.invoke(wceVar, 6);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-35734669);
                        wceVar.w(false);
                    }
                    z6 = z3;
                    riyVar2 = riyVar3;
                } else {
                    wceVar.w0();
                    riyVar2 = riyVar;
                    z6 = z3;
                }
                z7 = z4;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: o1z
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            syi.l(apyVar, riyVar2, z6, z7, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 3072;
            z4 = z2;
            if ((i6 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i6 & 1, z5)) {
                riy riyVar4 = riy.Size300;
                if (i7 != 0) {
                    z3 = false;
                }
                if (i3 != 0) {
                    z4 = true;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = androidx.compose.runtime.b.d(Boolean.valueOf(z3), vlf.t);
                    wceVar.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                l7lVar = l7l.b;
                if (z4) {
                    wceVar.F0(-36452474);
                    f = 1.0f;
                    l7lVar2 = l7lVar;
                    jy9.t.C(phw.e(l7lVar, 1.0f), null, 0.0f, wceVar, 6, 6);
                    wceVar.w(false);
                } else {
                    f = 1.0f;
                    l7lVar2 = l7lVar;
                    wceVar.F0(-36347725);
                    wceVar.w(false);
                }
                o7l o7lVarE2 = phw.e(l7lVar2, f);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new kmt(uhlVar, (byte) 22);
                    wceVar.R0(objO1);
                }
                o7l o7lVarV2 = a930.v(o7lVarE2, null, (Function0) objO1, 3);
                idu iduVarA2 = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarV2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                vlf.u.y(apyVar, null, null, null, riyVar4, null, null, 0, 0, null, wceVar, (i6 & 14) | 24576, 0, 1006);
                ofj ofjVar2 = ofj.p;
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    bx8Var = bx8.u;
                } else {
                    zfx.a.getClass();
                    mx8 mx8Var4 = mx8.a;
                    bx8Var = bx8.w;
                }
                ofjVar2.o(bx8Var, "", null, null, null, wceVar, 48, 28);
                wceVar = wceVar;
                wceVar.w(true);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    wceVar.F0(-35758694);
                    gh5Var.invoke(wceVar, 6);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-35734669);
                    wceVar.w(false);
                }
                z6 = z3;
                riyVar2 = riyVar4;
            } else {
                wceVar.w0();
                riyVar2 = riyVar;
                z6 = z3;
            }
            z7 = z4;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: o1z
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        syi.l(apyVar, riyVar2, z6, z7, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i6 = i5 | 432;
        z3 = z;
        i3 = i2 & 8;
        if (i3 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (wceVar.i(z4)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i6 |= i4;
            }
            if ((i6 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i6 & 1, z5)) {
                riy riyVar5 = riy.Size300;
                if (i7 != 0) {
                    z3 = false;
                }
                if (i3 != 0) {
                    z4 = true;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = androidx.compose.runtime.b.d(Boolean.valueOf(z3), vlf.t);
                    wceVar.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                l7lVar = l7l.b;
                if (z4) {
                    wceVar.F0(-36452474);
                    f = 1.0f;
                    l7lVar2 = l7lVar;
                    jy9.t.C(phw.e(l7lVar, 1.0f), null, 0.0f, wceVar, 6, 6);
                    wceVar.w(false);
                } else {
                    f = 1.0f;
                    l7lVar2 = l7lVar;
                    wceVar.F0(-36347725);
                    wceVar.w(false);
                }
                o7l o7lVarE3 = phw.e(l7lVar2, f);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new kmt(uhlVar, (byte) 22);
                    wceVar.R0(objO1);
                }
                o7l o7lVarV3 = a930.v(o7lVarE3, null, (Function0) objO1, 3);
                idu iduVarA3 = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarV3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA3, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                vlf.u.y(apyVar, null, null, null, riyVar5, null, null, 0, 0, null, wceVar, (i6 & 14) | 24576, 0, 1006);
                ofj ofjVar3 = ofj.p;
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    zfx.a.getClass();
                    mx8 mx8Var5 = mx8.a;
                    bx8Var = bx8.u;
                } else {
                    zfx.a.getClass();
                    mx8 mx8Var6 = mx8.a;
                    bx8Var = bx8.w;
                }
                ofjVar3.o(bx8Var, "", null, null, null, wceVar, 48, 28);
                wceVar = wceVar;
                wceVar.w(true);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    wceVar.F0(-35758694);
                    gh5Var.invoke(wceVar, 6);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-35734669);
                    wceVar.w(false);
                }
                z6 = z3;
                riyVar2 = riyVar5;
            } else {
                wceVar.w0();
                riyVar2 = riyVar;
                z6 = z3;
            }
            z7 = z4;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: o1z
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        syi.l(apyVar, riyVar2, z6, z7, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 3072;
        z4 = z2;
        if ((i6 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (wceVar.t0(i6 & 1, z5)) {
            riy riyVar6 = riy.Size300;
            if (i7 != 0) {
                z3 = false;
            }
            if (i3 != 0) {
                z4 = true;
            }
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.valueOf(z3), vlf.t);
                wceVar.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            l7lVar = l7l.b;
            if (z4) {
                wceVar.F0(-36452474);
                f = 1.0f;
                l7lVar2 = l7lVar;
                jy9.t.C(phw.e(l7lVar, 1.0f), null, 0.0f, wceVar, 6, 6);
                wceVar.w(false);
            } else {
                f = 1.0f;
                l7lVar2 = l7lVar;
                wceVar.F0(-36347725);
                wceVar.w(false);
            }
            o7l o7lVarE4 = phw.e(l7lVar2, f);
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new kmt(uhlVar, (byte) 22);
                wceVar.R0(objO1);
            }
            o7l o7lVarV4 = a930.v(o7lVarE4, null, (Function0) objO1, 3);
            idu iduVarA4 = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarV4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA4, ik5.g);
            h7z.f(wceVar, q2qVarP4, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF4, ik5.d);
            vlf.u.y(apyVar, null, null, null, riyVar6, null, null, 0, 0, null, wceVar, (i6 & 14) | 24576, 0, 1006);
            ofj ofjVar4 = ofj.p;
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                zfx.a.getClass();
                mx8 mx8Var7 = mx8.a;
                bx8Var = bx8.u;
            } else {
                zfx.a.getClass();
                mx8 mx8Var8 = mx8.a;
                bx8Var = bx8.w;
            }
            ofjVar4.o(bx8Var, "", null, null, null, wceVar, 48, 28);
            wceVar = wceVar;
            wceVar.w(true);
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(-35758694);
                gh5Var.invoke(wceVar, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(-35734669);
                wceVar.w(false);
            }
            z6 = z3;
            riyVar2 = riyVar6;
        } else {
            wceVar.w0();
            riyVar2 = riyVar;
            z6 = z3;
        }
        z7 = z4;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: o1z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    syi.l(apyVar, riyVar2, z6, z7, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x008a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0138  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static final void m(cpy cpyVar, cpy cpyVar2, ufx ufxVar, ufx ufxVar2, rk5 rk5Var, int i, int i2) {
        ufx ufxVar3;
        ufx ufxVar4;
        int i3;
        boolean z;
        ufx ufxVar5;
        ufx ufxVar6;
        f6s f6sVarE;
        vuh vuhVar;
        cpyVar.getClass();
        cpyVar2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-786576512);
        int i4 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(cpyVar2) ? 32 : 16);
        if ((i2 & 4) == 0) {
            ufxVar3 = ufxVar;
            int i5 = wceVar.h(ufxVar3) ? 256 : 128;
            int i6 = i4 | i5;
            if ((i2 & 8) == 0) {
                ufxVar4 = ufxVar2;
                int i7 = wceVar.h(ufxVar4) ? 2048 : 1024;
                i3 = i6 | i7;
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    wceVar.y0();
                    if ((i & 1) != 0 || wceVar.R()) {
                        if ((i2 & 4) != 0) {
                            mx8 mx8Var = zfx.a;
                            ufxVar3 = d29.d;
                            i3 &= -897;
                        }
                        if ((i2 & 8) != 0) {
                            mx8 mx8Var2 = zfx.a;
                            ufxVar4 = l29.d;
                            i3 &= -7169;
                        }
                    } else {
                        wceVar.w0();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                    }
                    ufx ufxVar7 = ufxVar3;
                    ufx ufxVar8 = ufxVar4;
                    wceVar.x();
                    o7l o7lVarE = phw.e(l7l.b, 1.0f);
                    idu iduVarA = hdu.a(new j42(4.0f, true, new b31((byte) 25)), jy9.l, wceVar, 6);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarE);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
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
                    int i8 = i3;
                    vlf vlfVar = vlf.u;
                    vlfVar.I(cpyVar, null, null, ufxVar7, null, 0, 0, null, null, null, wceVar, (i8 & 14) | ((i8 << 3) & 7168), 0, 1014);
                    vlfVar.I(cpyVar2, null, null, ufxVar8, null, 0, 0, null, null, null, wceVar, ((i8 >> 3) & 14) | (i8 & 7168), 0, 1014);
                    wceVar.w(true);
                    ufxVar6 = ufxVar8;
                    ufxVar5 = ufxVar7;
                } else {
                    wceVar.w0();
                    ufxVar5 = ufxVar3;
                    ufxVar6 = ufxVar4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new n49((byte) 4, i, i2, cpyVar, cpyVar2, ufxVar5, ufxVar6);
                }
            }
            ufxVar4 = ufxVar2;
            i3 = i6 | i7;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if ((i2 & 4) != 0) {
                        mx8 mx8Var3 = zfx.a;
                        ufxVar3 = d29.d;
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        mx8 mx8Var4 = zfx.a;
                        ufxVar4 = l29.d;
                        i3 &= -7169;
                    }
                } else {
                    if ((i2 & 4) != 0) {
                        mx8 mx8Var5 = zfx.a;
                        ufxVar3 = d29.d;
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        mx8 mx8Var6 = zfx.a;
                        ufxVar4 = l29.d;
                        i3 &= -7169;
                    }
                }
                ufx ufxVar9 = ufxVar3;
                ufx ufxVar10 = ufxVar4;
                wceVar.x();
                o7l o7lVarE2 = phw.e(l7l.b, 1.0f);
                idu iduVarA2 = hdu.a(new j42(4.0f, true, new b31((byte) 25)), jy9.l, wceVar, 6);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                int i9 = i3;
                vlf vlfVar2 = vlf.u;
                vlfVar2.I(cpyVar, null, null, ufxVar9, null, 0, 0, null, null, null, wceVar, (i9 & 14) | ((i9 << 3) & 7168), 0, 1014);
                vlfVar2.I(cpyVar2, null, null, ufxVar10, null, 0, 0, null, null, null, wceVar, ((i9 >> 3) & 14) | (i9 & 7168), 0, 1014);
                wceVar.w(true);
                ufxVar6 = ufxVar10;
                ufxVar5 = ufxVar9;
            } else {
                wceVar.w0();
                ufxVar5 = ufxVar3;
                ufxVar6 = ufxVar4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new n49((byte) 4, i, i2, cpyVar, cpyVar2, ufxVar5, ufxVar6);
            }
        }
        ufxVar3 = ufxVar;
        int i10 = i4 | i5;
        if ((i2 & 8) == 0) {
            ufxVar4 = ufxVar2;
            if (wceVar.h(ufxVar4)) {
            }
            i3 = i10 | i7;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if ((i2 & 4) != 0) {
                        mx8 mx8Var7 = zfx.a;
                        ufxVar3 = d29.d;
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        mx8 mx8Var8 = zfx.a;
                        ufxVar4 = l29.d;
                        i3 &= -7169;
                    }
                } else {
                    if ((i2 & 4) != 0) {
                        mx8 mx8Var9 = zfx.a;
                        ufxVar3 = d29.d;
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        mx8 mx8Var10 = zfx.a;
                        ufxVar4 = l29.d;
                        i3 &= -7169;
                    }
                }
                ufx ufxVar11 = ufxVar3;
                ufx ufxVar12 = ufxVar4;
                wceVar.x();
                o7l o7lVarE3 = phw.e(l7l.b, 1.0f);
                idu iduVarA3 = hdu.a(new j42(4.0f, true, new b31((byte) 25)), jy9.l, wceVar, 6);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarE3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA3, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                int i11 = i3;
                vlf vlfVar3 = vlf.u;
                vlfVar3.I(cpyVar, null, null, ufxVar11, null, 0, 0, null, null, null, wceVar, (i11 & 14) | ((i11 << 3) & 7168), 0, 1014);
                vlfVar3.I(cpyVar2, null, null, ufxVar12, null, 0, 0, null, null, null, wceVar, ((i11 >> 3) & 14) | (i11 & 7168), 0, 1014);
                wceVar.w(true);
                ufxVar6 = ufxVar12;
                ufxVar5 = ufxVar11;
            } else {
                wceVar.w0();
                ufxVar5 = ufxVar3;
                ufxVar6 = ufxVar4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new n49((byte) 4, i, i2, cpyVar, cpyVar2, ufxVar5, ufxVar6);
            }
        }
        ufxVar4 = ufxVar2;
        i3 = i10 | i7;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if ((i2 & 4) != 0) {
                    mx8 mx8Var11 = zfx.a;
                    ufxVar3 = d29.d;
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    mx8 mx8Var12 = zfx.a;
                    ufxVar4 = l29.d;
                    i3 &= -7169;
                }
            } else {
                if ((i2 & 4) != 0) {
                    mx8 mx8Var13 = zfx.a;
                    ufxVar3 = d29.d;
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    mx8 mx8Var14 = zfx.a;
                    ufxVar4 = l29.d;
                    i3 &= -7169;
                }
            }
            ufx ufxVar13 = ufxVar3;
            ufx ufxVar14 = ufxVar4;
            wceVar.x();
            o7l o7lVarE4 = phw.e(l7l.b, 1.0f);
            idu iduVarA4 = hdu.a(new j42(4.0f, true, new b31((byte) 25)), jy9.l, wceVar, 6);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarE4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA4, ik5.g);
            h7z.f(wceVar, q2qVarP4, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF4, ik5.d);
            int i12 = i3;
            vlf vlfVar4 = vlf.u;
            vlfVar4.I(cpyVar, null, null, ufxVar13, null, 0, 0, null, null, null, wceVar, (i12 & 14) | ((i12 << 3) & 7168), 0, 1014);
            vlfVar4.I(cpyVar2, null, null, ufxVar14, null, 0, 0, null, null, null, wceVar, ((i12 >> 3) & 14) | (i12 & 7168), 0, 1014);
            wceVar.w(true);
            ufxVar6 = ufxVar14;
            ufxVar5 = ufxVar13;
        } else {
            wceVar.w0();
            ufxVar5 = ufxVar3;
            ufxVar6 = ufxVar4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n49((byte) 4, i, i2, cpyVar, cpyVar2, ufxVar5, ufxVar6);
        }
    }

    public static final void n(String str, List list, Function1 function1, rk5 rk5Var, int i) {
        List list2;
        Object s1zVar;
        int i2;
        t1z t1zVar;
        vlf vlfVar = vlf.t;
        list.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2146675495);
        int i3 = i | (wceVar.h(list) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ozq ozqVar = (ozq) wceVar.n(l1z.a);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new t1z(str);
                wceVar.R0(objO0);
            }
            t1z t1zVar2 = (t1z) objO0;
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(ozqVar);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = (i4 == 32) | zJ;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                i2 = i4;
                s1zVar = new s1z(ozqVar, t1zVar2, list, null, (byte) 0);
                list2 = list;
                t1zVar = t1zVar2;
                wceVar.R0(s1zVar);
            } else {
                i2 = i4;
                list2 = list;
                s1zVar = objO1;
                t1zVar = t1zVar2;
            }
            isg.k(wceVar, unit, (Function2) s1zVar);
            t1z t1zVar3 = t1zVar;
            uhl uhlVarC0 = ut3.c0(new w8b(new nrv(ozqVar.b(t1zVar, ""), list2, (byte) 11), (byte) 3), list2, null, wceVar, i2, 2);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            idu iduVarA = hdu.a(new j42(8.0f, true, new b31((byte) 25)), jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            jy9 jy9Var = jy9.r;
            uvh uvhVar = new uvh(1.0f, true);
            apy apyVar = new apy(str);
            boolean zH = ((i3 & 896) == 256) | wceVar.h(uhlVarC0);
            Object objO3 = wceVar.o0();
            if (zH || objO3 == pk5Var) {
                objO3 = new p1z(function1, uhlVarC0, (byte) 0);
                wceVar.R0(objO3);
            }
            jy9Var.y(apyVar, null, (Function0) objO3, uvhVar, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
            ofj ofjVar = ofj.p;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new kmt(uhlVar, (byte) 24);
                wceVar.R0(objO4);
            }
            ofjVar.g(new l8g(R.drawable.ic_denali_settings), "Configure actions", b.c(l7lVar, false, null, null, (Function0) objO4, 15), null, null, wceVar, 48, 24);
            wceVar = wceVar;
            wceVar.w(true);
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(455021266);
                boolean zH2 = wceVar.h((List) uhlVarC0.getValue());
                Object objO5 = wceVar.o0();
                if (zH2 || objO5 == pk5Var) {
                    objO5 = androidx.compose.runtime.b.d((List) uhlVarC0.getValue(), vlfVar);
                    wceVar.R0(objO5);
                }
                uhl uhlVar2 = (uhl) objO5;
                ss4 ss4Var = ss4.i;
                boolean zJ2 = wceVar.j(ozqVar) | wceVar.h(uhlVar2);
                Object objO6 = wceVar.o0();
                if (zJ2 || objO6 == pk5Var) {
                    sxs sxsVar = new sxs(ozqVar, t1zVar3, uhlVar, uhlVar2, (byte) 9);
                    wceVar.R0(sxsVar);
                    objO6 = sxsVar;
                }
                ss4Var.c((Function0) objO6, null, null, szr.K(231848285, wceVar, new kjy(list2, uhlVar2, (byte) 2)), wceVar, 3072, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(456365705);
                wceVar.w(false);
            }
        } else {
            list2 = list;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(str, list2, function1, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:66:0x011a  */
    /* JADX WARN: Code duplicated, block: B:67:0x011e  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void o(apy apyVar, float f, or4 or4Var, float f2, Function1 function1, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar4;
        vuh vuhVar;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1897143658);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(apyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.e(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(or4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.e(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar.j(function1) ? 16384 : 8192;
        }
        int i4 = i2 & 32;
        if (i4 == 0) {
            if ((196608 & i) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                l7lVar = l7l.b;
                if (i4 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                o7l o7lVarE = phw.e(o7lVar4, 1.0f);
                idu iduVarA = hdu.a(al6.c, jy9.m, wceVar, 54);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                int i5 = i3;
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var4);
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                o7l o7lVar5 = o7lVar4;
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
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
                vlf.u.I(apyVar, phw.v(phw.e(l7lVar, 1.0f), 3), null, null, null, 0, 0, null, null, null, wceVar, (i5 & 14) | 48, 0, 1020);
                int i6 = i5 >> 3;
                elv.r.K(f, or4Var, ((int) ((Float.valueOf(or4Var.c).floatValue() - Float.valueOf(or4Var.b).floatValue()) / f2)) - 1, function1, phw.v(phw.e(l7lVar, 1.0f), 3), null, wceVar, (i6 & SyslogConstants.LOG_ALERT) | (i6 & 14) | 199680 | (i5 & 57344), 64);
                wceVar.w(true);
                wceVar.w(true);
                o7lVar3 = o7lVar5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new apk(apyVar, f, or4Var, f2, function1, o7lVar3, i, i2);
            }
        }
        i3 |= 196608;
        o7lVar2 = o7lVar;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            l7lVar = l7l.b;
            if (i4 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            o7l o7lVarE3 = phw.e(o7lVar4, 1.0f);
            idu iduVarA2 = hdu.a(al6.c, jy9.m, wceVar, 54);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarE3);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, iduVarA2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            int i7 = i3;
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF3, wa1Var8);
            o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
            o7l o7lVar6 = o7lVar4;
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarE4);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var5);
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            vlf.u.I(apyVar, phw.v(phw.e(l7lVar, 1.0f), 3), null, null, null, 0, 0, null, null, null, wceVar, (i7 & 14) | 48, 0, 1020);
            int i8 = i7 >> 3;
            elv.r.K(f, or4Var, ((int) ((Float.valueOf(or4Var.c).floatValue() - Float.valueOf(or4Var.b).floatValue()) / f2)) - 1, function1, phw.v(phw.e(l7lVar, 1.0f), 3), null, wceVar, (i8 & SyslogConstants.LOG_ALERT) | (i8 & 14) | 199680 | (i7 & 57344), 64);
            wceVar.w(true);
            wceVar.w(true);
            o7lVar3 = o7lVar6;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new apk(apyVar, f, or4Var, f2, function1, o7lVar3, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x0102  */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void p(apy apyVar, boolean z, Function1 function1, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean z2;
        Function1 function2;
        o7l o7lVar2;
        boolean z3;
        o7l o7lVar3;
        f6s f6sVarE;
        vuh vuhVar;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-515859796);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(apyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i3 |= wceVar.i(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            function2 = function1;
            i3 |= wceVar.j(function2) ? 256 : 128;
        } else {
            function2 = function1;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                if (i4 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                o7l o7lVarE = phw.e(o7lVar3, 1.0f);
                idu iduVarA = hdu.a(al6.c, jy9.m, wceVar, 54);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                vlf.u.I(apyVar, new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, i3 & 14, 0, 1020);
                wceVar = wceVar;
                evg.t.j(z2, function2, null, wceVar, (i3 >> 3) & 126, 4);
                wceVar.w(true);
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk3((Object) apyVar, z, function1, o7lVar3, i, i2, (byte) 9);
            }
        }
        i3 |= 3072;
        o7lVar2 = o7lVar;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            if (i4 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            o7l o7lVarE2 = phw.e(o7lVar3, 1.0f);
            idu iduVarA2 = hdu.a(al6.c, jy9.m, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            vlf.u.I(apyVar, new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, i3 & 14, 0, 1020);
            wceVar = wceVar;
            evg.t.j(z2, function2, null, wceVar, (i3 >> 3) & 126, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk3((Object) apyVar, z, function1, o7lVar3, i, i2, (byte) 9);
        }
    }

    public static final void q(mvz mvzVar, jvz jvzVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        Function0 function1;
        wce wceVar;
        o7l o7lVar2;
        l7l l7lVar;
        ka3 ka3Var;
        l7l l7lVar2;
        ka3 ka3Var2 = jy9.i;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-771044829);
        int i2 = i | (wceVar2.h(mvzVar) ? 4 : 2) | (wceVar2.j(jvzVar) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | 3072;
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean zF = Intrinsics.f(mvzVar, kvz.a);
            l7l l7lVar3 = l7l.b;
            if (zF) {
                wceVar2.F0(-711085746);
                bx9 bx9Var = biw.a;
                jy9.G.F(phw.d(phw.e(l7lVar3, 1.0f), 1.0f), y29.m, false, wceVar2, 0, 4);
                wceVar2.w(false);
                function1 = function0;
                l7lVar2 = l7lVar3;
                wceVar = wceVar2;
            } else {
                if (!(mvzVar instanceof lvz)) {
                    throw yjx.p(wceVar2, 2055271104, false);
                }
                wceVar2.F0(-710759440);
                o7l o7lVarC = b.c(hzg.i(phw.d(phw.e(l7lVar3, 1.0f), 1.0f), pwt.b(y29.m)), false, null, null, function0, 15);
                mx8 mx8Var = zfx.a;
                long jD = ry8.d.d(wceVar2);
                ejs ejsVar = bb20.k;
                o7l o7lVarN = yg8.n(o7lVarC, jD, ejsVar);
                ka3 ka3Var3 = jy9.c;
                mok mokVarC = rj3.c(ka3Var3, false);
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
                lvz lvzVar = (lvz) mvzVar;
                cpy cpyVar = lvzVar.a;
                thj.s(lvzVar.b, cpyVar.c(wceVar2, 0), phw.d(l7lVar3, 1.0f), z0v.o, szr.K(-124763989, wceVar2, new zf(jvzVar, (byte) 10)), z0v.p, null, null, null, null, wceVar2, 1794432, 0, 130952);
                ivz ivzVar = jvzVar.c;
                if (ivzVar == null) {
                    wceVar2.F0(-509907969);
                } else {
                    wceVar2.F0(-509907968);
                    a(ivzVar, true, null, wceVar2, 48, 4);
                }
                wceVar2.w(false);
                if (jvzVar.f == null) {
                    wceVar2.F0(-509810722);
                    wceVar2.w(false);
                    l7lVar = l7lVar3;
                } else {
                    wceVar2.F0(-509810721);
                    l7lVar = l7lVar3;
                    rj3.a(yg8.n(phw.d(l7lVar, 1.0f), x19.d.a(wceVar2, 0).a, ejsVar), wceVar2, 0);
                    wceVar2.w(false);
                }
                ivz ivzVar2 = jvzVar.d;
                fk3 fk3Var = fk3.a;
                if (ivzVar2 == null) {
                    wceVar2.F0(-509531288);
                    wceVar2.w(false);
                    ka3Var = ka3Var2;
                } else {
                    wceVar2.F0(-509531287);
                    ka3Var = ka3Var2;
                    a(ivzVar2, false, fk3Var.a(l7lVar, ka3Var), wceVar2, 48, 0);
                    wceVar2.w(false);
                }
                vlf vlfVar = vlf.u;
                yiy yiyVar = jvzVar.b;
                f29 f29Var = f29.d;
                o7l o7lVarA = fk3Var.a(l7lVar, ka3Var3);
                float f = y29.D;
                vlfVar.t(cpyVar, yiyVar, ut3.F0(o7lVarA, f), false, null, null, null, f29Var, null, null, 2, 2, null, 0, wceVar2, 0, 432, 26360);
                wceVar = wceVar2;
                l7lVar2 = l7lVar;
                function1 = function0;
                g(function1, jvzVar.e, ut3.F0(fk3Var.a(l7lVar2, ka3Var), f), wceVar, ((i2 >> 6) & 14) | 64);
                wceVar.w(true);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar2;
        } else {
            function1 = function0;
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cmz(mvzVar, jvzVar, function1, o7lVar2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void r(azz azzVar, boolean z, xyz xyzVar, jvz jvzVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        boolean z2;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objO0;
        azzVar.getClass();
        xyzVar.getClass();
        jvzVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1576254979);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(azzVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(xyzVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? wceVar.h(jvzVar) : wceVar.j(jvzVar) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i3 & 1, z2)) {
                if (i4 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                o7l o7lVarE = phw.e(o7lVar4, 1.0f);
                if ((i3 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z7 = z3 | z4;
                if ((i3 & 7168) != 2048 || ((i3 & 4096) != 0 && wceVar.j(jvzVar))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z7 | z5 | ((i3 & 896) == 256);
                objO0 = wceVar.o0();
                if (z6 || objO0 == qk5.a) {
                    objO0 = new zbv(azzVar, jvzVar, z, xyzVar);
                    wceVar.R0(objO0);
                }
                jq6.k(o7lVarE, (Function2) objO0, wceVar, 0, 0);
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new v73(azzVar, z, xyzVar, jvzVar, o7lVar3, i, i2);
            }
        }
        i3 |= 24576;
        o7lVar2 = o7lVar;
        if ((i3 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i3 & 1, z2)) {
            if (i4 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            o7l o7lVarE2 = phw.e(o7lVar4, 1.0f);
            if ((i3 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z8 = z3 | z4;
            if ((i3 & 7168) != 2048) {
                z5 = true;
            } else {
                z5 = true;
            }
            z6 = z8 | z5 | ((i3 & 896) == 256);
            objO0 = wceVar.o0();
            if (z6) {
                objO0 = new zbv(azzVar, jvzVar, z, xyzVar);
                wceVar.R0(objO0);
            } else {
                objO0 = new zbv(azzVar, jvzVar, z, xyzVar);
                wceVar.R0(objO0);
            }
            jq6.k(o7lVarE2, (Function2) objO0, wceVar, 0, 0);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v73(azzVar, z, xyzVar, jvzVar, o7lVar3, i, i2);
        }
    }

    public static final void s(azz azzVar, boolean z, xyz xyzVar, oxz oxzVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        o7l o7lVar3;
        jvz jvzVar;
        azzVar.getClass();
        xyzVar.getClass();
        oxzVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(3549041);
        int i4 = (wceVar.h(azzVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar.h(xyzVar) ? 256 : 128;
        }
        int i5 = i4 | (wceVar.h(oxzVar) ? 2048 : 1024);
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 = i5 | 24576;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i5 | (wceVar.h(o7lVar2) ? 16384 : 8192);
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            o7l o7lVar4 = i6 != 0 ? l7l.b : o7lVar2;
            if ((oxzVar instanceof jxz) || (oxzVar instanceof nxz)) {
                jvzVar = new jvz(0.72507554f, viy.Size150, new ivz(56.0f, 0.6f, 0.0f), new ivz(64.0f, 0.6f, 0.0f), y7g.b, null);
            } else {
                if (!oxzVar.equals(gxz.a)) {
                    k530.a();
                    return;
                }
                jvzVar = new jvz(1.0f, riy.Size200, new ivz(72.0f, 0.5f, 0.33333334f), null, x7g.b, null);
            }
            r(azzVar, z, xyzVar, jvzVar, o7lVar4, wceVar, (i3 & 1022) | 4096 | (i3 & 57344), 0);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new abb(azzVar, z, xyzVar, oxzVar, o7lVar3, i, i2);
        }
    }

    public static final void t(String str, float f, o7l o7lVar, rk5 rk5Var, int i) {
        String str2;
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-586130657);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (wceVar2.h(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.e(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(str2);
            zfx.b.getClass();
            wceVar = wceVar2;
            vlfVar.I(apyVarF, ut3.H0(ut3.J0(o7lVar, 0.0f, y29.G, 0.0f, 0.0f, 13), f, 0.0f, 2), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p4q(str2, f, o7lVar, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:106:0x0227  */
    /* JADX WARN: Code duplicated, block: B:107:0x023d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0268  */
    /* JADX WARN: Code duplicated, block: B:111:0x026a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0273  */
    /* JADX WARN: Code duplicated, block: B:117:0x029a  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x010d  */
    /* JADX WARN: Code duplicated, block: B:67:0x010f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0118  */
    /* JADX WARN: Code duplicated, block: B:74:0x0150  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162  */
    /* JADX WARN: Code duplicated, block: B:77:0x0164  */
    /* JADX WARN: Code duplicated, block: B:81:0x016d  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e3  */
    public static final void u(hm00 hm00Var, hoz hozVar, float f, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        float f2;
        f6s f6sVarE;
        int i4;
        boolean z4;
        Object zwzVar;
        vuh vuhVar;
        int i5;
        em00 em00Var;
        boolean z5;
        Object objO0;
        boolean z6;
        int i6;
        boolean z7;
        em00 em00Var2;
        l7l l7lVar;
        int i7;
        dm00 dm00Var;
        boolean z8;
        int i8;
        Object ylxVar;
        int i9;
        boolean z9;
        boolean z10;
        String str;
        boolean z11;
        Object objO1;
        boolean z12;
        Object ylxVar2;
        ia3 ia3Var = jy9.p;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1085662161);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(hm00Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(hozVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        int i10 = i2 & 16;
        if (i10 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i3 |= wceVar.i(z2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                if (i10 != 0) {
                    z2 = false;
                }
                i4 = i3 & SyslogConstants.LOG_ALERT;
                if (i4 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                Object objO2 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (!z4 || objO2 == pk5Var) {
                    zwzVar = new zwz(0, hozVar, hoz.class, "onViewed", "onViewed()V", 0, (byte) 23);
                    wceVar.R0(zwzVar);
                } else {
                    zwzVar = objO2;
                }
                o7l o7lVarC = oy2.C(o7lVar, null, (Function0) ((dfh) zwzVar));
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarC);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                i5 = i3;
                em00 em00Var3 = hm00Var.d;
                em00Var = hm00Var.d;
                if (i4 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO0 = wceVar.o0();
                if (z5 || objO0 == pk5Var) {
                    ylx ylxVar3 = new ylx(1, hozVar, hoz.class, "onGranularitySelected", "onGranularitySelected(Lcom/qazaqtour/trails/ui/visitations/TrailVisitationsViewState$Granularity;)V", 0, (byte) 24);
                    wceVar.R0(ylxVar3);
                    objO0 = ylxVar3;
                }
                boolean z13 = z2;
                z6 = false;
                i6 = i4;
                z7 = true;
                nat.y(em00Var3, (Function1) ((dfh) objO0), f, hm00Var.b, z13, wceVar, 58240 & i5);
                wceVar = wceVar;
                em00Var2 = em00.Day;
                l7lVar = l7l.b;
                if (em00Var == em00Var2) {
                    wceVar.F0(1781915689);
                    le8 le8Var = hm00Var.e;
                    cso csoVarM = ut3.M(2, f, 0.0f);
                    if (i6 == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    Object objO3 = wceVar.o0();
                    if (!z12 || objO3 == pk5Var) {
                        ylxVar2 = new ylx(1, hozVar, hoz.class, "onDaySelected", "onDaySelected(I)V", 0, (byte) 25);
                        wceVar.R0(ylxVar2);
                    } else {
                        ylxVar2 = objO3;
                    }
                    zfx.b.getClass();
                    i6 = i6;
                    z6 = false;
                    z7 = true;
                    mwr.g(le8Var, csoVarM, (Function1) ((dfh) ylxVar2), phw.e(ut3.J0(l7lVar, 0.0f, y29.G, 0.0f, 0.0f, 13), 1.0f), wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1782273181);
                    wceVar.w(false);
                }
                i7 = gm00.a[em00Var.ordinal()];
                if (i7 != z7) {
                    dm00Var = hm00Var.f;
                } else {
                    if (i7 == 2) {
                        k530.a();
                        return;
                    }
                    dm00Var = hm00Var.g;
                }
                dm00 dm00Var2 = dm00Var;
                if (i6 == 32) {
                    z8 = z7;
                } else {
                    z8 = z6;
                }
                Object objO4 = wceVar.o0();
                if (!z8 || objO4 == pk5Var) {
                    i8 = i6;
                    ylxVar = new ylx(1, hozVar, hoz.class, "onBarSelected", "onBarSelected(I)V", 0, (byte) 26);
                    wceVar.R0(ylxVar);
                } else {
                    int i11 = i6;
                    ylxVar = objO4;
                    i8 = i11;
                }
                i9 = i8;
                z9 = z6;
                z10 = z7;
                iyi.k(em00Var, dm00Var2, (Function1) ((dfh) ylxVar), f, wceVar, (i5 << 3) & 7168);
                f2 = f;
                str = hm00Var.h;
                if (StringsKt.T(str)) {
                    wceVar.F0(1782847549);
                    wceVar.w(z9);
                } else {
                    wceVar.F0(1782626519);
                    t(str, f2, new e0g(ia3Var), wceVar, (i5 >> 3) & SyslogConstants.LOG_ALERT);
                    wceVar.w(z9);
                }
                zfx.b.getClass();
                o7l o7lVarD = ut3.J0(l7lVar, 0.0f, y29.G, 0.0f, 0.0f, 13).d(new e0g(ia3Var));
                wl00 wl00Var = hm00Var.c;
                if (i9 == 32) {
                    z11 = z10;
                } else {
                    z11 = z9;
                }
                objO1 = wceVar.o0();
                if (z11 || objO1 == pk5Var) {
                    zwz zwzVar2 = new zwz(0, hozVar, hoz.class, "onShowOnMapClick", "onShowOnMapClick()V", 0, (byte) 24);
                    wceVar.R0(zwzVar2);
                    objO1 = zwzVar2;
                }
                z2 = z13;
                swi.o(wl00Var, (Function0) ((dfh) objO1), o7lVarD, z2, wceVar, (i5 >> 3) & 7168);
                wceVar.w(z10);
            } else {
                f2 = f;
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new vhz(hm00Var, hozVar, f2, o7lVar, z2, i, i2);
            }
        }
        i3 |= 24576;
        z2 = z;
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            if (i10 != 0) {
                z2 = false;
            }
            i4 = i3 & SyslogConstants.LOG_ALERT;
            if (i4 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            Object objO5 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z4) {
                zwzVar = new zwz(0, hozVar, hoz.class, "onViewed", "onViewed()V", 0, (byte) 23);
                wceVar.R0(zwzVar);
            } else {
                zwzVar = new zwz(0, hozVar, hoz.class, "onViewed", "onViewed()V", 0, (byte) 23);
                wceVar.R0(zwzVar);
            }
            o7l o7lVarC2 = oy2.C(o7lVar, null, (Function0) ((dfh) zwzVar));
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            i5 = i3;
            em00 em00Var4 = hm00Var.d;
            em00Var = hm00Var.d;
            if (i4 == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            objO0 = wceVar.o0();
            if (z5) {
                ylx ylxVar4 = new ylx(1, hozVar, hoz.class, "onGranularitySelected", "onGranularitySelected(Lcom/qazaqtour/trails/ui/visitations/TrailVisitationsViewState$Granularity;)V", 0, (byte) 24);
                wceVar.R0(ylxVar4);
                objO0 = ylxVar4;
            } else {
                ylx ylxVar5 = new ylx(1, hozVar, hoz.class, "onGranularitySelected", "onGranularitySelected(Lcom/qazaqtour/trails/ui/visitations/TrailVisitationsViewState$Granularity;)V", 0, (byte) 24);
                wceVar.R0(ylxVar5);
                objO0 = ylxVar5;
            }
            boolean z14 = z2;
            z6 = false;
            i6 = i4;
            z7 = true;
            nat.y(em00Var4, (Function1) ((dfh) objO0), f, hm00Var.b, z14, wceVar, 58240 & i5);
            wceVar = wceVar;
            em00Var2 = em00.Day;
            l7lVar = l7l.b;
            if (em00Var == em00Var2) {
                wceVar.F0(1781915689);
                le8 le8Var2 = hm00Var.e;
                cso csoVarM2 = ut3.M(2, f, 0.0f);
                if (i6 == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                Object objO6 = wceVar.o0();
                if (z12) {
                    ylxVar2 = new ylx(1, hozVar, hoz.class, "onDaySelected", "onDaySelected(I)V", 0, (byte) 25);
                    wceVar.R0(ylxVar2);
                } else {
                    ylxVar2 = new ylx(1, hozVar, hoz.class, "onDaySelected", "onDaySelected(I)V", 0, (byte) 25);
                    wceVar.R0(ylxVar2);
                }
                zfx.b.getClass();
                i6 = i6;
                z6 = false;
                z7 = true;
                mwr.g(le8Var2, csoVarM2, (Function1) ((dfh) ylxVar2), phw.e(ut3.J0(l7lVar, 0.0f, y29.G, 0.0f, 0.0f, 13), 1.0f), wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1782273181);
                wceVar.w(false);
            }
            i7 = gm00.a[em00Var.ordinal()];
            if (i7 != z7) {
                dm00Var = hm00Var.f;
            } else {
                if (i7 == 2) {
                    k530.a();
                    return;
                }
                dm00Var = hm00Var.g;
            }
            dm00 dm00Var3 = dm00Var;
            if (i6 == 32) {
                z8 = z7;
            } else {
                z8 = z6;
            }
            Object objO7 = wceVar.o0();
            if (z8) {
                i8 = i6;
                ylxVar = new ylx(1, hozVar, hoz.class, "onBarSelected", "onBarSelected(I)V", 0, (byte) 26);
                wceVar.R0(ylxVar);
            } else {
                i8 = i6;
                ylxVar = new ylx(1, hozVar, hoz.class, "onBarSelected", "onBarSelected(I)V", 0, (byte) 26);
                wceVar.R0(ylxVar);
            }
            i9 = i8;
            z9 = z6;
            z10 = z7;
            iyi.k(em00Var, dm00Var3, (Function1) ((dfh) ylxVar), f, wceVar, (i5 << 3) & 7168);
            f2 = f;
            str = hm00Var.h;
            if (StringsKt.T(str)) {
                wceVar.F0(1782626519);
                t(str, f2, new e0g(ia3Var), wceVar, (i5 >> 3) & SyslogConstants.LOG_ALERT);
                wceVar.w(z9);
            } else {
                wceVar.F0(1782847549);
                wceVar.w(z9);
            }
            zfx.b.getClass();
            o7l o7lVarD2 = ut3.J0(l7lVar, 0.0f, y29.G, 0.0f, 0.0f, 13).d(new e0g(ia3Var));
            wl00 wl00Var2 = hm00Var.c;
            if (i9 == 32) {
                z11 = z10;
            } else {
                z11 = z9;
            }
            objO1 = wceVar.o0();
            if (z11) {
                zwz zwzVar3 = new zwz(0, hozVar, hoz.class, "onShowOnMapClick", "onShowOnMapClick()V", 0, (byte) 24);
                wceVar.R0(zwzVar3);
                objO1 = zwzVar3;
            } else {
                zwz zwzVar4 = new zwz(0, hozVar, hoz.class, "onShowOnMapClick", "onShowOnMapClick()V", 0, (byte) 24);
                wceVar.R0(zwzVar4);
                objO1 = zwzVar4;
            }
            z2 = z14;
            swi.o(wl00Var2, (Function0) ((dfh) objO1), o7lVarD2, z2, wceVar, (i5 >> 3) & 7168);
            wceVar.w(z10);
        } else {
            f2 = f;
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vhz(hm00Var, hozVar, f2, o7lVar, z2, i, i2);
        }
    }

    public static final void v(final jm00 jm00Var, final hoz hozVar, final o7l o7lVar, final float f, final oxz oxzVar, rk5 rk5Var, final int i) {
        boolean z;
        jm00Var.getClass();
        hozVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1797196064);
        int i2 = (wceVar.h(jm00Var) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 256 : 128) | (wceVar.e(f) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? wceVar.h(oxzVar) : wceVar.j(oxzVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            if (jm00Var instanceof fm00) {
                wceVar.F0(528575684);
                wceVar.w(false);
            } else if (jm00Var instanceof im00) {
                wceVar.F0(-793945509);
                i1r i1rVar = ((im00) jm00Var).b;
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    zwz zwzVar = new zwz(0, hozVar, hoz.class, "onShowMoreClick", "onShowMoreClick()V", 0, (byte) 25);
                    wceVar.R0(zwzVar);
                    objO0 = zwzVar;
                }
                dfh dfhVar = (dfh) objO0;
                o7l o7lVarE = phw.e(o7lVar, 1.0f);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    zwz zwzVar2 = new zwz(0, hozVar, hoz.class, "onPreviewViewed", "onPreviewViewed()V", 0, (byte) 26);
                    wceVar.R0(zwzVar2);
                    objO1 = zwzVar2;
                }
                rzi.u(i1rVar, (Function0) dfhVar, oy2.C(o7lVarE, null, (Function0) ((dfh) objO1)), f, wceVar, i2 & 7168);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                if (!(jm00Var instanceof hm00)) {
                    throw yjx.p(wceVar, 528575310, false);
                }
                wceVar.F0(528593284);
                if (oxzVar instanceof jxz) {
                    wceVar.F0(-793293021);
                    bx9 bx9Var = t94.a;
                    ss4 ss4Var = ss4.f;
                    mx8 mx8Var = zfx.a;
                    ss4Var.g(new pa4(ry8.d), phw.e(ut3.H0(o7lVar, f, 0.0f, 2), 1.0f), na4.NoPaddingXl, oa4.Ghost, null, null, szr.K(-1636862995, wceVar, new x9w(jm00Var, hozVar, HttpConstants.CR)), wceVar, 12586368, SyslogConstants.LOG_ALERT);
                    wceVar.w(false);
                    z = false;
                } else {
                    wceVar.F0(-792594219);
                    int i3 = i2;
                    z = false;
                    u((hm00) jm00Var, hozVar, f, o7lVar, false, wceVar, ((i3 << 3) & 7168) | (i3 & 126) | ((i3 >> 3) & 896), 16);
                    wceVar.w(false);
                }
                wceVar.w(z);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: yl00
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    syi.v(jm00Var, hozVar, o7lVar, f, oxzVar, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void w(final int i, rk5 rk5Var, final Function0 function0, final Function0 function1, final boolean z) {
        int i2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2029186016);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ss4.i.e(new bpy(R.string.live_share_turn_off_live_share_title), null, new bpy(R.string.live_share_turn_off_live_share_description), nh60.d, szr.K(714884894, wceVar, new cq5(function0, z, (byte) 10)), szr.K(409250365, wceVar, new fgp(function1, (byte) 28)), null, null, null, null, wceVar, 224256, 0, 962);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: i210
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    syi.w(p45.i0(i | 1), (rk5) obj, function0, function1, z);
                    return Unit.a;
                }
            };
        }
    }

    public static final void x(i1r i1rVar, rk5 rk5Var, int i) {
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(247967252);
        int i2 = i | (wceVar.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            if (i1rVar != null) {
                wceVar.F0(-151252189);
                o7l o7lVarH0 = ut3.H0(l7lVar, 8.0f, 0.0f, 2);
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                vlfVar.I(new apy("User Subscription Tier:"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                e78.d(wceVar, phw.r(l7lVar, 8.0f));
                i1r.Companion.getClass();
                h1r.a(i1rVar).e(k1r.Large, wceVar, 6);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar.F0(-150770015);
                vlfVar.I(new apy("User Subscription Tier: Free"), ut3.H0(l7lVar, 8.0f, 0.0f, 2), null, null, null, 0, 0, null, null, null, wceVar, 48, 0, 1020);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nce(i1rVar, i, (byte) 4);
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
    public static final void y(wm10 wm10Var, o7l o7lVar, rk5 rk5Var, int i) {
        wm10Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1168369700);
        int i2 = (wceVar.h(wm10Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            jy9 jy9Var = al6.f;
            byte b2 = 3;
            o7l o7lVarV = phw.v(o7lVar, 3);
            idu iduVarA = hdu.a(jy9Var, jy9.l, wceVar, 6);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            voy voyVar = wm10Var.a;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            boolean zJ = wceVar.j(context);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new k2k(context, b2);
                wceVar.R0(objO0);
            }
            vlfVar.z(voyVar, uiyVar, null, o29Var, null, 0, 0, (Function2) objO0, null, null, wceVar, 48, 1908);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(wm10Var, o7lVar, i, (byte) 27);
        }
    }

    public static String z(Context context) {
        context.getClass();
        boolean zBooleanValue = false;
        j52 j52Var = new j52(0);
        boolean z = szr.n(context, "android.permission.CAMERA") == 0;
        if (z) {
            j52Var = new j52(0);
            try {
                CameraManager cameraManager = (CameraManager) context.getApplicationContext().getSystemService("camera");
                if (cameraManager != null) {
                    String[] cameraIdList = cameraManager.getCameraIdList();
                    cameraIdList.getClass();
                    if (cameraIdList.length != 0) {
                        CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(cameraIdList[0]);
                        cameraCharacteristics.getClass();
                        j52 j52Var2 = new j52(0);
                        j52Var2.put("name", (String) cameraCharacteristics.get(CameraCharacteristics.INFO_VERSION));
                        Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        }
                        j52Var2.put("flash", String.valueOf(zBooleanValue));
                        j52Var = j52Var2;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return String.format(Locale.getDefault(), "{\"auth\":\"%s\", \"info\":\"%s\"}", Boolean.valueOf(z), j52Var);
    }
}
