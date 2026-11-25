package defpackage;

import com.alltrails.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hzb implements vgz {
    public final c6x a;
    public final q3c b;
    public final hz0 c;
    public final v7b d;

    public hzb(c6x c6xVar, q3c q3cVar, hz0 hz0Var, v7b v7bVar) {
        c6xVar.getClass();
        q3cVar.getClass();
        hz0Var.getClass();
        v7bVar.getClass();
        this.a = c6xVar;
        this.b = q3cVar;
        this.c = hz0Var;
        this.d = v7bVar;
    }

    public final ae0 a(boolean z) {
        if (z) {
            return ((r7b) this.d.c.get()).l == xh00.Recommended ? ae0.RecommendedCard : ae0.RecentlyViewedCard;
        }
        return ((da4) this.a.getValue()).b;
    }

    public final String b() {
        ktb ktbVar = this.b.J1;
        ktbVar.getClass();
        Object value = ktbVar.b.b.getValue();
        atb atbVar = value instanceof atb ? (atb) value : null;
        vrb vrbVar = atbVar != null ? atbVar.a : null;
        return String.valueOf(vrbVar != null ? Long.valueOf(vrbVar.a) : null);
    }

    public final void c(MapIdentifier mapIdentifier, Integer num, q6p q6pVar) {
        String strB;
        Long trailRemoteId = mapIdentifier.getTrailRemoteId();
        if (trailRemoteId != null) {
            long jLongValue = trailRemoteId.longValue();
            this.d.b(new r8b(yd0.Download, jLongValue, ce0.Trail, num, false));
            ae0 ae0Var = ((da4) this.a.getValue()).b;
            ol0 ol0Var = ol0.Trail;
            if (q6pVar == null || (strB = String.valueOf(q6pVar.a)) == null) {
                strB = b();
            }
            this.c.b(new ba4(jLongValue, ae0Var, ol0Var, null, strB, 8));
        }
    }

    public final void d(long j, boolean z) {
        String strB = b();
        this.c.b(new fhu(a(z), null, Long.valueOf(j), ol0.Trail, null, strB, kl0.Explore, null, 806));
    }

    public final void e(long j, boolean z) {
        this.c.b(new chz(((da4) this.a.getValue()).a, a(z), null, null, null, null, null, b(), null, cv0.Card, String.valueOf(j), 1703417));
    }

    public final void f(long j) {
        String strB = b();
        String strValueOf = String.valueOf(j);
        c6x c6xVar = this.a;
        this.c.b(new chz(((da4) c6xVar.getValue()).a, ((da4) c6xVar.getValue()).b, null, null, null, null, null, strB, null, cv0.StaticMap, strValueOf, 1703417));
    }
}
