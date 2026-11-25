package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jaw extends isp {
    public static final jaw i;
    public static final List j;

    static {
        naw nawVar = naw.d;
        i = new jaw("android-trex-rm-sights-and-climbs-upsell", nawVar, new n5b(m5b.Remote), null, 50);
        j = iz4.j(nawVar, qaw.d, raw.d, oaw.d);
    }

    @Override // defpackage.isp
    public final ptp d(String str, fsp fspVar) {
        maw mawVar = (maw) fspVar;
        str.getClass();
        mawVar.getClass();
        return new paw(str, mawVar);
    }

    @Override // defpackage.isp
    public final egh e() {
        return maw.Companion.serializer();
    }

    @Override // defpackage.isp
    public final List g() {
        return j;
    }
}
