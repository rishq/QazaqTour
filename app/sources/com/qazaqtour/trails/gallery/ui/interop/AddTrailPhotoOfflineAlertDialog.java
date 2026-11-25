package com.qazaqtour.trails.gallery.ui.interop;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.informativealertdialog.InformativeAlertDialogFragment;
import defpackage.lkg;
import defpackage.xkg;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/trails/gallery/ui/interop/AddTrailPhotoOfflineAlertDialog;", "Lcom/qazaqtour/informativealertdialog/InformativeAlertDialogFragment;", "<init>", "()V", "trails-gallery-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AddTrailPhotoOfflineAlertDialog extends InformativeAlertDialogFragment {
    public static final lkg v = new lkg(Integer.valueOf(R.drawable.illustration_denali_tent), R.string.profile_offline_alert_title, Integer.valueOf(R.string.profile_offline_alert_text), null, Integer.valueOf(R.string.profile_offline_alert_cta_text), SyslogConstants.LOG_AUDIT);

    public AddTrailPhotoOfflineAlertDialog() {
        super(v, "AddTrailPhotoOfflineAlertDialog");
    }

    @Override // com.qazaqtour.informativealertdialog.InformativeAlertDialogFragment
    public final void c0(xkg xkgVar) {
        xkgVar.getClass();
        super.c0(xkgVar);
        V(false, false);
    }
}
