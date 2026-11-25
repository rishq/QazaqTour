package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p8b implements qxa {
    public final hz0 a;

    public p8b(hz0 hz0Var, byte b) {
        hz0Var.getClass();
        switch (b) {
            case 2:
                this.a = hz0Var;
                break;
            case 3:
            default:
                this.a = hz0Var;
                break;
            case 4:
                this.a = hz0Var;
                break;
        }
    }

    public void a(sy0 sy0Var) {
        this.a.b(sy0Var);
    }

    public void b(Object obj) {
        et20 et20Var = (et20) obj;
        et20Var.getClass();
        if (et20Var instanceof dt20) {
            dt20 dt20Var = (dt20) et20Var;
            this.a.b(new j710(ax0.Waypoint, dt20Var.b, dt20Var.a));
        }
    }

    public void c(zaf zafVar) {
        yaf yafVar = zafVar.b;
        long j = zafVar.a;
        if (yafVar != null) {
            if (yafVar instanceof vaf) {
                a(new cbf(String.valueOf(j)));
                return;
            }
            if (yafVar instanceof laf) {
                laf lafVar = (laf) yafVar;
                a(new o9f(lafVar.b, lafVar.a, String.valueOf(j)));
                return;
            }
            if (yafVar instanceof kaf) {
                String strValueOf = String.valueOf(j);
                kaf kafVar = (kaf) yafVar;
                String str = kafVar.a;
                Integer num = kafVar.b;
                a(new n9f(kafVar.d, num != null ? Long.valueOf(num.intValue()) : null, kafVar.c, strValueOf, str, kafVar.e));
                return;
            }
            if (yafVar instanceof uaf) {
                uaf uafVar = (uaf) yafVar;
                a(new qcf(uafVar.c, String.valueOf(j), String.valueOf(uafVar.a), uafVar.b));
                return;
            }
            if (yafVar instanceof naf) {
                a(new fhu(ae0.Guide, null, Long.valueOf(((naf) yafVar).a), ol0.Trail, null, null, kl0.Guide, null, 870));
                return;
            }
            if (yafVar instanceof xaf) {
                a(new wyv(null, null, null, null, String.valueOf(j), null, null, null, null, null, null, null, null, null, ys0.Guide, 196575));
                return;
            }
            if (yafVar instanceof waf) {
                a(new lyv(((waf) yafVar).a, null, null, null, ys0.Guide, 479));
                return;
            }
            if (yafVar instanceof taf) {
                taf tafVar = (taf) yafVar;
                if (tafVar instanceof oaf) {
                    oaf oafVar = (oaf) tafVar;
                    a(new ccf(String.valueOf(j), oafVar.b, oafVar.a.toAnalyticsValue()));
                    return;
                }
                if (tafVar instanceof paf) {
                    paf pafVar = (paf) tafVar;
                    a(new ccf(String.valueOf(j), pafVar.b, pafVar.a.toAnalyticsValue()));
                    return;
                }
                if (tafVar instanceof raf) {
                    raf rafVar = (raf) tafVar;
                    a(new ccf(rafVar.b, Long.valueOf(rafVar.c), String.valueOf(j), rafVar.d, rafVar.a.toAnalyticsValue()));
                    return;
                }
                if (tafVar instanceof saf) {
                    saf safVar = (saf) tafVar;
                    a(new ccf(safVar.b, Long.valueOf(safVar.c), String.valueOf(j), String.valueOf(safVar.d), safVar.a.toAnalyticsValue()));
                    return;
                }
                if (!(tafVar instanceof qaf)) {
                    k530.a();
                    return;
                }
                qaf qafVar = (qaf) tafVar;
                a(new ccf(qafVar.b, Long.valueOf(qafVar.d), String.valueOf(j), String.valueOf(qafVar.c), qafVar.a.toAnalyticsValue()));
                return;
            }
            if (yafVar instanceof jaf) {
                jaf jafVar = (jaf) yafVar;
                a(new h9f(String.valueOf(jafVar.a), Long.valueOf(jafVar.b), null, ej0.Guide, null, 12));
                return;
            }
            if (yafVar instanceof maf) {
                a(new v9f(String.valueOf(j), cj0.Guide, 4));
                return;
            }
        }
        k530.a();
    }

    public void d(long j, mjz mjzVar, qlo qloVar, uv0 uv0Var, boolean z) {
        qv0 qv0Var;
        wv0 wv0Var;
        Long l;
        mjzVar.getClass();
        qloVar.getClass();
        uv0Var.getClass();
        int i = egz.d[mjzVar.ordinal()];
        if (i == 1) {
            qv0Var = qv0.CtaTapped;
        } else if (i == 2) {
            qv0Var = qv0.CardTapped;
        } else {
            if (i != 3) {
                k530.a();
                return;
            }
            qv0Var = qv0.Unknown;
        }
        qv0 qv0Var2 = qv0Var;
        int[] iArr = egz.e;
        int i2 = iArr[qloVar.ordinal()];
        if (i2 == 1) {
            wv0Var = wv0.Warmest;
        } else if (i2 == 2) {
            wv0Var = wv0.Rain;
        } else if (i2 != 3) {
            wv0Var = i2 != 4 ? wv0.Unknown : wv0.GroundConditions;
        } else {
            wv0Var = wv0.Snow;
        }
        wv0 wv0Var2 = wv0Var;
        int i3 = iArr[qloVar.ordinal()];
        if (i3 == 1) {
            l = 0L;
        } else if (i3 != 2) {
            l = i3 != 3 ? null : 2L;
        } else {
            l = 1L;
        }
        this.a.b(new loz(qv0Var2, wv0Var2, l, uv0Var, Boolean.valueOf(z), j));
    }

    public /* synthetic */ p8b(hz0 hz0Var, int i) {
        this.a = hz0Var;
    }
}
