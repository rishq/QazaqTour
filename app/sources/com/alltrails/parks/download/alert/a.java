package com.alltrails.parks.download.alert;

import com.alltrails.parks.ui.deeplink.android.ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog;
import com.alltrails.parks.ui.deeplink.android.ParkScreenDeepLink$ParkDownloadError$OutOfTileStorageDialog;
import com.alltrails.ui.alerts.domain.UiAlert$Parameters;
import defpackage.e810;
import defpackage.k530;
import defpackage.l9p;
import defpackage.ln1;
import defpackage.ofy;
import defpackage.to6;
import defpackage.xko;
import defpackage.ybp;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements e810 {
    public final ofy a;
    public final ybp b;
    public final to6 c;
    public final l9p d;

    public a(ofy ofyVar, ybp ybpVar, to6 to6Var, l9p l9pVar) {
        ofyVar.getClass();
        ybpVar.getClass();
        to6Var.getClass();
        l9pVar.getClass();
        this.a = ofyVar;
        this.b = ybpVar;
        this.c = to6Var;
        this.d = l9pVar;
    }

    @Override // defpackage.e810
    public final boolean a(UiAlert$Parameters uiAlert$Parameters) {
        ParkDownloadUiAlertParameters parkDownloadUiAlertParameters = uiAlert$Parameters instanceof ParkDownloadUiAlertParameters ? (ParkDownloadUiAlertParameters) uiAlert$Parameters : null;
        if (parkDownloadUiAlertParameters != null) {
            boolean z = parkDownloadUiAlertParameters instanceof ParkDownloadUiAlertParameters.GeneralError;
            l9p l9pVar = this.d;
            if (z || (parkDownloadUiAlertParameters instanceof ParkDownloadUiAlertParameters.NavigateToPark)) {
                l9pVar.a(((ParkDownloadUiAlertParameters) uiAlert$Parameters).getB(), null);
                return true;
            }
            if (parkDownloadUiAlertParameters instanceof ParkDownloadUiAlertParameters.OutOfDeviceStorageError) {
                l9pVar.a(((ParkDownloadUiAlertParameters) uiAlert$Parameters).getB(), ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog.b);
                return true;
            }
            if (parkDownloadUiAlertParameters instanceof ParkDownloadUiAlertParameters.OutOfTileStorageError) {
                l9pVar.a(((ParkDownloadUiAlertParameters) uiAlert$Parameters).getB(), ParkScreenDeepLink$ParkDownloadError$OutOfTileStorageDialog.b);
                return true;
            }
            k530.a();
        }
        return false;
    }

    @Override // defpackage.e810
    public final boolean b(UiAlert$Parameters uiAlert$Parameters) {
        Continuation continuation = null;
        ParkDownloadUiAlertParameters parkDownloadUiAlertParameters = uiAlert$Parameters instanceof ParkDownloadUiAlertParameters ? (ParkDownloadUiAlertParameters) uiAlert$Parameters : null;
        if (parkDownloadUiAlertParameters != null) {
            boolean z = parkDownloadUiAlertParameters instanceof ParkDownloadUiAlertParameters.GeneralError;
            l9p l9pVar = this.d;
            if (z) {
                ln1.f0(this.c, null, null, new xko(this, uiAlert$Parameters, continuation, HttpConstants.CR), 3);
                l9pVar.a(((ParkDownloadUiAlertParameters) uiAlert$Parameters).getB(), null);
                return true;
            }
            if (parkDownloadUiAlertParameters instanceof ParkDownloadUiAlertParameters.NavigateToPark) {
                l9pVar.a(((ParkDownloadUiAlertParameters) uiAlert$Parameters).getB(), null);
                return true;
            }
            if ((parkDownloadUiAlertParameters instanceof ParkDownloadUiAlertParameters.OutOfDeviceStorageError) || (parkDownloadUiAlertParameters instanceof ParkDownloadUiAlertParameters.OutOfTileStorageError)) {
                return true;
            }
            k530.a();
        }
        return false;
    }
}
