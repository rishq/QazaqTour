package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class es8 {
    public boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final ArrayList e;

    static {
        new es8(true, true, true, true);
        new es8(false, false, false, false);
    }

    public es8(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = new ArrayList();
    }

    public final LinkedHashSet a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (this.a) {
            linkedHashSet.add(wv2.SESSIONS);
        }
        if (this.b) {
            linkedHashSet.add(wv2.APP_LIFECYCLES);
        }
        if (this.c) {
            linkedHashSet.add(wv2.DEEP_LINKS);
        }
        if (this.d) {
            linkedHashSet.add(wv2.SCREEN_VIEWS);
        }
        return linkedHashSet;
    }

    public /* synthetic */ es8() {
        this(true, false, false, false);
    }
}
