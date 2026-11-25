package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class i920 implements j920 {
    public static final h920 Companion = new h920();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new wx10(5))};
    public final smx a;

    public /* synthetic */ i920(int i, smx smxVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = smxVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i920) && this.a == ((i920) obj).a;
    }

    public final int hashCode() {
        smx smxVar = this.a;
        if (smxVar == null) {
            return 0;
        }
        return smxVar.hashCode();
    }

    public final String toString() {
        return "OnHold(subscriptionPlatform=" + this.a + ")";
    }

    public i920(smx smxVar) {
        this.a = smxVar;
    }
}
