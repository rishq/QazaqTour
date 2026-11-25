package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zvl implements awl {
    public final boolean a;
    public final uhs b = uhs.WrongTurnAlert;
    public final int c = R.string.navigator_wrong_turn_alert_toggle_title;
    public final int d = R.string.navigator_wrong_turn_alert_toggle_hint;

    public zvl(boolean z) {
        this.a = z;
    }

    @Override // defpackage.awl
    public final int a() {
        return this.c;
    }

    @Override // defpackage.awl
    public final boolean b() {
        return false;
    }

    @Override // defpackage.awl
    public final int c() {
        return this.d;
    }

    @Override // defpackage.awl
    public final uhs d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zvl) && this.a == ((zvl) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    @Override // defpackage.awl
    public final boolean isEnabled() {
        return this.a;
    }

    public final String toString() {
        return rr4.n("WrongTurnAlert(isEnabled=", ")", this.a);
    }
}
