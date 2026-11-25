package defpackage;

import java.security.AccessControlException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j0s implements nlh {
    public static final boolean i;
    public static final HashMap j;
    public int[] b;
    public String c;
    public int d;
    public String[] e;
    public String[] f;
    public String[] g;
    public blh h;

    static {
        try {
            i = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            i = false;
        }
        HashMap map = new HashMap();
        j = map;
        map.put(oie.L(new evd("kotlin.jvm.internal.KotlinClass")), blh.CLASS);
        map.put(oie.L(new evd("kotlin.jvm.internal.KotlinFileFacade")), blh.FILE_FACADE);
        map.put(oie.L(new evd("kotlin.jvm.internal.KotlinMultifileClass")), blh.MULTIFILE_CLASS);
        map.put(oie.L(new evd("kotlin.jvm.internal.KotlinMultifileClassPart")), blh.MULTIFILE_CLASS_PART);
        map.put(oie.L(new evd("kotlin.jvm.internal.KotlinSyntheticClass")), blh.SYNTHETIC_CLASS);
    }

    @Override // defpackage.nlh
    public final llh a(jn4 jn4Var, xms xmsVar) {
        blh blhVar;
        if (jn4Var.a().equals(bbh.a)) {
            return new c6j((Object) this, (byte) 12);
        }
        if (i || this.h != null || (blhVar = (blh) j.get(jn4Var)) == null) {
            return null;
        }
        this.h = blhVar;
        return new ykg((Object) this, (byte) 18);
    }
}
