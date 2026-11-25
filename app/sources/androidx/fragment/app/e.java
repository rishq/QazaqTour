package androidx.fragment.app;

import android.view.View;
import defpackage.kww;
import defpackage.mww;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public final f0 a;

    public e(f0 f0Var) {
        f0Var.getClass();
        this.a = f0Var;
    }

    public final boolean a() {
        mww mwwVarA;
        f0 f0Var = this.a;
        View view = f0Var.c.mView;
        if (view != null) {
            mww.Companion.getClass();
            mwwVarA = kww.a(view);
        } else {
            mwwVarA = null;
        }
        mww mwwVar = f0Var.a;
        if (mwwVarA == mwwVar) {
            return true;
        }
        mww mwwVar2 = mww.VISIBLE;
        return (mwwVarA == mwwVar2 || mwwVar == mwwVar2) ? false : true;
    }
}
