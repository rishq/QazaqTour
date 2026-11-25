package defpackage;

import android.content.ContentValues;
import com.mapbox.common.MapboxServices;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zek implements wb {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jal c;
    public final /* synthetic */ long d;

    public /* synthetic */ zek(jal jalVar, long j, byte b) {
        this.b = b;
        this.c = jalVar;
        this.d = j;
    }

    @Override // defpackage.wb
    public final void run() {
        byte b = this.b;
        long j = this.d;
        jal jalVar = this.c;
        switch (b) {
            case 0:
                tfj.h(((sfk) jalVar).F, "MapWorker", d6e.i(j, "saveMapPrivacyLevelByLocalId: no map found for localId "), null, null, null, 28);
                break;
            case 1:
                sfk sfkVar = (sfk) jalVar;
                tfj.b(sfkVar.F, "MapWorker", d6e.j(j, "Marking map ", " for deletion"), null, 12);
                muj mujVar = ((v78) sfkVar.s).p;
                mujVar.getClass();
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_marked_for_deletion", (Integer) 1);
                mujVar.a.y(MapboxServices.MAPS, 4, contentValues, "_id=?", new String[]{String.valueOf(j)});
                break;
            case 2:
                tfj.h(((sfk) jalVar).F, "MapWorker", d6e.i(j, "getMapPrivacyLevelByLocalId: no map found for localId "), null, null, null, 28);
                break;
            default:
                ((v1k) jalVar).Y(new d1k(j, 0L));
                break;
        }
    }
}
