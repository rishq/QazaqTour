package defpackage;

import com.google.gson.Gson;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wic {
    public final hz0 a;
    public final b01 b;
    public final rz0 c;
    public final Gson d;
    public final hm2 e;
    public final a5j f;

    public wic(hz0 hz0Var, b01 b01Var, rz0 rz0Var, Gson gson, hm2 hm2Var, a5j a5jVar) {
        hz0Var.getClass();
        b01Var.getClass();
        rz0Var.getClass();
        gson.getClass();
        a5jVar.getClass();
        this.a = hz0Var;
        this.b = b01Var;
        this.c = rz0Var;
        this.d = gson;
        this.e = hm2Var;
        this.f = a5jVar;
    }

    public static String e(af0 af0Var) {
        switch (ric.a[af0Var.ordinal()]) {
            case 1:
                return "community_feed_load_time";
            case 2:
                return "local_feed_load_time";
            case 3:
                return "my_feed_load_time";
            case 4:
            case 5:
            case 6:
            case 7:
                return "";
            default:
                k530.a();
                return null;
        }
    }

    public final void a(pc0 pc0Var, ae0 ae0Var) {
        ae0Var.getClass();
        pz0 pz0VarA = this.c.a(pc0Var);
        vlc.a.C0099a c0099aA = this.f.a();
        String str = pz0VarA.c;
        long j = pz0VarA.d;
        long j2 = pz0VarA.e;
        long j3 = pz0VarA.f;
        boolean z = pz0VarA.g;
        qf0 qf0Var = pz0VarA.j;
        of0 of0Var = pz0VarA.h;
        long j4 = pz0VarA.i;
        af0 af0Var = pc0Var.d;
        long j5 = pz0VarA.m;
        String name = c0099aA != null ? c0099aA.getName() : null;
        String str2 = name;
        d65 d65Var = new d65(af0Var, j, str2, c0099aA != null ? c0099aA.getId() : null, c0099aA != null ? c0099aA.getType() : null, Long.valueOf(j3), Long.valueOf(j2), j4, of0Var, str, qf0Var, Long.valueOf(j5), Boolean.valueOf(z));
        hz0 hz0Var = this.a;
        hz0Var.b(d65Var);
        ol0 ol0Var = pz0VarA.k;
        if (ol0Var == null) {
            ol0Var = ol0.Unknown;
        }
        hz0Var.b(new ba4(pz0VarA.i, ae0Var, ol0Var, null, null, 24));
    }

    public final void b(qc0 qc0Var) {
        boolean z = qc0Var instanceof pc0;
        hz0 hz0Var = this.a;
        if (!z) {
            if (!(qc0Var instanceof oc0)) {
                k530.a();
                return;
            } else {
                oc0 oc0Var = (oc0) qc0Var;
                hz0Var.b(new d95(0L, String.valueOf(-1L), oc0Var.c, 0L, Double.valueOf(0.0d), null, String.valueOf(-1L), String.valueOf(oc0Var.a), oc0Var.b));
                return;
            }
        }
        pc0 pc0Var = (pc0) qc0Var;
        pz0 pz0VarA = this.c.a(pc0Var);
        of0 of0Var = pc0Var.e;
        if (of0Var == null) {
            of0Var = pz0VarA.h;
        }
        of0 of0Var2 = of0Var;
        vlc.a.C0099a c0099aA = this.f.a();
        String str = pz0VarA.c;
        long j = pz0VarA.d;
        long j2 = pz0VarA.e;
        long j3 = pz0VarA.f;
        boolean z2 = pz0VarA.g;
        long j4 = pz0VarA.i;
        qf0 qf0Var = pz0VarA.j;
        af0 af0Var = pc0Var.d;
        long j5 = pz0VarA.m;
        String name = c0099aA != null ? c0099aA.getName() : null;
        hz0Var.b(new o75(af0Var, j, name, c0099aA != null ? c0099aA.getId() : null, c0099aA != null ? c0099aA.getType() : null, Long.valueOf(j3), Long.valueOf(j2), j4, of0Var2, str, qf0Var, Long.valueOf(j5), Boolean.valueOf(z2)));
    }

    public final void c(pc0 pc0Var) {
        pz0 pz0VarA = this.c.a(pc0Var);
        vlc.a.C0099a c0099aA = this.f.a();
        String str = pz0VarA.c;
        long j = pz0VarA.d;
        long j2 = pz0VarA.e;
        long j3 = pz0VarA.f;
        boolean z = pz0VarA.g;
        qf0 qf0Var = pz0VarA.j;
        of0 of0Var = pz0VarA.h;
        long j4 = pz0VarA.i;
        af0 af0Var = pc0Var.d;
        long j5 = pz0VarA.m;
        String name = c0099aA != null ? c0099aA.getName() : null;
        String str2 = name;
        this.a.b(new v75(af0Var, j, str2, c0099aA != null ? c0099aA.getId() : null, c0099aA != null ? c0099aA.getType() : null, Long.valueOf(j3), Long.valueOf(j2), j4, of0Var, str, qf0Var, Long.valueOf(j5), Boolean.valueOf(z)));
    }

    public final void d(int i, long j, sf0 sf0Var, int i2, jpx jpxVar) {
        jpx.a primaryReason;
        jpx.a primaryReason2;
        jpx.a primaryReason3;
        sf0Var.getClass();
        this.a.b(new na5(i2, jpxVar != null ? kpx.toExtraReasonsJsonStrings(jpxVar, this.d) : null, Long.valueOf(i), (jpxVar == null || (primaryReason3 = jpxVar.getPrimaryReason()) == null) ? null : primaryReason3.getLabel(), (jpxVar == null || (primaryReason2 = jpxVar.getPrimaryReason()) == null) ? null : Double.valueOf(primaryReason2.getScore()), (jpxVar == null || (primaryReason = jpxVar.getPrimaryReason()) == null) ? null : primaryReason.getType(), sf0Var, j));
    }
}
