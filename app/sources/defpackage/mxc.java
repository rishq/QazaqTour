package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mxc implements Closeable {
    public static final qdh b;

    static {
        qdh qdhVar;
        try {
            Class.forName("java.nio.file.Files");
            qdhVar = new r3n();
        } catch (ClassNotFoundException unused) {
            qdhVar = new qdh();
        }
        b = qdhVar;
        String str = oqp.c;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        pk5.E(property, false);
        ClassLoader classLoader = tat.class.getClassLoader();
        classLoader.getClass();
        new tat(classLoader);
    }

    public ygw a(oqp oqpVar) {
        File file = oqpVar.toFile();
        Logger logger = t3o.a;
        return new c82(new FileOutputStream(file, true), new evy());
    }

    public void b(oqp oqpVar, oqp oqpVar2) throws IOException {
        oqpVar2.getClass();
        if (oqpVar.toFile().renameTo(oqpVar2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + oqpVar + " to " + oqpVar2);
    }

    public final void c(oqp oqpVar) throws IOException {
        x42 x42Var = new x42();
        while (oqpVar != null && !h(oqpVar)) {
            x42Var.addFirst(oqpVar);
            oqpVar = oqpVar.b();
        }
        Iterator<E> it = x42Var.iterator();
        while (it.hasNext()) {
            e((oqp) it.next());
        }
    }

    public void e(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        throw new IOException(this + " is read-only");
    }

    public void f(oqp oqpVar) {
        oqpVar.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = oqpVar.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        k530.e(oqpVar, "failed to delete ");
    }

    public final void g(oqp oqpVar) {
        oqpVar.getClass();
        f(oqpVar);
    }

    public final boolean h(oqp oqpVar) {
        oqpVar.getClass();
        return m(oqpVar) != null;
    }

    public List i(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        File file = oqpVar.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                k530.e(oqpVar, "failed to list ");
                return null;
            }
            rbc.m(oqpVar, "no such file: ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(oqpVar.d(str));
        }
        nz4.t(arrayList);
        return arrayList;
    }

    public final c78 j(oqp oqpVar) throws FileNotFoundException {
        oqpVar.getClass();
        c78 c78VarM = m(oqpVar);
        if (c78VarM != null) {
            return c78VarM;
        }
        rbc.m(oqpVar, "no such file: ");
        return null;
    }

    public c78 m(oqp oqpVar) {
        oqpVar.getClass();
        File file = oqpVar.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || file.exists()) {
            return new c78(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
        }
        return null;
    }

    public bch o(oqp oqpVar) {
        return new bch(false, new RandomAccessFile(oqpVar.toFile(), "r"));
    }

    public bch q(oqp oqpVar) {
        oqpVar.getClass();
        return new bch(true, new RandomAccessFile(oqpVar.toFile(), "rw"));
    }

    public ygw r(oqp oqpVar) {
        oqpVar.getClass();
        File file = oqpVar.toFile();
        Logger logger = t3o.a;
        return new c82(new FileOutputStream(file, false), new evy());
    }

    public tsw w(oqp oqpVar) {
        oqpVar.getClass();
        return t3o.a(oqpVar.toFile());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
