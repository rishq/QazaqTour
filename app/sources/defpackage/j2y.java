package defpackage;

import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j2y extends bl20 {
    public static final SimpleDateFormat f = new SimpleDateFormat("HH:mm:ss", Locale.US);
    public final pyx c;
    public final e6x d;
    public final g1s e;

    public j2y(fzx fzxVar, pyx pyxVar) {
        fzxVar.getClass();
        pyxVar.getClass();
        this.c = pyxVar;
        e6x e6xVarO = al6.O(CollectionsKt.Q0(g1y.getEntries()));
        this.d = e6xVarO;
        this.e = oo3.U(j740.v(new nfd(e6xVarO, fzxVar.f, new d90(this, null, (byte) 21))), a930.G(this), new t4x(5000L, Long.MAX_VALUE), new o2y(isg.H(new n2y[0]), false, null));
    }
}
