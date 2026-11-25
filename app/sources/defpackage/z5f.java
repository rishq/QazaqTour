package defpackage;

import com.alltrails.alltrails.R;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class z5f {
    public static final Map a = sjk.e(new Pair(new l0l(RtspHeaders.Values.LAYERS), x5f.Layers), new Pair(new l0l("details"), x5f.Details));
    public static final Map b = sjk.e(new Pair(new bj9("map_layer_menu_tab_title_layers"), Integer.valueOf(R.string.map_layer_menu_tab_title_layers)), new Pair(new bj9("map_layer_menu_tab_title_details"), Integer.valueOf(R.string.map_layer_menu_tab_title_details)));

    public static final ArrayList a(dat datVar) {
        List list = datVar.e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof aat) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((aat) it.next()).a.b);
        }
        return arrayList2;
    }
}
