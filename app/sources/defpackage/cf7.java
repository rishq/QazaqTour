package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import androidx.media3.common.ParserException;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.model.MapIdentifier;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cf7 implements d550 {
    public boolean b;
    public final Object c;
    public Object d;
    public final Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public cf7(String str, d5a d5aVar, boolean z, boolean z2, paz pazVar, s9j s9jVar, qi6 qi6Var, Long l, suw suwVar, y8o y8oVar, int i) {
        s9jVar = (i & 32) != 0 ? pvw.a : s9jVar;
        qi6Var = (i & 64) != 0 ? null : qi6Var;
        l = (i & 128) != 0 ? null : l;
        suwVar = (i & 256) != 0 ? null : suwVar;
        d5aVar.getClass();
        pazVar.getClass();
        s9jVar.getClass();
        y8oVar.getClass();
        this.b = z;
        this.c = pazVar;
        this.d = s9jVar;
        this.e = l;
        this.f = suwVar;
        this.g = y8oVar;
        this.h = qi6Var == null ? y8oVar.getContext().root() : qi6Var;
        if (z) {
            Set set = v6a.a;
            str = "emb-".concat(str);
        }
        this.i = str;
        ArrayList arrayListL = iz4.l(d5aVar);
        this.j = arrayListL;
        if (z2) {
            arrayListL.add(mp1.c);
        }
    }

    public static boolean b(List list, ed7 ed7Var) {
        List<ed7> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (ed7 ed7Var2 : list2) {
            if (!Intrinsics.f(ed7Var2, ed7Var)) {
                qc7 qc7Var = ed7Var2 instanceof qc7 ? (qc7) ed7Var2 : null;
                if (qc7Var == null || !b(qc7Var.b, ed7Var)) {
                }
            }
            return true;
        }
        return false;
    }

    public static void o(String str, String str2, HashMap map) throws ParserException {
        if (!map.containsKey(str) || str2.equals(map.get(str))) {
            map.put(str, str2);
            return;
        }
        throw ParserException.b("The group ID " + str + " is associated with more than one pathway from variants");
    }

    public void a(String str) {
        str.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.j) {
            if (!this.b) {
                y.e((String) this.c, "Download call already in progress.  Skipping");
                return;
            }
            byte b = 0;
            this.b = false;
            Unit unit = Unit.a;
            gnk gnkVarE = new tmk(new api((syj) this.e, HttpConstants.CR)).e(tvu.a);
            gif gifVar = tvu.e;
            cn1.d0(gifVar, "scheduler is null");
            new gnk(gnkVarE, gifVar, b).b(new b7s(new mdw(this, str, jCurrentTimeMillis), (byte) 25), new b7s(new usy(this, (byte) 1), (byte) 26), cn1.e);
        }
    }

    public sfg c(List list, HashMap map) throws ParserException {
        String str;
        cf7 cf7Var;
        boolean z = this.b;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        int i = 0;
        while (i < list.size()) {
            wvf wvfVar = (wvf) list.get(i);
            Uri uri = wvfVar.a;
            dwf dwfVar = new dwf(wvfVar.b, wvfVar.e, wvfVar.d);
            if (z) {
                str = (String) map.get(wvfVar.c);
                if (str == null) {
                    cf7Var = this;
                }
                i++;
                this = cf7Var;
            } else {
                str = null;
            }
            String str2 = str;
            Uri uri2 = wvfVar.a;
            cf7Var = this;
            cf7Var.j(uri2, str2, i, arrayList, dwfVar, map2, map3);
            i++;
            this = cf7Var;
        }
        cf7 cf7Var2 = this;
        if (z) {
            ewf ewfVar = (ewf) ((sfg) cf7Var2.g).get(0);
            ewfVar.getClass();
            cgg cggVarA = ewfVar.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((ewf) arrayList.get(i2)).a().equals(cggVarA)) {
                    throw ParserException.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups");
                }
            }
        }
        return sfg.u(arrayList);
    }

    public sfg d(int i) throws ParserException {
        yvf yvfVar = (yvf) this.c;
        f();
        if (i == 1) {
            sfg sfgVar = (sfg) this.h;
            if (sfgVar != null) {
                return sfgVar;
            }
            sfg sfgVarC = c(yvfVar.e, (HashMap) this.d);
            this.h = sfgVarC;
            return sfgVarC;
        }
        if (i == 2) {
            sfg sfgVar2 = (sfg) this.i;
            if (sfgVar2 != null) {
                return sfgVar2;
            }
            sfg sfgVarC2 = c(yvfVar.f, (HashMap) this.e);
            this.i = sfgVarC2;
            return sfgVarC2;
        }
        if (i != 3) {
            k530.l("Invalid type for creating rendition redundant group list");
            return null;
        }
        sfg sfgVar3 = (sfg) this.j;
        if (sfgVar3 != null) {
            return sfgVar3;
        }
        sfg sfgVarC3 = c(yvfVar.g, (HashMap) this.f);
        this.j = sfgVarC3;
        return sfgVarC3;
    }

    public boolean e() {
        File file = (File) this.g;
        if (((byte[]) this.f) == null) {
            l(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    l(4, null);
                    return false;
                }
            } catch (IOException unused) {
                l(4, null);
                return false;
            }
        } else if (!file.canWrite()) {
            l(4, null);
            return false;
        }
        this.b = true;
        return true;
    }

    public void f() throws ParserException {
        boolean z = this.b;
        yvf yvfVar = (yvf) this.c;
        if (((sfg) this.g) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            int i = 0;
            while (i < yvfVar.d.size()) {
                xvf xvfVar = (xvf) yvfVar.d.get(i);
                cf7 cf7Var = this;
                String strJ = cf7Var.j(xvfVar.a, xvfVar.g, i, arrayList, new dwf(xvfVar.b, xvfVar.h, null), map, map2);
                if (z) {
                    String str = xvfVar.c;
                    if (str != null) {
                        o(str, strJ, (HashMap) cf7Var.d);
                    }
                    String str2 = xvfVar.d;
                    if (str2 != null) {
                        o(str2, strJ, (HashMap) cf7Var.e);
                    }
                    String str3 = xvfVar.e;
                    if (str3 != null) {
                        o(str3, strJ, (HashMap) cf7Var.f);
                    }
                }
                i++;
                this = cf7Var;
            }
            cf7 cf7Var2 = this;
            sfg sfgVarU = sfg.u(arrayList);
            cf7Var2.g = sfgVarU;
            if (z) {
                ewf ewfVar = (ewf) sfgVarU.get(0);
                ewfVar.getClass();
                cgg cggVarA = ewfVar.a();
                for (int i2 = 1; i2 < ((sfg) cf7Var2.g).size(); i2++) {
                    if (!((ewf) ((sfg) cf7Var2.g).get(i2)).a().equals(cggVarA)) {
                        throw ParserException.b("The set of available pathway IDs is inconsistent among variant redundant groups");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01ad, code lost:
    
        if (((defpackage.uv) r16.d).f(r2, (defpackage.rc7) r17, r7) == r8) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0242, code lost:
    
        if ((r2 instanceof defpackage.ff7) != false) goto L100;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(defpackage.ed7 r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instruction units count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf7.g(ed7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if ((r1 instanceof defpackage.ff7) != false) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.i
            e6x r0 = (defpackage.e6x) r0
            boolean r1 = r7.b
            if (r1 != 0) goto L3f
            java.lang.Object r1 = r0.getValue()
            kf7 r1 = (defpackage.kf7) r1
            if (r1 == 0) goto L3b
            boolean r2 = r1 instanceof defpackage.ef7
            if (r2 == 0) goto L2c
            java.lang.Object r1 = r7.f
            mq50 r1 = (defpackage.mq50) r1
            java.lang.Object r2 = r1.e
            mj6 r2 = (defpackage.mj6) r2
            java.lang.Object r3 = r1.d
            io6 r3 = (defpackage.io6) r3
            ye7 r4 = new ye7
            r5 = 1
            r6 = 0
            r4.<init>(r6, r1, r6, r5)
            r1 = 2
            defpackage.ln1.f0(r2, r3, r6, r4, r1)
            goto L3f
        L2c:
            boolean r2 = r1 instanceof defpackage.gf7
            if (r2 == 0) goto L31
            goto L3f
        L31:
            boolean r2 = r1 instanceof defpackage.jf7
            if (r2 == 0) goto L36
            goto L3f
        L36:
            boolean r1 = r1 instanceof defpackage.ff7
            if (r1 == 0) goto L3b
            goto L3f
        L3b:
            defpackage.k530.a()
            return
        L3f:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            kf7 r2 = (defpackage.kf7) r2
            ff7 r3 = new ff7
            z1o r2 = r2.c()
            r3.<init>(r2)
            boolean r1 = r0.k(r1, r3)
            if (r1 == 0) goto L3f
            r0 = 0
            r7.b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf7.h():void");
    }

    public FileInputStream i(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((hdr) this.e).h();
            return null;
        }
    }

    public String j(Uri uri, String str, int i, ArrayList arrayList, dwf dwfVar, HashMap map, HashMap map2) throws ParserException {
        int i2;
        String str2;
        Integer num = (Integer) map.get(dwfVar);
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                map2.put(dwfVar, 1);
                str = ".";
            } else {
                map2.put(dwfVar, 0);
            }
            ewf ewfVar = new ewf(dwfVar, str, uri, i);
            map.put(dwfVar, Integer.valueOf(arrayList.size()));
            arrayList.add(ewfVar);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) map2.get(dwfVar);
            num2.getClass();
            int iIntValue = num2.intValue();
            if (this.b && iIntValue >= 1) {
                throw ParserException.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled");
            }
            int i4 = iIntValue + 1;
            if (i4 <= 1) {
                ln1.r(i4, "invalid count: %s", i4 >= 0);
                str2 = i4 == 0 ? "" : ".";
            } else {
                long j = i4;
                int i5 = (int) j;
                if (i5 != j) {
                    pt3.v(d6e.i(j, "Required array size too large: "));
                    return null;
                }
                char[] cArr = new char[i5];
                ".".getChars(0, 1, cArr, 0);
                while (true) {
                    i2 = i5 - i3;
                    if (i3 >= i2) {
                        break;
                    }
                    System.arraycopy(cArr, 0, cArr, i3, i3);
                    i3 <<= 1;
                }
                System.arraycopy(cArr, 0, cArr, i3, i2);
                str2 = new String(cArr);
            }
            map2.put(dwfVar, Integer.valueOf(i4));
            str = str2;
        }
        ewf ewfVar2 = (ewf) arrayList.get(num.intValue());
        Uri uri2 = (Uri) ewfVar2.b.get(str);
        if (uri2 == null || uri.equals(uri2)) {
            ewfVar2.b.put(str, uri);
            if (i != -1) {
                ewfVar2.c.add(Integer.valueOf(i));
            }
            return str;
        }
        throw ParserException.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup");
    }

    public cf7 k() {
        FileInputStream fileInputStreamI;
        vb9[] vb9VarArrP;
        AssetManager assetManager = (AssetManager) this.c;
        hdr hdrVar = (hdr) this.e;
        cf7 cf7Var = null;
        if (!this.b) {
            k530.f("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            return null;
        }
        byte[] bArr = (byte[]) this.f;
        if (bArr != null) {
            try {
                fileInputStreamI = i(assetManager, "dexopt/baseline.prof");
            } catch (FileNotFoundException e) {
                hdrVar.i(6, e);
                fileInputStreamI = null;
            } catch (IOException e2) {
                hdrVar.i(7, e2);
                fileInputStreamI = null;
            }
            try {
                if (fileInputStreamI != null) {
                    try {
                        if (!Arrays.equals(zi3.h, pjf.P(fileInputStreamI, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        vb9VarArrP = zi3.P(fileInputStreamI, pjf.P(fileInputStreamI, 4), (String) this.h);
                        try {
                            fileInputStreamI.close();
                        } catch (IOException e3) {
                            hdrVar.i(7, e3);
                        }
                        this.i = vb9VarArrP;
                    } catch (IOException e4) {
                        hdrVar.i(7, e4);
                        try {
                            fileInputStreamI.close();
                        } catch (IOException e5) {
                            hdrVar.i(7, e5);
                        }
                        vb9VarArrP = null;
                    } catch (IllegalStateException e6) {
                        hdrVar.i(8, e6);
                        fileInputStreamI.close();
                        vb9VarArrP = null;
                    }
                }
                vb9[] vb9VarArr = (vb9[]) this.i;
                if (vb9VarArr != null && Build.VERSION.SDK_INT >= 31) {
                    try {
                        FileInputStream fileInputStreamI2 = i(assetManager, "dexopt/baseline.profm");
                        if (fileInputStreamI2 != null) {
                            try {
                                if (!Arrays.equals(zi3.i, pjf.P(fileInputStreamI2, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                this.i = zi3.M(fileInputStreamI2, pjf.P(fileInputStreamI2, 4), bArr, vb9VarArr);
                                fileInputStreamI2.close();
                                cf7Var = this;
                            } catch (Throwable th) {
                                try {
                                    fileInputStreamI2.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } else if (fileInputStreamI2 != null) {
                            fileInputStreamI2.close();
                        }
                    } catch (FileNotFoundException e7) {
                        hdrVar.i(9, e7);
                    } catch (IOException e8) {
                        hdrVar.i(7, e8);
                    } catch (IllegalStateException e9) {
                        this.i = null;
                        hdrVar.i(8, e9);
                    }
                    if (cf7Var != null) {
                        return cf7Var;
                    }
                }
            } catch (Throwable th3) {
                try {
                    fileInputStreamI.close();
                } catch (IOException e10) {
                    hdrVar.i(7, e10);
                }
                throw th3;
            }
        }
        return this;
    }

    public void l(int i, Serializable serializable) {
        ((Executor) this.d).execute(new hb9(this, i, serializable, (byte) 0));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f1 A[LOOP:0: B:32:0x00eb->B:34:0x00f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0127 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0128  */
    /* JADX WARN: Code duplicated, block: B:41:0x0147  */
    /* JADX WARN: Code duplicated, block: B:43:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0128 -> B:39:0x0136). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object m(java.util.List r25, java.util.List r26, defpackage.t1u r27, defpackage.pau r28, long r29, boolean r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf7.m(java.util.List, java.util.List, t1u, pau, long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void n() {
        hdr hdrVar = (hdr) this.e;
        vb9[] vb9VarArr = (vb9[]) this.i;
        byte[] bArr = (byte[]) this.f;
        if (vb9VarArr == null || bArr == null) {
            return;
        }
        if (!this.b) {
            k530.f("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(zi3.h);
                byteArrayOutputStream.write(bArr);
                if (zi3.U(byteArrayOutputStream, bArr, vb9VarArr)) {
                    this.j = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.i = null;
                } else {
                    hdrVar.i(5, null);
                    this.i = null;
                    byteArrayOutputStream.close();
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            hdrVar.i(7, e);
        } catch (IllegalStateException e2) {
            hdrVar.i(8, e2);
        }
    }

    public boolean p() {
        byte[] bArr = (byte[]) this.j;
        if (bArr != null) {
            if (!this.b) {
                k530.f("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                return false;
            }
            try {
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream((File) this.g);
                        try {
                            FileChannel channel = fileOutputStream.getChannel();
                            try {
                                FileLock fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    try {
                                        if (fileLockTryLock.isValid()) {
                                            byte[] bArr2 = new byte[512];
                                            while (true) {
                                                int i = byteArrayInputStream.read(bArr2);
                                                if (i <= 0) {
                                                    l(1, null);
                                                    fileLockTryLock.close();
                                                    channel.close();
                                                    fileOutputStream.close();
                                                    byteArrayInputStream.close();
                                                    this.j = null;
                                                    this.i = null;
                                                    return true;
                                                }
                                                fileOutputStream.write(bArr2, 0, i);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        if (fileLockTryLock != null) {
                                            try {
                                                fileLockTryLock.close();
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            } catch (Throwable th3) {
                                if (channel != null) {
                                    try {
                                        channel.close();
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                    }
                                }
                                throw th3;
                            }
                        } catch (Throwable th5) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                            throw th5;
                        }
                    } catch (Throwable th7) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                        }
                        throw th7;
                    }
                } catch (FileNotFoundException e) {
                    l(6, e);
                    this.j = null;
                    this.i = null;
                    return false;
                } catch (IOException e2) {
                    l(7, e2);
                    this.j = null;
                    this.i = null;
                    return false;
                }
            } catch (Throwable th9) {
                this.j = null;
                this.i = null;
                throw th9;
            }
        }
        return false;
    }

    public void q(Runnable runnable) {
        ((Handler) ((c060) this.c).mo550b()).post(new m650((Object) this, (Object) runnable, (byte) 9));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    @Override // defpackage.d550
    public void y(boolean z, Context context, d150 d150Var) {
        boolean z2;
        float f;
        dq50 dq50Var = (dq50) this.g;
        fp50 fp50Var = (fp50) this.e;
        lf40 lf40Var = (lf40) this.h;
        bv40 bv40Var = (bv40) ha50.k((sp40) this.d);
        gt40 gt40Var = (gt40) this.f;
        gt40Var.S0(true);
        boolean z3 = this.b;
        boolean zA = z3 ? lf40Var.a(true) : true;
        if (z3) {
            synchronized (lf40Var) {
                z2 = lf40Var.b;
            }
        } else {
            z2 = false;
        }
        boolean z4 = z2;
        if (z3) {
            synchronized (lf40Var) {
                f = lf40Var.c;
            }
        } else {
            f = 0.0f;
        }
        zzl zzlVar = new zzl(zA, true, z4, f, z, fp50Var.O, false);
        if (d150Var != null) {
            d150Var.d();
        }
        r760 r760Var = g470.A.b;
        c550 c550Var = (c550) bv40Var.w.g();
        gt40 gt40Var2 = (gt40) this.f;
        int i = fp50Var.Q;
        if (i == -1) {
            zzx zzxVar = dq50Var.j;
            if (zzxVar == null) {
                zvz.R("Error setting app open orientation; no targeting orientation available.");
                i = fp50Var.Q;
            } else {
                int i2 = zzxVar.b;
                if (i2 == 1) {
                    i = 7;
                } else if (i2 == 2) {
                    i = 6;
                } else {
                    zvz.R("Error setting app open orientation; no targeting orientation available.");
                    i = fp50Var.Q;
                }
            }
        }
        int i3 = i;
        VersionInfoParcel versionInfoParcel = (VersionInfoParcel) this.c;
        String str = fp50Var.B;
        ip50 ip50Var = fp50Var.s;
        r760.c(context, new AdOverlayInfoParcel(c550Var, gt40Var2, i3, versionInfoParcel, str, zzlVar, ip50Var.b, ip50Var.a, dq50Var.f, d150Var, fp50Var.b() ? (cg50) this.i : null, gt40Var.E()), true, (pa50) this.j);
    }

    public cf7(Context context, x860 x860Var, Intent intent) {
        this.f = new ArrayList();
        this.d = context;
        this.e = x860Var;
        this.g = intent;
        this.c = g060.a(new bz50((byte) 0));
        this.h = new mm30(this, (byte) 2);
    }

    public cf7(VersionInfoParcel versionInfoParcel, sp40 sp40Var, fp50 fp50Var, gt40 gt40Var, dq50 dq50Var, boolean z, lf40 lf40Var, cg50 cg50Var, pa50 pa50Var) {
        this.c = versionInfoParcel;
        this.d = sp40Var;
        this.e = fp50Var;
        this.f = gt40Var;
        this.g = dq50Var;
        this.b = z;
        this.h = lf40Var;
        this.i = cg50Var;
        this.j = pa50Var;
    }

    public cf7(Context context, syj syjVar, v1k v1kVar, MapLayerMenuSheetFragment mapLayerMenuSheetFragment, hm2 hm2Var, qdf qdfVar) {
        String strShortDesc;
        v1kVar.getClass();
        hm2Var.getClass();
        this.c = "TileLayerSelectorHelper";
        this.b = true;
        this.j = new Object();
        b40 b40Var = syjVar.a;
        if (b40Var == null || (strShortDesc = String.valueOf(b40Var.getLocalId())) == null) {
            MapIdentifier mapIdentifier = syjVar.b;
            strShortDesc = mapIdentifier != null ? mapIdentifier.shortDesc() : "UNK";
        }
        this.c = rr4.l("TileLayerSelectorHelper-", strShortDesc);
        this.d = context;
        this.e = syjVar;
        this.f = v1kVar;
        this.g = mapLayerMenuSheetFragment;
        this.h = hm2Var;
        this.i = qdfVar;
    }

    public cf7() {
        this.c = new AtomicBoolean();
        this.d = null;
        this.e = new HashMap(16, 1.0f);
        this.f = new HashMap(16, 1.0f);
        this.g = new HashMap(16, 1.0f);
        this.h = new HashMap(16, 1.0f);
        this.i = null;
        this.b = false;
        this.j = new String[0];
    }

    public cf7(tfj tfjVar, hys hysVar, uv uvVar, mq50 mq50Var) {
        tfjVar.getClass();
        this.c = hysVar;
        this.d = uvVar;
        this.e = tfjVar;
        this.f = mq50Var;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.g = m4wVarC;
        ycd[] ycdVarArr = {(e1s) hysVar.e, uvVar.g, m4wVarC};
        int i = ued.a;
        this.h = ued.b(w52.r(ycdVarArr));
        e6x e6xVarO = al6.O(new ff7(null));
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
    }

    public cf7(AssetManager assetManager, Executor executor, hdr hdrVar, String str, File file) {
        byte[] bArr;
        this.b = false;
        this.c = assetManager;
        this.d = executor;
        this.e = hdrVar;
        this.h = str;
        this.g = file;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            bArr = u84.j;
        } else {
            switch (i) {
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                case 30:
                    bArr = u84.k;
                    break;
                default:
                    bArr = null;
                    break;
            }
        }
        this.f = bArr;
    }

    public cf7(yvf yvfVar) {
        this.c = yvfVar;
        this.b = yvfVar.l != null;
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
    }
}
