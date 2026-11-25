package defpackage;

import com.qazaqtour.qazaqtour.ui.parks.b;
import com.qazaqtour.parks.ui.deeplink.android.ParkScreenDeepLink;
import com.qazaqtour.parks.ui.deeplink.android.ParkScreenDeepLink$ParkDownloadError$GeneralErrorSnackbar;
import com.qazaqtour.parks.ui.deeplink.android.ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog;
import com.qazaqtour.parks.ui.deeplink.android.ParkScreenDeepLink$ParkDownloadError$OutOfTileStorageDialog;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bmp extends lwx implements Function2 {
    public final /* synthetic */ ParkScreenDeepLink h;
    public final /* synthetic */ b i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmp(ParkScreenDeepLink parkScreenDeepLink, b bVar, Continuation continuation) {
        super(2, continuation);
        this.h = parkScreenDeepLink;
        this.i = bVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new bmp(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((bmp) create((nhp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ParkScreenDeepLink parkScreenDeepLink = this.h;
        if (parkScreenDeepLink != null && !parkScreenDeepLink.equals(ParkScreenDeepLink$ParkDownloadError$GeneralErrorSnackbar.b)) {
            if (parkScreenDeepLink.equals(ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog.b) || parkScreenDeepLink.equals(ParkScreenDeepLink$ParkDownloadError$OutOfTileStorageDialog.b)) {
                b bVar = this.i;
                bVar.c.I4(new egn((Object) bVar, (byte) 14));
            } else if (!parkScreenDeepLink.equals(ParkScreenDeepLink.General.b)) {
                k530.a();
                return null;
            }
        }
        return Unit.a;
    }
}
