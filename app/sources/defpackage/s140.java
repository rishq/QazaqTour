package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s140 implements c660 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nl40 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ r340 e;

    public /* synthetic */ s140(r340 r340Var, nl40 nl40Var, boolean z, byte b) {
        this.b = b;
        this.c = nl40Var;
        this.d = z;
        this.e = r340Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[Catch: RemoteException -> 0x006a, TryCatch #1 {RemoteException -> 0x006a, blocks: (B:5:0x0019, B:6:0x001d, B:8:0x0023, B:10:0x002f, B:11:0x0034, B:14:0x0046, B:15:0x004a, B:17:0x0050, B:19:0x005c, B:22:0x006c, B:24:0x007e), top: B:48:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x004a A[SYNTHETIC] */
    @Override // defpackage.c660
    public final void c(Object obj) {
        byte b = this.b;
        boolean z = this.d;
        nl40 nl40Var = this.c;
        r340 r340Var = this.e;
        switch (b) {
            case 0:
                it50 it50Var = r340Var.n;
                ArrayList<Uri> arrayList = (ArrayList) obj;
                try {
                    ll40 ll40Var = (ll40) nl40Var;
                    Parcel parcelL0 = ll40Var.l0();
                    parcelL0.writeTypedList(arrayList);
                    ll40Var.E1(1, parcelL0);
                    if (r340Var.o || z) {
                        for (Uri uri : arrayList) {
                            if (r340.h4(uri, r340Var.A, r340Var.B)) {
                                it50Var.a(r340.j4(uri, r340Var.x, "1").toString(), null, null);
                            } else {
                                if (((Boolean) qb40.d.c.a(xa40.d7)).booleanValue()) {
                                    it50Var.a(uri.toString(), null, null);
                                }
                            }
                        }
                    }
                } catch (RemoteException e) {
                    zvz.U("", e);
                    return;
                }
                break;
            default:
                it50 it50Var2 = r340Var.n;
                ArrayList arrayList2 = r340Var.z;
                ArrayList arrayList3 = r340Var.y;
                List<Uri> list = (List) obj;
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (r340.h4((Uri) it.next(), arrayList3, arrayList2)) {
                            r340Var.u.getAndIncrement();
                            ll40 ll40Var2 = (ll40) nl40Var;
                            Parcel parcelL1 = ll40Var2.l0();
                            parcelL1.writeTypedList(list);
                            ll40Var2.E1(1, parcelL1);
                            if (!r340Var.p || z) {
                                for (Uri uri2 : list) {
                                    if (r340.h4(uri2, arrayList3, arrayList2)) {
                                        it50Var2.a(r340.j4(uri2, r340Var.x, "1").toString(), null, null);
                                    } else {
                                        if (((Boolean) qb40.d.c.a(xa40.d7)).booleanValue()) {
                                            it50Var2.a(uri2.toString(), null, null);
                                        }
                                    }
                                }
                            }
                            break;
                        }
                    }
                    ll40 ll40Var3 = (ll40) nl40Var;
                    Parcel parcelL2 = ll40Var3.l0();
                    parcelL2.writeTypedList(list);
                    ll40Var3.E1(1, parcelL2);
                    if (!r340Var.p) {
                    }
                    while (r12.hasNext()) {
                        if (r340.h4(uri2, arrayList3, arrayList2)) {
                            it50Var2.a(r340.j4(uri2, r340Var.x, "1").toString(), null, null);
                        } else {
                            if (((Boolean) qb40.d.c.a(xa40.d7)).booleanValue()) {
                                it50Var2.a(uri2.toString(), null, null);
                            }
                        }
                    }
                } catch (RemoteException e2) {
                    zvz.U("", e2);
                }
                break;
        }
    }

    @Override // defpackage.c660
    public final void s(Throwable th) {
        byte b = this.b;
        nl40 nl40Var = this.c;
        switch (b) {
            case 0:
                try {
                    String str = "Internal error: " + th.getMessage();
                    ll40 ll40Var = (ll40) nl40Var;
                    Parcel parcelL0 = ll40Var.l0();
                    parcelL0.writeString(str);
                    ll40Var.E1(2, parcelL0);
                } catch (RemoteException e) {
                    zvz.U("", e);
                    return;
                }
                break;
            default:
                try {
                    String str2 = "Internal error: " + th.getMessage();
                    ll40 ll40Var2 = (ll40) nl40Var;
                    Parcel parcelL1 = ll40Var2.l0();
                    parcelL1.writeString(str2);
                    ll40Var2.E1(2, parcelL1);
                } catch (RemoteException e2) {
                    zvz.U("", e2);
                }
                break;
        }
    }
}
