package defpackage;

import com.qazaqtour.shared.tooltips.domain.Tooltip;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t5z {
    public final hz0 a;
    public final LinkedHashMap b = new LinkedHashMap();

    public t5z(hz0 hz0Var) {
        this.a = hz0Var;
    }

    public final void a(Tooltip tooltip, o3z o3zVar) {
        iv0 iv0Var;
        tooltip.getClass();
        o3zVar.getClass();
        kv0 kv0VarA = r3z.a(tooltip);
        int i = q3z.a[o3zVar.ordinal()];
        if (i == 1) {
            iv0Var = iv0.ClosedTooltip;
        } else if (i == 2) {
            iv0Var = iv0.CtaClicked;
        } else {
            if (i != 3) {
                k530.a();
                return;
            }
            iv0Var = iv0.TooltipFeatureClicked;
        }
        p3z p3zVar = new p3z(kv0VarA, iv0Var, r3z.b(tooltip));
        hz0 hz0Var = this.a;
        hz0Var.b(p3zVar);
        Long l = (Long) this.b.remove(tooltip);
        if (l != null) {
            hz0Var.b(new v3z(System.currentTimeMillis() - l.longValue(), r3z.a(tooltip), r3z.b(tooltip)));
        }
    }

    public final void b(Tooltip tooltip) {
        tooltip.getClass();
        this.b.put(tooltip, Long.valueOf(System.currentTimeMillis()));
        this.a.b(new r5z(r3z.a(tooltip), r3z.b(tooltip)));
    }
}
