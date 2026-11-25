package defpackage;

import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n3o implements fax {
    public static final LinkedHashSet f = new LinkedHashSet();
    public static final igu g = new igu((byte) 4);
    public final mxc a;
    public final us5 b;
    public final Function2 c;
    public final da8 d;
    public final v2y e;

    public n3o(mxc mxcVar, us5 us5Var, da8 da8Var) {
        gsn gsnVar = new gsn((byte) 6);
        mxcVar.getClass();
        this.a = mxcVar;
        this.b = us5Var;
        this.c = gsnVar;
        this.d = da8Var;
        this.e = myh.b(new m3o(this, (byte) 1));
    }

    @Override // defpackage.fax
    public final gax a() {
        String strR = ((oqp) this.e.getValue()).b.r();
        synchronized (g) {
            LinkedHashSet linkedHashSet = f;
            if (linkedHashSet.contains(strR)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + strR + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            linkedHashSet.add(strR);
        }
        return new q3o(this.a, (oqp) this.e.getValue(), this.b, (rfw) this.c.invoke((oqp) this.e.getValue(), this.a), new m3o(this, (byte) 0));
    }
}
