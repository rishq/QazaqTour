package bo.p000app;

import android.content.pm.PackageInstaller;
import com.braze.support.BrazeLogger;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.k530;
import io.ktor.sse.ServerSentEventKt;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {
    static final Pattern o = Pattern.compile("[a-z0-9_-]{1,120}");
    private static final String p = BrazeLogger.getBrazeLogTag((Class<?>) o0.class);
    private static final OutputStream q = new b();
    private final File a;
    private final File b;
    private final File c;
    private final File d;
    private final int e;
    private long f;
    private final int g;
    private Writer i;
    private int k;
    private long h = 0;
    private final LinkedHashMap<String, u0> j = new LinkedHashMap<>(0, 0.75f, true);
    private long l = 0;
    final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    private final Callable<Void> n = new a();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Callable<Void> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (o0.this) {
                try {
                    if (o0.this.i == null) {
                        return null;
                    }
                    o0.this.i();
                    if (o0.this.e()) {
                        o0.this.h();
                        o0.this.k = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private o0(File file, int i, int i2, long j) {
        this.a = file;
        this.e = i;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.g = i2;
        this.f = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(c cVar, boolean z) {
        u0 u0Var = cVar.a;
        if (u0Var.d != cVar) {
            throw new IllegalStateException();
        }
        if (z && !u0Var.c) {
            for (int i = 0; i < this.g; i++) {
                if (!cVar.b[i]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!u0Var.b(i).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.g; i2++) {
            File fileB = u0Var.b(i2);
            if (!z) {
                a(fileB);
            } else if (fileB.exists()) {
                File fileA = u0Var.a(i2);
                fileB.renameTo(fileA);
                long j = u0Var.b[i2];
                long length = fileA.length();
                u0Var.b[i2] = length;
                this.h = (this.h - j) + length;
            }
        }
        this.k++;
        u0Var.d = null;
        if (u0Var.c || z) {
            u0Var.c = true;
            this.i.write("CLEAN " + u0Var.a + u0Var.a() + '\n');
            if (z) {
                long j2 = this.l;
                this.l = 1 + j2;
                u0Var.e = j2;
            }
        } else {
            this.j.remove(u0Var.a);
            this.i.write("REMOVE " + u0Var.a + '\n');
        }
        this.i.flush();
        if (this.h > this.f || e()) {
            this.m.submit(this.n);
        }
    }

    private void c(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            k530.n("unexpected journal line: ".concat(str));
            return;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        u0 u0Var = this.j.get(strSubstring);
        if (u0Var == null) {
            u0Var = new u0(strSubstring, this.g, this.a);
            this.j.put(strSubstring, u0Var);
        }
        a aVar = null;
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(ServerSentEventKt.SPACE);
            u0Var.c = true;
            u0Var.d = null;
            u0Var.b(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            u0Var.d = new c(this, u0Var, aVar);
        } else {
            if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                return;
            }
            k530.n("unexpected journal line: ".concat(str));
        }
    }

    private void e(String str) {
        if (o.matcher(str).matches()) {
            return;
        }
        k530.l(d6e.B("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
    }

    private void f() throws IOException {
        a(this.c);
        Iterator<u0> it = this.j.values().iterator();
        while (it.hasNext()) {
            u0 next = it.next();
            int i = 0;
            if (next.d == null) {
                while (i < this.g) {
                    this.h += next.b[i];
                    i++;
                }
            } else {
                next.d = null;
                while (i < this.g) {
                    a(next.a(i));
                    a(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private void g() {
        n5 n5Var = new n5(new FileInputStream(this.b), o6.a);
        try {
            String strC = n5Var.c();
            String strC2 = n5Var.c();
            String strC3 = n5Var.c();
            String strC4 = n5Var.c();
            String strC5 = n5Var.c();
            if (!"libcore.io.DiskLruCache".equals(strC) || !"1".equals(strC2) || !Integer.toString(this.e).equals(strC3) || !Integer.toString(this.g).equals(strC4) || !"".equals(strC5)) {
                throw new IOException("unexpected journal header: [" + strC + ", " + strC2 + ", " + strC4 + ", " + strC5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    c(n5Var.c());
                    i++;
                } catch (EOFException unused) {
                    this.k = i - this.j.size();
                    if (n5Var.b()) {
                        h();
                    } else {
                        this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), o6.a));
                    }
                    o6.a(n5Var);
                    return;
                }
            }
        } catch (Throwable th) {
            o6.a(n5Var);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void h() {
        try {
            Writer writer = this.i;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), o6.a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (u0 u0Var : this.j.values()) {
                    if (u0Var.d != null) {
                        bufferedWriter.write("DIRTY " + u0Var.a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + u0Var.a + u0Var.a() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.b.exists()) {
                    a(this.b, this.d, true);
                }
                a(this.c, this.b, false);
                this.d.delete();
                this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), o6.a));
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        while (this.h > this.f) {
            d(this.j.entrySet().iterator().next().getKey());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized d b(String str) throws Throwable {
        Object fileInputStream;
        Throwable th;
        PackageInstaller.Session session;
        try {
            b();
            e(str);
            u0 u0Var = this.j.get(str);
            if (u0Var == null) {
                return null;
            }
            if (!u0Var.c) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.g];
            for (int i = 0; i < this.g; i++) {
                try {
                    try {
                        try {
                            fileInputStream = new FileInputStream(u0Var.a(i));
                            inputStreamArr[i] = fileInputStream;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = this;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                    }
                } catch (FileNotFoundException unused) {
                    for (int i2 = 0; i2 < this.g && (session = inputStreamArr[i2]) != 0; i2++) {
                        o6.a(session);
                    }
                    return null;
                }
            }
            this.k++;
            this.i.append((CharSequence) ("READ " + str + '\n'));
            if (e()) {
                this.m.submit(this.n);
            }
            return new d(this, str, u0Var.e, inputStreamArr, u0Var.b, null);
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = this;
        }
        th = th;
        throw th;
    }

    public synchronized boolean d(String str) {
        try {
            b();
            e(str);
            u0 u0Var = this.j.get(str);
            if (u0Var != null && u0Var.d == null) {
                for (int i = 0; i < this.g; i++) {
                    File fileA = u0Var.a(i);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException("failed to delete " + fileA);
                    }
                    long j = this.h;
                    long[] jArr = u0Var.b;
                    this.h = j - jArr[i];
                    jArr[i] = 0;
                }
                this.k++;
                this.i.append((CharSequence) ("REMOVE " + str + '\n'));
                this.j.remove(str);
                if (e()) {
                    this.m.submit(this.n);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public final class c {
        private final u0 a;
        private final boolean[] b;
        private boolean c;
        private boolean d;

        private c(u0 u0Var) {
            this.a = u0Var;
            this.b = u0Var.c ? null : new boolean[o0.this.g];
        }

        public OutputStream a(int i) {
            FileOutputStream fileOutputStream;
            a aVar;
            a aVar2 = null;
            if (i < 0 || i >= o0.this.g) {
                k530.b(o0.this.g, fbu.o(i, "Expected index ", " to be greater than 0 and less than the maximum value count of "));
                return null;
            }
            synchronized (o0.this) {
                try {
                    u0 u0Var = this.a;
                    if (u0Var.d != this) {
                        throw new IllegalStateException();
                    }
                    if (!u0Var.c) {
                        this.b[i] = true;
                    }
                    File fileB = u0Var.b(i);
                    try {
                        fileOutputStream = new FileOutputStream(fileB);
                    } catch (FileNotFoundException unused) {
                        o0.this.a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileB);
                        } catch (FileNotFoundException unused2) {
                            return o0.q;
                        }
                    }
                    aVar = new a(this, fileOutputStream, aVar2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }

        public void b() {
            boolean z = this.c;
            o0 o0Var = o0.this;
            if (z) {
                o0Var.a(this, false);
                o0.this.d(this.a.a);
            } else {
                o0Var.a(this, true);
            }
            this.d = true;
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a extends FilterOutputStream {
            private a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            public /* synthetic */ a(c cVar, OutputStream outputStream, a aVar) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }
        }

        public /* synthetic */ c(o0 o0Var, u0 u0Var, a aVar) {
            this(u0Var);
        }

        public void a() {
            o0.this.a(this, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public final class d implements Closeable {
        private final String b;
        private final long c;
        private final InputStream[] d;
        private final long[] e;

        private d(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.b = str;
            this.c = j;
            this.d = inputStreamArr;
            this.e = jArr;
        }

        public InputStream a(int i) {
            return this.d[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.d) {
                o6.a(inputStream);
            }
        }

        public /* synthetic */ d(o0 o0Var, String str, long j, InputStream[] inputStreamArr, long[] jArr, a aVar) {
            this(str, j, inputStreamArr, jArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        int i = this.k;
        return i >= 2000 && i >= this.j.size();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class b extends OutputStream {
        @Override // java.io.OutputStream
        public void write(int i) {
        }
    }

    private void b() {
        if (this.i != null) {
            return;
        }
        k530.f("cache is closed");
    }

    public void d() throws IOException {
        c();
        o6.a(this.a);
    }

    public synchronized void c() {
        try {
            if (this.i == null) {
                return;
            }
            Iterator it = new ArrayList(this.j.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((u0) it.next()).d;
                if (cVar != null) {
                    cVar.a();
                }
            }
            i();
            this.i.close();
            this.i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static o0 a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            k530.l("maxSize <= 0");
            return null;
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    a(file2, file3, false);
                }
            }
            o0 o0Var = new o0(file, i, i2, j);
            if (o0Var.b.exists()) {
                try {
                    o0Var.g();
                    o0Var.f();
                    return o0Var;
                } catch (IOException e) {
                    BrazeLogger.w(p, "DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    o0Var.d();
                }
            }
            file.mkdirs();
            o0 o0Var2 = new o0(file, i, i2, j);
            o0Var2.h();
            return o0Var2;
        }
        k530.l("valueCount <= 0");
        return null;
    }

    private static void a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void a(File file, File file2, boolean z) throws IOException {
        if (z) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public c a(String str) {
        return a(str, -1L);
    }

    private synchronized c a(String str, long j) {
        b();
        e(str);
        u0 u0Var = this.j.get(str);
        a aVar = null;
        if (j != -1 && (u0Var == null || u0Var.e != j)) {
            return null;
        }
        if (u0Var == null) {
            u0Var = new u0(str, this.g, this.a);
            this.j.put(str, u0Var);
        } else if (u0Var.d != null) {
            return null;
        }
        c cVar = new c(this, u0Var, aVar);
        u0Var.d = cVar;
        this.i.write("DIRTY " + str + '\n');
        this.i.flush();
        return cVar;
    }
}
