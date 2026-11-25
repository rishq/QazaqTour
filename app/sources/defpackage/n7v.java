package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n7v extends isp {
    public static final n7v i;
    public static final List j;

    static {
        en10 en10Var = en10.d;
        n5b n5bVar = new n5b(m5b.Remote);
        mn3 mn3Var = nn3.Companion;
        i = new n7v("android-growth-rm-upsell-payload-second-page-view", en10Var, n5bVar, new x5b(new LinkedHashMap()), 34);
        j = a.c(en10Var);
    }

    @Override // defpackage.isp
    public final ptp d(String str, fsp fspVar) {
        cc0 cc0Var = (cc0) fspVar;
        str.getClass();
        cc0Var.getClass();
        return new fn10(str, cc0Var);
    }

    @Override // defpackage.isp
    public final egh e() {
        return cc0.Companion.serializer();
    }

    @Override // defpackage.isp
    public final List g() {
        return j;
    }
}
