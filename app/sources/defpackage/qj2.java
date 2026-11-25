package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qj2 {
    public final hz0 a;

    public qj2(hz0 hz0Var, byte b) {
        switch (b) {
            case 1:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            case 2:
                this.a = hz0Var;
                break;
            case 3:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            default:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
        }
    }

    public static ae0 a(qzi qziVar) {
        if (!qziVar.b) {
            if (qziVar.equals(hzi.INSTANCE) || (qziVar instanceof kzi)) {
                return ae0.ThirdPartyListsView;
            }
            if (qziVar instanceof fzi) {
                return ae0.ThirdPartyMapsView;
            }
            if (qziVar instanceof yyi) {
                return ae0.ThirdPartyActivitiesView;
            }
            return qziVar instanceof czi ? ae0.ThirdPartyCompletedView : ae0.Unknown;
        }
        if (qziVar.equals(hzi.INSTANCE) || (qziVar instanceof kzi)) {
            return ae0.SavedTabListsView;
        }
        if (qziVar instanceof fzi) {
            return ae0.CustomRouteSavedList;
        }
        if (qziVar instanceof yyi) {
            return ae0.FirstPartyActivitiesView;
        }
        if (qziVar instanceof czi) {
            return ae0.FirstPartyCompletedView;
        }
        return qziVar instanceof pzi ? ae0.SavedTabDownloadsView : ae0.Unknown;
    }

    public void b(ec0 ec0Var) {
        ct0 ct0Var;
        boolean z = ec0Var instanceof hf2;
        hz0 hz0Var = this.a;
        if (z) {
            if (((hf2) ec0Var).b instanceof jm2) {
                hz0Var.b(new bbw(gt0.Email));
                return;
            }
            return;
        }
        if (ec0Var instanceof ne2) {
            hz0Var.b(new zaw(false, ct0.Email, 1L));
            return;
        }
        if (ec0Var instanceof oe2) {
            hz0Var.b(new zaw(true, ct0.Email, 1L));
            return;
        }
        if (ec0Var instanceof bf2) {
            hz0Var.b(new zaw(true, ct0.Password, 2L));
            return;
        }
        if (ec0Var instanceof af2) {
            hz0Var.b(new zaw(false, ct0.Password, 2L));
            return;
        }
        if (ec0Var instanceof me2) {
            hz0Var.b(new cbw());
            return;
        }
        if (ec0Var instanceof if2) {
            eg2 eg2Var = ((if2) ec0Var).b;
            if (eg2Var.equals(yf2.b)) {
                ct0Var = ct0.Email;
            } else if (!eg2Var.equals(dg2.b)) {
                return;
            } else {
                ct0Var = ct0.Password;
            }
            hz0Var.b(new yaw(ct0Var));
            return;
        }
        if (ec0Var instanceof lf2) {
            hz0Var.b(new abw(et0.ForgotPassword));
        } else if (ec0Var instanceof mf2) {
            hz0Var.b(new abw(et0.SendEmail));
        } else {
            k530.a();
        }
    }

    public void c(qzi qziVar, Long l, zz9 zz9Var, q6p q6pVar, Long l2) {
        ol0 ol0Var;
        zz9Var.getClass();
        int i = ac6.a[zz9Var.ordinal()];
        if (i == 1) {
            ol0Var = ol0.Trail;
        } else if (i != 2) {
            ol0Var = i != 3 ? ol0.Unknown : ol0.Activity;
        } else {
            ol0Var = ol0.Custom;
        }
        ol0 ol0Var2 = ol0Var;
        ae0 ae0VarA = a(qziVar);
        this.a.b(new ba4(l != null ? l.longValue() : 0L, ae0VarA, ol0Var2, (l2 == null || zz9Var != zz9.MAP_TYPE_MAP) ? null : l2, q6pVar != null ? String.valueOf(q6pVar.a) : null));
    }

    public void d(qzi qziVar, long j, ol0 ol0Var, kl0 kl0Var) {
        ol0Var.getClass();
        kl0Var.getClass();
        this.a.b(new fhu(a(qziVar), null, Long.valueOf(j), ol0Var, null, null, kl0Var, null, 870));
    }
}
