package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class brx {
    public final Function0 a;
    public final Function0 b;
    public final Function0 c;
    public final Function1 d;
    public final Function1 e;
    public final Function0 f;
    public final Function0 g;
    public final Function0 h;
    public final Function0 i;
    public final Function0 j;

    public brx(crx crxVar, crx crxVar2, zs4 zs4Var, drx drxVar, drx drxVar2, crx crxVar3) {
        ekx ekxVar = new ekx((byte) 11);
        ekx ekxVar2 = new ekx((byte) 12);
        ekx ekxVar3 = new ekx(HttpConstants.CR);
        ekx ekxVar4 = new ekx((byte) 14);
        this.a = crxVar;
        this.b = crxVar2;
        this.c = zs4Var;
        this.d = drxVar;
        this.e = drxVar2;
        this.f = crxVar3;
        this.g = ekxVar;
        this.h = ekxVar2;
        this.i = ekxVar3;
        this.j = ekxVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof brx)) {
            return false;
        }
        brx brxVar = (brx) obj;
        return this.a.equals(brxVar.a) && this.b.equals(brxVar.b) && this.c.equals(brxVar.c) && this.d.equals(brxVar.d) && this.e.equals(brxVar.e) && this.f.equals(brxVar.f) && this.g.equals(brxVar.g) && this.h.equals(brxVar.h) && this.i.equals(brxVar.i) && this.j.equals(brxVar.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SummaryTabCallbacks(onStatsClick=" + this.a + ", onStampBookClick=" + this.b + ", onLogbookClick=" + this.c + ", onChallengeClick=" + this.d + ", onJoinChallengeClick=" + this.e + ", onYearInReviewClick=" + this.f + ", onFeaturedActivityClick=" + this.g + ", onFeaturedActivityReviewClick=" + this.h + ", onFeaturedActivityShareClick=" + this.i + ", onFeaturedActivityDismissClick=" + this.j + ")";
    }
}
