package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xp6 {
    public static final sp6 s = new sp6((byte) 1);
    public final Context a;
    public final c78 b;
    public final k930 c;
    public final lxc d;
    public final ko40 e;
    public final x9g f;
    public final lxc g;
    public final dr5 h;
    public final fzq i;
    public final cq6 j;
    public final uc0 k;
    public final up6 l;
    public final lxc m;
    public ir6 n;
    public final hey o = new hey();
    public final hey p = new hey();
    public final hey q = new hey();
    public final AtomicBoolean r = new AtomicBoolean(false);

    public xp6(Context context, x9g x9gVar, c78 c78Var, lxc lxcVar, k930 k930Var, dr5 dr5Var, lxc lxcVar2, fzq fzqVar, lxc lxcVar3, cq6 cq6Var, uc0 uc0Var, up6 up6Var, ko40 ko40Var) {
        this.a = context;
        this.f = x9gVar;
        this.b = c78Var;
        this.g = lxcVar;
        this.c = k930Var;
        this.h = dr5Var;
        this.d = lxcVar2;
        this.i = fzqVar;
        this.j = cq6Var;
        this.k = uc0Var;
        this.l = up6Var;
        this.m = lxcVar3;
        this.e = ko40Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[LOOP:0: B:15:0x0038->B:17:0x0040, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[SYNTHETIC] */
    public static String f() throws IOException {
        InputStream resourceAsStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i;
        ClassLoader classLoader = xp6.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
            if (resourceAsStream == null) {
                Log.i("FirebaseCrashlytics", "No version control information found", null);
            }
            if (resourceAsStream == null) {
                return null;
            }
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info", null);
            }
            byteArrayOutputStream = new ByteArrayOutputStream();
            bArr = new byte[1024];
            while (true) {
                i = resourceAsStream.read(bArr);
                if (i != -1) {
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        }
        resourceAsStream = null;
        if (resourceAsStream == null) {
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Read version control info", null);
        }
        byteArrayOutputStream = new ByteArrayOutputStream();
        bArr = new byte[1024];
        while (true) {
            i = resourceAsStream.read(bArr);
            if (i != -1) {
                return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0385  */
    /* JADX WARN: Code duplicated, block: B:111:0x038d  */
    /* JADX WARN: Code duplicated, block: B:117:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:119:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:164:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:166:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:167:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:170:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:176:0x061f A[LOOP:2: B:175:0x061d->B:176:0x061f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x062d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0639 A[LOOP:3: B:183:0x0639->B:188:0x0656, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:185:0x063f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0652  */
    /* JADX WARN: Code duplicated, block: B:192:0x066c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0680  */
    /* JADX WARN: Code duplicated, block: B:197:0x069e  */
    /* JADX WARN: Code duplicated, block: B:199:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:202:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:205:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:20:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:214:0x06f2 A[Catch: IOException -> 0x0709, TryCatch #10 {IOException -> 0x0709, blocks: (B:209:0x06de, B:211:0x06ea, B:212:0x06ed, B:214:0x06f2, B:216:0x06fe, B:232:0x071a, B:231:0x0717, B:235:0x071e, B:236:0x0723), top: B:296:0x06de }] */
    /* JADX WARN: Code duplicated, block: B:222:0x070b  */
    /* JADX WARN: Code duplicated, block: B:243:0x0745  */
    /* JADX WARN: Code duplicated, block: B:244:0x075b  */
    /* JADX WARN: Code duplicated, block: B:251:0x079a A[Catch: IOException -> 0x0830, TryCatch #4 {IOException -> 0x0830, blocks: (B:249:0x0796, B:251:0x079a, B:252:0x07a1, B:256:0x07af, B:258:0x07bd, B:259:0x07c9, B:261:0x07d1, B:264:0x07ec), top: B:301:0x0796 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:258:0x07bd A[Catch: IOException -> 0x0830, TryCatch #4 {IOException -> 0x0830, blocks: (B:249:0x0796, B:251:0x079a, B:252:0x07a1, B:256:0x07af, B:258:0x07bd, B:259:0x07c9, B:261:0x07d1, B:264:0x07ec), top: B:301:0x0796 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x07d1 A[Catch: IOException -> 0x0830, TryCatch #4 {IOException -> 0x0830, blocks: (B:249:0x0796, B:251:0x079a, B:252:0x07a1, B:256:0x07af, B:258:0x07bd, B:259:0x07c9, B:261:0x07d1, B:264:0x07ec), top: B:301:0x0796 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:264:0x07ec A[Catch: IOException -> 0x0830, TRY_LEAVE, TryCatch #4 {IOException -> 0x0830, blocks: (B:249:0x0796, B:251:0x079a, B:252:0x07a1, B:256:0x07af, B:258:0x07bd, B:259:0x07c9, B:261:0x07d1, B:264:0x07ec), top: B:301:0x0796 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:270:0x0804  */
    /* JADX WARN: Code duplicated, block: B:272:0x0807 A[Catch: IOException -> 0x082c, TryCatch #8 {IOException -> 0x082c, blocks: (B:269:0x0800, B:272:0x0807, B:274:0x0822, B:273:0x0815, B:282:0x0834, B:283:0x083d), top: B:307:0x0800 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x0815 A[Catch: IOException -> 0x082c, TryCatch #8 {IOException -> 0x082c, blocks: (B:269:0x0800, B:272:0x0807, B:274:0x0822, B:273:0x0815, B:282:0x0834, B:283:0x083d), top: B:307:0x0800 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x0834 A[Catch: IOException -> 0x082c, TryCatch #8 {IOException -> 0x082c, blocks: (B:269:0x0800, B:272:0x0807, B:274:0x0822, B:273:0x0815, B:282:0x0834, B:283:0x083d), top: B:307:0x0800 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x0877  */
    /* JADX WARN: Code duplicated, block: B:294:0x0885 A[LOOP:6: B:292:0x087f->B:294:0x0885, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:312:0x0783 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0656 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x0195 A[EDGE_INSN: B:354:0x0195->B:69:0x0195 BREAK  A[LOOP:7: B:66:0x0189->B:68:0x0190], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0146  */
    /* JADX WARN: Code duplicated, block: B:54:0x0156  */
    /* JADX WARN: Code duplicated, block: B:58:0x0160  */
    /* JADX WARN: Code duplicated, block: B:60:0x016d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0175  */
    /* JADX WARN: Code duplicated, block: B:65:0x0180 A[Catch: IOException -> 0x01a0, TryCatch #15 {IOException -> 0x01a0, blocks: (B:63:0x017a, B:65:0x0180, B:66:0x0189, B:68:0x0190, B:69:0x0195), top: B:319:0x017a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0190 A[Catch: IOException -> 0x01a0, LOOP:7: B:66:0x0189->B:68:0x0190, LOOP_END, TryCatch #15 {IOException -> 0x01a0, blocks: (B:63:0x017a, B:65:0x0180, B:66:0x0189, B:68:0x0190, B:69:0x0195), top: B:319:0x017a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:83:0x027f  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:87:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:90:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x032e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0340  */
    /* JADX WARN: Instruction removed from duplicated block: B:111:0x038d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x03b7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x03cb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:170:0x05f1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:243:0x0745, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:264:0x07ec, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25, types: [int] */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r12v17, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r29v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v25 */
    public final void a(boolean z, dr5 dr5Var, boolean z2) throws Throwable {
        ArrayList arrayList;
        int i;
        boolean z3;
        String str;
        long jCurrentTimeMillis;
        lxc lxcVar;
        File file;
        NavigableSet<String> navigableSetC;
        ArrayList arrayListB;
        int size;
        int i2;
        Iterator it;
        String strL;
        gr6 gr6Var;
        List<File> listS;
        ArrayList arrayList2;
        boolean z4;
        long j;
        String strD;
        String strA;
        fr2 fr2VarA;
        cr6 cr6Var;
        qr2 qr2VarA;
        fr2 fr2VarA2;
        cr6 cr6Var2;
        gr2 gr2VarA;
        cr6 cr6Var3;
        gr2 gr2VarA2;
        cr6 cr6Var4;
        String str2;
        File file2;
        long j2;
        JsonReader jsonReader;
        boolean z5;
        String name;
        String strB;
        String strL2;
        File file3;
        String[] list;
        int length;
        ?? r10;
        cq6 cq6Var;
        hct hctVar;
        File fileO;
        fq6 fq6VarF;
        Exception exc;
        List<ApplicationExitInfo> list2;
        List listB;
        long jLastModified;
        Iterator<ApplicationExitInfo> it2;
        ApplicationExitInfo next;
        er6 er6Var;
        String string;
        int i3;
        wr2 wr2Var;
        List listUnmodifiableList;
        jr2 jr2VarA;
        int i4;
        boolean z6;
        Boolean boolValueOf;
        hs2 hs2VarA;
        cs2 cs2VarE;
        List listA;
        String strL3;
        InputStream traceInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i5;
        String strL4;
        ?? r8;
        FileInputStream fileInputStream;
        ko40.f();
        lxc lxcVar2 = this.m;
        hr6 hr6Var = (hr6) lxcVar2.b;
        ArrayList arrayList3 = new ArrayList(hr6Var.c());
        if (arrayList3.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        String str3 = (String) arrayList3.get(z);
        lxc lxcVar3 = this.g;
        if (z2 && dr5Var.g().b.b) {
            int i6 = Build.VERSION.SDK_INT;
            i = 4;
            if (i6 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService(ggz.ACTIVITY)).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    fzq fzqVar = new fzq(lxcVar3, str3);
                    d2l d2lVar = new d2l(lxcVar3);
                    lxc lxcVar4 = new lxc(str3, lxcVar3, this.e);
                    ((pih) ((AtomicMarkableReference) ((oh9) lxcVar4.d).c).getReference()).c(d2lVar.c(str3, false));
                    ((pih) ((AtomicMarkableReference) ((oh9) lxcVar4.e).c).getReference()).c(d2lVar.c(str3, true));
                    ((AtomicMarkableReference) lxcVar4.g).set(d2lVar.d(str3), false);
                    lb1 lb1Var = (lb1) lxcVar4.f;
                    File fileN = lxcVar3.n(str3, "rollouts-state");
                    if (fileN.exists()) {
                        try {
                            if (fileN.length() == 0) {
                                list2 = historicalProcessExitReasons;
                                d2l.f(fileN);
                                listB = Collections.EMPTY_LIST;
                            } else {
                                try {
                                    fileInputStream = new FileInputStream(fileN);
                                    try {
                                        list2 = historicalProcessExitReasons;
                                        try {
                                            listB = d2l.b(p45.d0(fileInputStream));
                                            try {
                                                String str4 = "Loaded rollouts state:\n" + listB + "\nfor session " + str3;
                                                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                    Log.d("FirebaseCrashlytics", str4, null);
                                                }
                                                p45.t(fileInputStream, "Failed to close rollouts state file.");
                                            } catch (Exception e) {
                                                e = e;
                                                Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                                d2l.f(fileN);
                                                p45.t(fileInputStream, "Failed to close rollouts state file.");
                                                listB = Collections.EMPTY_LIST;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                            d2l.f(fileN);
                                            p45.t(fileInputStream, "Failed to close rollouts state file.");
                                            listB = Collections.EMPTY_LIST;
                                            lb1Var.p(listB);
                                            jLastModified = hr6Var.b.n(str3, "start-time").lastModified();
                                            it2 = list2.iterator();
                                            do {
                                                if (it2.hasNext()) {
                                                    next = it2.next();
                                                    if (next.getTimestamp() < jLastModified) {
                                                    }
                                                }
                                                next = null;
                                                break;
                                            } while (next.getReason() != 6);
                                            if (next == null) {
                                                strL4 = rr4.l("No relevant ApplicationExitInfo occurred during session: ", str3);
                                                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                                    Log.v("FirebaseCrashlytics", strL4, null);
                                                }
                                                arrayList = arrayList3;
                                            } else {
                                                er6Var = (er6) lxcVar2.a;
                                                try {
                                                    traceInputStream = next.getTraceInputStream();
                                                    if (traceInputStream != null) {
                                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                                        bArr = new byte[8192];
                                                        while (true) {
                                                            i5 = traceInputStream.read(bArr);
                                                            if (i5 != -1) {
                                                                break;
                                                            } else {
                                                                byteArrayOutputStream.write(bArr, 0, i5);
                                                            }
                                                            string = null;
                                                        }
                                                        string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                                                    } else {
                                                        string = null;
                                                    }
                                                } catch (IOException e3) {
                                                    Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + next.toString() + " Error: " + e3, null);
                                                }
                                                ir2 ir2Var = new ir2();
                                                ir2Var.c(next.getImportance());
                                                ir2Var.e(next.getProcessName());
                                                ir2Var.g(next.getReason());
                                                ir2Var.i(next.getTimestamp());
                                                ir2Var.d(next.getPid());
                                                ir2Var.f(next.getPss());
                                                ir2Var.h(next.getRss());
                                                ir2Var.j(string);
                                                jr2 jr2VarA2 = ir2Var.a();
                                                i3 = er6Var.a.getResources().getConfiguration().orientation;
                                                wr2Var = new wr2();
                                                wr2Var.b = "anr";
                                                long j3 = jr2VarA2.g;
                                                wr2Var.a = j3;
                                                wr2Var.g = (byte) (wr2Var.g | 1);
                                                ArrayList arrayList4 = (ArrayList) er6Var.c.c;
                                                if (er6Var.e.g().b.c) {
                                                    arrayList = arrayList3;
                                                    listUnmodifiableList = null;
                                                } else {
                                                    arrayList = arrayList3;
                                                    listUnmodifiableList = null;
                                                }
                                                ir2 ir2Var2 = new ir2();
                                                ir2Var2.c(jr2VarA2.d);
                                                ir2Var2.e(jr2VarA2.b);
                                                ir2Var2.g(jr2VarA2.c);
                                                ir2Var2.i(j3);
                                                ir2Var2.d(jr2VarA2.a);
                                                ir2Var2.f(jr2VarA2.e);
                                                ir2Var2.h(jr2VarA2.f);
                                                ir2Var2.j(jr2VarA2.h);
                                                ir2Var2.b(listUnmodifiableList);
                                                jr2VarA = ir2Var2.a();
                                                i4 = jr2VarA.d;
                                                if (i4 != 100) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z6);
                                                String str5 = jr2VarA.b;
                                                int i7 = jr2VarA.a;
                                                str5.getClass();
                                                gs2 gs2Var = new gs2();
                                                gs2Var.a = str5;
                                                gs2Var.b = i7;
                                                byte b = (byte) (gs2Var.e | 1);
                                                gs2Var.c = i4;
                                                gs2Var.d = false;
                                                gs2Var.e = (byte) (((byte) (b | 2)) | 4);
                                                hs2VarA = gs2Var.a();
                                                cs2VarE = er6.e();
                                                listA = er6Var.a();
                                                if (listA != null) {
                                                    k530.j("Null binaries");
                                                    return;
                                                }
                                                wr2Var.c = new yr2(new zr2(null, null, jr2VarA, cs2VarE, listA), null, null, boolValueOf, hs2VarA, null, i3);
                                                wr2Var.d = er6Var.b(i3);
                                                xr2 xr2VarA = wr2Var.a();
                                                strL3 = rr4.l("Persisting anr for session ", str3);
                                                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                    Log.d("FirebaseCrashlytics", strL3, null);
                                                }
                                                hr6Var.d(lxc.h(lxc.g(xr2VarA, fzqVar, lxcVar4), lxcVar4), str3, true);
                                            }
                                            if (z2) {
                                                cq6Var = this.j;
                                                if (cq6Var.d(str3)) {
                                                    hctVar = hct.l;
                                                    hctVar.C("Finalizing native report for session " + str3);
                                                    eml emlVarA = cq6Var.a(str3);
                                                    fileO = emlVarA.o();
                                                    fq6VarF = emlVarA.f();
                                                    if (fileO == null) {
                                                        exc = null;
                                                        Log.w("FirebaseCrashlytics", "No minidump data found for session " + str3, null);
                                                    } else {
                                                        exc = null;
                                                        Log.w("FirebaseCrashlytics", "No minidump data found for session " + str3, null);
                                                    }
                                                    if (fq6VarF == null) {
                                                        Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str3, exc);
                                                    }
                                                    if (fileO == null) {
                                                        hctVar.D("No native core present", exc);
                                                    } else {
                                                        hctVar.D("No native core present", exc);
                                                    }
                                                }
                                            }
                                            if (z != 0) {
                                                z3 = false;
                                                str = (String) arrayList.get(0);
                                            } else {
                                                z3 = false;
                                                this.l.b(null);
                                                str = null;
                                            }
                                            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                                            lxcVar = hr6Var.b;
                                            file = (File) lxcVar.d;
                                            lxcVar.j(".com.google.firebase.crashlytics");
                                            lxcVar.j(".com.google.firebase.crashlytics-ndk");
                                            if (!((String) lxcVar.a).isEmpty()) {
                                                lxcVar.j(".com.google.firebase.crashlytics.files.v1");
                                                final String str6 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
                                                file3 = (File) lxcVar.b;
                                                if (file3.exists()) {
                                                    length = list.length;
                                                    for (r10 = z3; r10 < length; r10++) {
                                                        lxcVar.j(list[r10]);
                                                    }
                                                }
                                            }
                                            navigableSetC = hr6Var.c();
                                            if (str != null) {
                                                navigableSetC.remove(str);
                                            }
                                            if (navigableSetC.size() > 8) {
                                                while (navigableSetC.size() > 8) {
                                                    String str7 = (String) navigableSetC.last();
                                                    strL2 = rr4.l("Removing session over cap: ", str7);
                                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                        Log.d("FirebaseCrashlytics", strL2, null);
                                                    }
                                                    lxc.r(new File(file, str7));
                                                    navigableSetC.remove(str7);
                                                }
                                            }
                                            for (String str8 : navigableSetC) {
                                                strL = rr4.l("Finalizing report for session ", str8);
                                                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                                    Log.v("FirebaseCrashlytics", strL, null);
                                                }
                                                gr6Var = hr6.g;
                                                sp6 sp6Var = hr6.i;
                                                File file4 = new File(file, str8);
                                                file4.mkdirs();
                                                listS = lxc.s(file4.listFiles(sp6Var));
                                                if (listS.isEmpty()) {
                                                    strB = d6e.B("Session ", str8, " has no events.");
                                                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                                        Log.v("FirebaseCrashlytics", strB, null);
                                                    }
                                                    j = jCurrentTimeMillis;
                                                } else {
                                                    Collections.sort(listS);
                                                    arrayList2 = new ArrayList();
                                                    z4 = z3;
                                                    for (File file5 : listS) {
                                                        try {
                                                            String strE = hr6.e(file5);
                                                            gr6Var.getClass();
                                                            try {
                                                                j2 = jCurrentTimeMillis;
                                                                try {
                                                                    try {
                                                                        jsonReader = new JsonReader(new StringReader(strE));
                                                                        try {
                                                                            xr2 xr2VarD = gr6.d(jsonReader);
                                                                            jsonReader.close();
                                                                            arrayList2.add(xr2VarD);
                                                                            if (z4) {
                                                                                z5 = true;
                                                                            } else {
                                                                                name = file5.getName();
                                                                                if (name.startsWith("event")) {
                                                                                }
                                                                                z5 = false;
                                                                            }
                                                                            z4 = z5;
                                                                        } catch (Throwable th) {
                                                                            try {
                                                                                jsonReader.close();
                                                                            } catch (Throwable th2) {
                                                                                th.addSuppressed(th2);
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    } catch (IllegalStateException e4) {
                                                                        e = e4;
                                                                        throw new IOException(e);
                                                                    }
                                                                } catch (IOException e5) {
                                                                    e = e5;
                                                                    Log.w("FirebaseCrashlytics", "Could not add event to report for " + file5, e);
                                                                }
                                                            } catch (IllegalStateException e6) {
                                                                e = e6;
                                                                j2 = jCurrentTimeMillis;
                                                            }
                                                        } catch (IOException e7) {
                                                            e = e7;
                                                            j2 = jCurrentTimeMillis;
                                                        }
                                                        jCurrentTimeMillis = j2;
                                                    }
                                                    j = jCurrentTimeMillis;
                                                    if (arrayList2.isEmpty()) {
                                                        Log.w("FirebaseCrashlytics", "Could not parse event files for session " + str8, null);
                                                    } else {
                                                        strD = new d2l(lxcVar).d(str8);
                                                        strA = hr6Var.d.a(str8);
                                                        File fileN2 = lxcVar.n(str8, "report");
                                                        try {
                                                            String strE2 = hr6.e(fileN2);
                                                            gr6Var.getClass();
                                                            gr2 gr2VarI = gr6.i(strE2);
                                                            fr2VarA = gr2VarI.a();
                                                            cr6Var = gr2VarI.k;
                                                            if (cr6Var != null) {
                                                                try {
                                                                    qr2VarA = cr6Var.a();
                                                                    qr2VarA.e = Long.valueOf(j);
                                                                    qr2VarA.f = z4;
                                                                    try {
                                                                        qr2VarA.m = (byte) (qr2VarA.m | 2);
                                                                        if (strD != null) {
                                                                            qr2VarA.h = new rs2(strD);
                                                                        }
                                                                        fr2VarA.j = qr2VarA.a();
                                                                    } catch (IOException e8) {
                                                                        e = e8;
                                                                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileN2, e);
                                                                        lxc.r(new File(file, str8));
                                                                        z3 = false;
                                                                        jCurrentTimeMillis = j;
                                                                    }
                                                                } catch (IOException e9) {
                                                                    e = e9;
                                                                }
                                                            }
                                                            gr2 gr2VarA3 = fr2VarA.a();
                                                            fr2VarA2 = gr2VarA3.a();
                                                            fr2VarA2.g = strA;
                                                            cr6Var2 = gr2VarA3.k;
                                                            if (cr6Var2 != null) {
                                                                qr2 qr2VarA2 = cr6Var2.a();
                                                                qr2VarA2.c = strA;
                                                                fr2VarA2.j = qr2VarA2.a();
                                                            }
                                                            gr2VarA = fr2VarA2.a();
                                                            cr6Var3 = gr2VarA.k;
                                                            if (cr6Var3 != null) {
                                                                throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                                                            }
                                                            fr2 fr2VarA3 = gr2VarA.a();
                                                            qr2 qr2VarA3 = cr6Var3.a();
                                                            qr2VarA3.k = arrayList2;
                                                            fr2VarA3.j = qr2VarA3.a();
                                                            gr2VarA2 = fr2VarA3.a();
                                                            cr6Var4 = gr2VarA2.k;
                                                            if (cr6Var4 == null) {
                                                                str2 = "appQualitySessionId: " + strA;
                                                                try {
                                                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                        try {
                                                                            Log.d("FirebaseCrashlytics", str2, null);
                                                                        } catch (IOException e10) {
                                                                            e = e10;
                                                                            Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileN2, e);
                                                                        }
                                                                    }
                                                                    if (z4) {
                                                                        file2 = new File((File) lxcVar.f, ((rr2) cr6Var4).b);
                                                                    } else {
                                                                        file2 = new File((File) lxcVar.e, ((rr2) cr6Var4).b);
                                                                    }
                                                                    hr6.f(file2, gr6.a.e(gr2VarA2));
                                                                } catch (IOException e11) {
                                                                    e = e11;
                                                                    Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileN2, e);
                                                                }
                                                            }
                                                            e = e10;
                                                        } catch (IOException e12) {
                                                            e = e12;
                                                        }
                                                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileN2, e);
                                                    }
                                                    lxc.r(new File(file, str8));
                                                    z3 = false;
                                                    jCurrentTimeMillis = j;
                                                }
                                                lxc.r(new File(file, str8));
                                                z3 = false;
                                                jCurrentTimeMillis = j;
                                            }
                                            h4d h4dVar = hr6Var.c.g().a;
                                            arrayListB = hr6Var.b();
                                            size = arrayListB.size();
                                            i2 = i;
                                            if (size <= i2) {
                                                return;
                                            }
                                            it = arrayListB.subList(i2, size).iterator();
                                            while (it.hasNext()) {
                                                ((File) it.next()).delete();
                                            }
                                        }
                                    } catch (Exception e13) {
                                        e = e13;
                                        list2 = historicalProcessExitReasons;
                                    }
                                } catch (Exception e14) {
                                    e = e14;
                                    list2 = historicalProcessExitReasons;
                                    fileInputStream = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    r8 = 0;
                                    p45.t(r8, "Failed to close rollouts state file.");
                                    throw th;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r8 = z;
                        }
                    } else {
                        list2 = historicalProcessExitReasons;
                        d2l.f(fileN);
                        listB = Collections.EMPTY_LIST;
                    }
                    lb1Var.p(listB);
                    jLastModified = hr6Var.b.n(str3, "start-time").lastModified();
                    it2 = list2.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (next.getTimestamp() < jLastModified) {
                            }
                        }
                        next = null;
                        break;
                    } while (next.getReason() != 6);
                    if (next == null) {
                        strL4 = rr4.l("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", strL4, null);
                        }
                        arrayList = arrayList3;
                    } else {
                        er6Var = (er6) lxcVar2.a;
                        traceInputStream = next.getTraceInputStream();
                        if (traceInputStream != null) {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            bArr = new byte[8192];
                            while (true) {
                                i5 = traceInputStream.read(bArr);
                                if (i5 != -1) {
                                    break;
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i5);
                                string = null;
                            }
                            string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        } else {
                            string = null;
                        }
                        ir2 ir2Var3 = new ir2();
                        ir2Var3.c(next.getImportance());
                        ir2Var3.e(next.getProcessName());
                        ir2Var3.g(next.getReason());
                        ir2Var3.i(next.getTimestamp());
                        ir2Var3.d(next.getPid());
                        ir2Var3.f(next.getPss());
                        ir2Var3.h(next.getRss());
                        ir2Var3.j(string);
                        jr2 jr2VarA3 = ir2Var3.a();
                        i3 = er6Var.a.getResources().getConfiguration().orientation;
                        wr2Var = new wr2();
                        wr2Var.b = "anr";
                        long j4 = jr2VarA3.g;
                        wr2Var.a = j4;
                        wr2Var.g = (byte) (wr2Var.g | 1);
                        ArrayList arrayList5 = (ArrayList) er6Var.c.c;
                        if (er6Var.e.g().b.c || arrayList5.size() <= 0) {
                            arrayList = arrayList3;
                            listUnmodifiableList = null;
                        } else {
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it3 = arrayList5.iterator();
                            while (it3.hasNext()) {
                                on3 on3Var = (on3) it3.next();
                                Iterator it4 = it3;
                                kr2 kr2Var = new kr2();
                                kr2Var.d(on3Var.c());
                                kr2Var.b(on3Var.a());
                                kr2Var.c(on3Var.b());
                                arrayList6.add(kr2Var.a());
                                it3 = it4;
                                arrayList3 = arrayList3;
                            }
                            arrayList = arrayList3;
                            listUnmodifiableList = Collections.unmodifiableList(arrayList6);
                        }
                        ir2 ir2Var4 = new ir2();
                        ir2Var4.c(jr2VarA3.d);
                        ir2Var4.e(jr2VarA3.b);
                        ir2Var4.g(jr2VarA3.c);
                        ir2Var4.i(j4);
                        ir2Var4.d(jr2VarA3.a);
                        ir2Var4.f(jr2VarA3.e);
                        ir2Var4.h(jr2VarA3.f);
                        ir2Var4.j(jr2VarA3.h);
                        ir2Var4.b(listUnmodifiableList);
                        jr2VarA = ir2Var4.a();
                        i4 = jr2VarA.d;
                        if (i4 != 100) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        boolValueOf = Boolean.valueOf(z6);
                        String str9 = jr2VarA.b;
                        int i8 = jr2VarA.a;
                        str9.getClass();
                        gs2 gs2Var2 = new gs2();
                        gs2Var2.a = str9;
                        gs2Var2.b = i8;
                        byte b2 = (byte) (gs2Var2.e | 1);
                        gs2Var2.c = i4;
                        gs2Var2.d = false;
                        gs2Var2.e = (byte) (((byte) (b2 | 2)) | 4);
                        hs2VarA = gs2Var2.a();
                        cs2VarE = er6.e();
                        listA = er6Var.a();
                        if (listA != null) {
                            k530.j("Null binaries");
                            return;
                        }
                        wr2Var.c = new yr2(new zr2(null, null, jr2VarA, cs2VarE, listA), null, null, boolValueOf, hs2VarA, null, i3);
                        wr2Var.d = er6Var.b(i3);
                        xr2 xr2VarA2 = wr2Var.a();
                        strL3 = rr4.l("Persisting anr for session ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", strL3, null);
                        }
                        hr6Var.d(lxc.h(lxc.g(xr2VarA2, fzqVar, lxcVar4), lxcVar4), str3, true);
                    }
                } else {
                    arrayList = arrayList3;
                    String strL5 = rr4.l("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", strL5, null);
                    }
                }
            } else {
                arrayList = arrayList3;
                String strF = fbu.f(i6, "ANR feature enabled, but device is API ");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strF, null);
                }
            }
        } else {
            arrayList = arrayList3;
            i = 4;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "ANR feature disabled.", null);
            }
        }
        if (z2) {
            cq6Var = this.j;
            if (cq6Var.d(str3)) {
                hctVar = hct.l;
                hctVar.C("Finalizing native report for session " + str3);
                eml emlVarA2 = cq6Var.a(str3);
                fileO = emlVarA2.o();
                fq6VarF = emlVarA2.f();
                if (fileO == null && fileO.exists()) {
                    exc = null;
                } else {
                    exc = null;
                    Log.w("FirebaseCrashlytics", "No minidump data found for session " + str3, null);
                }
                if (fq6VarF == null) {
                    Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str3, exc);
                }
                if (!(fileO == null && fileO.exists()) && fq6VarF == null) {
                    hctVar.D("No native core present", exc);
                } else {
                    long jLastModified2 = fileO.lastModified();
                    swc gurVar = str3 == null ? fzq.e : new gur(lxcVar3.n(str3, "userlog"));
                    File fileM = lxcVar3.m(str3);
                    if (fileM.isDirectory()) {
                        c(jLastModified2);
                        ?? N = gurVar.n();
                        File fileN3 = lxcVar3.n(str3, "user-data");
                        File fileN4 = lxcVar3.n(str3, "keys");
                        File fileN5 = lxcVar3.n(str3, "rollouts-state");
                        ArrayList arrayList7 = new ArrayList();
                        swc swcVar = gurVar;
                        arrayList7.add(new fs3("logs_file", "logs", N, (byte) 0));
                        arrayList7.add(new fs3("crash_meta_file", "metadata", emlVarA2.p(), (byte) 1));
                        arrayList7.add(new fs3("session_meta_file", "session", emlVarA2.D(), (byte) 1));
                        arrayList7.add(new fs3("app_meta_file", "app", emlVarA2.t(), (byte) 1));
                        arrayList7.add(new fs3("device_meta_file", "device", emlVarA2.e(), (byte) 1));
                        arrayList7.add(new fs3("os_meta_file", "os", emlVarA2.u(), (byte) 1));
                        File fileO2 = emlVarA2.o();
                        arrayList7.add((fileO2 == null || !fileO2.exists()) ? new fs3("minidump_file", "minidump", new byte[]{0}, (byte) 0) : new fs3("minidump_file", "minidump", fileO2, (byte) 1));
                        arrayList7.add(new fs3("user_meta_file", "user", fileN3, (byte) 1));
                        arrayList7.add(new fs3("keys_file", "keys", fileN4, (byte) 1));
                        arrayList7.add(new fs3("rollouts_file", "rollouts", fileN5, (byte) 1));
                        qej.T(fileM, arrayList7);
                        hctVar.l("CrashlyticsController#finalizePreviousNativeSession");
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", "SessionReportingCoordinator#finalizeSessionWithNativeEvent", null);
                        }
                        ArrayList arrayList8 = new ArrayList();
                        Iterator it5 = arrayList7.iterator();
                        while (it5.hasNext()) {
                            pr2 pr2VarA = ((fs3) it5.next()).a();
                            if (pr2VarA != null) {
                                arrayList8.add(pr2VarA);
                            }
                        }
                        nr2 nr2Var = new nr2((byte) 0);
                        nr2Var.c(Collections.unmodifiableList(arrayList8));
                        or2 or2VarA = nr2Var.a();
                        lxc lxcVar5 = hr6Var.b;
                        File fileN6 = lxcVar5.n(str3, "report");
                        String str10 = "Writing native session report for " + str3 + " to file: " + fileN6;
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", str10, null);
                        }
                        String strA2 = hr6Var.d.a(str3);
                        try {
                            gr6 gr6Var2 = hr6.g;
                            String strE3 = hr6.e(fileN6);
                            gr6Var2.getClass();
                            fr2 fr2VarA4 = gr6.i(strE3).a();
                            fr2VarA4.j = null;
                            fr2VarA4.k = or2VarA;
                            gr2 gr2VarA4 = fr2VarA4.a();
                            if (fq6VarF != null) {
                                fr2 fr2VarA5 = gr2VarA4.a();
                                fr2VarA5.l = fq6VarF;
                                gr2VarA4 = fr2VarA5.a();
                            }
                            fr2 fr2VarA6 = gr2VarA4.a();
                            fr2VarA6.g = strA2;
                            cr6 cr6Var5 = gr2VarA4.k;
                            if (cr6Var5 != null) {
                                qr2 qr2VarA4 = cr6Var5.a();
                                qr2VarA4.c = strA2;
                                fr2VarA6.j = qr2VarA4.a();
                            }
                            hr6.f(new File((File) lxcVar5.g, str3), gr6.a.e(fr2VarA6.a()));
                        } catch (IOException e15) {
                            Log.w("FirebaseCrashlytics", "Could not synthesize final native report file for " + fileN6, e15);
                        }
                        swcVar.s();
                    } else {
                        hctVar.D("Couldn't create directory to store native session files, aborting.", null);
                    }
                }
            }
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        lxcVar = hr6Var.b;
        file = (File) lxcVar.d;
        lxcVar.j(".com.google.firebase.crashlytics");
        lxcVar.j(".com.google.firebase.crashlytics-ndk");
        if (!((String) lxcVar.a).isEmpty()) {
            lxcVar.j(".com.google.firebase.crashlytics.files.v1");
            final String str11 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            file3 = (File) lxcVar.b;
            if (file3.exists() && (list = file3.list(new FilenameFilter() { // from class: kxc
                @Override // java.io.FilenameFilter
                public final boolean accept(File file6, String str12) {
                    return str12.startsWith(str11);
                }
            })) != null) {
                length = list.length;
                while (r10 < length) {
                    lxcVar.j(list[r10]);
                }
            }
        }
        navigableSetC = hr6Var.c();
        if (str != null) {
            navigableSetC.remove(str);
        }
        if (navigableSetC.size() > 8) {
            while (navigableSetC.size() > 8) {
                String str12 = (String) navigableSetC.last();
                strL2 = rr4.l("Removing session over cap: ", str12);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", strL2, null);
                }
                lxc.r(new File(file, str12));
                navigableSetC.remove(str12);
            }
        }
        while (r8.hasNext()) {
            strL = rr4.l("Finalizing report for session ", str8);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strL, null);
            }
            gr6Var = hr6.g;
            sp6 sp6Var2 = hr6.i;
            File file6 = new File(file, str8);
            file6.mkdirs();
            listS = lxc.s(file6.listFiles(sp6Var2));
            if (listS.isEmpty()) {
                strB = d6e.B("Session ", str8, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strB, null);
                }
                j = jCurrentTimeMillis;
            } else {
                Collections.sort(listS);
                arrayList2 = new ArrayList();
                z4 = z3;
                while (r13.hasNext()) {
                    String strE4 = hr6.e(file5);
                    gr6Var.getClass();
                    j2 = jCurrentTimeMillis;
                    jsonReader = new JsonReader(new StringReader(strE4));
                    xr2 xr2VarD2 = gr6.d(jsonReader);
                    jsonReader.close();
                    arrayList2.add(xr2VarD2);
                    if (z4) {
                        name = file5.getName();
                        if (name.startsWith("event") || !name.endsWith("_")) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                    } else {
                        z5 = true;
                    }
                    z4 = z5;
                    jCurrentTimeMillis = j2;
                }
                j = jCurrentTimeMillis;
                if (arrayList2.isEmpty()) {
                    Log.w("FirebaseCrashlytics", "Could not parse event files for session " + str8, null);
                } else {
                    strD = new d2l(lxcVar).d(str8);
                    strA = hr6Var.d.a(str8);
                    File fileN7 = lxcVar.n(str8, "report");
                    String strE5 = hr6.e(fileN7);
                    gr6Var.getClass();
                    gr2 gr2VarI2 = gr6.i(strE5);
                    fr2VarA = gr2VarI2.a();
                    cr6Var = gr2VarI2.k;
                    if (cr6Var != null) {
                        qr2VarA = cr6Var.a();
                        qr2VarA.e = Long.valueOf(j);
                        qr2VarA.f = z4;
                        qr2VarA.m = (byte) (qr2VarA.m | 2);
                        if (strD != null) {
                            qr2VarA.h = new rs2(strD);
                        }
                        fr2VarA.j = qr2VarA.a();
                    }
                    gr2 gr2VarA5 = fr2VarA.a();
                    fr2VarA2 = gr2VarA5.a();
                    fr2VarA2.g = strA;
                    cr6Var2 = gr2VarA5.k;
                    if (cr6Var2 != null) {
                        qr2 qr2VarA5 = cr6Var2.a();
                        qr2VarA5.c = strA;
                        fr2VarA2.j = qr2VarA5.a();
                    }
                    gr2VarA = fr2VarA2.a();
                    cr6Var3 = gr2VarA.k;
                    if (cr6Var3 != null) {
                        throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                    }
                    fr2 fr2VarA7 = gr2VarA.a();
                    qr2 qr2VarA6 = cr6Var3.a();
                    qr2VarA6.k = arrayList2;
                    fr2VarA7.j = qr2VarA6.a();
                    gr2VarA2 = fr2VarA7.a();
                    cr6Var4 = gr2VarA2.k;
                    if (cr6Var4 == null) {
                        str2 = "appQualitySessionId: " + strA;
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", str2, null);
                        }
                        if (z4) {
                            file2 = new File((File) lxcVar.f, ((rr2) cr6Var4).b);
                        } else {
                            file2 = new File((File) lxcVar.e, ((rr2) cr6Var4).b);
                        }
                        hr6.f(file2, gr6.a.e(gr2VarA2));
                    }
                    e = e10;
                    Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileN7, e);
                }
                lxc.r(new File(file, str8));
                z3 = false;
                jCurrentTimeMillis = j;
            }
            lxc.r(new File(file, str8));
            z3 = false;
            jCurrentTimeMillis = j;
        }
        h4d h4dVar2 = hr6Var.c.g().a;
        arrayListB = hr6Var.b();
        size = arrayListB.size();
        i2 = i;
        if (size <= i2) {
            return;
        }
        it = arrayListB.subList(i2, size).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public final void b(String str, Boolean bool) {
        o45 o45Var;
        String str2;
        String str3;
        String str4;
        Integer num;
        Map mapUnmodifiableMap;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strL = rr4.l("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strL, null);
        }
        Locale locale = Locale.US;
        x9g x9gVar = this.f;
        dr5 dr5Var = this.h;
        bv2 bv2Var = new bv2(x9gVar.c, (String) dr5Var.f, (String) dr5Var.g, x9gVar.c().a, xv8.determineFrom((String) dr5Var.d).getId(), (z930) dr5Var.h);
        String str5 = Build.VERSION.RELEASE;
        String str6 = Build.VERSION.CODENAME;
        dv2 dv2Var = new dv2(p45.T());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        o45 o45Var2 = o45.X86_32;
        String str7 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str7)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
            o45Var = o45.UNKNOWN;
        } else {
            o45Var = (o45) o45.b.get(str7.toLowerCase(locale));
            if (o45Var == null) {
                o45Var = o45.UNKNOWN;
            }
        }
        int iOrdinal = o45Var.ordinal();
        String str8 = Build.MODEL;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jS = p45.s(context);
        boolean zS = p45.S();
        int iL = p45.L();
        String str9 = Build.MANUFACTURER;
        String str10 = Build.PRODUCT;
        this.j.c(str, jCurrentTimeMillis, new av2(bv2Var, dv2Var, new cv2(iOrdinal, iAvailableProcessors, jS, blockCount, zS, iL)));
        if (!bool.booleanValue() || str == null) {
            str2 = str6;
            str3 = str9;
            str4 = str10;
        } else {
            lxc lxcVar = this.d;
            synchronized (((String) lxcVar.a)) {
                lxcVar.a = str;
                pih pihVar = (pih) ((AtomicMarkableReference) ((oh9) lxcVar.d).c).getReference();
                synchronized (pihVar) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(pihVar.a));
                }
                str3 = str9;
                str4 = str10;
                str2 = str6;
                ((jr6) ((ko40) lxcVar.c).d).b(new fr8(lxcVar, str, mapUnmodifiableMap, ((lb1) lxcVar.f).m(), (byte) 8));
            }
        }
        fzq fzqVar = this.i;
        ((swc) fzqVar.d).a();
        fzqVar.d = fzq.e;
        if (str != null) {
            fzqVar.d = new gur(((lxc) fzqVar.c).n(str, "userlog"));
        }
        this.l.b(str);
        lxc lxcVar2 = this.m;
        er6 er6Var = (er6) lxcVar2.a;
        Charset charset = dr6.a;
        fr2 fr2Var = new fr2();
        fr2Var.a = "19.2.1";
        dr5 dr5Var2 = er6Var.c;
        String str11 = (String) dr5Var2.a;
        if (str11 == null) {
            k530.j("Null gmpAppId");
            return;
        }
        fr2Var.b = str11;
        x9g x9gVar2 = er6Var.b;
        String str12 = x9gVar2.c().a;
        if (str12 == null) {
            k530.j("Null installationUuid");
            return;
        }
        fr2Var.d = str12;
        fr2Var.e = x9gVar2.c().b;
        fr2Var.f = x9gVar2.c().c;
        String str13 = (String) dr5Var2.f;
        if (str13 == null) {
            k530.j("Null buildVersion");
            return;
        }
        fr2Var.h = str13;
        String str14 = (String) dr5Var2.g;
        if (str14 == null) {
            k530.j("Null displayVersion");
            return;
        }
        fr2Var.i = str14;
        fr2Var.c = 4;
        fr2Var.m = (byte) (fr2Var.m | 1);
        qr2 qr2Var = new qr2();
        qr2Var.f = false;
        byte b = (byte) (qr2Var.m | 2);
        qr2Var.d = jCurrentTimeMillis;
        qr2Var.m = (byte) (b | 1);
        if (str == null) {
            k530.j("Null identifier");
            return;
        }
        qr2Var.b = str;
        String str15 = er6.g;
        if (str15 == null) {
            k530.j("Null generator");
            return;
        }
        qr2Var.a = str15;
        String str16 = x9gVar2.c;
        if (str16 == null) {
            k530.j("Null identifier");
            return;
        }
        z930 z930Var = (z930) dr5Var2.h;
        qr2Var.g = new sr2(str16, str13, str14, x9gVar2.c().a, (String) z930Var.o().c, (String) z930Var.o().d);
        ps2 ps2Var = new ps2();
        ps2Var.a = 3;
        ps2Var.e = (byte) (ps2Var.e | 1);
        if (str5 == null) {
            k530.j("Null version");
            return;
        }
        ps2Var.b = str5;
        if (str2 == null) {
            k530.j("Null buildVersion");
            return;
        }
        ps2Var.c = str2;
        ps2Var.d = p45.T();
        ps2Var.e = (byte) (ps2Var.e | 2);
        qr2Var.i = ps2Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int iIntValue = 7;
        if (!TextUtils.isEmpty(str7) && (num = (Integer) er6.f.get(str7.toLowerCase(locale))) != null) {
            iIntValue = num.intValue();
        }
        int iAvailableProcessors2 = Runtime.getRuntime().availableProcessors();
        long jS2 = p45.s(er6Var.a);
        long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
        boolean zS2 = p45.S();
        int iL2 = p45.L();
        ur2 ur2Var = new ur2();
        ur2Var.a = iIntValue;
        byte b2 = (byte) (ur2Var.j | 1);
        ur2Var.j = b2;
        if (str8 == 0) {
            k530.j("Null model");
            return;
        }
        ur2Var.b = str8;
        ur2Var.c = iAvailableProcessors2;
        ur2Var.d = jS2;
        ur2Var.e = blockCount2;
        ur2Var.f = zS2;
        ur2Var.g = iL2;
        ur2Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | HttpConstants.SP);
        String str17 = str3;
        if (str17 == null) {
            k530.j("Null manufacturer");
            return;
        }
        ur2Var.h = str17;
        String str18 = str4;
        if (str18 == null) {
            k530.j("Null modelClass");
            return;
        }
        ur2Var.i = str18;
        qr2Var.j = ur2Var.a();
        qr2Var.l = 3;
        qr2Var.m = (byte) (qr2Var.m | 4);
        fr2Var.j = qr2Var.a();
        gr2 gr2VarA = fr2Var.a();
        lxc lxcVar3 = ((hr6) lxcVar2.b).b;
        cr6 cr6Var = gr2VarA.k;
        if (cr6Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str19 = ((rr2) cr6Var).b;
        try {
            hr6.g.getClass();
            hr6.f(lxcVar3.n(str19, "report"), gr6.a.e(gr2VarA));
            File fileN = lxcVar3.n(str19, "start-time");
            long j = ((rr2) cr6Var).d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileN), hr6.e);
            try {
                outputStreamWriter.write("");
                fileN.setLastModified(j * 1000);
                outputStreamWriter.close();
            } catch (Throwable th) {
                try {
                    outputStreamWriter.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (IOException e) {
            String strL2 = rr4.l("Could not persist report for session ", str19);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strL2, e);
            }
        }
    }

    public final void c(long j) {
        try {
            if (new File((File) this.g.c, ".ae" + j).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e);
        }
    }

    public final boolean d(dr5 dr5Var) throws Throwable {
        ko40.f();
        ir6 ir6Var = this.n;
        if (ir6Var != null && ir6Var.e.get()) {
            Log.w("FirebaseCrashlytics", "Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Finalizing previously open sessions.", null);
        }
        try {
            a(true, dr5Var, true);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Closed all previously open sessions.", null);
            }
            return true;
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    public final String e() {
        NavigableSet navigableSetC = ((hr6) this.m.b).c();
        if (navigableSetC.isEmpty()) {
            return null;
        }
        return (String) navigableSetC.first();
    }

    public final w470 g() {
        w470 w470VarB;
        ArrayList arrayList = new ArrayList();
        for (File file : lxc.s(((File) this.g.c).listFiles(s))) {
            try {
                long j = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    w470VarB = Tasks.d(null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    w470VarB = Tasks.b(new ScheduledThreadPoolExecutor(1), new wp6(this, j));
                }
                arrayList.add(w470VarB);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return Tasks.e(arrayList);
    }

    public final void h() {
        try {
            String strF = f();
            if (strF != null) {
                try {
                    ((oh9) this.d.e).l("com.crashlytics.version-control-info", strF);
                } catch (IllegalArgumentException e) {
                    Context context = this.a;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            throw e;
                        }
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e2);
        }
    }

    public final void i(w470 w470Var) {
        w470 w470Var2;
        w470 w470VarB;
        hey heyVar = this.o;
        lxc lxcVar = ((hr6) this.m.b).b;
        if (lxc.s(((File) lxcVar.e).listFiles()).isEmpty() && lxc.s(((File) lxcVar.f).listFiles()).isEmpty() && lxc.s(((File) lxcVar.g).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            heyVar.d(Boolean.FALSE);
            return;
        }
        hct hctVar = hct.l;
        hctVar.C("Crash reports are available to be sent.");
        c78 c78Var = this.b;
        if (c78Var.p()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Automatic data collection is enabled. Allowing upload.", null);
            }
            heyVar.d(Boolean.FALSE);
            w470VarB = Tasks.d(Boolean.TRUE);
        } else {
            hctVar.l("Automatic data collection is disabled.");
            hctVar.C("Notifying that unsent reports are available.");
            heyVar.d(Boolean.TRUE);
            synchronized (c78Var.f) {
                w470Var2 = ((hey) c78Var.g).a;
            }
            Task taskOnSuccessTask = w470Var2.onSuccessTask(new ug5());
            hctVar.l("Waiting for send/deleteUnsentReports to be called.");
            w470VarB = oie.B(taskOnSuccessTask, this.p.a);
        }
        w470VarB.onSuccessTask((jr6) this.e.c, new fzq((Object) this, (Object) w470Var, false, (byte) 5));
    }
}
