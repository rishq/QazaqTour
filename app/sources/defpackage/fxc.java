package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fxc implements fax {
    public static final LinkedHashSet c = new LinkedHashSet();
    public static final Object d = new Object();
    public final Function1 a = new awc((byte) 2);
    public final de1 b;

    public fxc(de1 de1Var) {
        this.b = de1Var;
    }

    @Override // defpackage.fax
    public final gax a() throws IOException {
        File canonicalFile = ((File) this.b.invoke()).getCanonicalFile();
        synchronized (d) {
            String absolutePath = canonicalFile.getAbsolutePath();
            LinkedHashSet linkedHashSet = c;
            if (linkedHashSet.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            absolutePath.getClass();
            linkedHashSet.add(absolutePath);
        }
        return new ixc(canonicalFile, (rfw) this.a.invoke(canonicalFile), new x6a(canonicalFile, (byte) 3));
    }
}
