package dagger.android.support;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import defpackage.ejf;
import defpackage.isg;
import defpackage.p61;
import defpackage.qi9;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerDialogFragment extends DialogFragment implements ejf {
    public qi9 r;

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        return this.r;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        isg.J(this);
        super.onAttach(context);
    }
}
