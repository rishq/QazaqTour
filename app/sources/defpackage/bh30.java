package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.play.core.integrity.IntegrityServiceException;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.integrity.internal.af;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bh30 extends jm30 {
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ Long d;
    public final /* synthetic */ hey e;
    public final /* synthetic */ IntegrityTokenRequest f;
    public final /* synthetic */ fh30 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh30(fh30 fh30Var, hey heyVar, byte[] bArr, Long l, hey heyVar2, IntegrityTokenRequest integrityTokenRequest) {
        super(heyVar);
        this.g = fh30Var;
        this.c = bArr;
        this.d = l;
        this.e = heyVar2;
        this.f = integrityTokenRequest;
    }

    @Override // defpackage.jm30
    public final void a(Exception exc) {
        if (exc instanceof af) {
            super.a(new IntegrityServiceException(exc, -9));
        } else {
            super.a(exc);
        }
    }

    @Override // defpackage.jm30
    public final void b() {
        hey heyVar = this.e;
        fh30 fh30Var = this.g;
        try {
            em30 em30Var = fh30Var.d.n;
            Bundle bundleA = fh30.a(fh30Var, this.c, this.d);
            dh30 dh30Var = new dh30(fh30Var, heyVar);
            xl30 xl30Var = (xl30) em30Var;
            xl30Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken("com.google.android.play.core.integrity.protocol.IIntegrityService");
            int i = kj30.a;
            parcelObtain.writeInt(1);
            bundleA.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(dh30Var);
            try {
                xl30Var.b.transact(2, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            hm30 hm30Var = fh30Var.a;
            Object[] objArr = {this.f};
            hm30Var.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", hm30.b(hm30Var.a, "requestIntegrityToken(%s)", objArr), e);
            }
            heyVar.c(new IntegrityServiceException(e, -100));
        }
    }
}
