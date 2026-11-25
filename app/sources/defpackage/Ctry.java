package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: try, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class Ctry {
    public final CoroutineContext a;
    public final Object[] b;
    public final cry[] c;
    public int d;

    public Ctry(int i, CoroutineContext coroutineContext) {
        this.a = coroutineContext;
        this.b = new Object[i];
        this.c = new cry[i];
    }

    public final void a(cry cryVar, Object obj) {
        int i = this.d;
        this.b[i] = obj;
        this.d = i + 1;
        this.c[i] = cryVar;
    }

    public final void b(CoroutineContext coroutineContext) {
        cry[] cryVarArr = this.c;
        int length = cryVarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            cry cryVar = cryVarArr[length];
            cryVar.getClass();
            cryVar.q(this.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
