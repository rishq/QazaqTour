package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nsf implements osf {
    public final hrf a;

    public nsf(hrf hrfVar) {
        hrfVar.getClass();
        this.a = hrfVar;
    }

    @Override // defpackage.osf
    public final ctf a() {
        return this.a.c;
    }

    @Override // defpackage.osf
    public final int b() {
        return R.string.hike_together_edit_invite_title;
    }

    @Override // defpackage.osf
    public final int c() {
        return R.string.button_save;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nsf) && Intrinsics.f(this.a, ((nsf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Edit(event=" + this.a + ")";
    }
}
