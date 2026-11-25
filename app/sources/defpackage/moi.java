package defpackage;

import com.qazaqtour.qazaqtour.ui.sharing.MapShareFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class moi implements r96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ moi(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) throws Exception {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((pni) obj2).invoke(obj);
                break;
            case 1:
                ((pni) obj2).invoke(obj);
                break;
            case 2:
                ((b30) obj2).invoke(obj);
                break;
            case 3:
                ((nwh) obj2).invoke(obj);
                break;
            case 4:
                ((pni) obj2).invoke(obj);
                break;
            case 5:
                ((y5i) obj2).invoke(obj);
                break;
            case 6:
                ((nwh) obj2).invoke(obj);
                break;
            case 7:
                ((gzh) obj2).invoke(obj);
                break;
            case 8:
                ((gzh) obj2).invoke(obj);
                break;
            case 9:
                ((nwh) obj2).invoke(obj);
                break;
            case 10:
                ((nwh) obj2).invoke(obj);
                break;
            case 11:
                Throwable th = (Throwable) obj;
                y.b("MapPhotoWorker", "Error creating photo", th);
                ((ee5) obj2).onError(th);
                break;
            case 12:
                int i = MapShareFragment.E;
                ((r3j) obj2).invoke(obj);
                break;
            case 13:
                int i2 = MapShareFragment.E;
                ((MapShareFragment) obj2).u0();
                break;
            case 14:
                ((v5k) obj2).invoke(obj);
                break;
            case 15:
                ((zak) obj2).invoke(obj);
                break;
            case 16:
                ((v5k) obj2).invoke(obj);
                break;
            case 17:
                ((dfk) obj2).invoke(obj);
                break;
            case 18:
                ((rg3) obj2).invoke(obj);
                break;
            case 19:
                ((ai) obj2).invoke(obj);
                break;
            case 20:
                ((nw1) obj2).invoke(obj);
                break;
            case 21:
                ((voi) obj2).invoke(obj);
                break;
            case 22:
                ((u81) obj2).invoke(obj);
                break;
            case 23:
                ((jfk) obj2).invoke(obj);
                break;
            case 24:
                ((jfk) obj2).invoke(obj);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((j7m) obj2).invoke(obj);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((e49) obj2).invoke(obj);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((xfn) obj2).invoke(obj);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((w94) obj2).invoke(obj);
                break;
            default:
                ((e49) obj2).invoke(obj);
                break;
        }
    }
}
