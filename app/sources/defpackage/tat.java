package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tat extends mxc {
    public static final oqp f;
    public final ClassLoader c;
    public final mxc d;
    public final v2y e;

    static {
        String str = oqp.c;
        f = pk5.E("/", false);
    }

    public tat(ClassLoader classLoader) {
        classLoader.getClass();
        qdh qdhVar = mxc.b;
        qdhVar.getClass();
        this.c = classLoader;
        this.d = qdhVar;
        this.e = myh.b(new w8r(this, (byte) 18));
    }

    @Override // defpackage.mxc
    public final ygw a(oqp oqpVar) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.mxc
    public final void b(oqp oqpVar, oqp oqpVar2) throws IOException {
        oqpVar2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.mxc
    public final void f(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.mxc
    public final List i(oqp oqpVar) throws FileNotFoundException {
        oqpVar.getClass();
        oqp oqpVar2 = f;
        oqpVar2.getClass();
        String strR = e.a(oqpVar2, oqpVar, true).c(oqpVar2).b.r();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (Pair pair : (List) this.e.getValue()) {
            mxc mxcVar = (mxc) pair.b;
            oqp oqpVar3 = (oqp) pair.c;
            try {
                List listI = mxcVar.i(oqpVar3.d(strR));
                ArrayList<oqp> arrayList = new ArrayList();
                for (Object obj : listI) {
                    if (yg8.M((oqp) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (oqp oqpVar4 : arrayList) {
                    oqpVar4.getClass();
                    String strReplace = StringsKt.Y(oqpVar3.b.r(), oqpVar4.b.r()).replace(CoreConstants.ESCAPE_CHAR, '/');
                    strReplace.getClass();
                    arrayList2.add(oqpVar2.d(strReplace));
                }
                oz4.w(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return CollectionsKt.M0(linkedHashSet);
        }
        rbc.m(oqpVar, "file not found: ");
        return null;
    }

    @Override // defpackage.mxc
    public final c78 m(oqp oqpVar) {
        oqpVar.getClass();
        if (!yg8.M(oqpVar)) {
            return null;
        }
        oqp oqpVar2 = f;
        oqpVar2.getClass();
        String strR = e.a(oqpVar2, oqpVar, true).c(oqpVar2).b.r();
        for (Pair pair : (List) this.e.getValue()) {
            c78 c78VarM = ((mxc) pair.b).m(((oqp) pair.c).d(strR));
            if (c78VarM != null) {
                return c78VarM;
            }
        }
        return null;
    }

    @Override // defpackage.mxc
    public final bch o(oqp oqpVar) throws FileNotFoundException {
        if (!yg8.M(oqpVar)) {
            rbc.m(oqpVar, "file not found: ");
            return null;
        }
        oqp oqpVar2 = f;
        oqpVar2.getClass();
        String strR = e.a(oqpVar2, oqpVar, true).c(oqpVar2).b.r();
        Iterator it = ((List) this.e.getValue()).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            try {
                return ((mxc) pair.b).o(((oqp) pair.c).d(strR));
            } catch (FileNotFoundException unused) {
            }
        }
        rbc.m(oqpVar, "file not found: ");
        return null;
    }

    @Override // defpackage.mxc
    public final bch q(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        throw new IOException("resources are not writable");
    }

    @Override // defpackage.mxc
    public final ygw r(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.mxc
    public final tsw w(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        if (!yg8.M(oqpVar)) {
            rbc.m(oqpVar, "file not found: ");
            return null;
        }
        oqp oqpVar2 = f;
        oqpVar2.getClass();
        URL resource = this.c.getResource(e.a(oqpVar2, oqpVar, false).c(oqpVar2).b.r());
        if (resource == null) {
            rbc.m(oqpVar, "file not found: ");
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        inputStream.getClass();
        return t3o.b(inputStream);
    }
}
