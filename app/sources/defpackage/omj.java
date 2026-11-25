package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class omj extends isp {
    public static final omj i;
    public static final List j;

    static {
        smj smjVar = smj.d;
        n5b n5bVar = new n5b(m5b.Local);
        mn3 mn3Var = nn3.Companion;
        i = new omj("android-trex-low-bandwidth-thresholds", smjVar, n5bVar, new x5b(new LinkedHashMap()), 34);
        j = iz4.j(smjVar, umj.d);
    }

    @Override // defpackage.isp
    public final ptp d(String str, fsp fspVar) {
        jb0 jb0Var = (jb0) fspVar;
        str.getClass();
        jb0Var.getClass();
        return new tmj(str, jb0Var);
    }

    @Override // defpackage.isp
    public final egh e() {
        return jb0.Companion.serializer();
    }

    @Override // defpackage.isp
    public final List g() {
        return j;
    }
}
