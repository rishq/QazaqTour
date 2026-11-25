package defpackage;

import android.os.StrictMode;
import io.ktor.sse.ServerSentEventKt;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xh9 implements Closeable {
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public BufferedWriter j;
    public int l;
    public long i = 0;
    public final LinkedHashMap k = new LinkedHashMap(0, 0.75f, true);
    public long m = 0;
    public final ThreadPoolExecutor n = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new nh9());
    public final mh9 o = new mh9(this, 0);
    public final boolean f = true;
    public final boolean h = true;
    public final int g = 262144000;

    public xh9(File file) {
        this.b = file;
        this.c = new File(file, "journal");
        this.d = new File(file, "journal.tmp");
        this.e = new File(file, "journal.bkp");
    }

    public static void a(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void c(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void f(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static xh9 i(File file) throws IOException {
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                r(file2, file3, false);
            }
        }
        xh9 xh9Var = new xh9(file);
        if (xh9Var.c.exists()) {
            try {
                xh9Var.m();
                xh9Var.j();
                return xh9Var;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                xh9Var.close();
                sa20.a(xh9Var.b);
            }
        }
        file.mkdirs();
        xh9 xh9Var2 = new xh9(file);
        xh9Var2.q();
        return xh9Var2;
    }

    public static void r(File file, File file2, boolean z) throws IOException {
        if (z) {
            c(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    public final synchronized void b(rc2 rc2Var, boolean z) {
        qh9 qh9Var = (qh9) rc2Var.c;
        if (qh9Var.f != rc2Var) {
            throw new IllegalStateException();
        }
        if (z && !qh9Var.e) {
            for (int i = 0; i < this.h; i++) {
                if (!((boolean[]) rc2Var.d)[i]) {
                    rc2Var.d();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!qh9Var.d[i].exists()) {
                    rc2Var.d();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.h; i2++) {
            File file = qh9Var.d[i2];
            if (!z) {
                c(file);
            } else if (file.exists()) {
                File file2 = qh9Var.c[i2];
                file.renameTo(file2);
                long j = qh9Var.b[i2];
                long length = file2.length();
                qh9Var.b[i2] = length;
                this.i = (this.i - j) + length;
            }
        }
        this.l++;
        qh9Var.f = null;
        if (qh9Var.e || z) {
            qh9Var.e = true;
            this.j.append((CharSequence) "CLEAN");
            this.j.append(' ');
            this.j.append((CharSequence) qh9Var.a);
            this.j.append((CharSequence) qh9Var.a());
            this.j.append('\n');
            if (z) {
                this.m++;
            }
        } else {
            this.k.remove(qh9Var.a);
            this.j.append((CharSequence) "REMOVE");
            this.j.append(' ');
            this.j.append((CharSequence) qh9Var.a);
            this.j.append('\n');
        }
        f(this.j);
        if (this.i > this.g || h()) {
            this.n.submit(this.o);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.j == null) {
                return;
            }
            Iterator it = new ArrayList(this.k.values()).iterator();
            while (it.hasNext()) {
                rc2 rc2Var = ((qh9) it.next()).f;
                if (rc2Var != null) {
                    rc2Var.d();
                }
            }
            w();
            a(this.j);
            this.j = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final rc2 e(String str) {
        synchronized (this) {
            try {
                if (this.j == null) {
                    throw new IllegalStateException("cache is closed");
                }
                qh9 qh9Var = (qh9) this.k.get(str);
                if (qh9Var == null) {
                    qh9Var = new qh9(this, str);
                    this.k.put(str, qh9Var);
                } else if (qh9Var.f != null) {
                    return null;
                }
                rc2 rc2Var = new rc2(this, qh9Var);
                qh9Var.f = rc2Var;
                this.j.append((CharSequence) "DIRTY");
                this.j.append(' ');
                this.j.append((CharSequence) str);
                this.j.append('\n');
                f(this.j);
                return rc2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized xp30 g(String str) {
        if (this.j == null) {
            throw new IllegalStateException("cache is closed");
        }
        qh9 qh9Var = (qh9) this.k.get(str);
        if (qh9Var == null) {
            return null;
        }
        if (!qh9Var.e) {
            return null;
        }
        for (File file : qh9Var.c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.l++;
        this.j.append((CharSequence) "READ");
        this.j.append(' ');
        this.j.append((CharSequence) str);
        this.j.append('\n');
        if (h()) {
            this.n.submit(this.o);
        }
        return new xp30(qh9Var.c);
    }

    public final boolean h() {
        int i = this.l;
        return i >= 2000 && i >= this.k.size();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    public final void j() throws IOException {
        c(this.d);
        Iterator it = this.k.values().iterator();
        while (it.hasNext()) {
            qh9 qh9Var = (qh9) it.next();
            rc2 rc2Var = qh9Var.f;
            ?? r3 = this.h;
            int i = 0;
            if (rc2Var == null) {
                while (i < r3) {
                    this.i += qh9Var.b[i];
                    i++;
                }
            } else {
                qh9Var.f = null;
                while (i < r3) {
                    c(qh9Var.c[i]);
                    c(qh9Var.d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void m() {
        File file = this.c;
        xcx xcxVar = new xcx(new FileInputStream(file), sa20.a);
        try {
            String strA = xcxVar.a();
            String strA2 = xcxVar.a();
            String strA3 = xcxVar.a();
            String strA4 = xcxVar.a();
            String strA5 = xcxVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f ? 1 : 0).equals(strA3) || !Integer.toString(this.h ? 1 : 0).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    o(xcxVar.a());
                    i++;
                } catch (EOFException unused) {
                    this.l = i - this.k.size();
                    if (xcxVar.f == -1) {
                        q();
                    } else {
                        this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), sa20.a));
                    }
                    try {
                        xcxVar.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                xcxVar.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void o(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            k530.n("unexpected journal line: ".concat(str));
            return;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        LinkedHashMap linkedHashMap = this.k;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        qh9 qh9Var = (qh9) linkedHashMap.get(strSubstring);
        if (qh9Var == null) {
            qh9Var = new qh9(this, strSubstring);
            linkedHashMap.put(strSubstring, qh9Var);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                qh9Var.f = new rc2(this, qh9Var);
                return;
            } else {
                if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                    return;
                }
                k530.n("unexpected journal line: ".concat(str));
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(ServerSentEventKt.SPACE);
        qh9Var.e = true;
        qh9Var.f = null;
        if (strArrSplit.length != qh9Var.g.h) {
            i1f.t(Arrays.toString(strArrSplit), "unexpected journal line: ");
            return;
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                qh9Var.b[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                i1f.t(Arrays.toString(strArrSplit), "unexpected journal line: ");
                return;
            }
        }
    }

    public final synchronized void q() {
        try {
            BufferedWriter bufferedWriter = this.j;
            if (bufferedWriter != null) {
                a(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.d), sa20.a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f ? 1 : 0));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.h ? 1 : 0));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (qh9 qh9Var : this.k.values()) {
                    if (qh9Var.f != null) {
                        bufferedWriter2.write("DIRTY " + qh9Var.a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + qh9Var.a + qh9Var.a() + '\n');
                    }
                }
                a(bufferedWriter2);
                if (this.c.exists()) {
                    r(this.c, this.e, true);
                }
                r(this.d, this.c, false);
                this.e.delete();
                this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c, true), sa20.a));
            } catch (Throwable th) {
                a(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    public final void w() {
        while (this.i > this.g) {
            String str = (String) ((Map.Entry) this.k.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.j == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    qh9 qh9Var = (qh9) this.k.get(str);
                    if (qh9Var != null && qh9Var.f == null) {
                        for (int i = 0; i < this.h; i++) {
                            File file = qh9Var.c[i];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j = this.i;
                            long[] jArr = qh9Var.b;
                            this.i = j - jArr[i];
                            jArr[i] = 0;
                        }
                        this.l++;
                        this.j.append((CharSequence) "REMOVE");
                        this.j.append(' ');
                        this.j.append((CharSequence) str);
                        this.j.append('\n');
                        this.k.remove(str);
                        if (h()) {
                            this.n.submit(this.o);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
