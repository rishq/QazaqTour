package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dd2 {
    public boolean a;
    public boolean b;
    public boolean c;

    public /* synthetic */ dd2(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public ed2 a() {
        if (this.a || !(this.b || this.c)) {
            return new ed2(this);
        }
        k530.f("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public boolean b() {
        return (this.c || this.b) && this.a;
    }

    public void c(ArrayList arrayList) {
        if ((this.a || this.b || this.c) && arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((bt8) it.next()).a();
            }
            chj.D("ForceCloseDeferrableSurface", "deferrableSurface closed");
        }
    }

    public fy60 d() {
        if (this.a || !(this.b || this.c)) {
            return new fy60(this);
        }
        k530.f("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }
}
