package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ko10 implements uo10 {
    public final UpsellTrigger.Behavioral a;

    public ko10(UpsellTrigger.Behavioral behavioral) {
        this.a = behavioral;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ko10) && this.a == ((ko10) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ClearUpsellCooloff(upsell=" + this.a + ")";
    }
}
