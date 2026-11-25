package com.alltrails.shared.premium.upsell.ui.embedded;

import defpackage.d6e;
import defpackage.h4y;
import defpackage.j740;
import defpackage.ut3;
import defpackage.v30;
import defpackage.vvz;
import defpackage.xvz;
import defpackage.yvz;
import defpackage.zoe;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/alltrails/shared/premium/upsell/ui/embedded/TrailDetailsInlineUpsell$Type", "Lcom/alltrails/shared/premium/upsell/ui/embedded/EmbeddedUpsell$SelfManaged;", "Lvvz;", "shared-premium-upsell-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class TrailDetailsInlineUpsell$Type implements EmbeddedUpsell.SelfManaged<vvz> {
    public final long a;

    public TrailDetailsInlineUpsell$Type(long j) {
        this.a = j;
    }

    @Override // com.alltrails.shared.premium.upsell.ui.embedded.EmbeddedUpsell.SelfManaged
    public final Object a(zoe zoeVar, Continuation continuation) {
        yvz yvzVar = zoeVar.b;
        return ut3.g0(yvzVar.c.b(0L), j740.v(yvzVar.a.a()), yvzVar.d.g(h4y.h), new xvz(yvzVar, null));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TrailDetailsInlineUpsell$Type) && v30.b(this.a, ((TrailDetailsInlineUpsell$Type) obj).a);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("Type(trailId=", v30.d(this.a), ")");
    }
}
