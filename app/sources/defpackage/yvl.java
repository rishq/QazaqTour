package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yvl implements awl {
    public final boolean a;
    public final uhs b = uhs.TurnByTurn;
    public final int c = R.string.navigator_turn_by_turn_toggle_title;
    public final int d = R.string.navigator_turn_by_turn_toggle_hint;
    public final boolean e = true;

    public yvl(boolean z) {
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
        return (obj instanceof yvl) && this.a == ((yvl) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    @Override // defpackage.awl
    public final boolean isEnabled() {
        return this.a;
    }

    public final String toString() {
        return rr4.n("TurnByTurn(isEnabled=", ")", this.a);
    }
}
