package defpackage;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w760 implements s660 {
    public final gv50 a;

    public w760(gv50 gv50Var) {
        this.a = gv50Var;
        if (((wa60) gv50Var.d).a.isEmpty()) {
            return;
        }
        ab60 ab60Var = (ab60) bb60.b.a.get();
        ab60Var = ab60Var == null ? bb60.c : ab60Var;
        jl50.b(gv50Var);
        ab60Var.getClass();
    }

    @Override // defpackage.s660
    public final byte[] f(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Map map = (Map) this.a.b;
        if (bArr.length > 5) {
            List list = (List) map.get(qg60.a(Arrays.copyOf(bArr, 5)));
            if (list == null) {
                list = Collections.EMPTY_LIST;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    return ((s660) ((pb60) it.next()).a).f(bArr, bArr2);
                } catch (GeneralSecurityException unused) {
                }
            }
        }
        List list2 = (List) map.get(qg60.a(j62.l));
        if (list2 == null) {
            list2 = Collections.EMPTY_LIST;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            try {
                return ((s660) ((pb60) it2.next()).a).f(bArr, bArr2);
            } catch (GeneralSecurityException unused2) {
            }
        }
        vf30.h("decryption failed");
        return null;
    }
}
