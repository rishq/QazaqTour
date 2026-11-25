package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class th9 implements Closeable {
    public final String b;
    public final long c;
    public final ArrayList d;
    public final /* synthetic */ yh9 e;

    public th9(yh9 yh9Var, String str, long j, ArrayList arrayList, long[] jArr) {
        str.getClass();
        jArr.getClass();
        this.e = yh9Var;
        this.b = str;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ua20.d((tsw) it.next());
        }
    }
}
