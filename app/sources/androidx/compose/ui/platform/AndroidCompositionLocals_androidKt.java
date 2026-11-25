package androidx.compose.ui.platform;

import defpackage.bor;
import defpackage.bx9;
import defpackage.p41;
import defpackage.qa0;
import defpackage.qp;
import defpackage.s5j;
import defpackage.vm5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lbor;", "Ll8i;", "getLocalLifecycleOwner", "()Lbor;", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidCompositionLocals_androidKt {
    public static final bx9 a = new bx9(p41.i, (byte) 0);
    public static final bx9 b = new bx9(p41.j, (byte) 1);
    public static final vm5 c = new vm5(qa0.m);
    public static final bx9 d = new bx9(p41.k, (byte) 1);
    public static final bx9 e = new bx9(qp.j, (byte) 1);
    public static final bx9 f = new bx9(p41.l, (byte) 1);

    public static final void a(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final bor getLocalLifecycleOwner() {
        return s5j.a();
    }
}
