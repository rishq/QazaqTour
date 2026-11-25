package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ig40 extends l540 {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public ig40(s0f s0fVar) {
        super("com.google.android.gms.ads.measurement.IAppMeasurementProxy");
        this.c = s0fVar;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) m540.a(parcel, ParcelFileDescriptor.CREATOR);
                m540.b(parcel);
                ((sp40) obj).a(parcelFileDescriptor);
                return true;
            default:
                s0f s0fVar = (s0f) obj;
                byte b2 = 2;
                switch (i) {
                    case 1:
                        Bundle bundle = (Bundle) m540.a(parcel, Bundle.CREATOR);
                        m540.b(parcel);
                        je50 je50Var = (je50) s0fVar.c;
                        je50Var.g(new hn50(je50Var, bundle, new t750(), b2));
                        parcel2.writeNoException();
                        break;
                    case 2:
                        Bundle bundle2 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                        m540.b(parcel);
                        je50 je50Var2 = (je50) s0fVar.c;
                        t750 t750Var = new t750();
                        je50Var2.g(new hn50(je50Var2, bundle2, t750Var, b2));
                        Bundle bundleL0 = t750Var.l0(5000L);
                        parcel2.writeNoException();
                        m540.d(parcel2, bundleL0);
                        break;
                    case 3:
                        String string = parcel.readString();
                        String string2 = parcel.readString();
                        Bundle bundle3 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                        m540.b(parcel);
                        je50 je50Var3 = (je50) s0fVar.c;
                        je50Var3.g(new as50(je50Var3, string, string2, bundle3, true));
                        parcel2.writeNoException();
                        break;
                    case 4:
                        Object objE3 = null;
                        String string3 = parcel.readString();
                        String string4 = parcel.readString();
                        h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                        m540.b(parcel);
                        if (h7gVarN3 != null) {
                            objE3 = ngn.E3(h7gVarN3);
                        }
                        je50 je50Var4 = (je50) s0fVar.c;
                        je50Var4.g(new wf50(je50Var4, string3, string4, objE3, true));
                        parcel2.writeNoException();
                        break;
                    case 5:
                        String string5 = parcel.readString();
                        String string6 = parcel.readString();
                        ClassLoader classLoader = m540.a;
                        boolean z = parcel.readInt() != 0;
                        m540.b(parcel);
                        Map mapD = ((je50) s0fVar.c).d(string5, string6, z);
                        parcel2.writeNoException();
                        parcel2.writeMap(mapD);
                        break;
                    case 6:
                        String string7 = parcel.readString();
                        m540.b(parcel);
                        int iA = ((je50) s0fVar.c).a(string7);
                        parcel2.writeNoException();
                        parcel2.writeInt(iA);
                        break;
                    case 7:
                        Bundle bundle4 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                        m540.b(parcel);
                        je50 je50Var5 = (je50) s0fVar.c;
                        je50Var5.g(new xe50(je50Var5, bundle4, (byte) 0));
                        parcel2.writeNoException();
                        break;
                    case 8:
                        String string8 = parcel.readString();
                        String string9 = parcel.readString();
                        Bundle bundle5 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                        m540.b(parcel);
                        je50 je50Var6 = (je50) s0fVar.c;
                        je50Var6.g(new jg50(je50Var6, string8, string9, bundle5, (byte) 1));
                        parcel2.writeNoException();
                        break;
                    case 9:
                        String string10 = parcel.readString();
                        String string11 = parcel.readString();
                        m540.b(parcel);
                        List listC = ((je50) s0fVar.c).c(string10, string11);
                        parcel2.writeNoException();
                        parcel2.writeList(listC);
                        break;
                    case 10:
                        je50 je50Var7 = (je50) s0fVar.c;
                        t750 t750Var2 = new t750();
                        je50Var7.g(new il50(je50Var7, t750Var2, (byte) 0));
                        String strD2 = t750Var2.d2(50L);
                        parcel2.writeNoException();
                        parcel2.writeString(strD2);
                        break;
                    case 11:
                        je50 je50Var8 = (je50) s0fVar.c;
                        t750 t750Var3 = new t750();
                        je50Var8.g(new il50(je50Var8, t750Var3, (byte) 1));
                        String strD3 = t750Var3.d2(500L);
                        parcel2.writeNoException();
                        parcel2.writeString(strD3);
                        break;
                    case 12:
                        long jB = ((je50) s0fVar.c).b();
                        parcel2.writeNoException();
                        parcel2.writeLong(jB);
                        break;
                    case 13:
                        String string12 = parcel.readString();
                        m540.b(parcel);
                        je50 je50Var9 = (je50) s0fVar.c;
                        je50Var9.g(new xe50(je50Var9, string12, (byte) 2));
                        parcel2.writeNoException();
                        break;
                    case 14:
                        String string13 = parcel.readString();
                        m540.b(parcel);
                        je50 je50Var10 = (je50) s0fVar.c;
                        je50Var10.g(new sh50(je50Var10, string13, (byte) 1));
                        parcel2.writeNoException();
                        break;
                    case 15:
                        h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                        String string14 = parcel.readString();
                        String string15 = parcel.readString();
                        m540.b(parcel);
                        Activity activity = h7gVarN4 != null ? (Activity) ngn.E3(h7gVarN4) : null;
                        je50 je50Var11 = (je50) s0fVar.c;
                        je50Var11.g(new jg50(je50Var11, activity, string14, string15));
                        parcel2.writeNoException();
                        break;
                    case 16:
                        je50 je50Var12 = (je50) s0fVar.c;
                        t750 t750Var4 = new t750();
                        je50Var12.g(new il50(je50Var12, t750Var4, (byte) 2));
                        String strD4 = t750Var4.d2(500L);
                        parcel2.writeNoException();
                        parcel2.writeString(strD4);
                        break;
                    case 17:
                        je50 je50Var13 = (je50) s0fVar.c;
                        t750 t750Var5 = new t750();
                        je50Var13.g(new il50(je50Var13, t750Var5, (byte) 4));
                        String strD5 = t750Var5.d2(500L);
                        parcel2.writeNoException();
                        parcel2.writeString(strD5);
                        break;
                    case 18:
                        String str = ((je50) s0fVar.c).h;
                        parcel2.writeNoException();
                        parcel2.writeString(str);
                        break;
                    case 19:
                        Bundle bundle6 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                        m540.b(parcel);
                        je50 je50Var14 = (je50) s0fVar.c;
                        je50Var14.g(new xe50(je50Var14, bundle6, (byte) 1));
                        parcel2.writeNoException();
                        break;
                    default:
                        return false;
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig40(sp40 sp40Var) {
        super("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheCallback");
        this.c = sp40Var;
    }
}
