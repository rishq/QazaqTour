package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vvl implements awl {
    public final boolean a;
    public final uhs b = uhs.AudioAlerts;
    public final int c = R.string.navigator_audio_alerts_toggle_title;
    public final int d = R.string.navigator_audio_alerts_toggle_hint;
    public final boolean e = true;

    public vvl(boolean z) {
        this.a = z;
    }

    @Override // defpackage.awl
    public final int a() {
        return this.c;
    }

    @Override // defpackage.awl
    public final boolean b() {
        return this.e;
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
        return (obj instanceof vvl) && this.a == ((vvl) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    @Override // defpackage.awl
    public final boolean isEnabled() {
        return this.a;
    }

    public final String toString() {
        return rr4.n("AudioAlerts(isEnabled=", ")", this.a);
    }
}
