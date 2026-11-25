package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y340 extends gfj {
    public final /* synthetic */ byte d = 0;
    public Long e;
    public Object f;
    public Object g;

    public y340(String str) {
        super((byte) 29);
        HashMap mapN0 = gfj.n0(str);
        if (mapN0 != null) {
            this.e = (Long) mapN0.get(0);
            this.f = (Boolean) mapN0.get(1);
            this.g = (Boolean) mapN0.get(2);
        }
    }

    @Override // defpackage.gfj
    public final HashMap o0() {
        switch (this.d) {
            case 0:
                HashMap map = new HashMap();
                map.put(0, this.e);
                map.put(1, (Long) this.f);
                map.put(2, (Long) this.g);
                return map;
            default:
                HashMap map2 = new HashMap();
                map2.put(0, this.e);
                map2.put(1, (Boolean) this.f);
                map2.put(2, (Boolean) this.g);
                return map2;
        }
    }

    public /* synthetic */ y340() {
        super((byte) 29);
    }
}
