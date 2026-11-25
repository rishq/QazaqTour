package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.ui.sharing.MapShareFragment;
import com.qazaqtour.model.rpc.response.UserListCollectionResponse;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.TileRegion;
import com.mapbox.common.TileRegionsCallback;
import com.mapbox.common.TileStore;
import com.mapbox.maps.CameraChangedCoalesced;
import com.mapbox.maps.CameraChangedCoalescedCallback;
import com.mapbox.maps.MapController;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class api implements nyq, ga3, x3e, ifw, l7o, CameraChangedCoalescedCallback, ink, TileRegionsCallback {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ api(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                obj.getClass();
                return (njn) ((roi) obj2).invoke(obj);
            case 3:
                obj.getClass();
                return (UserListCollectionResponse.NetworkUserList) ((jc8) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (h220) ((loi) obj2).invoke(obj);
            case 5:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
            case 18:
            default:
                obj.getClass();
                return (qmk) ((voi) obj2).invoke(obj);
            case 6:
                obj.getClass();
                return (UserListCollectionResponse) ((bz0) obj2).invoke(obj);
            case 7:
                obj.getClass();
                return (njn) ((loi) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (xd5) ((ai) obj2).invoke(obj);
            case 16:
                obj.getClass();
                return (qmk) ((gk) obj2).invoke(obj);
            case 19:
                obj.getClass();
                return (Long) ((r3j) obj2).invoke(obj);
            case 20:
                obj.getClass();
                return (b40) ((bek) obj2).invoke(obj);
            case 21:
                obj.getClass();
                return (b40) ((qyj) obj2).invoke(obj);
            case 22:
                obj.getClass();
                return (xd5) ((bfk) obj2).invoke(obj);
            case 23:
                obj.getClass();
                return (njn) ((u81) obj2).invoke(obj);
            case 24:
                obj.getClass();
                return (a) ((bfk) obj2).invoke(obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                obj.getClass();
                return (lgw) ((v5k) obj2).invoke(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                obj.getClass();
                return (lgw) ((ai) obj2).invoke(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                obj.getClass();
                return (List) ((voi) obj2).invoke(obj);
        }
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        Object obj;
        jpi jpiVar = (jpi) this.c;
        List list = (List) new qin(jpiVar.h0(jpiVar.w.k.p(), fy10.b.USER_CUSTOM).s(new qni(new y5i((byte) 15), (byte) 12), Integer.MAX_VALUE), new qni(new y5i((byte) 16), (byte) 14), (byte) 0).I().d();
        list.getClass();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Integer num = (Integer) next;
                do {
                    Object next2 = it.next();
                    Integer num2 = (Integer) next2;
                    if (num.compareTo(num2) < 0) {
                        next = next2;
                        num = num2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num3 = (Integer) obj;
        qewVar.b(Integer.valueOf(num3 != null ? num3.intValue() : 0));
    }

    @Override // defpackage.ink
    public void e(smk smkVar) {
        syj syjVar = (syj) this.c;
        b40 b40Var = syjVar.a;
        if (b40Var != null) {
            b40Var.setDoNotDelete(true);
            ln1.D0(ln1.R(syjVar.f.n0(b40Var)), "MapDownloadProvider", "Error saving map as do not delete during map download", null, new nwh((Object) smkVar, (Object) b40Var, (byte) 25), 4);
        } else {
            smkVar.a();
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        ((nwh) this.c).invoke(obj);
    }

    @Override // com.mapbox.common.TileRegionsCallback
    public void run(Expected expected) {
        TileStore tileStore = (TileStore) this.c;
        expected.getClass();
        List list = (List) expected.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                tileStore.removeTileRegion(((TileRegion) it.next()).getId());
            }
        }
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return ((Boolean) ((woi) obj2).invoke(obj)).booleanValue();
            case 8:
                obj.getClass();
                return ((Boolean) ((r3j) obj2).invoke(obj)).booleanValue();
            case 14:
                kfk kfkVar = (kfk) obj;
                kfkVar.getClass();
                return kfkVar.c == ((zyj) obj2).a.k.p();
            case 17:
                int i = MapShareFragment.E;
                obj.getClass();
                return ((Boolean) ((jc8) obj2).invoke(obj)).booleanValue();
            default:
                int i2 = MapShareFragment.E;
                obj.getClass();
                return ((Boolean) ((zak) obj2).invoke(obj)).booleanValue();
        }
    }

    @Override // com.mapbox.maps.CameraChangedCoalescedCallback
    public void run(CameraChangedCoalesced cameraChangedCoalesced) {
        MapController._init_$lambda$4((i9k) this.c, cameraChangedCoalesced);
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        pbf pbfVar = (pbf) this.c;
        obj.getClass();
        obj2.getClass();
        return (List) pbfVar.invoke(obj, obj2);
    }
}
