package defpackage;

import com.mapbox.common.MapboxServices;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eck implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ock c;
    public final /* synthetic */ v78 d;
    public final /* synthetic */ long e;

    public /* synthetic */ eck(ock ockVar, v78 v78Var, long j, byte b) {
        this.b = b;
        this.c = ockVar;
        this.d = v78Var;
        this.e = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<b40> listQ;
        byte b = this.b;
        long j = 0;
        long j2 = this.e;
        v78 v78Var = this.d;
        ock ockVar = this.c;
        final byte b2 = 0;
        byte b3 = 2;
        switch (b) {
            case 0:
                final lvw lvwVar = (lvw) obj;
                sfk sfkVar = ockVar.o.a;
                long j3 = ockVar.p.a.a.getLong("TRACKER_MAP_LOCAL_ID", -1L);
                ca20 ca20VarV = v78Var.x.v(j2);
                boolean z = true;
                char c = 1;
                if (ca20VarV == null) {
                    listQ = Collections.EMPTY_LIST;
                } else {
                    muj mujVar = v78Var.p;
                    long j4 = ca20VarV.a;
                    mujVar.getClass();
                    String[] strArr = {String.valueOf(j4)};
                    osx osxVar = new osx(MapboxServices.MAPS);
                    osxVar.b = muj.b;
                    osxVar.c = "user_id=? AND is_marked_for_deletion<>1 AND (remote_id=0 OR is_marked_for_modification=1)";
                    osxVar.d = strArr;
                    osxVar.e = "created_at DESC";
                    listQ = v78Var.q(muj.d(mujVar.a.o(osxVar.a())), true);
                }
                int size = listQ.size();
                lvwVar.getClass();
                kvw kvwVar = lvwVar.d;
                lvwVar.g(Integer.valueOf(size), "map_maps_to_upload");
                tfj.i(kvwVar, pck.a, d6e.h(size, " processMapsToUploadFromDevice attempting to upload ", " maps"), null, 12);
                int i = 0;
                int i2 = 0;
                for (b40 b40Var : listQ) {
                    if (b40Var.getRemoteId() != j) {
                        long remoteId = b40Var.getRemoteId();
                        String str = pck.a;
                        tfj.i(kvwVar, str, d6e.i(remoteId, "Updating map : remote Id "), null, 12);
                        sfkVar.getClass();
                        vf3 vf3Var = new vf3(new n8k(b40Var, sfkVar, z, b3), (byte) 2);
                        final char c2 = c == true ? 1 : 0;
                        b40 b40Var2 = (b40) new qin(vf3Var, new x3e() { // from class: mck
                            @Override // defpackage.x3e
                            public final Object apply(Object obj2) {
                                byte b4 = c2;
                                lvw lvwVar2 = lvwVar;
                                switch (b4) {
                                    case 0:
                                        tfj.k(lvwVar2.d, pck.a, "Unable to create map on server", null, null, null, 28);
                                        break;
                                    default:
                                        tfj.k(lvwVar2.d, pck.a, "Unable to update map on server", null, null, null, 28);
                                        break;
                                }
                                return b40.NONE;
                            }
                        }, (byte) 2).e(b40.NONE);
                        if (b40Var2 == null || (b40Var2 instanceof n5n)) {
                            i2++;
                            tfj.b(kvwVar, str, d6e.i(b40Var.getRemoteId(), "No map returned from updateMapToServer for map "), null, 12);
                        } else {
                            i++;
                            tfj.b(kvwVar, str, d6e.i(b40Var2.getRemoteId(), "updateMapToServer map returned remoteId "), null, 12);
                        }
                    } else if (b40Var.getOriginalMapId() != j) {
                        tfj.i(kvwVar, pck.a, d6e.j(b40Var.getLocalId(), "Skipping upload of map ", " because it is a new clone"), null, 12);
                    } else if (b40Var.getLocalId() != j3) {
                        long localId = b40Var.getLocalId();
                        String str2 = pck.a;
                        tfj.i(kvwVar, str2, d6e.i(localId, " processMapsToUploadFromDevice uploading map "), null, 12);
                        boolean zIsV2Map = b40Var.isV2Map();
                        long localId2 = b40Var.getLocalId();
                        sfkVar.getClass();
                        b40 b40Var3 = (b40) new qin(new vf3(new xek(localId2, sfkVar, zIsV2Map, true), (byte) 2).E(tvu.a), new x3e() { // from class: mck
                            @Override // defpackage.x3e
                            public final Object apply(Object obj2) {
                                byte b4 = b2;
                                lvw lvwVar2 = lvwVar;
                                switch (b4) {
                                    case 0:
                                        tfj.k(lvwVar2.d, pck.a, "Unable to create map on server", null, null, null, 28);
                                        break;
                                    default:
                                        tfj.k(lvwVar2.d, pck.a, "Unable to update map on server", null, null, null, 28);
                                        break;
                                }
                                return b40.NONE;
                            }
                        }, (byte) 2).e(b40.NONE);
                        if (b40Var3 == null || (b40Var3 instanceof n5n)) {
                            i2++;
                            tfj.b(kvwVar, str2, d6e.i(b40Var.getLocalId(), "No map returned from createMapToServer for map "), null, 12);
                        } else {
                            i++;
                            tfj.b(kvwVar, str2, d6e.i(b40Var3.getRemoteId(), "createMapToServer map returned remoteId "), null, 12);
                        }
                    } else {
                        tfj.i(kvwVar, pck.a, d6e.j(b40Var.getLocalId(), "Skipping upload of map ", " because it is still loaded into recorder"), null, 12);
                    }
                    j = 0;
                }
                lvwVar.g(Integer.valueOf(i), "map_maps_uploaded");
                lvwVar.g(Integer.valueOf(i2), "map_map_uploads_failed");
                break;
            default:
                lvw lvwVar2 = (lvw) obj;
                ArrayList<b40> arrayList = new ArrayList();
                ca20 ca20VarV2 = v78Var.x.v(j2);
                if (ca20VarV2 != null) {
                    Iterator it = v78Var.p.e(ca20VarV2.a).iterator();
                    while (it.hasNext()) {
                        arrayList.add(c88.f((ekk) it.next(), v78Var.B));
                    }
                }
                int size2 = arrayList.size();
                lvwVar2.getClass();
                lvwVar2.g(Integer.valueOf(size2), "map_maps_to_delete");
                tfj.i(lvwVar2.d, pck.a, d6e.h(size2, " processDeletedMapsFromDevice attempting to delete ", " maps"), null, 12);
                for (b40 b40Var4 : arrayList) {
                    if (b40Var4.getRemoteId() == 0) {
                        ockVar.D(lvwVar2, b40Var4.getLocalId());
                    } else {
                        sfk sfkVar2 = ockVar.o.a;
                        sfkVar2.getClass();
                        jq6.n0(new vf3(new afk(sfkVar2, b40Var4), (byte) 2));
                        if (v78Var.s(b40Var4.getLocalId(), false) == null) {
                            ockVar.q.a0(b40Var4.getLocalId(), null).k(tvu.a).i(new s39(pck.a, d6e.i(b40Var4.getLocalId(), "Error deleting map layer downloads for map "), (byte) 20));
                        }
                    }
                }
                break;
        }
        return Unit.a;
    }
}
