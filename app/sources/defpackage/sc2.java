package defpackage;

import android.os.Build;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sc2 {
    public static final sc2 d;
    public final int a;
    public final int b;
    public final cgg c;

    static {
        sc2 sc2Var;
        if (Build.VERSION.SDK_INT >= 33) {
            zfg zfgVar = new zfg(4);
            for (int i = 1; i <= 10; i++) {
                zfgVar.g(Integer.valueOf(va20.s(i)));
            }
            sc2Var = new sc2(zfgVar.i(), 2);
        } else {
            sc2Var = new sc2(2, 10);
        }
        d = sc2Var;
    }

    public sc2(Set set, int i) {
        this.a = i;
        cgg cggVarT = cgg.t(set);
        this.c = cggVarT;
        oc10 it = cggVarT.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.b = iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc2)) {
            return false;
        }
        sc2 sc2Var = (sc2) obj;
        return this.a == sc2Var.a && this.b == sc2Var.b && Objects.equals(this.c, sc2Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        cgg cggVar = this.c;
        return i + (cggVar == null ? 0 : cggVar.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public sc2(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
