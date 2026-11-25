package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class znr {
    public static aor a(String str) throws IOException {
        str.getClass();
        aor aorVar = aor.HTTP_1_0;
        if (str.equals(aorVar.b)) {
            return aorVar;
        }
        aor aorVar2 = aor.HTTP_1_1;
        if (str.equals(aorVar2.b)) {
            return aorVar2;
        }
        aor aorVar3 = aor.H2_PRIOR_KNOWLEDGE;
        if (str.equals(aorVar3.b)) {
            return aorVar3;
        }
        aor aorVar4 = aor.HTTP_2;
        if (str.equals(aorVar4.b)) {
            return aorVar4;
        }
        aor aorVar5 = aor.SPDY_3;
        if (str.equals(aorVar5.b)) {
            return aorVar5;
        }
        aor aorVar6 = aor.QUIC;
        if (str.equals(aorVar6.b)) {
            return aorVar6;
        }
        k530.n("Unexpected protocol: ".concat(str));
        return null;
    }
}
