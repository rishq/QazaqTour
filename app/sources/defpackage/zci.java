package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zci implements Iterator, efh {
    public String b;
    public boolean c;
    public final /* synthetic */ v52 d;

    public zci(v52 v52Var) {
        this.d = v52Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        String line = this.b;
        if (line == null && !this.c) {
            line = ((BufferedReader) this.d.b).readLine();
            this.b = line;
            if (line == null) {
                this.c = true;
            }
        }
        return line != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        String str = this.b;
        this.b = null;
        str.getClass();
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
