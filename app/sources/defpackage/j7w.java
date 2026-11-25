package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j7w {
    public static final Map a;
    public static final Map b;
    public static final Map c;
    public static final Map d;
    public static final Map e;
    public static final Map f;

    static {
        f7w f7wVar = f7w.Collapsed;
        Pair pair = new Pair(f7wVar, new l6w(175.0f));
        Pair pair2 = new Pair(f7w.MidExpanded, new o6w(0.4f));
        f7w f7wVar2 = f7w.Expanded;
        k6w k6wVar = k6w.b;
        Map mapE = sjk.e(pair, pair2, new Pair(f7wVar2, k6wVar));
        a = mapE;
        b = rjk.b(new Pair(f7wVar, new l6w(30.0f)));
        c = rjk.b(new Pair(f7wVar2, k6wVar));
        d = sjk.i(mapE, new Pair(f7wVar, new l6w(-10.0f)));
        e = sjk.i(mapE, new Pair(f7wVar, new l6w(176.0f)));
        f = rjk.b(new Pair(f7w.Hidden, new l6w(0.0f)));
    }
}
