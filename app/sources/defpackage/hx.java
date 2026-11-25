package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hx extends x0 {
    public final long d;
    public final long e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx(long j, long j2) {
        super(ax8.m, (byte) 2);
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        this.d = j;
        this.e = j2;
        this.f = R.plurals.manage_subscription_banner_trial_reminder;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hx)) {
            return false;
        }
        hx hxVar = (hx) obj;
        return this.d == hxVar.d && this.e == hxVar.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + (Long.hashCode(this.d) * 31);
    }

    @Override // defpackage.x0
    public final String toString() {
        return d6e.r(fbu.p(this.d, "TrialReminderBanner(trialDaysLeft=", ", daysUntilReminder="), ")", this.e);
    }
}
