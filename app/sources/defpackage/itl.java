package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class itl extends oul {
    public static final htl Companion = new htl();
    public static final xvh[] d;
    public final qnl b;
    public final qzi c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new prl((byte) 15)), myh.a(f2iVar, new prl((byte) 16))};
    }

    public /* synthetic */ itl(int i, qnl qnlVar, qzi qziVar) {
        this.b = (i & 1) == 0 ? qnl.Lists : qnlVar;
        if ((i & 2) == 0) {
            this.c = null;
        } else {
            this.c = qziVar;
        }
    }

    public final qzi a() {
        return this.c;
    }

    public final qnl b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof itl)) {
            return false;
        }
        itl itlVar = (itl) obj;
        return this.b == itlVar.b && Intrinsics.f(this.c, itlVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        qzi qziVar = this.c;
        return iHashCode + (qziVar == null ? 0 : qziVar.hashCode());
    }

    public final String toString() {
        return "Saved(selectedTab=" + this.b + ", loadConfig=" + this.c + ")";
    }

    public itl(qnl qnlVar, qzi qziVar) {
        qnlVar.getClass();
        this.b = qnlVar;
        this.c = qziVar;
    }

    public /* synthetic */ itl(qnl qnlVar) {
        this(qnlVar, null);
    }
}
