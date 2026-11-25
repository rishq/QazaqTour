package defpackage;

import com.qazaqtour.shared.tooltips.domain.Tooltip;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i5z {
    public final Tooltip a;
    public final int b;
    public final guh c;
    public final boolean d;
    public final g4z e;
    public final i1r f;
    public final Integer g;
    public final int h;
    public final Tooltip i;

    /* JADX WARN: Multi-variable type inference failed */
    public i5z(Tooltip tooltip, int i, guh guhVar, boolean z, g4z g4zVar, i1r i1rVar, Integer num) {
        List<Tooltip> tooltips;
        Tooltip tooltip2;
        List<Tooltip> tooltips2;
        tooltip.getClass();
        guhVar.getClass();
        g4zVar.getClass();
        this.a = tooltip;
        this.b = i;
        this.c = guhVar;
        this.d = z;
        this.e = g4zVar;
        this.f = i1rVar;
        this.g = num;
        Tooltip.TooltipSequence tooltipSequence = tooltip instanceof Tooltip.TooltipSequence ? (Tooltip.TooltipSequence) tooltip : null;
        this.h = (tooltipSequence == null || (tooltips2 = tooltipSequence.getTooltips()) == null) ? 0 : tooltips2.size();
        Tooltip.TooltipSequence tooltipSequence2 = tooltip instanceof Tooltip.TooltipSequence ? (Tooltip.TooltipSequence) tooltip : null;
        if (tooltipSequence2 != null && (tooltips = tooltipSequence2.getTooltips()) != null && (tooltip2 = (Tooltip) CollectionsKt.W(i, tooltips)) != null) {
            tooltip = tooltip2;
        }
        this.i = tooltip;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i5z)) {
            return false;
        }
        i5z i5zVar = (i5z) obj;
        return Intrinsics.f(this.a, i5zVar.a) && this.b == i5zVar.b && Intrinsics.f(this.c, i5zVar.c) && this.d == i5zVar.d && Intrinsics.f(this.e, i5zVar.e) && this.f == i5zVar.f && Intrinsics.f(this.g, i5zVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + jg3.b((this.c.hashCode() + d6e.a(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d)) * 31;
        i1r i1rVar = this.f;
        int iHashCode2 = (iHashCode + (i1rVar == null ? 0 : i1rVar.hashCode())) * 31;
        Integer num = this.g;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TooltipUiState(tooltip=");
        sb.append(this.a);
        sb.append(", currentStepIndex=");
        sb.append(this.b);
        sb.append(", targetLayoutCoordinates=");
        sb.append(this.c);
        sb.append(", showArrow=");
        sb.append(this.d);
        sb.append(", anchoring=");
        sb.append(this.e);
        sb.append(", premiumBadge=");
        sb.append(this.f);
        sb.append(", bodyTextOverride=");
        return jwo.l(sb, this.g, ")");
    }
}
