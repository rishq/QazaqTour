package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zh9 implements Closeable, Flushable {
    public static final Regex r = new Regex("[a-z0-9_-]{1,120}");
    public final oqp b;
    public final long c;
    public final oqp d;
    public final oqp e;
    public final oqp f;
    public final LinkedHashMap g;
    public final mj6 h;
    public long i;
    public int j;
    public i1s k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final wh9 q;

    public zh9(long j, io6 io6Var, mxc mxcVar, oqp oqpVar) {
        this.b = oqpVar;
        this.c = j;
        if (j <= 0) {
            k530.l("maxSize <= 0");
            throw null;
        }
        this.d = oqpVar.d("journal");
        this.e = oqpVar.d("journal.tmp");
        this.f = oqpVar.d("journal.bkp");
        this.g = new LinkedHashMap(0, 0.75f, true);
        this.h = al6.J(f.d(ln1.f(), io6Var.limitedParallelism(1)));
        this.q = new wh9(mxcVar);
    }

    public static void q(String str) {
        if (r.f(str)) {
            return;
        }
        wg3.l(fbu.d('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x011e A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0020, B:15:0x0030, B:23:0x003e, B:26:0x0058, B:30:0x0076, B:32:0x0086, B:34:0x008d, B:27:0x0061, B:29:0x006f, B:38:0x00ad, B:40:0x00b4, B:43:0x00b9, B:45:0x00ca, B:48:0x00cf, B:53:0x010a, B:55:0x0115, B:59:0x011e, B:49:0x00e7, B:51:0x00fc, B:52:0x0107, B:37:0x009d, B:62:0x0123, B:63:0x012a), top: B:66:0x0001 }] */
    public final synchronized void a(oh9 oh9Var, boolean z) {
        sh9 sh9Var = (sh9) oh9Var.c;
        if (!Intrinsics.f(sh9Var.g, oh9Var)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!z || sh9Var.f) {
            for (int i = 0; i < 2; i++) {
                this.q.g((oqp) sh9Var.d.get(i));
            }
        } else {
            for (int i2 = 0; i2 < 2; i2++) {
                if (((boolean[]) oh9Var.b)[i2] && !this.q.h((oqp) sh9Var.d.get(i2))) {
                    oh9Var.d(false);
                    return;
                }
            }
            for (int i3 = 0; i3 < 2; i3++) {
                oqp oqpVar = (oqp) sh9Var.d.get(i3);
                oqp oqpVar2 = (oqp) sh9Var.c.get(i3);
                boolean zH = this.q.h(oqpVar);
                wh9 wh9Var = this.q;
                if (zH) {
                    oqpVar2.getClass();
                    wh9Var.c.b(oqpVar, oqpVar2);
                } else {
                    oqp oqpVar3 = (oqp) sh9Var.c.get(i3);
                    if (!wh9Var.h(oqpVar3)) {
                        i.a(wh9Var.r(oqpVar3));
                    }
                }
                long j = sh9Var.b[i3];
                Long l = (Long) this.q.j(oqpVar2).e;
                long jLongValue = l != null ? l.longValue() : 0L;
                sh9Var.b[i3] = jLongValue;
                this.i = (this.i - j) + jLongValue;
            }
        }
        sh9Var.g = null;
        if (sh9Var.f) {
            m(sh9Var);
            return;
        }
        this.j++;
        i1s i1sVar = this.k;
        i1sVar.getClass();
        if (z || sh9Var.e) {
            sh9Var.e = true;
            i1sVar.L("CLEAN");
            i1sVar.writeByte(32);
            i1sVar.L(sh9Var.a);
            for (long j2 : sh9Var.b) {
                i1sVar.writeByte(32);
                i1sVar.h0(j2);
            }
            i1sVar.writeByte(10);
        } else {
            this.g.remove(sh9Var.a);
            i1sVar.L("REMOVE");
            i1sVar.writeByte(32);
            i1sVar.L(sh9Var.a);
            i1sVar.writeByte(10);
        }
        i1sVar.flush();
        if (this.i > this.c) {
            f();
        } else if (this.j >= 2000) {
            f();
        }
    }

    public final synchronized oh9 b(String str) {
        if (this.n) {
            throw new IllegalStateException("cache is closed");
        }
        q(str);
        e();
        sh9 sh9Var = (sh9) this.g.get(str);
        if ((sh9Var != null ? sh9Var.g : null) != null) {
            return null;
        }
        if (sh9Var != null && sh9Var.h != 0) {
            return null;
        }
        if (!this.o && !this.p) {
            i1s i1sVar = this.k;
            i1sVar.getClass();
            i1sVar.L("DIRTY");
            i1sVar.writeByte(32);
            i1sVar.L(str);
            i1sVar.writeByte(10);
            i1sVar.flush();
            if (this.l) {
                return null;
            }
            if (sh9Var == null) {
                sh9Var = new sh9(this, str);
                this.g.put(str, sh9Var);
            }
            oh9 oh9Var = new oh9(this, sh9Var);
            sh9Var.g = oh9Var;
            return oh9Var;
        }
        f();
        return null;
    }

    public final synchronized uh9 c(String str) {
        uh9 uh9VarA;
        if (this.n) {
            throw new IllegalStateException("cache is closed");
        }
        q(str);
        e();
        sh9 sh9Var = (sh9) this.g.get(str);
        if (sh9Var != null && (uh9VarA = sh9Var.a()) != null) {
            boolean z = true;
            this.j++;
            i1s i1sVar = this.k;
            i1sVar.getClass();
            i1sVar.L("READ");
            i1sVar.writeByte(32);
            i1sVar.L(str);
            i1sVar.writeByte(10);
            if (this.j < 2000) {
                z = false;
            }
            if (z) {
                f();
            }
            return uh9VarA;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.m && !this.n) {
                for (sh9 sh9Var : (sh9[]) this.g.values().toArray(new sh9[0])) {
                    oh9 oh9Var = sh9Var.g;
                    if (oh9Var != null) {
                        sh9 sh9Var2 = (sh9) oh9Var.c;
                        if (Intrinsics.f(sh9Var2.g, oh9Var)) {
                            sh9Var2.f = true;
                        }
                    }
                }
                o();
                al6.Z(this.h, null);
                i1s i1sVar = this.k;
                i1sVar.getClass();
                i1sVar.close();
                this.k = null;
                this.n = true;
                return;
            }
            this.n = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e() {
        try {
            if (this.m) {
                return;
            }
            this.q.f(this.e);
            if (this.q.h(this.f)) {
                boolean zH = this.q.h(this.d);
                wh9 wh9Var = this.q;
                oqp oqpVar = this.f;
                if (zH) {
                    wh9Var.f(oqpVar);
                } else {
                    wh9Var.c.b(oqpVar, this.d);
                }
            }
            if (this.q.h(this.d)) {
                try {
                    i();
                    h();
                    this.m = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        nie.x(this.q, this.b);
                        this.n = false;
                        r();
                        this.m = true;
                    } catch (Throwable th) {
                        this.n = false;
                        throw th;
                    }
                }
            }
            r();
            this.m = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void f() {
        ln1.f0(this.h, null, null, new or(this, null, (byte) 24), 3);
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.m) {
            if (this.n) {
                throw new IllegalStateException("cache is closed");
            }
            o();
            i1s i1sVar = this.k;
            i1sVar.getClass();
            i1sVar.flush();
        }
    }

    public final i1s g() {
        return new i1s(new obc(this.q.c.a(this.d), new vz(this, (byte) 6), (byte) 1));
    }

    public final void h() {
        Iterator it = this.g.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            sh9 sh9Var = (sh9) it.next();
            int i = 0;
            if (sh9Var.g == null) {
                while (i < 2) {
                    j += sh9Var.b[i];
                    i++;
                }
            } else {
                sh9Var.g = null;
                while (i < 2) {
                    oqp oqpVar = (oqp) sh9Var.c.get(i);
                    wh9 wh9Var = this.q;
                    wh9Var.g(oqpVar);
                    wh9Var.g((oqp) sh9Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
        this.i = j;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    public final void i() throws Throwable {
        j1s j1sVarJ = vbh.j(this.q.c.w(this.d));
        try {
            String strJ = j1sVarJ.J(Long.MAX_VALUE);
            String strJ2 = j1sVarJ.J(Long.MAX_VALUE);
            String strJ3 = j1sVarJ.J(Long.MAX_VALUE);
            String strJ4 = j1sVarJ.J(Long.MAX_VALUE);
            String strJ5 = j1sVarJ.J(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strJ) || !"1".equals(strJ2) || !Intrinsics.f(String.valueOf(1), strJ3) || !Intrinsics.f(String.valueOf(2), strJ4) || strJ5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strJ + ", " + strJ2 + ", " + strJ3 + ", " + strJ4 + ", " + strJ5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    j(j1sVarJ.J(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.j = i - this.g.size();
                    if (j1sVarJ.x0()) {
                        this.k = g();
                    } else {
                        r();
                    }
                    Unit unit = Unit.a;
                    try {
                        j1sVarJ.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th == null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                j1sVarJ.close();
            } catch (Throwable th3) {
                lza.a(th, th3);
            }
            if (th == null) {
                throw th;
            }
        }
    }

    public final void j(String str) throws IOException {
        String strSubstring;
        int iQ = StringsKt.Q(str, ' ', 0, 6);
        if (iQ == -1) {
            k530.n("unexpected journal line: ".concat(str));
            return;
        }
        int i = iQ + 1;
        int iQ2 = StringsKt.Q(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.g;
        if (iQ2 == -1) {
            strSubstring = str.substring(i);
            if (iQ == 6 && c.t(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iQ2);
        }
        Object sh9Var = linkedHashMap.get(strSubstring);
        if (sh9Var == null) {
            sh9Var = new sh9(this, strSubstring);
            linkedHashMap.put(strSubstring, sh9Var);
        }
        sh9 sh9Var2 = (sh9) sh9Var;
        if (iQ2 == -1 || iQ != 5 || !c.t(str, "CLEAN", false)) {
            if (iQ2 == -1 && iQ == 5 && c.t(str, "DIRTY", false)) {
                sh9Var2.g = new oh9(this, sh9Var2);
                return;
            } else {
                if (iQ2 == -1 && iQ == 4 && c.t(str, "READ", false)) {
                    return;
                }
                k530.n("unexpected journal line: ".concat(str));
                return;
            }
        }
        List listB0 = StringsKt.b0(str.substring(iQ2 + 1), new char[]{' '});
        sh9Var2.e = true;
        sh9Var2.g = null;
        if (listB0.size() != 2) {
            k530.e(listB0, "unexpected journal line: ");
            return;
        }
        try {
            int size = listB0.size();
            for (int i2 = 0; i2 < size; i2++) {
                sh9Var2.b[i2] = Long.parseLong((String) listB0.get(i2));
            }
        } catch (NumberFormatException unused) {
            k530.e(listB0, "unexpected journal line: ");
        }
    }

    public final void m(sh9 sh9Var) {
        i1s i1sVar;
        int i = sh9Var.h;
        String str = sh9Var.a;
        if (i > 0 && (i1sVar = this.k) != null) {
            i1sVar.L("DIRTY");
            i1sVar.writeByte(32);
            i1sVar.L(str);
            i1sVar.writeByte(10);
            i1sVar.flush();
        }
        if (sh9Var.h > 0 || sh9Var.g != null) {
            sh9Var.f = true;
            return;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.q.g((oqp) sh9Var.c.get(i2));
            long j = this.i;
            long[] jArr = sh9Var.b;
            this.i = j - jArr[i2];
            jArr[i2] = 0;
        }
        this.j++;
        i1s i1sVar2 = this.k;
        if (i1sVar2 != null) {
            i1sVar2.L("REMOVE");
            i1sVar2.writeByte(32);
            i1sVar2.L(str);
            i1sVar2.writeByte(10);
        }
        this.g.remove(str);
        if (this.j >= 2000) {
            f();
        }
    }

    public final void o() {
        while (this.i > this.c) {
            for (sh9 sh9Var : this.g.values()) {
                if (!sh9Var.f) {
                    m(sh9Var);
                }
            }
            return;
        }
        this.o = false;
    }

    public final synchronized void r() {
        Throwable th;
        try {
            i1s i1sVar = this.k;
            if (i1sVar != null) {
                i1sVar.close();
            }
            i1s i1sVarI = vbh.i(this.q.r(this.e));
            try {
                i1sVarI.L("libcore.io.DiskLruCache");
                i1sVarI.writeByte(10);
                i1sVarI.L("1");
                i1sVarI.writeByte(10);
                i1sVarI.h0(1L);
                i1sVarI.writeByte(10);
                i1sVarI.h0(2L);
                i1sVarI.writeByte(10);
                i1sVarI.writeByte(10);
                for (sh9 sh9Var : this.g.values()) {
                    if (sh9Var.g != null) {
                        i1sVarI.L("DIRTY");
                        i1sVarI.writeByte(32);
                        i1sVarI.L(sh9Var.a);
                        i1sVarI.writeByte(10);
                    } else {
                        i1sVarI.L("CLEAN");
                        i1sVarI.writeByte(32);
                        i1sVarI.L(sh9Var.a);
                        for (long j : sh9Var.b) {
                            i1sVarI.writeByte(32);
                            i1sVarI.h0(j);
                        }
                        i1sVarI.writeByte(10);
                    }
                }
                Unit unit = Unit.a;
                try {
                    i1sVarI.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    i1sVarI.close();
                } catch (Throwable th4) {
                    lza.a(th3, th4);
                }
                th = th3;
            }
            if (th != null) {
                throw th;
            }
            boolean zH = this.q.h(this.d);
            wh9 wh9Var = this.q;
            if (zH) {
                wh9Var.c.b(this.d, this.f);
                this.q.c.b(this.e, this.d);
                this.q.f(this.f);
            } else {
                wh9Var.c.b(this.e, this.d);
            }
            this.k = g();
            this.j = 0;
            this.l = false;
            this.p = false;
        } catch (Throwable th5) {
            throw th5;
        }
    }
}
