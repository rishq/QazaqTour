package defpackage;

import ch.qos.logback.core.joran.action.Action;
import com.typesafe.config.ConfigException;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yop implements os5 {
    public static final t0b d = new t0b((byte) 5);
    public unm a;
    public lp3 b;
    public ns5 c;

    public static wop e(String str, lp3 lp3Var) {
        ClassLoader contextClassLoader = (ClassLoader) lp3Var.f;
        if (contextClassLoader == null) {
            contextClassLoader = Thread.currentThread().getContextClassLoader();
        }
        if (contextClassLoader != null) {
            return new wop(str, lp3Var);
        }
        yll.n("null class loader; pass in a class loader or use Thread.currentThread().setContextClassLoader()", null);
        return null;
    }

    public static yop f(URL url, lp3 lp3Var) {
        File file;
        if (!url.getProtocol().equals(Action.FILE_ATTRIBUTE)) {
            xop xopVar = new xop(url);
            xopVar.j(lp3Var);
            return xopVar;
        }
        try {
            file = new File(url.toURI());
        } catch (IllegalArgumentException unused) {
            file = new File(url.getPath());
        } catch (URISyntaxException unused2) {
            file = new File(url.getPath());
        }
        return new sop(file, lp3Var);
    }

    public static BufferedReader o(InputStream inputStream) {
        try {
            return new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            yll.n("Java runtime does not support UTF-8", e);
            return null;
        }
    }

    public static void q(String str) {
        if (qr5.f()) {
            qr5.e(str);
        }
    }

    public et5 a() {
        return null;
    }

    public ecw b() {
        return ecw.f("properties");
    }

    public final lp3 c(lp3 lp3Var) {
        et5 et5VarD = (et5) lp3Var.c;
        if (et5VarD == null) {
            et5VarD = d();
        }
        if (et5VarD == null) {
            et5VarD = et5.CONF;
        }
        lp3 lp3VarW = lp3Var.w(et5VarD);
        ecw ecwVar = qr5.a;
        try {
            jcw jcwVar = ml6.d;
            y1e y1eVar = (y1e) lp3VarW.e;
            if (y1eVar != jcwVar) {
                lp3VarW = y1eVar != null ? lp3VarW.t(y1eVar.l()) : lp3VarW.t(jcwVar);
            }
            y1e swfVar = (y1e) lp3VarW.e;
            if (swfVar == null) {
                swfVar = new swf((Object) swfVar, (byte) 21);
            }
            return lp3VarW.t(swfVar);
        } catch (ExceptionInInitializerError e) {
            throw rr5.b(e);
        }
    }

    public et5 d() {
        return null;
    }

    public final e2 g() {
        i2 i2VarI = i(this.b);
        if (i2VarI instanceof e2) {
            return (e2) i2VarI;
        }
        throw new ConfigException.WrongType(i2VarI.b, "", "object at file root", i2VarI.l().name());
    }

    public final e2 h(lp3 lp3Var) {
        t0b t0bVar = d;
        LinkedList linkedList = (LinkedList) t0bVar.get();
        if (linkedList.size() >= 50) {
            throw new ConfigException.Parse(this.c, "include statements nested more than 50 times, you probably have a cycle in your includes. Trace: " + linkedList, null);
        }
        linkedList.addFirst(this);
        try {
            i2 i2VarI = i(lp3Var);
            if (!(i2VarI instanceof e2)) {
                throw new ConfigException.WrongType(i2VarI.b, "", "object at file root", i2VarI.l().name());
            }
            e2 e2Var = (e2) i2VarI;
            linkedList.removeFirst();
            if (linkedList.isEmpty()) {
                t0bVar.remove();
            }
            return e2Var;
        } catch (Throwable th) {
            linkedList.removeFirst();
            if (linkedList.isEmpty()) {
                t0bVar.remove();
            }
            throw th;
        }
    }

    public final i2 i(lp3 lp3Var) {
        lp3 lp3VarC = c(lp3Var);
        String str = (String) lp3VarC.d;
        ns5 ns5VarF = str != null ? ecw.f(str) : this.c;
        try {
            return k(ns5VarF, lp3VarC);
        } catch (IOException e) {
            if (lp3VarC.b) {
                q(e.getMessage() + ". Allowing Missing File, this can be turned off by setting ConfigParseOptions.allowMissing = false");
                return new ccw(ecw.f(((ecw) ns5VarF).b() + " (not found)"), Collections.EMPTY_MAP);
            }
            StringBuilder sb = new StringBuilder("exception loading ");
            ecw ecwVar = (ecw) ns5VarF;
            sb.append(ecwVar.b());
            sb.append(": ");
            sb.append(e.getClass().getName());
            sb.append(": ");
            sb.append(e.getMessage());
            q(sb.toString());
            throw new ConfigException.IO(ecwVar, e.getClass().getName() + ": " + e.getMessage(), e);
        }
    }

    public final void j(lp3 lp3Var) {
        this.b = c(lp3Var);
        this.a = new unm(this);
        String str = (String) this.b.d;
        if (str != null) {
            this.c = ecw.f(str);
        } else {
            this.c = b();
        }
    }

    public i2 k(ns5 ns5Var, lp3 lp3Var) throws IOException {
        et5 et5Var = (et5) lp3Var.c;
        Reader readerN = n(lp3Var);
        et5 et5VarA = a();
        if (et5VarA != null) {
            if (qr5.f() && et5Var != null) {
                q("Overriding syntax " + et5Var + " with Content-Type which specified " + et5VarA);
            }
            lp3Var = lp3Var.w(et5VarA);
        }
        try {
            return l(readerN, ns5Var, lp3Var);
        } finally {
            readerN.close();
        }
    }

    public final i2 l(Reader reader, ns5 ns5Var, lp3 lp3Var) throws IOException {
        d2 d2VarK;
        boolean z;
        et5 et5Var;
        y1e y1eVar;
        et5 et5Var2 = (et5) lp3Var.c;
        if (et5Var2 == et5.PROPERTIES) {
            Properties properties = new Properties();
            properties.load(reader);
            return zjr.a(ns5Var, properties.entrySet());
        }
        et5 et5Var3 = et5.JSON;
        i0z i0zVar = new i0z(ns5Var, reader, et5Var2 != et5Var3);
        if (et5Var2 == null) {
            et5Var2 = et5.CONF;
        }
        xq5 xq5Var = new xq5(et5Var2, ns5Var, i0zVar);
        ArrayList arrayList = new ArrayList();
        lxy lxyVarF = xq5Var.f();
        i2 i2VarB = null;
        if (lxyVarF != q0z.a) {
            gww.k(lxyVarF, "token stream did not begin with START, had ");
            return null;
        }
        lxy lxyVarG = xq5Var.g(arrayList);
        if (lxyVarG == q0z.f || lxyVarG == q0z.h) {
            d2VarK = xq5Var.k(lxyVarG);
            z = false;
        } else {
            if (xq5Var.d == et5Var3) {
                if (lxyVarG == q0z.b) {
                    throw xq5Var.h("Empty document");
                }
                throw xq5Var.h("Document must have an object or array at root, unexpected token: " + lxyVarG);
            }
            xq5Var.l(lxyVarG);
            d2VarK = xq5Var.j(false);
            z = true;
        }
        if ((d2VarK instanceof fs5) && z) {
            arrayList.addAll(((bs5) d2VarK).a);
        } else {
            arrayList.add(d2VarK);
        }
        lxy lxyVarG2 = xq5Var.g(arrayList);
        if (lxyVarG2 != q0z.b) {
            throw xq5Var.h("Document has trailing tokens after first object or array: " + lxyVarG2);
        }
        hs5 hs5Var = z ? new hs5(Collections.singletonList(new fs5(arrayList))) : new hs5(arrayList);
        unm unmVar = this.a;
        et5 et5Var4 = (et5) lp3Var.c;
        y1e y1eVar2 = (y1e) lp3Var.e;
        if (y1eVar2 != null) {
            y1eVar = y1eVar2;
            et5Var = et5Var4;
        } else {
            swf swfVar = new swf((Object) y1eVar2, (byte) 21);
            et5Var = et5Var4;
            y1eVar = swfVar;
        }
        qs5 qs5Var = new qs5(et5Var, ns5Var, hs5Var, y1eVar, unmVar);
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            boolean z2 = false;
            for (c2 c2Var : hs5Var.a) {
                if (c2Var instanceof as5) {
                    arrayList2.add(((as5) c2Var).c());
                } else if (c2Var instanceof js5) {
                    lxy lxyVar = ((js5) c2Var).a;
                    lxy lxyVar2 = q0z.a;
                    if (lxyVar instanceof l0z) {
                        qs5Var.a++;
                        if (z2 && i2VarB == null) {
                            arrayList2.clear();
                        } else if (i2VarB != null) {
                            i2 i2VarP = i2VarB.P(i2VarB.b.a(new ArrayList(arrayList2)));
                            arrayList2.clear();
                            return i2VarP;
                        }
                        z2 = true;
                    } else {
                        continue;
                    }
                } else if (c2Var instanceof bs5) {
                    i2VarB = qs5Var.b((bs5) c2Var, arrayList2);
                }
            }
            return i2VarB;
        }
    }

    public Reader m() {
        throw new ConfigException.BugOrBroken("reader() should not be called on props", null);
    }

    public Reader n(lp3 lp3Var) {
        return m();
    }

    public os5 p(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        return e(str, this.b.u(null));
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
