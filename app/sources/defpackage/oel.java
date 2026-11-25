package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oel extends Binder implements d7g {
    public final /* synthetic */ MultiInstanceInvalidationService b;

    public oel(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.b = multiInstanceInvalidationService;
        attachInterface(this, d7g.v0);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        pel pelVar;
        String str = d7g.v0;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        int i3 = 0;
        c7g c7gVar = null;
        c7g c7gVar2 = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(c7g.u0);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c7g)) {
                    b7g b7gVar = new b7g();
                    b7gVar.b = strongBinder;
                    c7gVar = b7gVar;
                } else {
                    c7gVar = (c7g) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            c7gVar.getClass();
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.b;
                synchronized (multiInstanceInvalidationService.d) {
                    try {
                        int i4 = multiInstanceInvalidationService.b + 1;
                        multiInstanceInvalidationService.b = i4;
                        if (multiInstanceInvalidationService.d.register(c7gVar, Integer.valueOf(i4))) {
                            multiInstanceInvalidationService.c.put(Integer.valueOf(i4), string);
                            i3 = i4;
                        } else {
                            multiInstanceInvalidationService.b--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(c7g.u0);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof c7g)) {
                    b7g b7gVar2 = new b7g();
                    b7gVar2.b = strongBinder2;
                    c7gVar2 = b7gVar2;
                } else {
                    c7gVar2 = (c7g) iInterfaceQueryLocalInterface2;
                }
            }
            int i5 = parcel.readInt();
            c7gVar2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.b;
            synchronized (multiInstanceInvalidationService2.d) {
                multiInstanceInvalidationService2.d.unregister(c7gVar2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i6 = parcel.readInt();
        String[] strArrCreateStringArray = parcel.createStringArray();
        strArrCreateStringArray.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.b;
        synchronized (multiInstanceInvalidationService3.d) {
            try {
                String str2 = (String) multiInstanceInvalidationService3.c.get(Integer.valueOf(i6));
                if (str2 == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                } else {
                    int iBeginBroadcast = multiInstanceInvalidationService3.d.beginBroadcast();
                    while (true) {
                        pelVar = multiInstanceInvalidationService3.d;
                        if (i3 >= iBeginBroadcast) {
                            break;
                        }
                        try {
                            Object broadcastCookie = pelVar.getBroadcastCookie(i3);
                            broadcastCookie.getClass();
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str3 = (String) multiInstanceInvalidationService3.c.get(num);
                            if (i6 != iIntValue && str2.equals(str3)) {
                                try {
                                    ((c7g) multiInstanceInvalidationService3.d.getBroadcastItem(i3)).F0(strArrCreateStringArray);
                                    Unit unit = Unit.a;
                                } catch (RemoteException e) {
                                    Log.w("ROOM", "Error invoking a remote callback", e);
                                }
                            }
                            i3++;
                        } catch (Throwable th2) {
                            multiInstanceInvalidationService3.d.finishBroadcast();
                            throw th2;
                        }
                    }
                    pelVar.finishBroadcast();
                    Unit unit2 = Unit.a;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
