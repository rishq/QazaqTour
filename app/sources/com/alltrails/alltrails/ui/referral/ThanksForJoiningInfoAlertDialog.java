package com.alltrails.alltrails.ui.referral;

import com.alltrails.alltrails.R;
import com.alltrails.informativealertdialog.InformativeAlertDialogFragment;
import defpackage.jkg;
import defpackage.ri9;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/alltrails/ui/referral/ThanksForJoiningInfoAlertDialog;", "Lcom/alltrails/informativealertdialog/InformativeAlertDialogFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ThanksForJoiningInfoAlertDialog extends InformativeAlertDialogFragment {
    public static final jkg w;
    public final boolean v;

    static {
        ri9 ri9Var = new ri9(5000L);
        Integer numValueOf = Integer.valueOf(R.dimen.congrats_fragment_dialog_thanks_for_joining_animation_size);
        w = new jkg(Integer.valueOf(R.string.referral_thanks_for_joining_subtext), numValueOf, numValueOf, ri9Var);
    }

    public ThanksForJoiningInfoAlertDialog() {
        super(w, "ThanksForJoiningInfoAlertDialog");
        this.v = true;
    }

    @Override // com.alltrails.informativealertdialog.InformativeAlertDialogFragment
    /* JADX INFO: renamed from: d0, reason: from getter */
    public final boolean getV() {
        return this.v;
    }
}
