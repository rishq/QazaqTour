package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w040 {
    public long a;
    public final int b;
    public final Serializable c;
    public final Object d;

    public w040(File file) {
        this.c = new LinkedHashMap(16, 0.75f, true);
        this.a = 0L;
        this.d = new tg10(file);
        this.b = 20971520;
    }

    public static int d(InputStream inputStream) {
        return (l(inputStream) << 24) | l(inputStream) | (l(inputStream) << 8) | (l(inputStream) << 16);
    }

    public static long e(InputStream inputStream) {
        return (((long) l(inputStream)) & 255) | ((((long) l(inputStream)) & 255) << 8) | ((((long) l(inputStream)) & 255) << 16) | ((((long) l(inputStream)) & 255) << 24) | ((((long) l(inputStream)) & 255) << 32) | ((((long) l(inputStream)) & 255) << 40) | ((((long) l(inputStream)) & 255) << 48) | ((((long) l(inputStream)) & 255) << 56);
    }

    public static String g(nr3 nr3Var) {
        return new String(k(nr3Var, e(nr3Var)), "UTF-8");
    }

    public static void h(BufferedOutputStream bufferedOutputStream, int i) throws IOException {
        bufferedOutputStream.write(i & 255);
        bufferedOutputStream.write((i >> 8) & 255);
        bufferedOutputStream.write((i >> 16) & 255);
        bufferedOutputStream.write((i >> 24) & 255);
    }

    public static void i(BufferedOutputStream bufferedOutputStream, long j) throws IOException {
        bufferedOutputStream.write((byte) j);
        bufferedOutputStream.write((byte) (j >>> 8));
        bufferedOutputStream.write((byte) (j >>> 16));
        bufferedOutputStream.write((byte) (j >>> 24));
        bufferedOutputStream.write((byte) (j >>> 32));
        bufferedOutputStream.write((byte) (j >>> 40));
        bufferedOutputStream.write((byte) (j >>> 48));
        bufferedOutputStream.write((byte) (j >>> 56));
    }

    public static void j(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        i(bufferedOutputStream, length);
        bufferedOutputStream.write(bytes, 0, length);
    }

    public static byte[] k(nr3 nr3Var, long j) throws IOException {
        long j2 = nr3Var.c - nr3Var.d;
        if (j >= 0 && j <= j2) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(nr3Var).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sbP = fbu.p(j, "streamToBytes length=", ", maxLength=");
        sbP.append(j2);
        throw new IOException(sbP.toString());
    }

    public static int l(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        k530.g();
        return 0;
    }

    public static final String n(String str) {
        int length = str.length() / 2;
        return String.valueOf(String.valueOf(str.substring(0, length).hashCode())).concat(String.valueOf(String.valueOf(str.substring(length).hashCode())));
    }

    public synchronized a040 a(String str) {
        u040 u040Var = (u040) ((LinkedHashMap) this.c).get(str);
        if (u040Var == null) {
            return null;
        }
        File fileF = f(str);
        try {
            nr3 nr3Var = new nr3(new BufferedInputStream(new FileInputStream(fileF)), fileF.length());
            try {
                u040 u040VarA = u040.a(nr3Var);
                if (!TextUtils.equals(str, u040VarA.b)) {
                    s040.a("%s: key=%s, found=%s", fileF.getAbsolutePath(), str, u040VarA.b);
                    u040 u040Var2 = (u040) ((LinkedHashMap) this.c).remove(str);
                    if (u040Var2 != null) {
                        this.a -= u040Var2.a;
                    }
                    nr3Var.close();
                    return null;
                }
                byte[] bArrK = k(nr3Var, nr3Var.c - nr3Var.d);
                a040 a040Var = new a040();
                a040Var.a = bArrK;
                a040Var.b = u040Var.c;
                a040Var.c = u040Var.d;
                a040Var.d = u040Var.e;
                a040Var.e = u040Var.f;
                a040Var.f = u040Var.g;
                List<g040> list = u040Var.h;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (g040 g040Var : list) {
                    treeMap.put(g040Var.a, g040Var.b);
                }
                a040Var.g = treeMap;
                a040Var.h = Collections.unmodifiableList(u040Var.h);
                nr3Var.close();
                return a040Var;
            } catch (Throwable th) {
                nr3Var.close();
                throw th;
            }
        } catch (IOException e) {
            s040.a("%s: %s", fileF.getAbsolutePath(), e.toString());
            synchronized (this) {
                boolean zDelete = f(str).delete();
                u040 u040Var3 = (u040) ((LinkedHashMap) this.c).remove(str);
                if (u040Var3 != null) {
                    this.a -= u040Var3.a;
                }
                if (!zDelete) {
                    s040.a("Could not delete cache entry for key=%s, filename=%s", str, n(str));
                }
                return null;
            }
        }
    }

    public synchronized void b() {
        File fileB = ((v040) this.d).b();
        if (fileB.exists()) {
            File[] fileArrListFiles = fileB.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    try {
                        long length = file.length();
                        nr3 nr3Var = new nr3(new BufferedInputStream(new FileInputStream(file)), length);
                        try {
                            u040 u040VarA = u040.a(nr3Var);
                            u040VarA.a = length;
                            m(u040VarA.b, u040VarA);
                            nr3Var.close();
                        } catch (Throwable th) {
                            nr3Var.close();
                            throw th;
                        }
                    } catch (IOException unused) {
                        file.delete();
                    }
                }
            }
        } else if (!fileB.mkdirs()) {
            s040.b("Unable to create cache dir %s", fileB.getAbsolutePath());
        }
    }

    public synchronized void c(String str, a040 a040Var) {
        try {
            long j = this.a;
            int length = a040Var.a.length;
            long j2 = j + ((long) length);
            int i = this.b;
            if (j2 <= i || length <= i * 0.9f) {
                File fileF = f(str);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileF));
                    u040 u040Var = new u040(str, a040Var);
                    try {
                        h(bufferedOutputStream, 538247942);
                        j(bufferedOutputStream, str);
                        String str2 = u040Var.c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        j(bufferedOutputStream, str2);
                        i(bufferedOutputStream, u040Var.d);
                        i(bufferedOutputStream, u040Var.e);
                        i(bufferedOutputStream, u040Var.f);
                        i(bufferedOutputStream, u040Var.g);
                        List<g040> list = u040Var.h;
                        if (list != null) {
                            h(bufferedOutputStream, list.size());
                            for (g040 g040Var : list) {
                                j(bufferedOutputStream, g040Var.a);
                                j(bufferedOutputStream, g040Var.b);
                            }
                        } else {
                            h(bufferedOutputStream, 0);
                        }
                        bufferedOutputStream.flush();
                        bufferedOutputStream.write(a040Var.a);
                        bufferedOutputStream.close();
                        u040Var.a = fileF.length();
                        m(str, u040Var);
                        if (this.a >= this.b) {
                            if (s040.a) {
                                s040.c("Pruning old cache entries.", new Object[0]);
                            }
                            long j3 = this.a;
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
                            int i2 = 0;
                            while (it.hasNext()) {
                                u040 u040Var2 = (u040) ((Map.Entry) it.next()).getValue();
                                if (f(u040Var2.b).delete()) {
                                    this.a -= u040Var2.a;
                                } else {
                                    String str3 = u040Var2.b;
                                    s040.a("Could not delete cache entry for key=%s, filename=%s", str3, n(str3));
                                }
                                it.remove();
                                i2++;
                                if (this.a < this.b * 0.9f) {
                                    break;
                                }
                            }
                            if (s040.a) {
                                s040.c("pruned %d files, %d bytes, %d ms", Integer.valueOf(i2), Long.valueOf(this.a - j3), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                            }
                        }
                    } catch (IOException e) {
                        s040.a("%s", e.toString());
                        bufferedOutputStream.close();
                        s040.a("Failed to write header for %s", fileF.getAbsolutePath());
                        throw new IOException();
                    }
                } catch (IOException unused) {
                    if (!fileF.delete()) {
                        s040.a("Could not clean up file %s", fileF.getAbsolutePath());
                    }
                    if (!((v040) this.d).b().exists()) {
                        s040.a("Re-initializing cache after external clearing.", new Object[0]);
                        ((LinkedHashMap) this.c).clear();
                        this.a = 0L;
                        b();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public File f(String str) {
        return new File(((v040) this.d).b(), n(str));
    }

    public void m(String str, u040 u040Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        if (linkedHashMap.containsKey(str)) {
            this.a = (u040Var.a - ((u040) linkedHashMap.get(str)).a) + this.a;
        } else {
            this.a += u040Var.a;
        }
        linkedHashMap.put(str, u040Var);
    }

    public w040(f000 f000Var) {
        this.c = new LinkedHashMap(16, 0.75f, true);
        this.a = 0L;
        this.d = f000Var;
        this.b = 5242880;
    }

    public w040(long j, String str, String str2, int i) {
        this.a = j;
        this.c = str;
        this.d = str2;
        this.b = i;
    }
}
