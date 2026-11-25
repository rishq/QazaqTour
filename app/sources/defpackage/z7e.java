package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z7e implements eaz {
    public final String b;
    public final LinkedHashSet c = ((mfy) new m1e(3).invoke(new mfy())).a;

    public z7e(String str) {
        this.b = str;
    }

    @Override // defpackage.eaz
    public final String getId() {
        return this.b;
    }

    @Override // defpackage.eaz
    public final Set getTargets() {
        return this.c;
    }
}
