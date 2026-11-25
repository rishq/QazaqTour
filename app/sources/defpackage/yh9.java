package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yh9 implements Closeable, Flushable {
    public static final Regex t = new Regex("[a-z0-9_-]{1,120}");
    public static final String u = "CLEAN";
    public static final String v = "DIRTY";
    public static final String w = "REMOVE";
    public static final String x = "READ";
    public final File b;
    public final int c;
    public final File d;
    public final File e;
    public final File f;
    public long g;
    public i1s h;
    public final LinkedHashMap i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public long q;
    public final ley r;
    public final vh9 s;

    public yh9(File file, long j, mey meyVar) {
        file.getClass();
        meyVar.getClass();
        this.b = file;
        this.c = (int) j;
        this.i = new LinkedHashMap(0, 0.75f, true);
        this.r = meyVar.d();
        this.s = new vh9((byte) 0, this, u.p(new StringBuilder(), ua20.h, " Cache"));
        if (j <= 0) {
            k530.l("maxSize <= 0");
            throw null;
        }
        this.d = new File(file, "journal");
        this.e = new File(file, "journal.tmp");
        this.f = new File(file, "journal.bkp");
    }

    public static void w(String str) {
        if (t.f(str)) {
            return;
        }
        wg3.l(fbu.d('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str));
    }

    public final synchronized void a() {
        if (this.n) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void b(oh9 oh9Var, boolean z) {
        rh9 rh9Var = (rh9) oh9Var.c;
        if (!Intrinsics.f(rh9Var.g, oh9Var)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z && !rh9Var.e) {
            for (int i = 0; i < 2; i++) {
                boolean[] zArr = (boolean[]) oh9Var.b;
                zArr.getClass();
                if (!zArr[i]) {
                    oh9Var.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                File file = (File) rh9Var.d.get(i);
                file.getClass();
                if (!file.exists()) {
                    oh9Var.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            File file2 = (File) rh9Var.d.get(i2);
            if (!z || rh9Var.f) {
                file2.getClass();
                if (!file2.delete() && file2.exists()) {
                    throw new IOException("failed to delete " + file2);
                }
            } else {
                ofj ofjVar = ofj.n;
                if (ofjVar.A(file2)) {
                    File file3 = (File) rh9Var.c.get(i2);
                    ofjVar.J(file2, file3);
                    long j = rh9Var.b[i2];
                    long length = file3.length();
                    rh9Var.b[i2] = length;
                    this.g = (this.g - j) + length;
                }
            }
        }
        rh9Var.g = null;
        if (rh9Var.f) {
            q(rh9Var);
            return;
        }
        this.j++;
        i1s i1sVar = this.h;
        i1sVar.getClass();
        if (rh9Var.e || z) {
            rh9Var.e = true;
            i1sVar.L(u);
            i1sVar.writeByte(32);
            i1sVar.L(rh9Var.a);
            for (long j2 : rh9Var.b) {
                i1sVar.writeByte(32);
                i1sVar.h0(j2);
            }
            i1sVar.writeByte(10);
            if (z) {
                long j3 = this.q;
                this.q = 1 + j3;
                rh9Var.i = j3;
            }
        } else {
            this.i.remove(rh9Var.a);
            i1sVar.L(w);
            i1sVar.writeByte(32);
            i1sVar.L(rh9Var.a);
            i1sVar.writeByte(10);
        }
        i1sVar.flush();
        if (this.g > this.c || g()) {
            this.r.c(this.s, 0L);
        }
    }

    public final synchronized oh9 c(long j, String str) {
        str.getClass();
        f();
        a();
        w(str);
        rh9 rh9Var = (rh9) this.i.get(str);
        if (j != -1 && (rh9Var == null || rh9Var.i != j)) {
            return null;
        }
        if ((rh9Var != null ? rh9Var.g : null) != null) {
            return null;
        }
        if (rh9Var != null && rh9Var.h != 0) {
            return null;
        }
        if (!this.o && !this.p) {
            i1s i1sVar = this.h;
            i1sVar.getClass();
            i1sVar.L(v);
            i1sVar.writeByte(32);
            i1sVar.L(str);
            i1sVar.writeByte(10);
            i1sVar.flush();
            if (this.k) {
                return null;
            }
            if (rh9Var == null) {
                rh9Var = new rh9(this, str);
                this.i.put(str, rh9Var);
            }
            oh9 oh9Var = new oh9(this, rh9Var);
            rh9Var.g = oh9Var;
            return oh9Var;
        }
        this.r.c(this.s, 0L);
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.m && !this.n) {
                Collection collectionValues = this.i.values();
                collectionValues.getClass();
                for (rh9 rh9Var : (rh9[]) collectionValues.toArray(new rh9[0])) {
                    oh9 oh9Var = rh9Var.g;
                    if (oh9Var != null) {
                        oh9Var.e();
                    }
                }
                r();
                i1s i1sVar = this.h;
                i1sVar.getClass();
                i1sVar.close();
                this.h = null;
                this.n = true;
                return;
            }
            this.n = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized th9 e(String str) {
        str.getClass();
        f();
        a();
        w(str);
        rh9 rh9Var = (rh9) this.i.get(str);
        if (rh9Var == null) {
            return null;
        }
        th9 th9VarA = rh9Var.a();
        if (th9VarA == null) {
            return null;
        }
        this.j++;
        i1s i1sVar = this.h;
        i1sVar.getClass();
        i1sVar.L(x);
        i1sVar.writeByte(32);
        i1sVar.L(str);
        i1sVar.writeByte(10);
        if (g()) {
            this.r.c(this.s, 0L);
        }
        return th9VarA;
    }

    public final synchronized void f() {
        boolean z;
        try {
            byte[] bArr = ua20.a;
            if (this.m) {
                return;
            }
            ofj ofjVar = ofj.n;
            if (ofjVar.A(this.f)) {
                boolean zA = ofjVar.A(this.d);
                File file = this.f;
                if (zA) {
                    ofjVar.y(file);
                } else {
                    ofjVar.J(file, this.d);
                }
            }
            File file2 = this.f;
            file2.getClass();
            c82 c82VarK = ofjVar.K(file2);
            try {
                try {
                    ofjVar.y(file2);
                    c82VarK.close();
                    z = true;
                } catch (IOException unused) {
                    Unit unit = Unit.a;
                    c82VarK.close();
                    ofjVar.y(file2);
                    z = false;
                }
                this.l = z;
                File file3 = this.d;
                file3.getClass();
                if (file3.exists()) {
                    try {
                        j();
                        i();
                        this.m = true;
                        return;
                    } catch (IOException e) {
                        yeq yeqVar = yeq.a;
                        yeq yeqVar2 = yeq.a;
                        String str = "DiskLruCache " + this.b + " is corrupt: " + e.getMessage() + ", removing";
                        yeqVar2.getClass();
                        yeq.i(5, str, e);
                        try {
                            close();
                            ofj.n.z(this.b);
                            this.n = false;
                            o();
                            this.m = true;
                        } catch (Throwable th) {
                            this.n = false;
                            throw th;
                        }
                    }
                }
                o();
                this.m = true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    vbh.o(c82VarK, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.m) {
            a();
            r();
            i1s i1sVar = this.h;
            i1sVar.getClass();
            i1sVar.flush();
        }
    }

    public final boolean g() {
        int i = this.j;
        return i >= 2000 && i >= this.i.size();
    }

    public final i1s h() {
        c82 c82Var;
        File file = this.d;
        file.getClass();
        try {
            Logger logger = t3o.a;
            c82Var = new c82(new FileOutputStream(file, true), new evy());
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            Logger logger2 = t3o.a;
            c82Var = new c82(new FileOutputStream(file, true), new evy());
        }
        return new i1s(new obc(c82Var, new y31(this, (byte) 5), (byte) 0));
    }

    public final void i() throws IOException {
        ofj ofjVar = ofj.n;
        ofjVar.y(this.e);
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            rh9 rh9Var = (rh9) next;
            int i = 0;
            if (rh9Var.g == null) {
                while (i < 2) {
                    this.g += rh9Var.b[i];
                    i++;
                }
            } else {
                rh9Var.g = null;
                while (i < 2) {
                    ofjVar.y((File) rh9Var.c.get(i));
                    ofjVar.y((File) rh9Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void j() {
        File file = this.d;
        file.getClass();
        j1s j1sVar = new j1s(t3o.a(file));
        try {
            String strJ = j1sVar.J(Long.MAX_VALUE);
            String strJ2 = j1sVar.J(Long.MAX_VALUE);
            String strJ3 = j1sVar.J(Long.MAX_VALUE);
            String strJ4 = j1sVar.J(Long.MAX_VALUE);
            String strJ5 = j1sVar.J(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strJ) || !"1".equals(strJ2) || !Intrinsics.f(String.valueOf(201105), strJ3) || !Intrinsics.f(String.valueOf(2), strJ4) || strJ5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strJ + ", " + strJ2 + ", " + strJ4 + ", " + strJ5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    m(j1sVar.J(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.j = i - this.i.size();
                    if (j1sVar.x0()) {
                        this.h = h();
                    } else {
                        o();
                    }
                    Unit unit = Unit.a;
                    j1sVar.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(j1sVar, th);
                throw th2;
            }
        }
    }

    public final void m(String str) throws IOException {
        String strSubstring;
        int iQ = StringsKt.Q(str, ' ', 0, 6);
        if (iQ == -1) {
            k530.n("unexpected journal line: ".concat(str));
            return;
        }
        int i = iQ + 1;
        int iQ2 = StringsKt.Q(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.i;
        if (iQ2 == -1) {
            strSubstring = str.substring(i);
            String str2 = w;
            if (iQ == str2.length() && c.t(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iQ2);
        }
        rh9 rh9Var = (rh9) linkedHashMap.get(strSubstring);
        if (rh9Var == null) {
            rh9Var = new rh9(this, strSubstring);
            linkedHashMap.put(strSubstring, rh9Var);
        }
        if (iQ2 != -1) {
            String str3 = u;
            if (iQ == str3.length() && c.t(str, str3, false)) {
                List listB0 = StringsKt.b0(str.substring(iQ2 + 1), new char[]{' '});
                rh9Var.e = true;
                rh9Var.g = null;
                listB0.getClass();
                int size = listB0.size();
                rh9Var.j.getClass();
                if (size != 2) {
                    k530.e(listB0, "unexpected journal line: ");
                    return;
                }
                try {
                    int size2 = listB0.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        rh9Var.b[i2] = Long.parseLong((String) listB0.get(i2));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    k530.e(listB0, "unexpected journal line: ");
                    return;
                }
            }
        }
        if (iQ2 == -1) {
            String str4 = v;
            if (iQ == str4.length() && c.t(str, str4, false)) {
                rh9Var.g = new oh9(this, rh9Var);
                return;
            }
        }
        if (iQ2 == -1) {
            String str5 = x;
            if (iQ == str5.length() && c.t(str, str5, false)) {
                return;
            }
        }
        k530.n("unexpected journal line: ".concat(str));
    }

    public final synchronized void o() {
        c82 c82Var;
        try {
            i1s i1sVar = this.h;
            if (i1sVar != null) {
                i1sVar.close();
            }
            File file = this.e;
            file.getClass();
            try {
                Logger logger = t3o.a;
                c82Var = new c82(new FileOutputStream(file, false), new evy());
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                Logger logger2 = t3o.a;
                c82Var = new c82(new FileOutputStream(file, false), new evy());
            }
            i1s i1sVar2 = new i1s(c82Var);
            try {
                i1sVar2.L("libcore.io.DiskLruCache");
                i1sVar2.writeByte(10);
                i1sVar2.L("1");
                i1sVar2.writeByte(10);
                i1sVar2.h0(201105L);
                i1sVar2.writeByte(10);
                i1sVar2.h0(2L);
                i1sVar2.writeByte(10);
                i1sVar2.writeByte(10);
                for (rh9 rh9Var : this.i.values()) {
                    if (rh9Var.g != null) {
                        i1sVar2.L(v);
                        i1sVar2.writeByte(32);
                        i1sVar2.L(rh9Var.a);
                        i1sVar2.writeByte(10);
                    } else {
                        i1sVar2.L(u);
                        i1sVar2.writeByte(32);
                        i1sVar2.L(rh9Var.a);
                        for (long j : rh9Var.b) {
                            i1sVar2.writeByte(32);
                            i1sVar2.h0(j);
                        }
                        i1sVar2.writeByte(10);
                    }
                }
                Unit unit = Unit.a;
                i1sVar2.close();
                ofj ofjVar = ofj.n;
                if (ofjVar.A(this.d)) {
                    ofjVar.J(this.d, this.f);
                }
                ofjVar.J(this.e, this.d);
                ofjVar.y(this.f);
                this.h = h();
                this.k = false;
                this.p = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(i1sVar2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void q(rh9 rh9Var) {
        i1s i1sVar;
        String str = rh9Var.a;
        if (!this.l) {
            if (rh9Var.h > 0 && (i1sVar = this.h) != null) {
                i1sVar.L(v);
                i1sVar.writeByte(32);
                i1sVar.L(str);
                i1sVar.writeByte(10);
                i1sVar.flush();
            }
            if (rh9Var.h > 0 || rh9Var.g != null) {
                rh9Var.f = true;
                return;
            }
        }
        oh9 oh9Var = rh9Var.g;
        if (oh9Var != null) {
            oh9Var.e();
        }
        for (int i = 0; i < 2; i++) {
            File file = (File) rh9Var.c.get(i);
            file.getClass();
            if (!file.delete() && file.exists()) {
                k530.n(rr4.i(file, "failed to delete "));
                return;
            }
            long j = this.g;
            long[] jArr = rh9Var.b;
            this.g = j - jArr[i];
            jArr[i] = 0;
        }
        this.j++;
        i1s i1sVar2 = this.h;
        if (i1sVar2 != null) {
            i1sVar2.L(w);
            i1sVar2.writeByte(32);
            i1sVar2.L(str);
            i1sVar2.writeByte(10);
        }
        this.i.remove(str);
        if (g()) {
            this.r.c(this.s, 0L);
        }
    }

    public final void r() {
        while (this.g > this.c) {
            for (rh9 rh9Var : this.i.values()) {
                if (!rh9Var.f) {
                    q(rh9Var);
                }
            }
            return;
        }
        this.o = false;
    }
}
