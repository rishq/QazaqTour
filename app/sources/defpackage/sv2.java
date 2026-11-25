package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sv2 extends swd {
    public final y61 a;
    public final zgj b;
    public final u61 c;

    public sv2(y61 y61Var, zgj zgjVar, u61 u61Var) {
        this.a = y61Var;
        this.b = zgjVar;
        this.c = u61Var;
    }

    @Override // defpackage.swd
    public final void b(y yVar, Fragment fragment) {
        Object fctVar;
        if (((Boolean) this.c.invoke()).booleanValue()) {
            String canonicalName = fragment.getClass().getCanonicalName();
            if (canonicalName == null) {
                canonicalName = fragment.getClass().getSimpleName();
            }
            try {
                ect ectVar = gct.c;
                fctVar = fragment.getResources().getResourceEntryName(fragment.getId());
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                this.b.error("Failed to get resource entry name: " + thB);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            String str = (String) fctVar;
            q activity = fragment.getActivity();
            this.a.invoke("[Amplitude] Fragment Viewed", sjk.e(new Pair("[Amplitude] Fragment Class", canonicalName), new Pair("[Amplitude] Fragment Identifier", str), new Pair("[Amplitude] Screen Name", activity != null ? nn1.y(activity) : null), new Pair("[Amplitude] Fragment Tag", fragment.getTag())));
        }
    }
}
