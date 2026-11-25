package defpackage;

import java.io.IOException;
import java.net.Socket;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oza {
    public final n1s a;
    public final pxa b;
    public final qza c;
    public final pza d;
    public boolean e;
    public boolean f;
    public final q1s g;

    public oza(n1s n1sVar, pxa pxaVar, qza qzaVar, pza pzaVar) {
        pxaVar.getClass();
        qzaVar.getClass();
        this.a = n1sVar;
        this.b = pxaVar;
        this.c = qzaVar;
        this.d = pzaVar;
        this.g = pzaVar.getConnection();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final IOException a(long j, boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            f(iOException);
        }
        pxa pxaVar = this.b;
        n1s n1sVar = this.a;
        if (z2) {
            if (iOException != null) {
                pxaVar.requestFailed(n1sVar, iOException);
            } else {
                pxaVar.requestBodyEnd(n1sVar, j);
            }
        }
        if (z) {
            if (iOException != null) {
                pxaVar.responseFailed(n1sVar, iOException);
            } else {
                pxaVar.responseBodyEnd(n1sVar, j);
            }
        }
        return n1sVar.g(this, z2, z, iOException);
    }

    public final mza b(n6t n6tVar, boolean z) {
        n6tVar.getClass();
        this.e = z;
        t6t t6tVar = n6tVar.d;
        t6tVar.getClass();
        long jContentLength = t6tVar.contentLength();
        this.b.requestBodyStart(this.a);
        return new mza(this, this.d.d(n6tVar, jContentLength), jContentLength);
    }

    public final p1s c() {
        this.a.j();
        q1s connection = this.d.getConnection();
        connection.getClass();
        Socket socket = connection.d;
        socket.getClass();
        j1s j1sVar = connection.h;
        j1sVar.getClass();
        i1s i1sVar = connection.i;
        i1sVar.getClass();
        socket.setSoTimeout(0);
        connection.k();
        return new p1s(j1sVar, i1sVar, this);
    }

    public final z1s d(kbt kbtVar) throws IOException {
        pza pzaVar = this.d;
        try {
            String strF = kbtVar.g.f("Content-Type");
            if (strF == null) {
                strF = null;
            }
            long jE = pzaVar.e(kbtVar);
            return new z1s(strF, jE, new j1s(new nza(this, pzaVar.b(kbtVar), jE)), (byte) 0);
        } catch (IOException e) {
            this.b.responseFailed(this.a, e);
            f(e);
            throw e;
        }
    }

    public final jbt e(boolean z) throws IOException {
        try {
            jbt jbtVarF = this.d.f(z);
            if (jbtVarF == null) {
                return jbtVarF;
            }
            jbtVarF.m = this;
            return jbtVarF;
        } catch (IOException e) {
            this.b.responseFailed(this.a, e);
            f(e);
            throw e;
        }
    }

    public final void f(IOException iOException) {
        this.f = true;
        this.c.b(iOException);
        q1s connection = this.d.getConnection();
        n1s n1sVar = this.a;
        synchronized (connection) {
            try {
                if (!(iOException instanceof StreamResetException)) {
                    if (!(connection.g != null) || (iOException instanceof ConnectionShutdownException)) {
                        connection.j = true;
                        if (connection.m == 0) {
                            q1s.d(n1sVar.b, connection.b, iOException);
                            connection.l++;
                        }
                    }
                } else if (((StreamResetException) iOException).b == eta.REFUSED_STREAM) {
                    int i = connection.n + 1;
                    connection.n = i;
                    if (i > 1) {
                        connection.j = true;
                        connection.l++;
                    }
                } else if (((StreamResetException) iOException).b != eta.CANCEL || !n1sVar.q) {
                    connection.j = true;
                    connection.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
