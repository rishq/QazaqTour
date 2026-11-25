package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ler extends qer {
    public final long a;
    public final boolean b;

    public ler(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    @Override // defpackage.qer
    public final Fragment a() {
        return pw5.q(ContentListFragment.i1, new yyi(this.a, this.b, true), null, 6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ler)) {
            return false;
        }
        ler lerVar = (ler) obj;
        return this.a == lerVar.a && this.b == lerVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbV = rr4.v("Activities(userRemoteId=", this.a, ", isFirstParty=", this.b);
        sbV.append(")");
        return sbV.toString();
    }
}
