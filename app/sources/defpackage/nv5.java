package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import com.qazaqtour.qazaqtour.util.debugdrawer.ToolboxActivity;
import com.qazaqtour.infra.auth.qazaqtour.usecase.AuthRepositoryUseCase$AuthRequestNotSuccessful;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeActivity;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nv5 implements bwf, m3w, rwc, rat, e710, dpk, x0p {
    public static t5b A(x3b x3bVar, cd20 cd20Var, String str) {
        x3bVar.getClass();
        str.getClass();
        o5b o5bVar = new o5b(p(x3bVar), x3bVar.a);
        String strP = p(x3bVar);
        List listB = x3bVar.b();
        ArrayList arrayList = new ArrayList(jz4.q(10, listB));
        Iterator it = listB.iterator();
        while (true) {
            String key = null;
            if (!it.hasNext()) {
                break;
            }
            cd20 cd20Var2 = (cd20) it.next();
            String key2 = cd20Var2.getKey();
            String key3 = cd20Var2.getKey();
            if (cd20Var != null) {
                key = cd20Var.getKey();
            }
            arrayList.add(new p5b(key2, Intrinsics.f(key3, key), (String) null, (bah) null, false, 60));
        }
        ArrayList arrayListS0 = CollectionsKt.s0(arrayList, a.c(new p5b("Remote", cd20Var == null, str, (bah) null, false, 56)));
        String key4 = null;
        q5b q5bVar = new q5b(x3bVar);
        boolean z = cd20Var != null;
        if (cd20Var != null) {
            key4 = cd20Var.getKey();
        }
        return new t5b(o5bVar, z, strP, arrayListS0, q5bVar, key4, 32);
    }

    public static void B(Context context, g3z g3zVar) {
        context.getClass();
        g3zVar.getClass();
        int i = ToolboxActivity.t;
        Intent intent = new Intent(context, (Class<?>) ToolboxActivity.class);
        intent.setFlags(268435456);
        t8h t8hVar = u8h.d;
        t8hVar.getClass();
        intent.putExtra("ToolboxActivity:destination", t8hVar.c(g3z.Companion.serializer(), g3zVar));
        context.startActivity(intent);
    }

    public static boolean C(Throwable th) {
        AuthRepositoryUseCase$AuthRequestNotSuccessful authRepositoryUseCase$AuthRequestNotSuccessful = th instanceof AuthRepositoryUseCase$AuthRequestNotSuccessful ? (AuthRepositoryUseCase$AuthRequestNotSuccessful) th : null;
        return (authRepositoryUseCase$AuthRequestNotSuccessful != null && authRepositoryUseCase$AuthRequestNotSuccessful.d) || i(vbh.Y(new String[0]), th.getMessage());
    }

    public static int D() {
        int i = g69.d;
        g69.d = i << 1;
        return i;
    }

    public static boolean i(vkf vkfVar, String str) {
        boolean z;
        Set<Map.Entry> setEntrySet = vkfVar.n().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            String lowerCase = ((String) entry.getKey()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add((List) entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), jz4.r((List) entry2.getValue()));
        }
        Iterable iterable = (List) linkedHashMap2.get("x-datadome");
        if (iterable == null) {
            iterable = y9a.b;
        }
        Iterable iterable2 = iterable;
        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
            Iterator it = iterable2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                String str2 = (String) it.next();
                if (!StringsKt.T(str2) && !str2.equalsIgnoreCase("protected")) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (str == null) {
            str = "";
        }
        return z || linkedHashMap2.containsKey("x-dd-b") || StringsKt.L(str, "datadome", true) || StringsKt.L(str, "captcha-delivery.com", true);
    }

    public static AuthRepositoryUseCase$AuthRequestNotSuccessful l(lbt lbtVar) {
        pbt pbtVar = lbtVar.c;
        kbt kbtVar = lbtVar.a;
        String strString = pbtVar != null ? pbtVar.string() : null;
        return new AuthRepositoryUseCase$AuthRequestNotSuccessful(Integer.valueOf(kbtVar.e), strString, i(kbtVar.g, strString));
    }

    public static ajl n(Map map, pjl pjlVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((pjl) entry.getValue()) == pjlVar) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (ajl) CollectionsKt.T(linkedHashMap.keySet());
    }

    public static int o() {
        return g69.l;
    }

    public static String p(x3b x3bVar) {
        x3bVar.getClass();
        String str = x3bVar.g;
        return str == null ? CollectionsKt.b0(StringsKt__StringsKt.split$default(c.q(c.q(x3bVar.a, "_", ServerSentEventKt.SPACE, false), "-", ServerSentEventKt.SPACE, false), new String[]{ServerSentEventKt.SPACE}, false, 0, 6, null), ServerSentEventKt.SPACE, null, null, new m1e((byte) 15), 30) : str;
    }

    public static int s() {
        return g69.i;
    }

    public static Intent t(Context context, nnx nnxVar) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) PlusWelcomeActivity.class);
        if (nnxVar != null) {
            intent.putExtra("extra_tier_for_deferred_sync", nnxVar.getSerializedName());
        }
        return intent;
    }

    public static int u() {
        return g69.e;
    }

    public static int v() {
        return g69.h;
    }

    public static int w() {
        return g69.f;
    }

    public static int x() {
        return g69.g;
    }

    public static int y() {
        return g69.j;
    }

    public static boolean z(Map map, pjl pjlVar) {
        Collection collectionValues = map.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((pjl) it.next()) == pjlVar) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.rwc
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.dpk
    public long b() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.dpk
    public long c() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.rwc
    public void close(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    @Override // defpackage.bwf
    public gpp d(yvf yvfVar, uvf uvfVar) {
        return new awf(yvfVar, uvfVar);
    }

    @Override // defpackage.bwf
    public gpp e() {
        return new awf(yvf.m, null);
    }

    @Override // defpackage.m3w
    public void f(Uri uri, hi6 hi6Var, Context context, String str) {
        uri.getClass();
        hi6Var.getClass();
        context.getClass();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(hi6Var.getMimeType());
        intent.putExtra("android.intent.extra.STREAM", uri);
        if (str != null) {
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        intent.setPackage("com.facebook.katana");
        context.startActivity(Intent.createChooser(intent, null));
    }

    public Object g(Object obj) throws ImageCaptureException {
        u0b u0bVar;
        lu2 lu2Var = (lu2) obj;
        icg icgVar = lu2Var.b;
        ubr ubrVar = lu2Var.a;
        if (khg.u0(icgVar.getFormat())) {
            try {
                t0b t0bVar = u0b.b;
                ByteBuffer byteBufferH = icgVar.k0()[0].h();
                byteBufferH.rewind();
                byte[] bArr = new byte[byteBufferH.capacity()];
                byteBufferH.get(bArr);
                u0bVar = new u0b(new k1b(new ByteArrayInputStream(bArr)));
                icgVar.k0()[0].h().rewind();
            } catch (IOException e) {
                throw new ImageCaptureException("Failed to extract EXIF data.", e);
            }
        } else {
            u0bVar = null;
        }
        if (((ImageCaptureRotationOptionQuirk) jb9.a.d(ImageCaptureRotationOptionQuirk.class)) != null) {
            er2 er2Var = y74.i;
        } else if (khg.u0(icgVar.getFormat())) {
            oo3.C(u0bVar, "JPEG image must have exif.");
            Size size = new Size(icgVar.getWidth(), icgVar.d());
            int iA = ubrVar.d - u0bVar.a();
            Size size2 = io00.c(io00.i(iA)) ? new Size(size.getHeight(), size.getWidth()) : size;
            Matrix matrixA = io00.a(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, size2.getWidth(), size2.getHeight()), iA, false);
            RectF rectF = new RectF(ubrVar.c);
            matrixA.mapRect(rectF);
            rectF.sort();
            Rect rect = new Rect();
            rectF.round(rect);
            int iA2 = u0bVar.a();
            Matrix matrix = new Matrix(ubrVar.f);
            matrix.postConcat(matrixA);
            b24 a0tVar = icgVar.S0() instanceof c24 ? ((c24) icgVar.S0()).a : new a0t();
            icgVar.getFormat();
            return new hu2(icgVar, u0bVar, icgVar.getFormat(), size2, rect, iA2, matrix, a0tVar);
        }
        Rect rect2 = ubrVar.c;
        int i = ubrVar.d;
        Matrix matrix2 = ubrVar.f;
        b24 a0tVar2 = icgVar.S0() instanceof c24 ? ((c24) icgVar.S0()).a : new a0t();
        Size size3 = new Size(icgVar.getWidth(), icgVar.d());
        if (khg.u0(icgVar.getFormat())) {
            oo3.C(u0bVar, "JPEG image must have Exif.");
        }
        return new hu2(icgVar, u0bVar, icgVar.getFormat(), size3, rect2, i, matrix2, a0tVar2);
    }

    @Override // defpackage.rwc
    public Object h(File file) {
        return new FileInputStream(file);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0088, code lost:
    
        if (r7 == r9) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [n3d] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(defpackage.n3d r8, defpackage.yk6 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.jsg
            if (r0 == 0) goto L13
            r0 = r9
            jsg r0 = (defpackage.jsg) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            jsg r0 = new jsg
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r7 = r0.i
            vo6 r9 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r0.k
            java.lang.String r2 = ""
            java.lang.String r3 = "InstallationId"
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L46
            if (r1 == r5) goto L3c
            if (r1 != r4) goto L35
            java.lang.Object r8 = r0.h
            java.lang.String r8 = (java.lang.String) r8
            defpackage.hzg.W(r7)     // Catch: java.lang.Exception -> L32
            goto L8b
        L32:
            r7 = move-exception
            goto L92
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L3c:
            java.lang.Object r8 = r0.h
            n3d r8 = (defpackage.n3d) r8
            defpackage.hzg.W(r7)     // Catch: java.lang.Exception -> L44
            goto L61
        L44:
            r7 = move-exception
            goto L70
        L46:
            defpackage.hzg.W(r7)
            r7 = r8
            m3d r7 = (defpackage.m3d) r7     // Catch: java.lang.Exception -> L44
            w470 r8 = r7.d()     // Catch: java.lang.Exception -> L44
            r8.getClass()     // Catch: java.lang.Exception -> L6c
            r0.h = r7     // Catch: java.lang.Exception -> L6c
            r0.k = r5     // Catch: java.lang.Exception -> L6c
            java.lang.Object r8 = defpackage.yg8.k(r8, r0)     // Catch: java.lang.Exception -> L6c
            if (r8 != r9) goto L5e
            goto L8a
        L5e:
            r6 = r8
            r8 = r7
            r7 = r6
        L61:
            rt2 r7 = (defpackage.rt2) r7     // Catch: java.lang.Exception -> L44
            java.lang.String r7 = r7.a     // Catch: java.lang.Exception -> L44
            r7.getClass()     // Catch: java.lang.Exception -> L44
            r6 = r8
            r8 = r7
            r7 = r6
            goto L77
        L6c:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L70:
            java.lang.String r1 = "Error getting authentication token."
            android.util.Log.w(r3, r1, r7)
            r7 = r8
            r8 = r2
        L77:
            m3d r7 = (defpackage.m3d) r7     // Catch: java.lang.Exception -> L32
            w470 r7 = r7.c()     // Catch: java.lang.Exception -> L32
            r7.getClass()     // Catch: java.lang.Exception -> L32
            r0.h = r8     // Catch: java.lang.Exception -> L32
            r0.k = r4     // Catch: java.lang.Exception -> L32
            java.lang.Object r7 = defpackage.yg8.k(r7, r0)     // Catch: java.lang.Exception -> L32
            if (r7 != r9) goto L8b
        L8a:
            return r9
        L8b:
            r7.getClass()     // Catch: java.lang.Exception -> L32
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L32
            r2 = r7
            goto L97
        L92:
            java.lang.String r9 = "Error getting Firebase installation id ."
            android.util.Log.w(r3, r9, r7)
        L97:
            ksg r7 = new ksg
            r7.<init>(r2, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv5.j(n3d, yk6):java.lang.Object");
    }

    @Override // defpackage.rat
    public oaa k(bbo bboVar) {
        return oaa.SOURCE;
    }

    @Override // defpackage.m3w
    public String m() {
        return "com.facebook.katana";
    }

    @Override // defpackage.dpk
    public boolean next() {
        return false;
    }

    @Override // defpackage.uaa
    public boolean q(Object obj, File file, bbo bboVar) throws Throwable {
        try {
            hr3.d(((uze) ((oze) ((iat) obj).get()).b.b).a.d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }

    @Override // defpackage.e710
    public d710 r(ue3 ue3Var, Object obj) {
        het hetVar = (het) obj;
        ue3Var.getClass();
        hetVar.getClass();
        vq10 vq10Var = hetVar.c.m;
        return ue3Var.b(vq10Var != null ? vq10Var.a : 0L) ? b710.a : c710.a;
    }
}
