package defpackage;

import com.typesafe.config.ConfigException;
import java.io.IOException;
import java.io.Reader;
import java.net.URL;
import java.util.Enumeration;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wop extends yop {
    public final String e;

    public wop(String str, lp3 lp3Var) {
        this.e = str;
        j(lp3Var);
    }

    @Override // defpackage.yop
    public final ecw b() {
        return ecw.e(null, this.e);
    }

    @Override // defpackage.yop
    public final et5 d() {
        return rr5.e(this.e);
    }

    @Override // defpackage.yop
    public final i2 k(ns5 ns5Var, lp3 lp3Var) throws IOException {
        ClassLoader contextClassLoader = (ClassLoader) lp3Var.f;
        if (contextClassLoader == null) {
            contextClassLoader = Thread.currentThread().getContextClassLoader();
        }
        if (contextClassLoader == null) {
            yll.n("null class loader; pass in a class loader or use Thread.currentThread().setContextClassLoader()", null);
            return null;
        }
        String str = this.e;
        Enumeration<URL> resources = contextClassLoader.getResources(str);
        if (!resources.hasMoreElements()) {
            if (qr5.f()) {
                yop.q("Loading config from class loader " + contextClassLoader + " but there were no resources called " + str);
            }
            k530.n(rr4.l("resource not found on classpath: ", str));
            return null;
        }
        e2 e2VarZ = ccw.Z(ns5Var);
        while (resources.hasMoreElements()) {
            URL urlNextElement = resources.nextElement();
            if (qr5.f()) {
                StringBuilder sbU = u.u("Loading config from resource '", str, "' URL ");
                sbU.append(urlNextElement.toExternalForm());
                sbU.append(" from class loader ");
                sbU.append(contextClassLoader);
                yop.q(sbU.toString());
            }
            vop vopVar = new vop(urlNextElement, lp3Var, str, this);
            e2VarZ = e2VarZ.N(vopVar.i(vopVar.b));
        }
        return e2VarZ;
    }

    @Override // defpackage.yop
    public final Reader m() {
        throw new ConfigException.BugOrBroken("reader() should not be called on resources", null);
    }

    @Override // defpackage.yop
    public final os5 p(String str) {
        if (str.startsWith("/")) {
            return yop.e(str.substring(1), this.b.u(null));
        }
        String str2 = this.e;
        int iLastIndexOf = str2.lastIndexOf(47);
        String strSubstring = iLastIndexOf < 0 ? null : str2.substring(0, iLastIndexOf);
        return strSubstring == null ? yop.e(str, this.b.u(null)) : yop.e(d6e.B(strSubstring, "/", str), this.b.u(null));
    }

    @Override // defpackage.yop
    public final String toString() {
        StringBuilder sb = new StringBuilder(wop.class.getSimpleName());
        sb.append("(");
        return u.p(sb, this.e, ")");
    }
}
