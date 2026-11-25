package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wvl implements awl {
    public final boolean a;
    public final boolean b;
    public final uhs c = uhs.AutoPause;
    public final int d = R.string.navigator_auto_pause_toggle_title;
    public final int e = R.string.navigator_auto_pause_toggle_hint_text;

    public wvl(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    @Override // defpackage.awl
    public final int a() {
        return this.d;
    }

    @Override // defpackage.awl
    public final boolean b() {
        return this.b;
    }

    @Override // defpackage.awl
    public final int c() {
        return this.e;
    }

    @Override // defpackage.awl
    public final uhs d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wvl)) {
            return false;
        }
        wvl wvlVar = (wvl) obj;
        return this.a == wvlVar.a && this.b == wvlVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    @Override // defpackage.awl
    public final boolean isEnabled() {
        return this.a;
    }

    public final String toString() {
        return yjx.k("AutoPause(isEnabled=", this.a, ", showNewBadge=", this.b, ")");
    }
}
