package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class pp60 extends dn30 implements q570 {
    public static final /* synthetic */ int d = 0;
    public final int c;

    public pp60(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 2);
        cn1.p(bArr.length == 25);
        this.c = Arrays.hashCode(bArr);
    }

    public static byte[] E3(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            k530.h(e);
            return null;
        }
    }

    @Override // defpackage.dn30
    public final boolean C2(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            h7g h7gVarK = k();
            parcel2.writeNoException();
            pq40.b(parcel2, h7gVarK);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.c);
        return true;
    }

    @Override // defpackage.q570
    public final int c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        h7g h7gVarK;
        if (obj instanceof q570) {
            try {
                q570 q570Var = (q570) obj;
                if (q570Var.c() == this.c && (h7gVarK = q570Var.k()) != null) {
                    return Arrays.equals(n3(), (byte[]) ngn.E3(h7gVarK));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    @Override // defpackage.q570
    public final h7g k() {
        return new ngn(n3());
    }

    public abstract byte[] n3();
}
