package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lpd implements x73, i4e {
    public final /* synthetic */ mpd b;

    public lpd(mpd mpdVar) {
        this.b = mpdVar;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof x73) && (obj instanceof i4e)) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(1, this.b, mpd.class, "onFollowClicked", "onFollowClicked(Landroid/view/View;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // defpackage.x73
    public final void onClick(View view) {
        sy0 y55Var;
        OnClickBytecodeEntrypoint.onClick(view);
        view.getClass();
        npd npdVar = (npd) this.b.c;
        mnc mncVar = npdVar.f;
        wic wicVar = mncVar.i;
        int i = npdVar.i;
        int i2 = npdVar.j;
        long j = ((pjc) npdVar.e).b;
        wicVar.getClass();
        if (j == a16.FACEBOOK.getId()) {
            y55Var = new z55(i2, i);
        } else if (j == a16.CONTACT_BOOK.getId()) {
            y55Var = new y55(i2, i);
        } else {
            y55Var = null;
        }
        if (y55Var != null) {
            wicVar.a.b(y55Var);
        }
        mncVar.f.F(j);
    }
}
