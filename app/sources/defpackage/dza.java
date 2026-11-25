package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dza {
    public static final ConcurrentHashMap l = new ConcurrentHashMap();
    public static final ConcurrentHashMap m = new ConcurrentHashMap();
    public final File a;
    public final String b;
    public final z6 c;
    public final zgj d;
    public final i550 e;
    public final String f;
    public final String g;
    public final Set h;
    public final ConcurrentHashMap i;
    public final mil j;
    public final mil k;

    public dza(File file, String str, z6 z6Var, zgj zgjVar, i550 i550Var) {
        Object objPutIfAbsent;
        Object objPutIfAbsent2;
        str.getClass();
        zgjVar.getClass();
        i550Var.getClass();
        this.a = file;
        this.b = str;
        this.c = z6Var;
        this.d = zgjVar;
        this.e = i550Var;
        this.f = "amplitude.events.file.index.".concat(str);
        this.g = "amplitude.events.file.version.".concat(str);
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap.getClass();
        this.h = setNewSetFromMap;
        this.i = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap = l;
        Object objF = concurrentHashMap.get(str);
        if (objF == null && (objPutIfAbsent2 = concurrentHashMap.putIfAbsent(str, (objF = uq50.f()))) != null) {
            objF = objPutIfAbsent2;
        }
        this.j = (mil) objF;
        ConcurrentHashMap concurrentHashMap2 = m;
        Object objF2 = concurrentHashMap2.get(str);
        if (objF2 == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(str, (objF2 = uq50.f()))) != null) {
            objF2 = objPutIfAbsent;
        }
        this.k = (mil) objF2;
        e();
        cn1.e0(new jn5((Object) this, (Continuation) null, (byte) 15));
    }

    public final boolean a(File file) {
        if (file.exists()) {
            return true;
        }
        try {
            file.createNewFile();
            return true;
        } catch (IOException e) {
            this.e.a("Failed to create new storage file: " + e.getMessage());
            this.d.error("Failed to create new storage file: " + file.getPath());
            return false;
        }
    }

    public final File b() {
        ConcurrentHashMap concurrentHashMap = this.i;
        String str = this.b;
        File file = (File) concurrentHashMap.get(str);
        File file2 = this.a;
        if (file == null) {
            File[] fileArrListFiles = file2.listFiles(new xya(this, zoa.m));
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            file = (File) w52.C(0, fileArrListFiles);
        }
        long jF = this.c.f(this.f, 0L);
        if (file == null) {
            file = new File(file2, str + CoreConstants.DASH_CHAR + jF + DiskFileUpload.postfix);
        }
        concurrentHashMap.put(str, file);
        Object obj = concurrentHashMap.get(str);
        obj.getClass();
        return (File) obj;
    }

    public final void c(File file) {
        i(file);
        z6 z6Var = this.c;
        String str = this.f;
        z6Var.h(z6Var.f(str, 0L) + 1, str);
        this.i.remove(this.b);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d0 A[Catch: all -> 0x00ab, TryCatch #1 {all -> 0x00ab, blocks: (B:27:0x007e, B:28:0x008c, B:32:0x0096, B:34:0x009a, B:36:0x00a0, B:41:0x00b2, B:40:0x00af, B:42:0x00b5, B:44:0x00bb, B:46:0x00c1, B:47:0x00c7, B:48:0x00ca, B:50:0x00d0, B:51:0x00d4), top: B:62:0x007e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(String str, yk6 yk6Var) {
        yya yyaVar;
        mil milVar;
        Set set = this.h;
        if (yk6Var instanceof yya) {
            yyaVar = (yya) yk6Var;
            int i = yyaVar.l;
            if ((i & Level.ALL_INT) != 0) {
                yyaVar.l = i - Level.ALL_INT;
            } else {
                yyaVar = new yya(this, yk6Var);
            }
        } else {
            yyaVar = new yya(this, yk6Var);
        }
        Object obj = yyaVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yyaVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            milVar = this.k;
            milVar.getClass();
            yyaVar.h = str;
            yyaVar.i = milVar;
            yyaVar.l = 1;
            if (milVar.a(yyaVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mil milVar2 = yyaVar.i;
            String str2 = yyaVar.h;
            hzg.W(obj);
            milVar = milVar2;
            str = str2;
        }
        try {
            String string = "";
            if (set.contains(str)) {
                set.remove(str);
            } else {
                set.add(str);
                File file = new File(str);
                if (file.exists()) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
                    try {
                        JSONArray jSONArray = new JSONArray();
                        StringBuilder sb = new StringBuilder();
                        char[] cArr = new char[8192];
                        boolean z = false;
                        while (true) {
                            int i3 = bufferedReader.read(cArr);
                            if (i3 == -1) {
                                break;
                            }
                            for (int i4 = 0; i4 < i3; i4++) {
                                char c = cArr[i4];
                                if (c == 0) {
                                    if (sb.length() > 0) {
                                        l(jSONArray, sb.toString());
                                        sb.setLength(0);
                                    }
                                    z = true;
                                } else {
                                    sb.append(c);
                                }
                            }
                        }
                        if (sb.length() > 0) {
                            String string2 = sb.toString();
                            if (z) {
                                l(jSONArray, string2);
                                string = jSONArray.length() > 0 ? jSONArray.toString() : "";
                                string.getClass();
                            } else {
                                string = f(string2, str);
                            }
                        } else {
                            if (jSONArray.length() > 0) {
                            }
                            string.getClass();
                        }
                        bufferedReader.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
            }
            milVar.c(null);
            return string;
        } catch (Throwable th3) {
            milVar.c(null);
            throw th3;
        }
    }

    public final boolean e() {
        File file = this.a;
        try {
            hzg.o(file);
            return true;
        } catch (IOException e) {
            this.e.a("Failed to create directory: " + e.getMessage());
            this.d.error("Failed to create directory for events storage: " + file.getPath());
            return false;
        }
    }

    public final String f(String str, String str2) {
        String str3 = "[" + StringsKt.u0(StringsKt.w0(str, '[', ','), ']', ',') + ']';
        try {
            String string = new JSONArray(str3).toString();
            string.getClass();
            return string;
        } catch (JSONException e) {
            this.e.c(str3);
            StringBuilder sbW = rr4.w("Failed to parse events: ", str3, ", dropping file: ", str2, ", error: ");
            sbW.append(e);
            this.d.error(sbW.toString());
            h(str2);
            return str3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object g(yk6 yk6Var) {
        zya zyaVar;
        mil milVar;
        Object fctVar;
        String str = this.g;
        z6 z6Var = this.c;
        if (yk6Var instanceof zya) {
            zyaVar = (zya) yk6Var;
            int i = zyaVar.k;
            if ((i & Level.ALL_INT) != 0) {
                zyaVar.k = i - Level.ALL_INT;
            } else {
                zyaVar = new zya(this, yk6Var);
            }
        } else {
            zyaVar = new zya(this, yk6Var);
        }
        Object obj = zyaVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zyaVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            mil milVar2 = this.j;
            milVar2.getClass();
            zyaVar.h = milVar2;
            zyaVar.k = 1;
            if (milVar2.a(zyaVar) == vo6Var) {
                return vo6Var;
            }
            milVar = milVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            milVar = zyaVar.h;
            hzg.W(obj);
        }
        try {
            if (z6Var.f(str, 1L) <= 1) {
                File[] fileArrListFiles = this.a.listFiles(new xya(this, zoa.n));
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                ArrayList<File> arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.exists()) {
                        arrayList.add(file);
                    }
                }
                for (File file2 : arrayList) {
                    String strC = zxc.c(file2);
                    if (!c.m(strC, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, false)) {
                        String str2 = '[' + StringsKt.u0(StringsKt.w0(strC, '[', ','), ']', ',') + ']';
                        try {
                            try {
                                ect ectVar = gct.c;
                                m(cn1.q0(new JSONArray(str2)), file2, false);
                                if (byc.i(file2).equals("tmp")) {
                                    c(file2);
                                }
                                fctVar = Unit.a;
                            } catch (Throwable th) {
                                ect ectVar2 = gct.c;
                                fctVar = new fct(th);
                            }
                            Throwable thB = gct.b(fctVar);
                            if (thB == null) {
                                continue;
                            } else {
                                if (!(thB instanceof JSONException)) {
                                    throw thB;
                                }
                                this.d.error("Failed to parse events: " + str2 + ", dropping file: " + file2.getPath() + ", error: " + thB);
                                String path = file2.getPath();
                                path.getClass();
                                h(path);
                            }
                        } catch (CancellationException e) {
                            throw e;
                        }
                    }
                }
                z6Var.h(2L, str);
            }
            Unit unit = Unit.a;
            milVar.c(null);
            return unit;
        } catch (Throwable th2) {
            milVar.c(null);
            throw th2;
        }
    }

    public final boolean h(String str) {
        i550 i550Var = this.e;
        str.getClass();
        this.h.remove(str);
        try {
            boolean zDelete = new File(str).delete();
            if (zDelete) {
                return zDelete;
            }
            i550Var.a("Failed to delete event file");
            return zDelete;
        } catch (Exception e) {
            i550Var.a("Failed to delete event file: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            throw e;
        }
    }

    public final void i(File file) {
        if (!file.exists() || byc.i(file).length() == 0) {
            return;
        }
        String strJ = byc.j(file);
        File file2 = this.a;
        File file3 = new File(file2, strJ);
        if (!file3.exists()) {
            file.renameTo(new File(file2, byc.j(file)));
            return;
        }
        this.d.debug("File already exists: " + file3 + ", handle gracefully.");
        file.renameTo(new File(file2, strJ + CoreConstants.DASH_CHAR + System.currentTimeMillis() + CoreConstants.DASH_CHAR + new Random().nextInt(1000)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(yk6 yk6Var) {
        bza bzaVar;
        mil milVar;
        if (yk6Var instanceof bza) {
            bzaVar = (bza) yk6Var;
            int i = bzaVar.k;
            if ((i & Level.ALL_INT) != 0) {
                bzaVar.k = i - Level.ALL_INT;
            } else {
                bzaVar = new bza(this, yk6Var);
            }
        } else {
            bzaVar = new bza(this, yk6Var);
        }
        Object obj = bzaVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bzaVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            mil milVar2 = this.j;
            milVar2.getClass();
            bzaVar.h = milVar2;
            bzaVar.k = 1;
            if (milVar2.a(bzaVar) == vo6Var) {
                return vo6Var;
            }
            milVar = milVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            milVar = bzaVar.h;
            hzg.W(obj);
        }
        try {
            File fileB = b();
            if (fileB.exists() && fileB.length() > 0) {
                c(fileB);
            }
            return Unit.a;
        } finally {
            milVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, yk6 yk6Var) {
        cza czaVar;
        mil milVar;
        if (yk6Var instanceof cza) {
            czaVar = (cza) yk6Var;
            int i = czaVar.l;
            if ((i & Level.ALL_INT) != 0) {
                czaVar.l = i - Level.ALL_INT;
            } else {
                czaVar = new cza(this, yk6Var);
            }
        } else {
            czaVar = new cza(this, yk6Var);
        }
        Object obj = czaVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = czaVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            milVar = this.j;
            milVar.getClass();
            czaVar.h = str;
            czaVar.i = milVar;
            czaVar.l = 1;
            if (milVar.a(czaVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mil milVar2 = czaVar.i;
            String str2 = czaVar.h;
            hzg.W(obj);
            milVar = milVar2;
            str = str2;
        }
        try {
            if (e()) {
                File fileB = b();
                if (a(fileB)) {
                    do {
                        if (fileB.length() <= 975000) {
                            byte[] bytes = (c.q(str, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "", false) + (char) 0).getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            n(bytes, fileB, true);
                            break;
                        }
                        c(fileB);
                        fileB = b();
                    } while (a(fileB));
                }
            }
            return Unit.a;
        } finally {
            milVar.c(null);
        }
    }

    public final void l(JSONArray jSONArray, String str) {
        try {
            jSONArray.put(new JSONObject(str));
        } catch (JSONException e) {
            this.e.c(str);
            this.d.error("Failed to parse event: " + str + ", error: " + e);
        }
    }

    public final void m(List list, File file, boolean z) {
        zgj zgjVar = this.d;
        i550 i550Var = this.e;
        try {
            String strB0 = CollectionsKt.b0(list, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, null, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, zoa.p, 26);
            file.createNewFile();
            byte[] bytes = strB0.getBytes(Charsets.UTF_8);
            bytes.getClass();
            n(bytes, file, z);
            i(file);
        } catch (IOException e) {
            i550Var.a("Failed to create or write to split file: " + e.getMessage());
            zgjVar.error("Failed to create or write to split file: " + file.getPath());
        } catch (Exception e2) {
            i550Var.a("Failed to write to split file: " + e2.getMessage());
            zgjVar.error("Failed to write to split file: " + file.getPath() + " for error: " + e2.getMessage());
        }
    }

    public final void n(byte[] bArr, File file, boolean z) {
        zgj zgjVar = this.d;
        i550 i550Var = this.e;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, z);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                Unit unit = Unit.a;
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException e) {
            i550Var.a("Error writing to file: " + e.getMessage());
            zgjVar.error("File not found: " + file.getPath());
        } catch (IOException e2) {
            i550Var.a("Error writing to file: " + e2.getMessage());
            zgjVar.error("Failed to write to file: " + file.getPath());
        } catch (SecurityException e3) {
            i550Var.a("Error writing to file: " + e3.getMessage());
            zgjVar.error("Security exception when saving event: " + e3.getMessage());
        } catch (Exception e4) {
            i550Var.a("Error writing to file: " + e4.getMessage());
            zgjVar.error("Failed to write to file: " + file.getPath());
        }
    }
}
