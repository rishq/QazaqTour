package defpackage;

import com.qazaqtour.qazaqtour.ui.map.MapPageContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qdf {
    public final hz0 a;

    public qdf(hz0 hz0Var, byte b) {
        hz0Var.getClass();
        switch (b) {
            case 1:
                this.a = hz0Var;
                break;
            case 2:
                this.a = hz0Var;
                break;
            case 3:
                this.a = hz0Var;
                break;
            case 4:
                this.a = hz0Var;
                break;
            default:
                this.a = hz0Var;
                break;
        }
    }

    public void a(s0k s0kVar, Boolean bool) {
        s0kVar.getClass();
        this.a.b(new e1k(s0kVar.c(), bool, s0kVar.b(), String.valueOf(s0kVar.h()), String.valueOf(s0kVar.j()), s0kVar.g()));
    }

    public void b(long j, ej0 ej0Var, Integer num, Integer num2) {
        ej0Var.getClass();
        this.a.b(new h9f(String.valueOf(j), num != null ? Long.valueOf(num.intValue()) : null, null, ej0Var, num2 != null ? Long.valueOf(num2.intValue()) : null, 12));
    }

    public void c(MapPageContext mapPageContext, boolean z) {
        kl0 kl0Var;
        mapPageContext.getClass();
        switch (cz0.b[mapPageContext.ordinal()]) {
            case 1:
                kl0Var = kl0.Activity;
                break;
            case 2:
                kl0Var = kl0.AddCustomMap;
                break;
            case 3:
                kl0Var = kl0.CustomRoute;
                break;
            case 4:
                kl0Var = kl0.Explore;
                break;
            case 5:
                kl0Var = kl0.Navigator;
                break;
            case 6:
                kl0Var = kl0.SavedMap;
                break;
            case 7:
                kl0Var = kl0.Trail;
                break;
            case 8:
                kl0Var = kl0.UserLists;
                break;
            case 9:
                kl0Var = kl0.Unknown;
                break;
            default:
                k530.a();
                return;
        }
        this.a.b(z ? new kio(kl0Var) : new p0k(null, null, kl0Var, 11));
    }

    public void d(s0k s0kVar, String str, String str2, String str3, Long l) {
        s0kVar.getClass();
        str.getClass();
        str2.getClass();
        this.a.b(new k1k(l != null ? Double.valueOf(l.longValue()) : null, str2, str, s0kVar.b(), String.valueOf(s0kVar.h()), String.valueOf(s0kVar.j()), s0kVar.g(), str3));
    }

    public void e(String str, Long l, String str2, String str3, String str4, String str5, Long l2) {
        str3.getClass();
        str4.getClass();
        this.a.b(new k1k(l2 != null ? Double.valueOf(l2.longValue()) : null, str4, str3, str, null, String.valueOf(l), str2, str5));
    }
}
