package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ll60 implements Iterator, Closeable {
    public static final k140 h = new k140("eof ", (byte) 1);
    public y040 b;
    public gp8 c;
    public h140 d = null;
    public long e = 0;
    public long f = 0;
    public final ArrayList g = new ArrayList();

    static {
        ml60.b(ll60.class);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final h140 next() {
        h140 h140VarA;
        h140 h140Var = this.d;
        if (h140Var != null && h140Var != h) {
            this.d = null;
            return h140Var;
        }
        gp8 gp8Var = this.c;
        if (gp8Var == null || this.e >= this.f) {
            this.d = h;
            ea20.f();
            return null;
        }
        try {
            synchronized (gp8Var) {
                ((ByteBuffer) this.c.c).position((int) this.e);
                h140VarA = this.b.a(this.c, this);
                this.e = this.c.f();
            }
            return h140VarA;
        } catch (EOFException unused) {
            ea20.f();
            return null;
        } catch (IOException unused2) {
            ea20.f();
            return null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        h140 h140Var = this.d;
        k140 k140Var = h;
        if (h140Var == k140Var) {
            return false;
        }
        if (h140Var != null) {
            return true;
        }
        try {
            this.d = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.d = k140Var;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[");
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                sb.append("]");
                return sb.toString();
            }
            if (i > 0) {
                sb.append(";");
            }
            sb.append(((h140) arrayList.get(i)).toString());
            i++;
        }
    }

    public void close() {
    }
}
