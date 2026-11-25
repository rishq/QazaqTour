package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xvl implements awl {
    public final boolean a;
    public final uhs b = uhs.KeepScreenOn;
    public final int c = R.string.navigator_bottom_sheet_action_keep_screen_on;
    public final int d = R.string.navigator_bottom_sheet_action_keep_screen_on_hint;

    public xvl(boolean z) {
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
        return (obj instanceof xvl) && this.a == ((xvl) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    @Override // defpackage.awl
    public final boolean isEnabled() {
        return this.a;
    }

    public final String toString() {
        return rr4.n("KeepScreenOn(isEnabled=", ")", this.a);
    }
}
