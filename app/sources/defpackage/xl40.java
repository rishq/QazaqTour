package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xl40 extends l540 {
    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        g470.A.g.h("FlagsAccessedBeforeInitialized", new gh2("Flags were accessed before initialized."));
        parcel2.writeNoException();
        return true;
    }
}
