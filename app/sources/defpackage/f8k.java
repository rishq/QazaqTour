package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f8k implements wb {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f8k(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.wb
    public final void run() {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                g8k g8kVar = (g8k) obj3;
                lvw lvwVar = (lvw) obj2;
                ihn ihnVar = (ihn) obj;
                LinkedHashMap linkedHashMap = g8kVar.q;
                lvwVar.g(Integer.valueOf(linkedHashMap.keySet().size()), "map_photo_maps_regenerated");
                Iterator it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    kvw kvwVar = lvwVar.d;
                    e3o e3oVar = h8k.e;
                    e3oVar.getClass();
                    String str = e3o.k;
                    tfj.i(kvwVar, "NoFile-MapPhotoSyncTask", d6e.i(jLongValue, "Regenerating static map for mapRemoteId "), null, 12);
                    ne5 ne5VarK = ((iyx) g8kVar.n).b(jLongValue).k(tvu.b);
                    i8c i8cVar = new i8c((byte) 1);
                    e3oVar.getClass();
                    ne5VarK.h(i8cVar, new pnk("NoFile-MapPhotoSyncTask", d6e.i(jLongValue, "Error regenerating static map for mapRemoteId "), (byte) 1));
                }
                ihnVar.a();
                break;
            case 1:
                j8k j8kVar = (j8k) obj3;
                lvw lvwVar2 = (lvw) obj2;
                ihn ihnVar2 = (ihn) obj;
                lvwVar2.g(Integer.valueOf(j8kVar.p.size()), "map_photo_update_maps_regenerated");
                Iterator it2 = j8kVar.p.keySet().iterator();
                while (it2.hasNext()) {
                    long jLongValue2 = ((Number) it2.next()).longValue();
                    kvw kvwVar2 = lvwVar2.d;
                    ss4 ss4Var = k8k.f;
                    ss4Var.getClass();
                    String str2 = ss4.o;
                    tfj.i(kvwVar2, "NoFile-MapPhotoUpdateSyncTask", d6e.i(jLongValue2, "Regenerating static map for mapRemoteId "), null, 12);
                    ne5 ne5VarK2 = ((iyx) j8kVar.m).b(jLongValue2).k(tvu.b);
                    i8c i8cVar2 = new i8c((byte) 1);
                    ss4Var.getClass();
                    ne5VarK2.h(i8cVar2, new pnk("NoFile-MapPhotoUpdateSyncTask", d6e.i(jLongValue2, "Error regenerating static map for mapRemoteId %"), (byte) 1));
                }
                ihnVar2.a();
                break;
            case 2:
                ((vyx) obj3).r((p2y) obj2, a.c(((wjg) obj).d()));
                break;
            default:
                ((vyx) obj3).r((p2y) obj2, (ArrayList) obj);
                break;
        }
    }
}
