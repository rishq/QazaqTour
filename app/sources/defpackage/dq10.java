package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dq10 implements u6l {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    public final u6l a;

    public dq10(u6l u6lVar) {
        this.a = u6lVar;
    }

    @Override // defpackage.u6l
    public final s6l a(Object obj, int i, int i2, bbo bboVar) {
        return this.a.a(new q0f(((Uri) obj).toString()), i, i2, bboVar);
    }

    @Override // defpackage.u6l
    public final boolean b(Object obj) {
        return b.contains(((Uri) obj).getScheme());
    }
}
